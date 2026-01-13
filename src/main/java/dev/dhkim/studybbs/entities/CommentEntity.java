package dev.dhkim.studybbs.entities;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
public class CommentEntity {
    private int id;
    private int articleId;
    private String userEmail;
    private Integer commentId; //null일 수 있도록 Integer로
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
