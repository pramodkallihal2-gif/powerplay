package com.powerplay.powerplay.repository;

import com.powerplay.powerplay.entity.PlayerMatchStat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface PlayerMatchStatRepository extends JpaRepository<PlayerMatchStat, UUID> {
}
