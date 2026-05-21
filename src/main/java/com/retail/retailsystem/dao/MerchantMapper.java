package com.retail.retailsystem.dao;

import com.retail.retailsystem.entity.Merchant;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface MerchantMapper {
    @Insert("INSERT INTO merchant(name,phone) VALUES(#{name},#{phone})")
    int insert(Merchant m);

    @Select("SELECT * FROM merchant")
    List<Merchant> list();
}