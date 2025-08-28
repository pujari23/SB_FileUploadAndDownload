package com.example.PAN_Errors.PAN_Excel_download;

import com.example.PAN_Errors.PAN_Excel_download.entity.PANDetails;
import com.example.PAN_Errors.PAN_Excel_download.entity.Quarter;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PANDetailsRepository extends JpaRepository<PANDetails, Long> {

    List<PANDetails> findByFinancialYearAndFormTypeAndQuarter(
            String financialYear, String formType, String quarter
    );

    @Query("""
            SELECT DISTINCT pd.quarter
             FROM PANDetails pd
             WHERE pd.financialYear = :financialYear
            """)
            List<Quarter> findDistinctQuartersByFinancialYear(@Param("financialYear") String financialYear);

}
