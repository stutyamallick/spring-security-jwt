package com.learning.agency.auth.service.controller;

import com.learning.agency.auth.service.config.jwt.JwtService;
import com.learning.agency.auth.service.model.LoginRequest;
import com.learning.agency.auth.service.model.LoginResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;


@RestController
@Tag(name = "Login Controller", description = "Login and Verity Users")
@NoArgsConstructor
public class LoginController {

    @Autowired
    JwtService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserDetailsService userDetailsService;


    @PostMapping(value = {"/login"}, produces = {"application/json"})
    @Operation(security = {})
    public LoginResponse loginUser(@RequestBody LoginRequest loginRequest){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getUsername());

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(jwtService.createToken(userDetails));

        return loginResponse;
    }

    @GetMapping(value = {"/loggedInUser"}, produces = {"application/json"})
    @SecurityRequirement(name = "bearerAuth")
    public String loggedInUser(Principal principal){
        return principal.getName();
    }
}
