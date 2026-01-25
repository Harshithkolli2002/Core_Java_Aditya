package com.eureka.stocks.service;

import com.eureka.stocks.dao.LookUpDAO;
import com.eureka.stocks.dao.StockFundamentalsDAO;
import com.eureka.stocks.dao.StockPriceHistoryDAO;
import com.eureka.stocks.sorting.SubSectorNameComparator;
import com.eureka.stocks.vo.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class MarketAnalyticsService {
    private LookUpDAO lookUpDAO; //instance variable, it's also a dependency
    private StockFundamentalsDAO stockFundamentalsDAO;
    private StockPriceHistoryDAO stockPriceHistoryDAO;

    private MarketAnalyticsService() {
    }

    /**
     * Parameterized constructor that forces an instance of lookUpDao to be provided for the
     * MarketAnalyticsService to function
     * @param lookUpDAO
     */
    public MarketAnalyticsService(LookUpDAO lookUpDAO, StockFundamentalsDAO stockFundamentalsDAO, StockPriceHistoryDAO stockPriceHistoryDAO) {
        this.lookUpDAO = lookUpDAO;
        this.stockFundamentalsDAO = stockFundamentalsDAO;
        this.stockPriceHistoryDAO = stockPriceHistoryDAO;
    }

    /**
     * Business method that fetches all Sectors from the database
     * @return List of SectorVO
     */
    public List<SectorVO> getAllSectors(){
        List<SectorVO> allSectorsList = lookUpDAO.getAllSectors();

        //Use on List with 1-1 relational mapping between instance variables
        Map<Integer, String> sectorMap = allSectorsList.stream()
                .collect(Collectors.toMap( //Generating a map from the list
                        SectorVO::getSectorID, //keyMapping function
                        SectorVO::getSectorName //ValueMapping function
                ));

        Collections.sort(allSectorsList);
        return allSectorsList;
    }

    /**
     * Business method that fetches single SubSector from the database as per the input provided
     * @return single SubSectorVO
     */
    public SubSectorVO getSingleSubSector(int subSectorID){
        return lookUpDAO.getSubSector(subSectorID);
    }

    /**
     * Business method that fetches all Stock Fumdamental records from the database
     * @return List of StockFundamentalsVO
     */
    public List<StockFundamentalsVO> getAllStockFundamemntals(){
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();
        Collections.sort(allStockFundamentalsList);//Natural order by Ticker Symbol Asc

//        allStockFundamentalsList.sort(new SFMarketCapAscComparator());//Sort by Market Cap Asc
//        allStockFundamentalsList.sort(new SFMarketCapAscComparator().reversed()); //Sort by Market Cap Desc

        //Sort by Market Cap Desc using Anonymous Inner class
//        allStockFundamentalsList.sort(new Comparator<StockFundamentalsVO>() {
//            @Override
//            public int compare(StockFundamentalsVO o1, StockFundamentalsVO o2) {
//                return o2.getMarketCap().compareTo(o1.getMarketCap());
//            }
//        });

        //Same comparator using Lambda Expression
//        allStockFundamentalsList.sort((o1,o2) -> o2.getMarketCap().compareTo(o1.getMarketCap()));

//        allStockFundamentalsList.sort(Comparator.comparing(stockFundamentalsVO -> stockFundamentalsVO.getMarketCap())); //Using Lambda

       // allStockFundamentalsList.sort(Comparator.comparing(StockFundamentalsVO::getMarketCap).reversed()); //Using Method Reference

        StockFundamentalsVO snappleVO = new StockFundamentalsVO("SAAPL");
        snappleVO.setMarketCap(new BigDecimal("3436888195072"));
        allStockFundamentalsList.add(snappleVO);

        //Sort by Market Cap Desc, and then by Ticker Symbol Desc
        allStockFundamentalsList.sort(Comparator.comparing(StockFundamentalsVO::getMarketCap).reversed()
                .thenComparing(Comparator.comparing(StockFundamentalsVO::getTickerSymbol).reversed()));

        return allStockFundamentalsList;
    }

    /**
     * Business method that fetches all SubSectors from the database
     * @return List of SubSectorVO
     */
    public List<SubSectorVO> getAllSubSectors(){
        List<SubSectorVO> allSubSectorsList = lookUpDAO.getAllSubSectors();
        Collections.sort(allSubSectorsList); //Natural order

//        Collections.sort(allSubSectorsList, new SubSectorNameComparator());//Other order, sort by SubSectorName ascending
        allSubSectorsList.sort(new SubSectorNameComparator().reversed());

        //Sort by sector id first and then SubSector Name - (SQL equivalent : order by sectorid, subsectorName desc)
        allSubSectorsList.sort(Comparator.comparing(SubSectorVO::getSectorID) //Chaining comparators using thenComparing
                .thenComparing(Comparator.comparing(SubSectorVO::getSubSectorName).reversed())
        );

        return allSubSectorsList;
    }

    /**
     * Bussines method that retrives price History for a given stock in the given date range
     * @param tickerSymbol
     * @param fromDate
     * @param toDate
     * @return
     */
    public List<StocksPriceHistoryVO> getPriceHistoryForSingleStock(String tickerSymbol, LocalDate fromDate, LocalDate toDate){
        List<StocksPriceHistoryVO> priceHistoryList = stockPriceHistoryDAO.getPriceHistoryForStock(tickerSymbol, fromDate, toDate);
        //Collections.sort(priceHistoryList); //Natural order by tickerSymbol asc and Trading Date Desc

        //SQL equivalent is "order by close_price desc, high_price, trading_date desc"
        priceHistoryList.sort(
                Comparator.comparing(StocksPriceHistoryVO::getClosePrice).reversed() //Closing price desc
                .thenComparing(StocksPriceHistoryVO::getHighPrice) //High Price asc
                .thenComparing(Comparator.comparing(StocksPriceHistoryVO::getTradingDate).reversed()));// trading Date desc

        return priceHistoryList;
    }

    /**
     * Method to use streams to play with Healthcare Stocks
     */
    public void dealingWithHealthCareStocks(){
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();
        List<StockFundamentalsVO>  healthCareList = new ArrayList<>();

        //Getting only Healthcare Stocks - Old way
        allStockFundamentalsList.forEach(stockFundamentalsVO ->{
            if(stockFundamentalsVO.getSectorID()==34){
                healthCareList.add(stockFundamentalsVO);
            }
        } );
        System.out.println("Healthcare List size is "+healthCareList.size());

        //Getting only Healthcare Stocks - Cool way
        List<StockFundamentalsVO> coolHealthCareList = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() != 0)
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .sorted(Comparator.comparing(StockFundamentalsVO::getMarketCap).reversed())
                .collect(Collectors.toList());
        System.out.println("Cool Healthcare List is "+coolHealthCareList.size());

        //Count the number of Healthcare stocks
        long countHealtCareStocks = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .count();
        System.out.println("Number of Healthcare stocks is "+countHealtCareStocks);

        //All ticker Symbols for Healthcare Stocks
        List<String> healthcareTickersList = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .map(StockFundamentalsVO::getTickerSymbol) //Using Method reference
//                .map(stockFundamentalsVO -> stockFundamentalsVO.getTickerSymbol()) //Using Lambda Expression
                .sorted(Comparator.reverseOrder()) //Reverse the natural order
                //.sorted(Comparator.comparing(String::toString).reversed()) //ANother way of sorting by ticker Symbol desc
                .collect(Collectors.toList());
        System.out.println(healthcareTickersList);

        //Get a comma separated list of Healthcare Ticker Symbols
        String allTickersString = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .map(StockFundamentalsVO::getTickerSymbol)
                .collect(Collectors.joining(","));
        System.out.println("All tickers String is "+allTickersString);

        //Calculate the total market cap for all Healthcare Stocks
        Optional<BigDecimal> totalMktCapOptional = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .map(StockFundamentalsVO::getMarketCap)
                //.reduce((a, b) -> a.add(b)); // reduce terminal function using Lambda expression
                .reduce(BigDecimal::add); // reduce terminal function using Method Reference
        totalMktCapOptional.ifPresent(x -> System.out.println("Total Market cap of Healthcare stocks is "+x));

    }

    public void splitStocksBySector(){
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();
        Map<Integer, List<StockFundamentalsVO>> perSectorMap = allStockFundamentalsList.stream()
                .collect(Collectors.groupingBy(StockFundamentalsVO::getSectorID));//split the original list into sublists based on sectorID

    }

    //Method to identify Blue Chip Stocks. Blue Chips have a market cap > 10 Billion USD. //Get total market cap of Blue Chips
    public void identifyBlueChips(){
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();

        List<StockFundamentalsVO> blueChipsStocksList = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getMarketCap().compareTo(new BigDecimal("10000000000")) > 0)
                .sorted(Comparator.comparing(StockFundamentalsVO::getMarketCap))
                .collect(Collectors.toList());
        System.out.println("# of BlueChips stocks are "+blueChipsStocksList.size());

        Optional<BigDecimal> blueChipsMKTotalOptional = blueChipsStocksList.stream()
                .map(StockFundamentalsVO::getMarketCap)
                .reduce(BigDecimal::add);
        blueChipsMKTotalOptional.ifPresent(x-> System.out.println(" Total of Blue Chips Market Cap is "+x));
    }

    //Method to identify Small Cap Stocks. Small Caps have a market cap between 250 Million and 2 Billion and find market cap total
    public void calculateSmallCapsMktCapTotal(){
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();

        Optional<BigDecimal> smallCapTotalOptional = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getMarketCap().compareTo(new BigDecimal("250000000")) > 0)
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getMarketCap().compareTo(new BigDecimal("2000000000")) < 0)
                .map(StockFundamentalsVO::getMarketCap)
                .reduce(BigDecimal::add);
        smallCapTotalOptional.ifPresent(x -> System.out.println("Total Market Cap of all Small Caps is "+x));
    }

    // Get the average market cap for each Subsector of the economy. Show SubSectorName along with its average market Cap
    public void getAverageMktCapBySubSector(){
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();
        List<SubSectorVO> allSubSectorsList = lookUpDAO.getAllSubSectors();

        //Generate a map with each entry representing a Unuque subsector, with key being subsectorID and value SubsectorName
        Map<Integer, String> subSectorNameByIDMap = allSubSectorsList.stream()
                .collect(Collectors.toMap(
                        SubSectorVO::getSubSectorID,
                        SubSectorVO::getSubSectorName
                ));


        Map<String, BigDecimal> finalOutputMap = new TreeMap<>();

        //Map which contains subList of stocks objects belonging to eacb subSectorID
        Map<Integer, List<StockFundamentalsVO>> subSectorMap = allStockFundamentalsList.stream()
                .collect(Collectors.groupingBy(StockFundamentalsVO::getSubSectorID));


        subSectorMap.forEach((subSectorID, stocksList) -> { //For each Subsector of the economy, stream the stocksLists and calculate total marketCap
            Optional<BigDecimal> subSectorTotalOptional = stocksList.stream()
                    .map(StockFundamentalsVO::getMarketCap)
                    .reduce(BigDecimal::add);
            subSectorTotalOptional.ifPresent(subSectorTotal -> {
                finalOutputMap.put(subSectorNameByIDMap.get(subSectorID), subSectorTotal.divide(new BigDecimal(stocksList.size()), 2, RoundingMode.HALF_UP));
            });
        });
        System.out.println(finalOutputMap);

    }

    /**
     * "Print sector names and number of stocks in each sector:
     * Healthcare: 510
     * Basic Materials: 108
     * Financial Services: 486
     * Industrials: 391
     * Technology: 368
     * ...
     * Sector lookup data is available from the lookupsDao
     * Stock fundamentals data is available from the stockFundamentsDao"
     */
    public void getSectorStocksCount(){
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();
        List<SectorVO> allSectorsList = lookUpDAO.getAllSectors();
        Map<String, Long> finalOutputMap = new TreeMap<>();

        Map<Integer, String> sectorNameByIDMap = allSectorsList.stream()
                .collect(Collectors.toMap(
                        SectorVO::getSectorID,
                        SectorVO::getSectorName
                ));
        Map<Integer, Long> sectorCountByIDMap = allStockFundamentalsList.stream()
                .collect(Collectors.groupingBy(StockFundamentalsVO::getSectorID, Collectors.counting()));

        sectorCountByIDMap.forEach((sectorID, stocksCount) -> {
            finalOutputMap.put(sectorNameByIDMap.get(sectorID),stocksCount);
        });
        System.out.println(finalOutputMap);

    }

    /**
     * "Print sector names and number of stocks in each sector: - Using ComputeifAbsent
     * Healthcare: 510
     * Basic Materials: 108
     * Financial Services: 486
     * Industrials: 391
     * Technology: 368
     * ...
     * Sector lookup data is available from the lookupsDao
     * Stock fundamentals data is available from the stockFundamentsDao"
     */
    public void getSectorStocksCountCoolWay(){

        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();
        List<SectorVO> allSectorsList = lookUpDAO.getAllSectors();

        Map<Integer, String> sectorNameByIDMap = allSectorsList.stream()
                .collect(Collectors.toMap(
                        SectorVO::getSectorID,
                        SectorVO::getSectorName
                ));

        Map<String, Integer> finalOutputMap = new TreeMap<>();

        //Using Compute if Absent
        allStockFundamentalsList.forEach(stockFundamentalsVO -> {
                    int count = finalOutputMap.computeIfAbsent(sectorNameByIDMap.get(stockFundamentalsVO.getSectorID()), (key) -> 0) + 1;
                    finalOutputMap.put(sectorNameByIDMap.get(stockFundamentalsVO.getSectorID()), count);
                });
    }

    /**
     * For each year, Calculate the lowest Close price for a given stock from the given Date range
     * @param tickerSymbol
     * @param fromDate
     * @param toDate
     */
    public void getLowestPriceForGivenStock(String tickerSymbol, LocalDate fromDate, LocalDate toDate){

        List<StocksPriceHistoryVO> priceHistoryList = stockPriceHistoryDAO.getPriceHistoryForStock(tickerSymbol, fromDate, toDate);

        //Perform a groupBy on the list by Trading Year and get a Map with Year as the key and list of PriceHistory for that year as value
        Map<Integer, List<StocksPriceHistoryVO>> priceHistoryListByYearMap = priceHistoryList.stream()
                .collect(Collectors.groupingBy((stocksPriceHistoryVO -> stocksPriceHistoryVO.getTradingDate().getYear())));

        Map<Integer, StocksPriceHistoryVO> finalOutputMap = new TreeMap<>();

        priceHistoryListByYearMap.forEach((year, stockList) -> { //For each entry in the map, identify the object that has the lowest value by Close Price
            Optional<StocksPriceHistoryVO> lowestCPOptional = stockList.stream()
                    .min(Comparator.comparing(StocksPriceHistoryVO::getClosePrice));
//                    .sorted(Comparator.comparing(StocksPriceHistoryVO::getClosePrice))
//                    .findFirst();
            lowestCPOptional.ifPresent(lowestCP -> finalOutputMap.put(year,lowestCP));
        });

        System.out.println(finalOutputMap);

    }

    public void streamsRecap(){

        //Generating a sublist from a given list using filter
        List<StockFundamentalsVO> allStockFundamentalsList = stockFundamentalsDAO.getAllStockFundamentals();
        List<SectorVO> allSectorsList = lookUpDAO.getAllSectors();
        List<SubSectorVO> allSubSectorsList = lookUpDAO.getAllSubSectors();

        List<StockFundamentalsVO> healthCareList = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .collect(Collectors.toList());

        //Sort Healthcare stocks by Current Ratio desc
        List<StockFundamentalsVO> anotherHealthcareList = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .sorted(Comparator.comparing(StockFundamentalsVO::getCurrentRatio, Comparator.nullsFirst(BigDecimal::compareTo)).reversed()) //Use this when the field could have null values
                .collect(Collectors.toList());

        //Top 5 Healthcare Ticker Symbols by Current Ratio desc ranked 2 to 6
        List<String> top5HealthcareTickers = allStockFundamentalsList.stream()
                .filter(stockFundamentalsVO -> stockFundamentalsVO.getSectorID() == 34)
                .sorted(Comparator.comparing(StockFundamentalsVO::getCurrentRatio, Comparator.nullsFirst(BigDecimal::compareTo)).reversed())
                .skip(1) //Like SQL offset
                .limit(5) //Like SQL limit
                .map(StockFundamentalsVO::getTickerSymbol)//Transform the steam from Stream<StockFundamentalsVO> to Stream<String>
                .collect(Collectors.toList());

        //Convert a 1-1 List to a Map
        Map<Integer, String> sectorNameByIDMap = allSectorsList.stream()
                .collect(Collectors.toMap( //Using toMap method
                        SectorVO::getSectorID,
                        SectorVO::getSectorName
                ));

        //Convert a 1-Many List to a Map
        SectorVO mafiaSector = new SectorVO(45);
        mafiaSector.setSectorName("Mafia");
        allSectorsList.add(mafiaSector);

        SectorVO junkSector = new SectorVO(45);
        junkSector.setSectorName("SomeJunk");
        allSectorsList.add(junkSector);

        Map<Integer, String> anotherSectorNameByIDMap = allSectorsList.stream()
                .collect(Collectors.toMap(
                        SectorVO::getSectorID, //KeyMapper Function
                        SectorVO::getSectorName, //ValueMapper Function
                        (x, y) -> x.concat(y) //Binary Operator Merge Value function that resolves the Value that go into Map Entry
                ));

        //Get a single String with all Sector Names comma separated
        String allSectorNamesString = allSectorsList.stream()
                .map(SectorVO::getSectorName)
                .sorted()
                .collect(Collectors.joining(","));

        //Calculate total market cap for Healthcare stocks
        Optional<BigDecimal> healthCareTotalOptional = healthCareList.stream()
                .map(StockFundamentalsVO::getMarketCap)
                .reduce((a, b) -> a.add(b));//Using Lambda Expression
//                .reduce(BigDecimal::add);//Method Reference

        healthCareTotalOptional.ifPresent(System.out::println);

        //Split all Stock Price History by Month for AMD
        LocalDate fromDate = LocalDate.parse("2024-01-01", DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<StocksPriceHistoryVO> amdPriceHistoryList = stockPriceHistoryDAO.getPriceHistoryForStock("AMD", fromDate, fromDate.plusYears(1));
        Map<Month, List<StocksPriceHistoryVO>> priceHistoryByMonthMap = new TreeMap(amdPriceHistoryList.stream()
                .collect(Collectors.groupingBy(stocksPriceHistoryVO -> stocksPriceHistoryVO.getTradingDate().getMonth())));

    }


    /**
     * --  During the period of 2022 to 2024, identify the top performing stock for each state in each year and its performance
     * --  Best performing stock is % of growth between Closing Price EOY and Opening Price SOY
     */
    public void calculateStockPerformanceByState(LocalDate fromDate, LocalDate toDate){

        Instant start = Instant.now();
        List<StocksPriceHistoryVO> priceHistoryList = stockPriceHistoryDAO.getStockPriceHistoryAllStocks(fromDate, toDate);
        priceHistoryList.sort(
                Comparator.comparing(StocksPriceHistoryVO::getTickerSymbol)
                        .thenComparing(Comparator.comparing(StocksPriceHistoryVO::getTradingDate).reversed()));

        //Group the list by Trading year
        Map<Integer, List<StocksPriceHistoryVO>> priceHistoryListByYearMap = priceHistoryList.stream()
                .collect(Collectors.groupingBy(stocksPriceHistoryVO -> stocksPriceHistoryVO.getTradingDate().getYear()));

        //The key of our map is a custom object that we created
        Map<TickerByYearVO, List<StocksPriceHistoryVO>> priceHistoryListByTckYrMap = new HashMap<>();

        //For every year, get the Price History of that year, group by Ticker Symbol again, and then put it into the priceHistoryListByTckYrMap
        priceHistoryListByYearMap.forEach((year, phList) -> {

            //This map contains Price History for a given ticker Symbol for a given year
            Map<String, List<StocksPriceHistoryVO>> phListByTickerMap = phList.stream()
                    .collect(Collectors.groupingBy(StocksPriceHistoryVO::getTickerSymbol));

            phListByTickerMap.forEach((ticker, phTickerList) -> {
                TickerByYearVO tickerByYearVO = new TickerByYearVO(year, ticker);
                priceHistoryListByTckYrMap.put(tickerByYearVO, phTickerList);
            });
        });

        List<StockPerformanceVO> performanceList = new ArrayList<>();

//        Map<newVO, List<PriceHistory> -> get list -> Identify phO
//        with lowest date and highest date and get prices from them
//        and into a performanceVo object
            priceHistoryListByTckYrMap.forEach(((tickerByYearVO, phByYearTkrList) ->{
                //Optional contains a StockPrice History object for the max Trading date for that year and ticker
                Optional<StocksPriceHistoryVO> maxTradingDateOptional = phByYearTkrList.stream()
                        .max(Comparator.comparing(StocksPriceHistoryVO::getTradingDate));
                //Optional contains a StockPrice History object for the min Trading date for that year and ticker
                Optional<StocksPriceHistoryVO> minTradingDateOptional = phByYearTkrList.stream()
                        .min(Comparator.comparing(StocksPriceHistoryVO::getTradingDate));
                if(maxTradingDateOptional.isPresent() && minTradingDateOptional.isPresent()){
                    StockPerformanceVO stockPerformanceVO = new StockPerformanceVO();
                    stockPerformanceVO.setYear(tickerByYearVO.getYear());
                    stockPerformanceVO.setTickerSymbol(tickerByYearVO.getTickerSymbol());
                    stockPerformanceVO.setState(maxTradingDateOptional.get().getState());

                    //Performance calculation 100*(CPYE - OPSOY)/OPSOY
                     BigDecimal performance = new BigDecimal(100).multiply((maxTradingDateOptional.get().getClosePrice()
                             .subtract(minTradingDateOptional.get().getOpenPrice())))
                             .divide(minTradingDateOptional.get().getOpenPrice(), 2, RoundingMode.HALF_UP);
                     stockPerformanceVO.setPerformance(performance);
                    performanceList.add(stockPerformanceVO);
                }

                Collections.sort(performanceList);

            } ));

        List<StockPerformanceVO> finalOutputList = new ArrayList<>();

        //Split performance List by year
        Map<Integer, List<StockPerformanceVO>> performanceByYearMap = performanceList.stream()
                .collect(Collectors.groupingBy(StockPerformanceVO::getYear));
        //performanceByYearMap contains List of performance metrics for a given Year
        performanceByYearMap.forEach((year, perfList) -> {
            //perfByStateMap which is temporary that contains List of performance metrics for a each Year and state
            Map<String, List<StockPerformanceVO>> perfByStateMap = perfList.stream()
                    .collect(Collectors.groupingBy(StockPerformanceVO::getState));
            //For each state and year, find the performance record with the max performance value
            perfByStateMap.forEach((stateCode, perfStateList) -> {
                Optional<StockPerformanceVO> byStateTopPerformingStockOptinal = perfStateList.stream()
                        .max(Comparator.comparing(StockPerformanceVO::getPerformance));
                byStateTopPerformingStockOptinal.ifPresent(stockPerformanceVO -> finalOutputList.add(stockPerformanceVO));
            });
        });
        Collections.sort(finalOutputList);

        Instant finish = Instant.now();
        long timeElapsed = Duration.between(start, finish).toMillis();
        System.out.println("Time taken to complete the requirement is "+timeElapsed);
        System.out.println(finalOutputList);
    }






























}
