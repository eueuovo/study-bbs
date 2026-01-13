package dev.dhkim.studybbs.controllers;

import dev.dhkim.studybbs.entities.ArticleEntity;
import dev.dhkim.studybbs.entities.BoardEntity;
import dev.dhkim.studybbs.entities.CommentEntity;
import dev.dhkim.studybbs.entities.UserEntity;
import dev.dhkim.studybbs.results.CommonResult;
import dev.dhkim.studybbs.results.Result;
import dev.dhkim.studybbs.results.article.WriteResult;
import dev.dhkim.studybbs.services.ArticleService;
import dev.dhkim.studybbs.services.BoardService;
import dev.dhkim.studybbs.services.CommentService;
import dev.dhkim.studybbs.services.UserService;
import dev.dhkim.studybbs.vos.CommentVo;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.print.attribute.standard.Media;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "/article")
@RequiredArgsConstructor
public class ArticleController {
    private final BoardService boardService;
    private final ArticleService articleService;
    private final CommentService commentService;

    @RequestMapping(value = "/", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> deleteArticle(@SessionAttribute(value = "sessionUser", required = false) UserEntity sessionUser,
            @RequestParam(value = "id", required = false, defaultValue = "0") int id){
        Result result = this.articleService.deleteArticle(sessionUser, id);
        Map<String, Object> response = new HashMap<>();
        response.put(Result.KEY, result.name());
        return response;
    }

    @RequestMapping(value = "/", method = RequestMethod.GET, produces = MediaType.TEXT_HTML_VALUE)
    public ModelAndView getArticle(@RequestParam(value = "id", required = false, defaultValue = "0") int id,
                                   ModelAndView modelAndView){
        ArticleEntity article = this.articleService.getArticleById(id);
        modelAndView.addObject("article", article);

        if (article != null){
            BoardEntity board = this.boardService.getBoardById(article.getBoardId());
            modelAndView.addObject("board", board);
        }

        modelAndView.setViewName("article/article");
        return modelAndView;
        //article.html 가서 컨트롤러가 전달해준 article에 따라 thymeleaf문법 사용하여 적잘한 처리 하기
    }

    @RequestMapping(value = "/", method = RequestMethod.PATCH, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> patchArticle(@SessionAttribute(value = "sessionUser", required = false) UserEntity sessionUser, ArticleEntity article) {
        Result result = this.articleService.modify(sessionUser, article);
        Map<String, Object> response = new HashMap<>();
        response.put(Result.KEY, result.name());
        return response;
    }

    @RequestMapping(value = "/", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> postArticle(@SessionAttribute(value = "sessionUser", required = false) UserEntity sessionUser, @ModelAttribute ArticleEntity article){
        Pair<Result, ArticleEntity> result = this.articleService.write(sessionUser, article);
        Map<String, Object> response = new HashMap<>();
        response.put("result", result.getLeft());

        if (result.getLeft() == CommonResult.SUCCESS) {
            response.put("id", result.getRight().getId());
        }
        return response;
    }

    @RequestMapping(value = "/modify", method = RequestMethod.GET, produces = MediaType.TEXT_HTML_VALUE)
    public ModelAndView getModify(@RequestParam(value = "id", required = false, defaultValue = "0") int id,
                                  ModelAndView modelAndView){
        ArticleEntity article = this.articleService.getArticleById(id);
        modelAndView.addObject("article", article);
        if (article != null){
            modelAndView.addObject("board", this.boardService.getBoardById(article.getBoardId()));
        }
        modelAndView.setViewName("article/modify");
        return modelAndView;
    }

    @RequestMapping(value = "/write", method = RequestMethod.GET, produces = MediaType.TEXT_HTML_VALUE)
    public ModelAndView getWrite(@RequestParam("boardId") String boardId, ModelAndView modelAndView){
        BoardEntity board = this.boardService.getBoardById(boardId);
        modelAndView.addObject("board", board);
        modelAndView.setViewName("article/write");
        return modelAndView;
    }


}
