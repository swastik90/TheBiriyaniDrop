package com.tbd.TheBiriyaniDrop.AuthModule.Controller;

import com.tbd.TheBiriyaniDrop.AuthModule.DTO.RegisterInfoDto;
import com.tbd.TheBiriyaniDrop.AuthModule.Service.RegisterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final RegisterService registerService;
    AuthController(RegisterService registerService){
        this.registerService = registerService;
    }

    @PostMapping("/registerUser")
    public ResponseEntity<String> registerUser(@RequestBody RegisterInfoDto userDetails){
        String response = registerService.registerUser(userDetails);
         return new ResponseEntity<>(response , HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody RegisterInfoDto userDetails){
        String response = registerService.registerUser(userDetails);
        return new ResponseEntity<>(response , HttpStatus.CREATED);
    }
}
