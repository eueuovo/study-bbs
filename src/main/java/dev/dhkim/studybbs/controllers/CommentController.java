package dev.dhkim.studybbs.controllers;

import dev.dhkim.studybbs.entities.CommentEntity;
import dev.dhkim.studybbs.entities.UserEntity;
import dev.dhkim.studybbs.results.CommonResult;
import dev.dhkim.studybbs.results.Result;
import dev.dhkim.studybbs.results.article.DeleteResult;
import dev.dhkim.studybbs.results.article.ModifyResult;
import dev.dhkim.studybbs.services.CommentService;
import dev.dhkim.studybbs.vos.CommentVo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping(value = "/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @RequestMapping(value = "/", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> deleteComment(@SessionAttribute(value = "sessionUser", required = false) UserEntity sessionUser,
                                             CommentEntity comment) {
        Result result = this.commentService.delete(sessionUser, comment);
        Map<String, Object> response = new HashMap<>();
        response.put(Result.KEY, result.name());
        return response;
    }

    @RequestMapping(value = "/", method = RequestMethod.PATCH, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> patchComment(@SessionAttribute(value = "sessionUser", required = false) UserEntity sessionUser, CommentEntity comment) {
        Result result = this.commentService.modify(sessionUser, comment);
        Map<String, Object> response = new HashMap<>();
        response.put(Result.KEY, result.name());
        return response;
    }

    //js에 명시된 요청 받을 수 있도록 매핑 만들기
    @RequestMapping(value = "/", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> postComment(@SessionAttribute(value = "sessionUser", required = false) UserEntity sessionUser, CommentEntity comment) {
        Result result = this.commentService.write(sessionUser, comment);
        Map<String, Object> response = new HashMap<>();
        response.put(Result.KEY, result.name());
        return response;
    }

    @RequestMapping(value = "/all", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public CommentVo[] getAll(@SessionAttribute(value = "sessionUser", required = false) UserEntity sessionUser,
                              @RequestParam(value = "articleId", required = false, defaultValue = "0") int articleId){
        return this.commentService.getCommentByArticleId(sessionUser, articleId);
    }
}
