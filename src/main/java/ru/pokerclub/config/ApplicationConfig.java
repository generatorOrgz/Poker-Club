package ru.pokerclub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ru.pokerclub.jdbc.Database;
import ru.pokerclub.jdbc.PlayerJdbcRepository;
import ru.pokerclub.jdbc.TournamentJdbcRepository;
import ru.pokerclub.jdbc.TableJdbcRepository;
import ru.pokerclub.jdbc.RegistrationJdbcRepository;

import ru.pokerclub.repository.PlayerRepository;
import ru.pokerclub.repository.TournamentRepository;
import ru.pokerclub.repository.PokerTableRepository;
import ru.pokerclub.repository.RegistrationRepository;

import ru.pokerclub.service.PokerClubService;

@Configuration
public class ApplicationConfig {

    @Bean
    public Database database() {
        Database database = new Database();
        database.initializeSchema();
        return database;
    }

    @Bean
    public PlayerRepository playerRepository(Database database) {
        return new PlayerJdbcRepository(database);
    }

    @Bean
    public TournamentRepository tournamentRepository(Database database) {
        return new TournamentJdbcRepository(database);
    }

    @Bean
    public PokerTableRepository pokerTableRepository(Database database) {
        return new TableJdbcRepository(database);
    }

    @Bean
    public RegistrationRepository registrationRepository(Database database) {
        return new RegistrationJdbcRepository(database);
    }

    @Bean
    public PokerClubService pokerClubService(
            PlayerRepository playerRepository,
            TournamentRepository tournamentRepository,
            PokerTableRepository pokerTableRepository,
            RegistrationRepository registrationRepository) {

        return new PokerClubService(
                playerRepository,
                tournamentRepository,
                pokerTableRepository,
                registrationRepository
        );
    }
}
