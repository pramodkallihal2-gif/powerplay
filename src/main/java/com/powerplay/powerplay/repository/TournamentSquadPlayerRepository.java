package com.powerplay.powerplay.repository;

import com.powerplay.powerplay.entity.TournamentSquadPlayer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface TournamentSquadPlayerRepository extends JpaRepository<TournamentSquadPlayer, UUID> {
}
