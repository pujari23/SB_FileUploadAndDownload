package com.example.PAN_Errors.PAN_Excel_download.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "PAN_Details")
@Immutable
public class fetchQuarter {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "financial_year")
    private String financialYear;

    @Column(name = "quarter")
    private String quarter;
}
