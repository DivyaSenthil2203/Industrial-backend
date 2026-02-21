package com.example.project_be.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project_be.Model.Quote;
import com.example.project_be.Repository.QuoteRepository;

@Service
public class QuoteService {

    @Autowired
    private QuoteRepository quoteRepository;

    public String saveQuote(Quote quote) {
        quoteRepository.save(quote);
        return "successful add";
    }

    public List<Quote> getAllQuotes() {
        return quoteRepository.findAll();
    }

    public long getTotalQuotes() {
        return quoteRepository.count();
    }

    public void deleteQuote(Long id) {
        quoteRepository.deleteById(id);
    }
}
