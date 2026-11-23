package org.example.demo.db.service;

import com.github.pagehelper.PageInfo;
import org.example.demo.api.dto.UserDto;
import org.example.demo.api.dto.user.UserRequestParam;
import org.example.demo.db.entity.User;

import java.util.Map;

public interface UserService extends BaseService<User> {


    UserDto queryUserById(Long id);
    PageInfo<UserDto> queryUsers(UserRequestParam requestParam, int pageNum, int pageSize);

    User saveUserWithAddress(UserDto userDto);

    Integer updateUserById(UserDto userDto);
}
