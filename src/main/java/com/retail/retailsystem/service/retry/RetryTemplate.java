package com.retail.retailsystem.service.retry;

public abstract class RetryTemplate {
    public final void executeWithRetry() {
        for (int i = 0; i < 3; i++) {
            try {
                doAction();
                break;
            } catch (Exception e) {
                System.out.println("重试第" + (i + 1) + "次");
            }
        }
    }

    protected abstract void doAction() throws Exception;
}