package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tournament_teams")
public class TournamentTeam implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tournament_id")
    private UUID tournamentId;

    @Column(name = "franchise_id")
    private UUID franchiseId;

    @Column(name = "owner_id")
    private UUID ownerId;

    @Column(name = "is_ai_controlled")
    private Boolean aiControlled;

    @Column(name = "purse_remaining", precision = 12, scale = 2)
    private BigDecimal purseRemaining;

    @Column(name = "points")
    private Integer points;

    @Column(name = "matches_played")
    private Integer matchesPlayed;

    @Column(name = "matches_won")
    private Integer matchesWon;

    @Column(name = "matches_lost")
    private Integer matchesLost;

    @Column(name = "net_run_rate", precision = 12, scale = 2)
    private BigDecimal netRunRate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public TournamentTeam() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getTournamentId() { return tournamentId; }
    public void setTournamentId(UUID tournamentId) { this.tournamentId = tournamentId; }

    public UUID getFranchiseId() { return franchiseId; }
    public void setFranchiseId(UUID franchiseId) { this.franchiseId = franchiseId; }

    public UUID getOwnerId() { return ownerId; }
    public void setOwnerId(UUID ownerId) { this.ownerId = ownerId; }

    public Boolean getAiControlled() { return aiControlled; }
    public void setAiControlled(Boolean aiControlled) { this.aiControlled = aiControlled; }

    public BigDecimal getPurseRemaining() { return purseRemaining; }
    public void setPurseRemaining(BigDecimal purseRemaining) { this.purseRemaining = purseRemaining; }

    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }

    public Integer getMatchesPlayed() { return matchesPlayed; }
    public void setMatchesPlayed(Integer matchesPlayed) { this.matchesPlayed = matchesPlayed; }

    public Integer getMatchesWon() { return matchesWon; }
    public void setMatchesWon(Integer matchesWon) { this.matchesWon = matchesWon; }

    public Integer getMatchesLost() { return matchesLost; }
    public void setMatchesLost(Integer matchesLost) { this.matchesLost = matchesLost; }

    public BigDecimal getNetRunRate() { return netRunRate; }
    public void setNetRunRate(BigDecimal netRunRate) { this.netRunRate = netRunRate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}