package com.prism.inertiq.dto.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/1/2025 10:51 PM
 **/
@Getter
@Setter
public class UserRegisterReq {
    private String email;
    private String password;
    private String firstname;
    private String lastname;
    private Short gender;
    private String dob;
}
