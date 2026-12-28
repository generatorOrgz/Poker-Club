package ru.pokerclub.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import ru.pokerclub.domain.Registration;
import ru.pokerclub.service.PokerClubService;
import ru.pokerclub.web.dto.RegistrationRequest;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final PokerClubService pokerClubService;

    public RegistrationController(PokerClubService pokerClubService) {
        this.pokerClubService = pokerClubService;
    }

    @GetMapping("/tournament/{tournamentId}")
    public List<Registration> getTournamentRegistrations(
            @PathVariable Long tournamentId) {
        return pokerClubService.getTournamentRegistrations(tournamentId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Registration registerPlayer(
            @Valid @RequestBody RegistrationRequest request) {
        return pokerClubService.registerPlayer(
                request.getPlayerId(),
                request.getTournamentId()
        );
    }

    @DeleteMapping("/{registrationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelRegistration(@PathVariable Long registrationId) {
        pokerClubService.cancelRegistration(registrationId);
    }
}
