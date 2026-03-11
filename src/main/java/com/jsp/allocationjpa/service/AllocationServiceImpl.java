package com.jsp.allocationjpa.service;

import com.jsp.allocationjpa.entity.AllocationEntity;
import com.jsp.allocationjpa.repository.AllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class AllocationServiceImpl implements AllocationService{
    @Autowired
     AllocationRepository allocationRepository;

    @Override
    public void processAllocation(List<Map<String, Object>> grantList) {

      List<AllocationEntity>  allocationEntityList=
              grantList.stream()
                      .flatMap(map->{
                          Integer frequency = map.get("frequency") != null
                                  ? (Integer) map.get("frequency"):5;
                          LocalDate date =(LocalDate) map.get("grantDate");
                          return IntStream.range(0,frequency)
                                  .mapToObj( i->{
                                     AllocationEntity entity = new AllocationEntity();
                                     entity.setStatus("PENDING");
                                      LocalDate newDate = date.plusYears(i+1);
                                      entity.setPlannedAllocationDate(newDate);
                                     entity.setAllocationYear(String.valueOf(newDate.getYear()));
                                     entity.setCreatedDate(new Date());
                                     return entity;
                          });
                      }).collect(Collectors.toList());



        }

    }

