package dev.dhkim.studybbs.vos;

import dev.dhkim.studybbs.entities.ArticleEntity;
import lombok.*;
import lombok.experimental.SuperBuilder;

//articleEntity 상속받으면 길게 안써도 됨!
//슈퍼빌더 = 부모가 가지고있는것까지 다 참고가 됨
//@Builder 는 내가 가진 userNickname에 대한 필드밖에 지원 안 함
@SuperBuilder //상속 받는 대상이 가지는 멤버에 대한 빌더도 지원 (상속받는 대상도 슈퍼빌더 해줘야 함 - articleEntity에도 슈퍼빌더!)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
//상속 받는 부모가 가지는 equals와 hashCode를 대리 호출함
//왜? 동등 여부는 id로 비교하여야 하는데 ArticleVo는 id 필드가 없기 때문에 어쩔 수 없이 부모의 equals, hashCode 메서드를 호출해야 함
public class ArticleVo extends ArticleEntity {
    private String userNickname;
    private String commentCount;
}
