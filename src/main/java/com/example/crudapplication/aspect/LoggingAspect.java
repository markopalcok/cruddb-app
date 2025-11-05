package com.example.crudapplication.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(LoggingAspect.class);
    private final Logger logger = Logger.getLogger(this.getClass()
                                                       .getName());

    @Pointcut("execution(* com.example.crudapplication.controller.*.*(..))")
    private void forControllerPackage() {}

    @Pointcut("execution(* com.example.crudapplication.service.*.*(..))")
    private void forServicePackage() {}

    @Pointcut("execution(* com.example.crudapplication.dao.*.*(..))")
    private void forDaoPackage() {}

    @Pointcut("forControllerPackage() || forServicePackage() || forDaoPackage()")
    private void forAppFlow() {}

    @Before("forAppFlow()")
    public void before(final JoinPoint joinPoint) {

        final String method = joinPoint.getSignature()
                                       .toString();
        this.logger.info("================ Calling method: " + method);

        final Object[] args = joinPoint.getArgs();

        for (final Object o : args) {
            this.logger.info("================= Arguments: " + o);
        }

    }

    @AfterReturning(pointcut = "forAppFlow()",
                    returning = "result")
    public void afterReturning(final JoinPoint joinPoint, final Object result) {

        final String method = joinPoint.getSignature()
                                       .toString();
        this.logger.info("-----> In after returning, method: " + method);

        this.logger.info("-----------> result: " + result);

    }

}

