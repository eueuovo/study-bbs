package dev.dhkim.studybbs.controllers;

import dev.dhkim.studybbs.entities.ArticleEntity;
import dev.dhkim.studybbs.entities.BoardEntity;
import dev.dhkim.studybbs.entities.CommentEntity;
import dev.dhkim.studybbs.services.ArticleService;
import dev.dhkim.studybbs.services.BoardService;
import dev.dhkim.studybbs.services.CommentService;
import dev.dhkim.studybbs.vos.ArticleVo;
import dev.dhkim.studybbs.vos.BoardPageVo;
import dev.dhkim.studybbs.vos.BoardSearchVo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping(value = "/board")
@RequiredArgsConstructor
public class BoardController {
    private final ArticleService articleService;
    private final BoardService boardService;

    @RequestMapping(value = "/list", method = RequestMethod.GET, produces = MediaType.TEXT_HTML_VALUE)
    public ModelAndView getList(@RequestParam(value = "id", required = false) String id,
                                @RequestParam(value = "page", required = false, defaultValue = "1") int requestPage,
                                BoardSearchVo boardSearchVo,
                                ModelAndView modelAndView){
        BoardEntity board = this.boardService.getBoardById(id);
        modelAndView.addObject("board", board);
        if (board != null){

            boolean isSearching = boardSearchVo.getBy() != null && boardSearchVo.getKeyword() != null;
            int totalCount = isSearching
                    ? this.articleService.getCountByBoardSearch(boardSearchVo)
                    : this.articleService.getCountByBoardId(id);
/*          아래처럼 if써도 되고 위 처럼 3항식 써도 되고
            if (isSearching){
                totalCount = this.articleService.getCountByBoardSearch(boardSearchVo);
            } else {
                totalCount = this.articleService.getCountByBoardId(id);
            }
*/
            BoardPageVo boardPageVo = new BoardPageVo(totalCount, requestPage);

            ArticleVo[] articles = isSearching
                    ? this.articleService.getAllByBoardSearch(boardPageVo, boardSearchVo)
                    : this.articleService.getAllByBoardId(boardPageVo, id);
/*
            if (boardSearchVo.getBy() == null || boardSearchVo.getKeyword() == null){
                articles = this.articleService.getAllByBoardId(id);
            } else {
                articles = this.articleService.getAllByBoardSearch(boardSearchVo);
            }
*/
            modelAndView.addObject("boardPageVo", boardPageVo);
            modelAndView.addObject("boardSearchVo", boardSearchVo);
            modelAndView.addObject("articles", articles);
        }
        modelAndView.setViewName("board/list");
        return modelAndView;
    }
}
