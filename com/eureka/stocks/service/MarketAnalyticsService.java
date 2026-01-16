package com.eureka.stocks.service;

import com.eureka.stocks.dao.LookUpDAO;
import com.eureka.stocks.vo.SectorVO;
import com.eureka.stocks.vo.SubSectorVO;

import java.util.List;

public class MarketAnalyticsService {
    private LookUpDAO lookUpDAO; //instance variable, it's also a dependency

    private MarketAnalyticsService() {
    }

    /**
     * Parameterized constructor that forces an instance of lookUpDao to be provided for the
     * MarketAnalyticsService to function
     * @param lookUpDAO
     */
    public MarketAnalyticsService(LookUpDAO lookUpDAO) {
        this.lookUpDAO = lookUpDAO;
    }

    /**
     * Business method that fetches all Sectors from the database
     * @return
     */
    public List<SectorVO> getAllSectors(){
        return lookUpDAO.getAllSectors();
    }

    /**
     * Business method that fetches single SubSector from the database as per the input provided
     * @return
     */
    public SubSectorVO getSingleSubSector(int subSectorID){
        return lookUpDAO.getSubSector(subSectorID);
    }
}
