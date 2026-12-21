package com.example.sisaquerydsl.repository;

import com.example.sisaquerydsl.model.Product;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.example.sisaquerydsl.model.QProduct.product;

@Repository
@RequiredArgsConstructor
public class ProductQueryDslRepositoryImpl implements ProductQueryDslRepository {
    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public List<Product> queryByKeyword(String keyword, SearchType searchType, long offset, long limit) {

        var query = jpaQueryFactory.selectFrom(product);

        return List.of();
    }
}
