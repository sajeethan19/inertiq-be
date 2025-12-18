package com.prism.inertiq.services;

import com.prism.inertiq.dto.requests.UserRegisterReq;
import org.springframework.stereotype.Service;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/1/2025 11:25 PM
 **/
public interface UserServices {
    String signupService(UserRegisterReq userRegisterReq);
}
