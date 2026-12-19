package org.yassine.interventionservice.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.yassine.interventionservice.entities.Piece;
import org.yassine.interventionservice.repository.PieceRepository;

import java.util.List;

@RestController
@RequestMapping("/pieces")
@RequiredArgsConstructor
public class PieceController {

    private final PieceRepository pieceRepository;

    @PostMapping
    public Piece create(@RequestBody Piece piece) {
        return pieceRepository.save(piece);
    }

    @GetMapping
    public List<Piece> list() {
        return pieceRepository.findAll();
    }
}
