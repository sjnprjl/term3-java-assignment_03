package com.mylambton.assignment_03;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PageCountConfig {

    @Bean
    public PageCounter pageCount() {
        return new PageCounter();
    }
}

