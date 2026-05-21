package com.example.session7_bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.example.session7_bai4.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(
            JoinPoint joinPoint,
            Exception ex
    ) {

        String methodName =
                joinPoint.getSignature().getName();

        System.out.println(
                "AUDIT LOG -> Lỗi tại method: "
                        + methodName
        );

        System.out.println(
                "Chi tiết lỗi nội bộ: "
                        + ex.getMessage()
        );
    }
}