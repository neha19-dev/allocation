package com.jsp.allocationjpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@Table(name="allocation_master")

public class AllocationEntity {


    @Id
    @Column(name="alt_key")
    private BigInteger altKey;

    @Column(name="grant_id")
    private BigInteger grantId;

    @Column(name="allocation_number")
    private Double allocationNumber;

    @Column(name="planned_Allocation_date")
    private Date plannedAllocationDate;

    @Column(name="allocation_year")
    private String allocationYear;

    @Column(name="status")
    private String status;

    @Column(name="create_Date")
    private Date createdDate;

    @Column(name="modefied_Date")
    private Date modefiedDate;


    public void setPlannedAllocationDate(LocalDate newDate) {
    }
}
