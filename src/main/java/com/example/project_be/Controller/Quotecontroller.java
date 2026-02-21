package com.example.project_be.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project_be.Model.Quote;
import com.example.project_be.Service.QuoteService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/quote")
public class Quotecontroller {

    @Autowired
    private QuoteService quoser;
  @GetMapping("/all")
  public String getAllQuotes() {
    return "All quotes";
}
    @PostMapping("/add")
    public String addQuote(@RequestBody Quote quote) {

       return quoser.saveQuote(quote);
      
    }
    @DeleteMapping("/delete/{id}")
    public String deleteQuote(@PathVariable Long id) {
        quoser.deleteQuote(id);
        return "Quote deleted successfully!";
    }
}
