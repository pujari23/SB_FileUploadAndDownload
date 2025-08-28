package com.example.PAN_Errors.PAN_Excel_download.repository;

import com.example.PAN_Errors.PAN_Excel_download.entity.Quarter;
import com.example.PAN_Errors.PAN_Excel_download.entity.fetchQuarter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FetchQuarter extends JpaRepository<fetchQuarter, Long> {

    @Query("""
            SELECT DISTINCT pd.quarter
             FROM PANDetails pd
             WHERE pd.financialYear = :financialYear
            """)
    List<Quarter> findDistinctQuartersByFinancialYear(@Param("financialYear") String financialYear);
}
