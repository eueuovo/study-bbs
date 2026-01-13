package dev.dhkim.studybbs.services;

import dev.dhkim.studybbs.entities.UserEntity;
import dev.dhkim.studybbs.mappers.UserMapper;
import dev.dhkim.studybbs.results.CommonResult;
import dev.dhkim.studybbs.results.Result;
import dev.dhkim.studybbs.validators.UserValidator;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;

/*  @RequiredArgsConstructor 와 아래는 같음, 둘 중 하나만 쓰면 됨
    @Autowired
    public UserService(UserMapper userMapper){
        this.userMapper = userMapper;
    }
*/

    //이렇게 하면 다른 곳에서도 공통 결과나 개인결과 낼 수 있음
    public Pair<Result, UserEntity> login(String email, String password){
        if (!UserValidator.validateEmail(email) ||
                !UserValidator.validatePassword(password)){
            return Pair.of(CommonResult.FAILURE, null);
        }
        UserEntity dbUser = this.userMapper.selectByEmail(email);
        if (dbUser == null || !BCrypt.checkpw(password, dbUser.getPassword())){
            return Pair.of(CommonResult.FAILURE, null);
        }
        return Pair.of(CommonResult.SUCCESS, dbUser);
    }
}
