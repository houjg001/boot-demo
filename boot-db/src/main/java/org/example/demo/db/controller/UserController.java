package org.example.demo.db.controller;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageInfo;
import org.example.demo.api.dto.UserDto;
import org.example.demo.api.dto.user.UserRequestParam;
import org.example.demo.api.utils.ResponseResult;
import org.example.demo.db.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;
import java.util.Map;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/index")
    public String index(){
        return "users/user";
    }

    @ResponseBody
    @GetMapping("/list")
    public ResponseResult<PageInfo<UserDto>> queryUsers(UserRequestParam requestParam, int pageNum, int pageSize){
        PageInfo<UserDto> userDtoPageInfo = userService.queryUsers(requestParam, pageNum,pageSize);
        return ResponseResult.success("", userDtoPageInfo);
    }
}
