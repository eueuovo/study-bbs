package dev.dhkim.studybbs.vos;

import dev.dhkim.studybbs.entities.CommentEntity;
import lombok.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class CommentVo extends CommentEntity{
    private String userNickname;
    private boolean isOwner;
}
