package com.re.ss8b3.aspect;

import com.re.ss8b3.annotation.RequireManagerApproval;
import com.re.ss8b3.annotation.RequireOtp;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class SecurityAspect {

    private final HttpServletRequest request;

    @Before("@annotation(requireOtp)")
    public void checkOtp(RequireOtp requireOtp) {

        String otp = request.getHeader("X-OTP");

        if (otp == null || !otp.equals("123456")) {
            throw new RuntimeException("OTP không hợp lệ");
        }
    }

    @Before("@annotation(requireManagerApproval)")
    public void checkManagerRole(
            RequireManagerApproval requireManagerApproval
    ) {

        String role = request.getHeader("X-Role");

        if (role == null || !role.equals("MANAGER")) {
            throw new SecurityException("Chỉ MANAGER được hoàn tiền");
        }
    }
}
