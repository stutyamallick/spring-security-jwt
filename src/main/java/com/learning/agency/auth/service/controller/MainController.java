package com.learning.agency.auth.service.controller;

import com.learning.agency.auth.service.config.authorityInterfaces.IsUserOrAdmin;
import com.learning.agency.auth.service.model.Authority;
import com.learning.agency.auth.service.model.FilterModel;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@RestController
@Tag(name = "Main Controller", description = "Method Level Security Authority/Role wise")
@RequestMapping("/api")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
public class MainController {

    private final JdbcTemplate jdbcTemplate;

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/role-users")
    public String welcomeRoleUser(){ return "Welcome Role USER"; }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/role-admins")
    public String welcomeRoleAdmin(){ return "Welcome Role ADMIN"; }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/authority-admins")
    public String welcomeAuthorityAdmin(){ return "Welcome Authority ROLE_ADMIN"; }

    @PreAuthorize("hasAuthority('USER')")
    @GetMapping("/authority-users")
    public String welcomeAuthorityUser(){ return "Welcome Authority USER"; }

    @IsUserOrAdmin
    @GetMapping("/all")
    public String welcomeAll(){ return "Welcome All"; }

    @PreAuthorize("#username == principal.username")
    @GetMapping("/myAuthorities/{username}")
    public List<Authority> getUserAuthorities(@PathVariable String username){
        return jdbcTemplate.query(
                "SELECT * FROM AUTHORITIES WHERE username='" + username + "'; ",
                (ResultSet rs, int rowNum) -> {
                    Authority authority = new Authority();
                    authority.setUsername(rs.getString("username"));
                    authority.setAuthority(rs.getString("authority"));
                    return authority;
                }
        );
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostFilter("filteredObject.authority != 'ROLE_ADMIN'")
    @GetMapping("/allUsers")
    public List<Authority> getAllUsers(@PathVariable String username){
        return jdbcTemplate.query(
                "SELECT * FROM AUTHORITIES WHERE username='" + username + "'; ",
                (ResultSet rs, int rowNum) -> {
                    Authority authority = new Authority();
                    authority.setUsername(rs.getString("username"));
                    authority.setAuthority(rs.getString("authority"));
                    return authority;
                }
        );
    }

    @IsUserOrAdmin
    @PreFilter(filterTarget = "requestList", value = "filterObject.action != 'delete'")
    @PostMapping("/filter/{username}")
    public List<FilterModel> filter(@RequestBody List<FilterModel> requestList, String username){
        return requestList;
    }
}
