package dev.dhkim.studybbs.entities;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
public class BoardEntity {
    private String id;
    private String displayText;
    private boolean isAdminOnly;
}
