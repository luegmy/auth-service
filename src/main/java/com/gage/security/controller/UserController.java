package com.gage.security.controller;

import lombok.extern.slf4j.Slf4j;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    @GetMapping("/get")
    @PreAuthorize("hasAuthority('read')")
    public String getUser() {
        return "Lista de usuarios!";
    }

    @PostMapping("/post")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('create')")
    public String createUser() {
        return "Usuario creado !!!";
    }

    @PutMapping("/put/{param}")
    @PreAuthorize("""
            #param == authentication.principal.username and hasAuthority('update')
            """)
    public String updateUser(@PathVariable("param") String param) {
        return param + "- usuario actualizado!!!";
    }

    @PatchMapping("/patch/{param}")
    @PreAuthorize("@securityService.canUpdate(#param, authentication)")
    public String patchUser(@PathVariable("param") String param) {
        return param + "- usuario actualizdo!!!";
    }


}
