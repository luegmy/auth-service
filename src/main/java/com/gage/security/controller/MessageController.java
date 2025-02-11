package com.gage.security.controller;

import lombok.extern.slf4j.Slf4j;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class MessageController {

    @GetMapping("/demo")
    public String showHome() {
        return "Hello World!";
    }
    //PreAuthorize
    @GetMapping("/preAuth1")
    @PreAuthorize("hasAuthority('write')")
    public String preAuth1() {
        return "Hello World from PreAuth 1 !!!";
    }

    @GetMapping("/preAuth2/{param}")
    @PreAuthorize("""
            #param == authentication.principal.username and hasAuthority('write')
            """)
    public String preAuth2(@PathVariable("param") String param) {
        return param + "- Hello World from PreAuth 2 !!!";
    }

    @GetMapping("/preAuth3/{param}")
    @PreAuthorize("@conditionEvaluator.canPreAuth(#param, authentication)")
    public String preAuth3(@PathVariable("param") String param) {
        return param + "- Hello World from PreAuth 3 !!!";
    }


}
