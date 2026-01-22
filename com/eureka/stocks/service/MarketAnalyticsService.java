package com.eureka.stocks.service;

import com.eureka.stocks.dao.LookUpDAO;
import com.eureka.stocks.dao.StockFundamentalsDAO;
import com.eureka.stocks.dao.StockPriceHistoryDAO;
import com.eureka.stocks.sorting.SFMarketCapAscComparator;
import com.eureka.stocks.sorting.SubSectorNameComparator;
import com.eureka.stocks.vo.SectorVO;
import com.eureka.stocks.vo.StockFundamentalsVO;
import com.eureka.stocks.vo.StocksPriceHistoryVO;
import com.eureka.stocks.vo.SubSectorVO;

import java.math.BigDecimal;
import java.security.cert.CollectionCertStoreParameters;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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
}
