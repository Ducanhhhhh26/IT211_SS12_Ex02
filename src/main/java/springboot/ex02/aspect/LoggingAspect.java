package springboot.ex02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    // Before: apply to all methods in controller package
    @Before("execution(* springboot.ex02.controller..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String method = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        logger.info("[AOP Before] Controller method called: {} - args={}", method, args);
    }

    // AfterReturning: apply to all methods in service package
    @AfterReturning(pointcut = "execution(* springboot.ex02.service..*(..))", returning = "result")
    public void logAfterService(JoinPoint joinPoint, Object result) {
        String method = joinPoint.getSignature().getName();
        logger.info("[AOP AfterReturning] Service method: {} - result={}", method, result);
    }

    // Around: measure execution time for controller methods
    @Around("execution(* springboot.ex02.controller..*(..))")
    public Object logAroundController(ProceedingJoinPoint pjp) throws Throwable {
        String method = pjp.getSignature().toShortString();
        long start = System.currentTimeMillis();
        try {
            Object ret = pjp.proceed();
            return ret;
        } finally {
            long elapsed = System.currentTimeMillis() - start;
            logger.info("[AOP Around] Controller method: {} executed in {} ms", method, elapsed);
        }
    }
}

