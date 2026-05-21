package com.retail.retailsystem.service.adapter;

public class MobileAdapter implements DataAdapter {
    @Override
    public String formatData(String data) {
        return "移动端格式：" + data;
    }
}