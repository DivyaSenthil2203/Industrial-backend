package com.example.project_be.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project_be.Model.Quote;
import com.example.project_be.Repository.QuoteRepository;


@Service
public class DashboardService {

    @Autowired
    private QuoteRepository quoteRepo;

   

    public List<Quote> getAllQuotes() {
        return quoteRepo.findAll();
    }
    public void deleteQuote(Long id) {
    quoteRepo.deleteById(id);
}

}

