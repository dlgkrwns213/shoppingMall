package com.leehk.shoppingMall.global.log;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class MonitoringLogAspect {

    @Around("@annotation(monitoringLog)")
    public Object logging(
            ProceedingJoinPoint joinPoint,
            MonitoringLog monitoringLog
    ) throws Throwable {

        long start = System.currentTimeMillis();
        String step = monitoringLog.value();

        try {
            log.info("[{}] 시작 method={}", step, joinPoint.getSignature().toShortString());

            Object result = joinPoint.proceed();

            long elapsed = System.currentTimeMillis() - start;
            log.info("[{}] 성공 elapsedMs={}", step, elapsed);

            return result;

        } catch (Exception e) {
            long elapsed = System.currentTimeMillis() - start;
            log.error("[{}] 실패 elapsedMs={} message={}", step, elapsed, e.getMessage(), e);
            throw e;
        }
    }
}
