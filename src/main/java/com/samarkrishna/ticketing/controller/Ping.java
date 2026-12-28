package com.samarkrishna.ticketing.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samarkrishna.ticketing.entity.ResponseDto;

@RestController
@RequestMapping
public class Ping {

    @GetMapping("/ping")
    public ResponseEntity<String> isAlive(){

        return ResponseEntity.status(200).body("server is alive");
    }

    @GetMapping("/ping2")
    public ResponseDto isAlive2(){
        ResponseDto response =  new ResponseDto(200,"server is alive and well mate");
        return response;
    }

}
