package com.prism.inertiq.services.impl;

import com.prism.inertiq.dto.requests.UserRegisterReq;
import com.prism.inertiq.services.UserServices;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/1/2025 11:26 PM
 **/
@Slf4j
@Service
public class UserServiceImplements implements UserServices {
    @Override
    public String signupService(UserRegisterReq userRegisterReq) {
        log.info("New User {} is registered.", userRegisterReq.getFirstname());
        return "User registered for email " + userRegisterReq.getEmail();
    }
}
