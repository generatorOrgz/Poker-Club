package ru.pokerclub.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import ru.pokerclub.domain.Tournament;
import ru.pokerclub.service.PokerClubService;
import ru.pokerclub.web.dto.TournamentRequest;
import ru.pokerclub.web.dto.StatusRequest;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

    private final PokerClubService pokerClubService;

    public TournamentController(PokerClubService pokerClubService) {
        this.pokerClubService = pokerClubService;
    }

    @GetMapping
    public List<Tournament> getAllTournaments() {
        return pokerClubService.getAllTournaments();
    }

    @GetMapping("/{id}")
    public Tournament getTournamentById(@PathVariable Long id) {
        return pokerClubService.getTournamentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tournament createTournament(
            @Valid @RequestBody TournamentRequest request) {

        return pokerClubService.createTournament(
                request.getName(),
                request.getStartTime(),
                request.getCapacity()
        );
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changeTournamentStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusRequest request) {

        pokerClubService.changeTournamentStatus(
                id,
                request.getStatus()
        );
    }
}
