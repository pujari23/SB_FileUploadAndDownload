package com.example.PAN_Errors.PAN_Excel_download.repository;

import com.example.PAN_Errors.PAN_Excel_download.entity.PANDetails;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PANDetailsRepository extends JpaRepository<PANDetails, Long> {

    List<PANDetails> findByFinancialYearAndFormTypeAndQuarter(
            String financialYear, String formType, String quarter
    );

    /*@Query("""
            SELECT DISTINCT pd.quarter
             FROM PANDetails pd
             WHERE pd.financialYear = :financialYear
            """)
            List<Quarter> findDistinctQuartersByFinancialYear(@Param("financialYear") String financialYear);
*/
}
