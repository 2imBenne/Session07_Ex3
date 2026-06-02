package com.session07_bai3.aspect;

import com.session07_bai3.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

@Aspect
@Component
public class OtpSecurityAspect {

    private static final String VALID_OTP = "123456";

    @Around("@annotation(com.session07_bai3.annotation.RequiresOTP)")
    public Object checkOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Parameter[] parameters = method.getParameters();
        Object[] args = joinPoint.getArgs();

        String otp = null;
        for (int i = 0; i < parameters.length; i++) {
            if (parameters[i].getName().equals("otp") || parameters[i].getType().equals(String.class)
                    && parameters[i].getName().toLowerCase().contains("otp")) {
                otp = (String) args[i];
                break;
            }
        }

        if (otp == null || otp.trim().isEmpty()) {
            return "Giao dịch thất bại: OTP không được để trống.";
        }

        if (!VALID_OTP.equals(otp.trim())) {
            return "Giao dịch thất bại: OTP không hợp lệ.";
        }

        return joinPoint.proceed();
    }
}
