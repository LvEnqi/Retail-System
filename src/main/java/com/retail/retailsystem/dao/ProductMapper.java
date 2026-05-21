package com.retail.retailsystem.dao;

import com.retail.retailsystem.entity.Product;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("SELECT * FROM product")
    List<Product> list();

    @Insert("INSERT INTO product(name, price, stock) VALUES(#{name}, #{price}, #{stock})")
    int insert(Product p);

    @Delete("DELETE FROM product WHERE id=#{id}")
    int deleteById(Long id);

    void updateById(Product product);

    List<Product> selectList(Object o);
}