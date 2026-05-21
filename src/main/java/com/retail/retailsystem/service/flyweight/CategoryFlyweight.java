package com.retail.retailsystem.service.flyweight;

public class CategoryFlyweight {
    private final String categoryName;

    public CategoryFlyweight(String categoryName) {
        this.categoryName = categoryName;
    }

    public void use() {
        System.out.println("使用分类：" + categoryName);
    }
}