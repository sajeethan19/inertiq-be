package com.prism.inertiq.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/18/2025 11:13 PM
 **/
@Getter
@Setter
@AllArgsConstructor
public class GeneralAPIRes {
    private String msg;
    private boolean resType;
    private Object data;
    private long code;
}
