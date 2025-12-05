//package com.maybank.account_service.config;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//
//import jakarta.annotation.PostConstruct;
//
//@Component
//public class SequenceInitializer {
//
//    @Autowired
//    private JdbcTemplate jdbc;
//
////    @PostConstruct
////    public void init() {
////        jdbc.execute("ALTER SEQUENCE dbo.account_no_seq RESTART WITH 1000000001");
////    }
//}