package com.re.exercise_01;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Bước 1: @Before - Log tên method + tham số đầu vào của Controller
    @Before("execution(* com.re.exercise_01.BookController.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        logger.info("[BEFORE] Đang gọi method Controller: {} | Tham số: {}", methodName, Arrays.toString(args));
    }

    // Bước 2: @AfterReturning - Log tên method + kết quả trả về của Service
    @AfterReturning(
            pointcut = "execution(* com.re.exercise_01.BookService.*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("[AFTER RETURNING] Method Service hoàn tất: {} | Kết quả: {}", methodName, result);
    }

    // Bước 3: @Around - Đo thời gian thực thi của Controller
    @Around("execution(* com.re.exercise_01.BookController.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();

        // Cho phép method thực thi
        Object result = pjp.proceed();

        long end = System.currentTimeMillis();
        long executionTime = end - start;

        String methodName = pjp.getSignature().getName();
        logger.info("[AROUND] Method Controller {} thực thi mất: {} ms", methodName, executionTime);

        return result;
    }
}
