package com.eureka.stocks;

import com.eureka.stocks.dao.LookUpDAO;
import com.eureka.stocks.dao.StockFundamentalsDAO;
import com.eureka.stocks.dao.StockPriceHistoryDAO;
import com.eureka.stocks.exception.StockException;
import com.eureka.stocks.service.MarketAnalyticsService;
import com.eureka.stocks.vo.SectorVO;
import com.eureka.stocks.vo.StockFundamentalsVO;
import com.eureka.stocks.vo.StocksPriceHistoryVO;
import com.eureka.stocks.vo.SubSectorVO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class StocksMain {
    public static void main(String[] args) {
        try(LookUpDAO lookUpDAO = new LookUpDAO();
            StockFundamentalsDAO stockFundamentalsDAO = new StockFundamentalsDAO();
            StockPriceHistoryDAO stockPriceHistoryDAO = new StockPriceHistoryDAO()){ //try-with resources construct

            //Injecting an instance of LookUpDAO to the constructor of MarketAnalyticsService, as it is a dependency that
            //is needed for the MarketAnalyticsService instance to function
            MarketAnalyticsService marketAnalyticsService = new MarketAnalyticsService(lookUpDAO, stockFundamentalsDAO, stockPriceHistoryDAO);

//            //Get All Sector Information from the database
//            List<SectorVO> allSectorsList = marketAnalyticsService.getAllSectors();
//            System.out.println("NUmber of sectors returned from db is "+allSectorsList.size());
//
//            int subSectorID = 283;
//            //Get SubSector details from the database for the subSectorID listed above
//            SubSectorVO subSector = marketAnalyticsService.getSingleSubSector(subSectorID);
//            System.out.println("SubSector retrieved is "+subSector);
//
//            //Get All Stock Fundamentals
//            List<StockFundamentalsVO> allStockFundamemntalsList = marketAnalyticsService.getAllStockFundamemntals();
//            System.out.println("Number of SFundamentals retrieved from the DB is "+allStockFundamemntalsList.size());
//
//            //Get All SubSectors
//            List<SubSectorVO> allSubSectorsList = marketAnalyticsService.getAllSubSectors();
//            System.out.println("# of SubSectors of the economy are "+allSubSectorsList.size());
//
//            //Get PriceHistory for AMD between 2 dates fromDate and toDate
//            LocalDate fromDate = LocalDate.parse("2025-01-01", DateTimeFormatter.ofPattern("yyyy-MM-dd"));
//            List<StocksPriceHistoryVO> priceHistoryVOList = marketAnalyticsService.getPriceHistoryForSingleStock("AMD", fromDate, fromDate.plusMonths(1));
//            System.out.println(priceHistoryVOList);
//
//            //Deal with Healthcare Stocks
//            marketAnalyticsService.dealingWithHealthCareStocks();
//
//            //Per Sector method
//            marketAnalyticsService.splitStocksBySector();
//
//            //Identify BlueChips
//            marketAnalyticsService.identifyBlueChips();
//
//            //Calculate Small Cap MktCap Totals
//            marketAnalyticsService.calculateSmallCapsMktCapTotal();
//
//            //Calculate Avg Market Cap by SubSector
//            marketAnalyticsService.getAverageMktCapBySubSector();
//
//            //Get counts of Stocks by Sector
//            marketAnalyticsService.getSectorStocksCountCoolWay();
//
//            LocalDate anotherFromDate = LocalDate.parse("2018-01-01", DateTimeFormatter.ofPattern("yyyy-MM-dd"));
//
//            //For each year, Calculate the lowest Close price for a given stock
//            marketAnalyticsService.getLowestPriceForGivenStock("INTC", anotherFromDate, anotherFromDate.plusYears(7));
//
//            //Streams Recap
//            marketAnalyticsService.streamsRecap();

            LocalDate performanceFromDate = LocalDate.parse("2022-01-01", DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            //Performance requirement
            marketAnalyticsService.calculateStockPerformanceByState(performanceFromDate, performanceFromDate.plusYears(3));

        } catch (StockException e){
            e.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();
        }



    }
}
