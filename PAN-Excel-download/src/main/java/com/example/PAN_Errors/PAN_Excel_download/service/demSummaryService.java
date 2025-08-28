package com.example.PAN_Errors.PAN_Excel_download.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.PAN_Errors.PAN_Excel_download.PANDetailsRepository;
import com.example.PAN_Errors.PAN_Excel_download.entity.Quarter;

import lombok.AllArgsConstructor;

@Service
public class demSummaryService {

    private final PANDetailsRepository panDetailsRepository;

    public demSummaryService(PANDetailsRepository panDetailsRepository) {
        this.panDetailsRepository = panDetailsRepository;
    }

    public List<Quarter> getDistinctQuartersByFinancialYear(String financialYear) {
        
        List<Quarter> quarters = 
        panDetailsRepository.findDistinctQuartersByFinancialYear(financialYear)
        .stream()
        .sorted(Comparator.naturalOrder())
        .toList();

        return quarters;

    }

}
