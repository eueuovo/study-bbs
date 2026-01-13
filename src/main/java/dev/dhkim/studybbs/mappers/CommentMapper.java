package dev.dhkim.studybbs.mappers;

import dev.dhkim.studybbs.entities.CommentEntity;
import dev.dhkim.studybbs.vos.CommentVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CommentMapper {
    //필요하다고 생각되는 CRUD 메서드, 쿼리 만들기
    int insert(@Param(value = "comment") CommentEntity comment);

    CommentVo[] selectAllByArticleId(@Param(value = "articleId") int articleId);

    CommentEntity selectById(@Param(value = "id") int id);

    int delete(@Param(value = "id") int id);

    int update(@Param("comment") CommentEntity comment);
}
