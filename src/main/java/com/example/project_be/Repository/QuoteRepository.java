package com.example.project_be.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.project_be.Model.Quote;
@Repository
public interface QuoteRepository extends JpaRepository<Quote, Long>{

}