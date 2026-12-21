package com.example.sisaquerydsl.repository;

import com.example.sisaquerydsl.model.Product;

import java.util.List;

public interface ProductQueryDslRepository {
    enum SearchType {
        TITLE,
        DESCRIPTION,
        BOTH
    }

    List<Product> queryByKeyword(String keyword, SearchType searchType, long offset, long limit);
}
