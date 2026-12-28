package ru.pokerclub.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import ru.pokerclub.domain.Player;
import ru.pokerclub.service.PokerClubService;
import ru.pokerclub.web.dto.PlayerRequest;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PokerClubService pokerClubService;

    public PlayerController(PokerClubService pokerClubService) {
        this.pokerClubService = pokerClubService;
    }

    @GetMapping
    public List<Player> getAllPlayers() {
        return pokerClubService.getAllPlayers();
    }

    @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable Long id) {
        return pokerClubService.getPlayerById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Player addPlayer(@Valid @RequestBody PlayerRequest request) {
        return pokerClubService.addPlayer(
                request.getName(),
                request.getAge()
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(@PathVariable Long id) {
        pokerClubService.deletePlayer(id);
    }
}
