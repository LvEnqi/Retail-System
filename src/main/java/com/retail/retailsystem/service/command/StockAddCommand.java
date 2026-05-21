package com.retail.retailsystem.service.command;

public class StockAddCommand implements StockCommand {
    @Override
    public void execute() {
        System.out.println("增加库存成功");
    }
}