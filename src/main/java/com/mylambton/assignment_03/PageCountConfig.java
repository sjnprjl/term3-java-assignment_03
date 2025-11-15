package com.mylambton.assignment_03;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PageCountConfig {

    /**
     * Returns a PageCounter bean that is responsible for keeping track of the
     * number of times a page has been accessed.
     * The PageCounter bean is a singleton and is accessible throughout the
     * application.
     *
     * @return a PageCounter bean
     */
    @Bean
    PageCounter pageCounter() {
        return new PageCounter();
    }
}
