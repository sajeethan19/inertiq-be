package com.prism.inertiq.controllers;

import com.prism.inertiq.dto.requests.UserRegisterReq;
import com.prism.inertiq.dto.responses.GeneralAPIRes;
import com.prism.inertiq.exceptions.NotFoundException;
import com.prism.inertiq.services.UserServices;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/1/2025 10:50 PM
 **/
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserControllers {

    private final UserServices userServices;

    @PostMapping("/signup")
    public GeneralAPIRes signupUser(@RequestBody UserRegisterReq userRegisterReq){
        String registration = userServices.signupService(userRegisterReq);
        throw new NotFoundException("Not",9);
    }
}
