package com.retail.retailsystem.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditLogAspect {

    private static final Logger log = LoggerFactory.getLogger(AuditLogAspect.class);

    // 拦截所有Controller接口，自动打印日志
    @Around("execution(* com.retail.retailsystem.controller..*.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        // 记录接口信息
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        // 打印AOP日志（控制台会显示）
        log.info("[AOP审计日志] 调用接口：{}.{}", className, methodName);
        log.info("[AOP审计日志] 请求参数：{}", args);

        // 执行原方法
        Object result = joinPoint.proceed();

        // 打印返回结果
        log.info("[AOP审计日志] 调用完成：{}.{}", className, methodName);
        log.info("[AOP审计日志] 响应结果：{}", result);

        return result;
    }
}