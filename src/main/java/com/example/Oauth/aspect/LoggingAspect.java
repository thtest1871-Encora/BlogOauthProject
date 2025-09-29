package com.example.Oauth.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
 
 
 
@Aspect
@Component
public class LoggingAspect {
	public static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
 
	@Around("execution(* com.example.Oauth.Controller.BlogController.*(..)) || execution(* com.example.Oauth.Service.BlogService.*(..))")
	public Object logMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable{
		String methodName = joinPoint.getSignature().toShortString();
		logger.error("Logger-THEJAS -- Entering Method : {}", methodName);
		long startTime = System.nanoTime();
		
		try {
			Object result = joinPoint.proceed();
			long endTime = System.nanoTime();
			long duration = (endTime - startTime) / 1_000_000;
			logger.info("Thejas -- Exiting Method : {}, Execution Time : {} ms", methodName, duration);
			return result;
		} catch (Throwable throwable) {
			logger.error("Exception in method : {}. Error: {}", methodName, throwable.getMessage());
			throw throwable;
		}
	}
}