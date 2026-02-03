package com.rajesh.multipletracking;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);
    ///before calling method exectue
    @Before("execution(* com.rajesh.multipletracking..*(..))")
    public void logMethodCall(JoinPoint jp){
        log.info("@Before Method called : "+ jp.getSignature().getName());
    }

    //After exception occur
    @AfterThrowing("execution(* com.rajesh.multipletracking..*(..))")
    public void logMethodCrash(JoinPoint jp){
        log.info("@AfterThrowing Method has some issue : "+ jp.getSignature().getName());
    }

    //after method return value
    @AfterReturning("execution(* com.rajesh.multipletracking..*(..))")
    public void logMethodExecutedSuccess(JoinPoint jp){
        log.info("@AfterReturning Method has Executed Success : "+ jp.getSignature().getName());
    }

    //After calling method exectue and similar finally block
    @After("execution(* com.rajesh.multipletracking..*(..))")
    public void logMethodExecuted(JoinPoint jp){
        log.info("@After Method Executed : "+ jp.getSignature().getName());
    }

    //how much method takes exectuion time
    @Around("execution(* com.rajesh.multipletracking..*(..))")
    public Object logMethodAround(ProceedingJoinPoint jp) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object proceed = jp.proceed();
        long endTime = System.currentTimeMillis();
        log.info("@Around Time taken by method: "+ jp.getSignature().getName()+" "+ (endTime-startTime) +"ms");
        return proceed;
    }

    //validation
    @Around("execution(* com.rajesh.multipletracking..*(..)) && args(id)")
    public Object validateAndUpdate(ProceedingJoinPoint jp,int id) throws Throwable {

        if(id < 0) {
            log.info("convert -ve id to +ve id");
            id = -id;
        }
        Object proceed = jp.proceed(new Object[]{id});

        return proceed;
    }
}
