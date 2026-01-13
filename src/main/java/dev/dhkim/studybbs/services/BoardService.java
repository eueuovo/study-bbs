package dev.dhkim.studybbs.services;

import dev.dhkim.studybbs.entities.BoardEntity;
import dev.dhkim.studybbs.mappers.BoardMapper;
import dev.dhkim.studybbs.validators.BoardValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardMapper boardMapper;

    public BoardEntity getBoardById(String id){
        if (!BoardValidator.validateId(id)){
            return null;
        }
        return this.boardMapper.selectById(id);
    }

}
