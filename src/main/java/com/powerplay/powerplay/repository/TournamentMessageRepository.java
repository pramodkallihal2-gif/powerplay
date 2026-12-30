package com.powerplay.powerplay.repository;

import com.powerplay.powerplay.entity.TournamentMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface TournamentMessageRepository extends JpaRepository<TournamentMessage, UUID> {
}
