package com.luca.bookshop.controller;

import com.luca.bookshop.dto.RegisterRequest;
import com.luca.bookshop.dto.UserInfoResponse;
import com.luca.bookshop.dto.UserResponse;
import com.luca.bookshop.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
@PreAuthorize("hasAnyRole('USER, 'ADMIN')")
public class UserController {

    @GetMapping("/me")
    public ResponseEntity<UserInfoResponse> me(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(new UserInfoResponse(
                jwt.getSubject(),
                jwt.getClaimAsStringList("roles"),
                jwt.getExpiresAt()
        ));
    }
}
