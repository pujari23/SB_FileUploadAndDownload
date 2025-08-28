package com.example.PAN_Errors.PAN_Excel_download.service;

import java.util.Comparator;
import java.util.List;

import com.example.PAN_Errors.PAN_Excel_download.repository.FetchQuarter;
import org.springframework.stereotype.Service;

import com.example.PAN_Errors.PAN_Excel_download.repository.PANDetailsRepository;
import com.example.PAN_Errors.PAN_Excel_download.entity.Quarter;

@Service
public class demSummaryService {

    /*private final PANDetailsRepository panDetailsRepository;

    public demSummaryService(PANDetailsRepository panDetailsRepository) {
        this.panDetailsRepository = panDetailsRepository;
    }*/

    private final FetchQuarter fetchQuarterRepository;

    public demSummaryService(FetchQuarter panDetailsRepository) {
        this.fetchQuarterRepository = panDetailsRepository;
    }

    public List<Quarter> getDistinctQuartersByFinancialYear(String financialYear) {
        
        List<Quarter> quarters = 
        fetchQuarterRepository.findDistinctQuartersByFinancialYear(financialYear)
        .stream().map(q -> Quarter.valueOf(q.name()))
        .sorted(Comparator.naturalOrder())
        .toList();

        return quarters;

    }

}
