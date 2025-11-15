package com.mylambton.assignment_03;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class PageCountController {

    private final PageCounter pageCounter; 

    public PageCountController(PageCounter pageCounter) {
        this.pageCounter = pageCounter;
    }

    @GetMapping("/currentcount")
    public Integer getMethodName(@RequestParam String param) {
        return this.pageCounter.getPageCount();
    }
}
