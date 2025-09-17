package com.du.bagunee250917.dao;

import com.du.bagunee250917.domain.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("SELECT * FROM products")
    List<Product> getProducts();

    @Select("SELECT * FROM products WHERE id = #{id}")
    Product findById(Long id);
}
