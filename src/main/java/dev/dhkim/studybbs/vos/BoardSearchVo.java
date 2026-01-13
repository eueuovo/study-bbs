package dev.dhkim.studybbs.vos;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class BoardSearchVo {
    private String id;
    private String by;
    private String keyword;
}
