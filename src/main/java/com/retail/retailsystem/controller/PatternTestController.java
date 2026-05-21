package com.retail.retailsystem.controller;

import com.retail.retailsystem.service.adapter.DataAdapter;
import com.retail.retailsystem.service.adapter.MobileAdapter;
import com.retail.retailsystem.service.command.StockAddCommand;
import com.retail.retailsystem.service.command.StockCommand;
import com.retail.retailsystem.service.flyweight.CategoryFlyweight;
import com.retail.retailsystem.service.merchant.NormalMerchantService;
import com.retail.retailsystem.service.merchant.MerchantApplyService;
import com.retail.retailsystem.service.observer.PayNotifyService;
import com.retail.retailsystem.service.observer.SmsNotifyService;
import com.retail.retailsystem.service.promotion.BasePriceService;
import com.retail.retailsystem.service.promotion.DiscountDecorator;
import com.retail.retailsystem.service.promotion.PromotionService;
import com.retail.retailsystem.service.proxy.LogProxy;
import com.retail.retailsystem.service.proxy.LogService;
import com.retail.retailsystem.service.retry.RetryTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/test")
public class PatternTestController {

    // 全部设计模式统一测试入口
    @GetMapping("/run")
    public String runAllPattern() {
        StringBuilder sb = new StringBuilder();

        // 1.装饰器模式
        PromotionService p1 = new BasePriceService();
        PromotionService p2 = new DiscountDecorator(p1);
        sb.append("装饰器模式折后价：").append(p2.calculatePrice(new BigDecimal("200"))).append("<br>");

        // 2.模板方法模式
        MerchantApplyService merchant = new NormalMerchantService();
        sb.append("模板方法模式：").append(merchant.applyProcess()).append("<br>");

        // 3.观察者模式
        PayNotifyService payNotify = new PayNotifyService();
        payNotify.addObserver(new SmsNotifyService());
        payNotify.paySuccess("ORD20260513");
        sb.append("观察者模式执行完毕<br>");

        // 4.命令模式
        StockCommand stockCmd = new StockAddCommand();
        stockCmd.execute();
        sb.append("命令模式执行完毕<br>");

        // 5.代理模式
        LogService log = new LogProxy();
        log.log("系统操作日志测试");
        sb.append("代理模式执行完毕<br>");

        // 6.享元模式
        CategoryFlyweight cat = new CategoryFlyweight("电子产品");
        cat.use();
        sb.append("享元模式执行完毕<br>");

        // 7.适配器模式
        DataAdapter adapter = new MobileAdapter();
        sb.append("适配器模式：").append(adapter.formatData("原始数据")).append("<br>");

        // 8.重试模板模式
        RetryTemplate retry = new RetryTemplate() {
            @Override
            protected void doAction() throws Exception {
                System.out.println("执行业务操作");
            }
        };
        retry.executeWithRetry();
        sb.append("重试模板模式执行完毕<br>");

        sb.append("<br>✅ 所有9种设计模式全部运行完成！");
        return sb.toString();
    }
}
