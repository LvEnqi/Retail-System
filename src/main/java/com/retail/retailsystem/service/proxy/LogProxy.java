package com.retail.retailsystem.service.proxy;

public class LogProxy implements LogService {
    @Override
    public void log(String msg) {
        System.out.println("[代理日志] " + msg);
    }
}