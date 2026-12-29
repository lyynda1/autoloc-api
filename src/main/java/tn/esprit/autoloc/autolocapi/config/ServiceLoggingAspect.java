package tn.esprit.autoloc.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

/** Logs service calls, their duration, returned values and failures. */
@Aspect
@Component
@Slf4j
public class ServiceLoggingAspect {

    @Pointcut("execution(* tn.esprit.autoloc.autolocapi.service.impl..*(..)) || within(tn.esprit.autoloc.autolocapi.web.controller.AbstractCrudController+)")
    public void loggedApplicationOperation() {
    }

    @Before("loggedApplicationOperation()")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {
        log.info("[BEFORE] {} args={}", joinPoint.getSignature().toShortString(), joinPoint.getArgs());
    }

    @Around("loggedApplicationOperation()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        try {
            Object result = joinPoint.proceed();
            log.info("[AROUND] {} completed in {} ms", joinPoint.getSignature().toShortString(),
                    (System.nanoTime() - start) / 1_000_000);
            return result;
        } catch (Throwable exception) {
            log.error("[AROUND] {} failed", joinPoint.getSignature().toShortString(), exception);
            throw exception;
        }
    }

    @AfterReturning(pointcut = "loggedApplicationOperation()", returning = "result")
    public void logAfterReturning(org.aspectj.lang.JoinPoint joinPoint, Object result) {
        log.info("[AFTER_RETURNING] {} result={}", joinPoint.getSignature().toShortString(), result);
    }

    @AfterThrowing(pointcut = "loggedApplicationOperation()", throwing = "exception")
    public void logAfterThrowing(org.aspectj.lang.JoinPoint joinPoint, Throwable exception) {
        log.error("[AFTER_THROWING] {} exception={}", joinPoint.getSignature().toShortString(), exception.toString());
    }

    @After("loggedApplicationOperation()")
    public void logAfter(org.aspectj.lang.JoinPoint joinPoint) {
        log.info("[AFTER] {} finished", joinPoint.getSignature().toShortString());
    }
}
