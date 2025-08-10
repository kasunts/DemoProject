package com.example.elasticsearch;

//import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface ProductRepository //extends ElasticsearchRepository<Product, String>
{
    List<Product> findByCategory(String category);
}
