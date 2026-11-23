package org.example.demo.db.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.demo.api.dto.UserDto;
import org.example.demo.api.dto.user.UserRequestParam;
import org.example.demo.db.entity.User;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    UserDto selectUserWithAddressByUserId(Long userId);

    List<UserDto> queryUserByParam(UserRequestParam param);
}