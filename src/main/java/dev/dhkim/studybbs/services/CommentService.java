package dev.dhkim.studybbs.services;

import dev.dhkim.studybbs.entities.CommentEntity;
import dev.dhkim.studybbs.entities.UserEntity;
import dev.dhkim.studybbs.mappers.ArticleMapper;
import dev.dhkim.studybbs.mappers.CommentMapper;
import dev.dhkim.studybbs.results.CommonResult;
import dev.dhkim.studybbs.results.Result;
import dev.dhkim.studybbs.results.article.DeleteResult;
import dev.dhkim.studybbs.results.article.ModifyResult;
import dev.dhkim.studybbs.results.comment.WriteResult;
import dev.dhkim.studybbs.validators.ArticleValidator;
import dev.dhkim.studybbs.validators.CommentValidator;
import dev.dhkim.studybbs.vos.CommentVo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Service;

import javax.xml.stream.events.Comment;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final ArticleMapper articleMapper;
    private final CommentMapper commentMapper;

    public Result delete(UserEntity sessionUser, CommentEntity comment) {
        if (comment == null ||
                comment.getId() < 1) {
            return CommonResult.FAILURE;
        }
        if (sessionUser == null) {
            return DeleteResult.FAILURE_SESSION;
        }

        CommentEntity dbComment = this.commentMapper.selectById(comment.getId());
        if (dbComment == null){
            return CommonResult.FAILURE;
        }

        if (!dbComment.getUserEmail().equals(sessionUser.getEmail())){
            return DeleteResult.FAILURE_SESSION;
        }
        //관리자 체크도 하는게 맞음!!! (게시글 작성 할 때 처럼 똑같이 해주면 됨 - articleService 확인)
        /*  if (!sessionUser.isAdmin() && !dbArticle.getUserEmail().equals(sessionUser.getEmail())){
                return DeleteResult.FAILURE_SESSION;
        }*/

        return this.commentMapper.delete(comment.getId()) > 0
                ? CommonResult.SUCCESS
                : CommonResult.FAILURE;
    }

    public Result modify(UserEntity sessionUser, CommentEntity comment) {
        if (comment == null ||
                comment.getId() < 1 ||
                !CommentValidator.validateContent(comment)) {
            return CommonResult.FAILURE;
        }
        if (sessionUser == null) {
            return ModifyResult.FAILURE_SESSION;
        }

        CommentEntity dbComment = this.commentMapper.selectById(comment.getId());
        if (dbComment == null){
            return CommonResult.FAILURE;
        }
        if (!dbComment.getUserEmail().equals(sessionUser.getEmail())){
            return ModifyResult.FAILURE_SESSION;
        }

        dbComment.setContent(comment.getContent());
        dbComment.setUpdatedAt(LocalDateTime.now());

        return this.commentMapper.update(dbComment) > 0
                ? CommonResult.SUCCESS
                : CommonResult.FAILURE;
    }

    // ...result.comment 패키지 만들기
    // ...result.comment.WriteResult 열거형 만들기
    // write 메서드 만들기
    public CommentVo[] getCommentByArticleId(UserEntity sessionUser, int articleId) {
        if (articleId < 1) {
            return new CommentVo[0];
        }
        CommentVo[] comments = this.commentMapper.selectAllByArticleId(articleId);
        for (CommentVo comment : comments) {
            comment.setOwner(sessionUser != null && sessionUser.getEmail().equals(comment.getUserEmail()));
        }
        return comments;
    }

    public Result write(UserEntity sessionUser, CommentEntity comment) {
        if (comment == null ||
                comment.getArticleId() < 1 ||
                !CommentValidator.validateContent(comment)) {
            return CommonResult.FAILURE;
        }
        if (sessionUser == null) {
            return WriteResult.FAILURE_SESSION;
        }
        if (this.articleMapper.selectById(comment.getArticleId()) == null) {
            return WriteResult.FAILURE_ARTICLE_DELETED;
        }

        comment.setUserEmail(sessionUser.getEmail());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setUpdatedAt(null);

        return this.commentMapper.insert(comment) > 0
                ? CommonResult.SUCCESS
                : CommonResult.FAILURE;
    }
}

