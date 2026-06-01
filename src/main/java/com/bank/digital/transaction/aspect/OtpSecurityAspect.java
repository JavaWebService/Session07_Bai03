package com.bank.digital.transaction.aspect;

import com.bank.digital.transaction.annotation.RequiresOTP;
import com.bank.digital.transaction.exception.OtpException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    private static final String VALID_OTP = "123456";

    @Around("@annotation(requiresOTP)")
    public Object checkOtp(ProceedingJoinPoint joinPoint, RequiresOTP requiresOTP) throws Throwable {
        String otp = extractOtp(joinPoint.getArgs());

        if (otp == null || otp.isBlank()) {
            throw new OtpException("OTP không được để trống.");
        }

        if (!verifyOtp(otp)) {
            throw new OtpException("OTP không hợp lệ. Giao dịch bị từ chối.");
        }

        return joinPoint.proceed();
    }

    private boolean verifyOtp(String otp) {
        return VALID_OTP.equals(otp);
    }

    private String extractOtp(Object[] args) {

        for (int i = args.length - 1; i >= 0; i--) {
            if (args[i] instanceof String) {
                return (String) args[i];
            }
        }

        return null;
    }
}