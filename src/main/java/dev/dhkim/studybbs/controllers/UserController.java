package dev.dhkim.studybbs.controllers;

import dev.dhkim.studybbs.entities.UserEntity;
import dev.dhkim.studybbs.results.CommonResult;
import dev.dhkim.studybbs.results.Result;
import dev.dhkim.studybbs.services.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping(value = "/user")
public class UserController {
    private final UserService userService;

    @RequestMapping(value = "/login", method = RequestMethod.GET, produces = MediaType.TEXT_HTML_VALUE)
    public ModelAndView getLogin(ModelAndView modelAndView, Model model) {
        // 원래는 return "user/login"; 했는데 ModelAndView는 이렇게 불러옴
        // double someRandom = Math.random();
        // modelAndView.addObject("someRandom", someRandom);
        // html로 someRandom을 전달해서 쓰기 위해선 study-user에서는 context로 했는데
        // ModelAndView를 쓰면 이런식으로 addObject를 통해 object를 정의하고 html에서 th:text{someRandom}(이게 맞았나?) 암튼 이런식으로 넣어서 쓸 수 있게 됨 
        modelAndView.setViewName("user/login");
        return modelAndView;
    }

    @RequestMapping(value = "/login", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> postLogin(@RequestParam(value = "email", required = false) String email,
                                         @RequestParam(value = "password", required = false) String password,
                                         HttpSession session){
        Pair<Result, UserEntity> result = this.userService.login(email, password);
        if (result.getLeft() == CommonResult.SUCCESS){
            session.setAttribute("sessionUser", result.getRight());
        }
        Map<String, Object> response = new HashMap<>();
        response.put(Result.KEY, result.getLeft().name());
        return response;
    }

    @RequestMapping(value = "/logout", method = RequestMethod.GET, produces = MediaType.TEXT_HTML_VALUE)
    public ModelAndView getLogout(ModelAndView modelAndView, HttpSession session){
        session.setAttribute("sessionUser", null);
        modelAndView.setViewName("redirect:/user/login");
        return modelAndView;
    }
}
