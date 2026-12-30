package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "player_trades")
public class PlayerTrade implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tournament_id")
    private UUID tournamentId;

    @Column(name = "player_id")
    private UUID playerId;

    @Column(name = "from_team_id")
    private UUID fromTeamId;

    @Column(name = "to_team_id")
    private UUID toTeamId;

    @Column(name = "offered_by")
    private UUID offeredBy;

    @Column(name = "trade_price", precision = 12, scale = 2)
    private BigDecimal tradePrice;

    @Column(name = "status")
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    public PlayerTrade() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getTournamentId() { return tournamentId; }
    public void setTournamentId(UUID tournamentId) { this.tournamentId = tournamentId; }

    public UUID getPlayerId() { return playerId; }
    public void setPlayerId(UUID playerId) { this.playerId = playerId; }

    public UUID getFromTeamId() { return fromTeamId; }
    public void setFromTeamId(UUID fromTeamId) { this.fromTeamId = fromTeamId; }

    public UUID getToTeamId() { return toTeamId; }
    public void setToTeamId(UUID toTeamId) { this.toTeamId = toTeamId; }

    public UUID getOfferedBy() { return offeredBy; }
    public void setOfferedBy(UUID offeredBy) { this.offeredBy = offeredBy; }

    public BigDecimal getTradePrice() { return tradePrice; }
    public void setTradePrice(BigDecimal tradePrice) { this.tradePrice = tradePrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

}