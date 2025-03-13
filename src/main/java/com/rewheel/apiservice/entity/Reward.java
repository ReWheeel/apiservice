package com.rewheel.apiservice.entity;

import com.rewheel.apiservice.common.BaseEntity;

import java.math.BigInteger;


public class Rewards extends BaseEntity {
    private String description;
    private Boolean status;
    private BigInteger points;
    private String image_url;

}
