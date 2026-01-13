package dev.dhkim.studybbs.services;

import dev.dhkim.studybbs.entities.ArticleEntity;
import dev.dhkim.studybbs.entities.BoardEntity;
import dev.dhkim.studybbs.entities.UserEntity;
import dev.dhkim.studybbs.mappers.ArticleMapper;
import dev.dhkim.studybbs.mappers.BoardMapper;
import dev.dhkim.studybbs.results.CommonResult;
import dev.dhkim.studybbs.results.Result;
import dev.dhkim.studybbs.results.article.DeleteResult;
import dev.dhkim.studybbs.results.article.ModifyResult;
import dev.dhkim.studybbs.results.article.WriteResult;
import dev.dhkim.studybbs.validators.ArticleValidator;
import dev.dhkim.studybbs.validators.BoardValidator;
import dev.dhkim.studybbs.validators.UserValidator;
import dev.dhkim.studybbs.vos.ArticleVo;
import dev.dhkim.studybbs.vos.BoardPageVo;
import dev.dhkim.studybbs.vos.BoardSearchVo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final ArticleMapper articleMapper;
    private final BoardMapper boardMapper; //써야만 함

    public Result deleteArticle(UserEntity sessionUser, int id){
        if (id < 1 ){
            return CommonResult.FAILURE;
        }
        if (sessionUser == null){
            return DeleteResult.FAILURE_SESSION;
        }

        ArticleEntity dbArticle = this.articleMapper.selectById(id);
        if (dbArticle == null){
            return CommonResult.FAILURE;
        }

        if (!sessionUser.isAdmin() && !dbArticle.getUserEmail().equals(sessionUser.getEmail())){
            return DeleteResult.FAILURE_SESSION;
        }

        return this.articleMapper.delete(id) > 0
                ? CommonResult.SUCCESS
                : CommonResult.FAILURE;
    }

    public ArticleVo getArticleById(int id){
        if (id < 1) {
            return null;
        }
        //1. id 활용하여 ArticleEntity 객체 반환받기
        //2. 1이 null이면 null 반환
        //3. 1의 view 값을 1 증가 시키고 update(이는 결과 값이 1 미만이라 하더라도 실패처리 하지 않음. 중요한게 아니라서)
        //4. 1 반환
        ArticleVo dbArticle = this.articleMapper.selectById(id);
        if (dbArticle == null){
            return null;
        }
        //조회수 +
        dbArticle.setView(dbArticle.getView() + 1);
        this.articleMapper.update(dbArticle);
        return dbArticle;
    }

    public ArticleVo[] getAllByBoardId(BoardPageVo boardPageVo, String boardId) {
        if (boardId == null){
            return new ArticleVo[0];
        }
        return this.articleMapper.selectAllByBoardId(boardPageVo ,boardId);
    }

    public ArticleVo[] getAllByBoardSearch(BoardPageVo boardPageVo, BoardSearchVo boardSearchVo) {
        if (boardSearchVo == null ||
                boardSearchVo.getId() == null ||
                boardSearchVo.getBy() == null ||
                !List.of("titleContent", "title", "nickname").contains(boardSearchVo.getBy())) {
            return new ArticleVo[0];
        }
        return this.articleMapper.selectAllByBoardSearch(boardPageVo ,boardSearchVo);
    }

    public int getCountByBoardId(String boardId) {
        if (boardId == null) {
            return 0;
        }
        return this.articleMapper.selectCountByBoardId(boardId);
    }

    public int getCountByBoardSearch(BoardSearchVo boardSearchVo) {
        if (boardSearchVo == null ||
                boardSearchVo.getId() == null ||
                boardSearchVo.getBy() == null ||
                !List.of("titleContent", "title", "nickname").contains(boardSearchVo.getBy())) {
            return 0;
        }
        return this.articleMapper.selectCountByBoardSearch(boardSearchVo);
    }

    public Result modify(UserEntity sessionUser, ArticleEntity article){
        if (article == null ||
            article.getId() < 1 ||
                    !ArticleValidator.validateTitle(article) ||
                    !ArticleValidator.validateContent(article)){
                return CommonResult.FAILURE;
        }
        if (sessionUser == null){
            return ModifyResult.FAILURE_SESSION;
        }
        ArticleVo dbArticle = this.articleMapper.selectById(article.getId());
        if (dbArticle == null){
            return CommonResult.FAILURE;
        }
        if (!dbArticle.getUserEmail().equals(sessionUser.getEmail())) {
            return CommonResult.FAILURE;
        }
        dbArticle.setTitle(article.getTitle());
        dbArticle.setContent(article.getContent());
        dbArticle.setUpdatedAt(LocalDateTime.now());
        return this.articleMapper.update(dbArticle) > 0
                ? CommonResult.SUCCESS
                : CommonResult.FAILURE;
    }

    public Pair<Result, ArticleEntity> write(UserEntity sessionUser, ArticleEntity article){
        if (article == null ||
                !ArticleValidator.validateTitle(article) ||
                !ArticleValidator.validateContent(article) ||
                !BoardValidator.validateId(article.getBoardId())){
            return Pair.of(CommonResult.FAILURE, null);
        }
        if (sessionUser == null){
            return Pair.of(WriteResult.FAILURE_SESSION, null);
        }
        BoardEntity dbBoard = this.boardMapper.selectById(article.getBoardId());
        if (dbBoard == null){
            return Pair.of(CommonResult.FAILURE, null);
        }
        if (dbBoard.isAdminOnly() && !sessionUser.isAdmin()){
            //게시판이 관리자 전용임 && 유저가 관리자가 아님
            return Pair.of(WriteResult.FAILURE_SESSION, null);
        }

        article.setUserEmail(sessionUser.getEmail());
        article.setView(0);
        article.setCreatedAt(LocalDateTime.now());
        article.setUpdatedAt(null);

        return this.articleMapper.insert(article) > 0
                ? Pair.of(CommonResult.SUCCESS, article)
                : Pair.of(CommonResult.FAILURE, null);
    }
}
