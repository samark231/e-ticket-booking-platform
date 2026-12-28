package com.samarkrishna.ticketing.entity;

import java.time.LocalDateTime;


public record ResponseDto(int status, String response, LocalDateTime time){
    public ResponseDto(int status, String response){
        this(status, response, LocalDateTime.now());
    }
}
