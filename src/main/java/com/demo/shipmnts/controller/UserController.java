package com.demo.shipmnts.controller;


import com.demo.shipmnts.dto.*;
import com.demo.shipmnts.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("users/")
    public CreateResdto create ( @Valid @RequestBody Createdto createdto){
        return userService.create(createdto);
    }



    @PostMapping("/connect")
    public connSuccDTO connection(@RequestHeader("current_user_id")Long id, @RequestBody Long to_id){
        connReqDto connReqDto=new connReqDto(id,to_id);
        return userService.connectionreq(connReqDto);
    }

    @PatchMapping("/connect/respond")
    public respConnectionDto connectionAction(@RequestHeader("current_user_id")Long id, @RequestBody ConActionReq conActionReq){
            return userService.connectionAction(conActionReq,id);
    }
}
