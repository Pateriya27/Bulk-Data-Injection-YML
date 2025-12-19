package com.sbeans;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component("details")
@Data
public class Details {
    private String desg;
    private String company;
    private double salary;
}
