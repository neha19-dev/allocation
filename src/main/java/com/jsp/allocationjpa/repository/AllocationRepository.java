package com.jsp.allocationjpa.repository;

import com.jsp.allocationjpa.entity.AllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface AllocationRepository extends JpaRepository<AllocationEntity,BigInteger > {
}
