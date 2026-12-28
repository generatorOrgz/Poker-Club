package ru.pokerclub.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import ru.pokerclub.domain.Table;
import ru.pokerclub.domain.enums.TableStatus;
import ru.pokerclub.service.PokerClubService;
import ru.pokerclub.web.dto.TableRequest;
import ru.pokerclub.web.dto.TableStatusRequest;

import java.util.List;

@RestController
@RequestMapping("/api/tables")
public class TableController {

    private final PokerClubService pokerClubService;

    public TableController(PokerClubService pokerClubService) {
        this.pokerClubService = pokerClubService;
    }

    @GetMapping
    public List<Table> getAllTables() {
        return pokerClubService.getAllPokerTables();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Table addTable(@Valid @RequestBody TableRequest request) {
        return pokerClubService.addPokerTable(
                request.getNumber(),
                request.getCapacity()
        );
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changeTableStatus(
            @PathVariable Long id,
            @Valid @RequestBody TableStatusRequest request) {

        pokerClubService.changeTableStatus(
                id,
                request.getStatus()
        );
    }
}
