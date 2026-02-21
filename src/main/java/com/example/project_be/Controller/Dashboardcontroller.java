package com.example.project_be.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project_be.Model.Quote;
import com.example.project_be.Service.DashboardService;
import com.example.project_be.Service.QuoteService;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "http://localhost:5173") // allow your frontend
public class Dashboardcontroller {

    @Autowired
    private DashboardService dashboardService;

    @Autowired
    private QuoteService quoteService;

    // Fetch all quotes
    @GetMapping("/quotes")
    public List<Quote> getQuotes() {
        return dashboardService.getAllQuotes(); 
    }

    @DeleteMapping("/delete/{id}")
    public void deleteQuote(@PathVariable Long id) {
        quoteService.deleteQuote(id);
    }


    
}
