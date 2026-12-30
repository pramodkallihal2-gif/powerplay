package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tournament_squad_players")
public class TournamentSquadPlayer implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tournament_team_id")
    private UUID tournamentTeamId;

    @Column(name = "player_id")
    private UUID playerId;

    @Column(name = "purchase_type")
    private String purchaseType;

    @Column(name = "purchase_price", precision = 12, scale = 2)
    private BigDecimal purchasePrice;

    @Column(name = "is_retained")
    private Boolean retained;

    @Column(name = "is_captain")
    private Boolean captain;

    @Column(name = "is_vice_captain")
    private Boolean viceCaptain;

    @Column(name = "is_impact_player")
    private Boolean impactPlayer;

    @Column(name = "joined_at")
    private LocalDateTime joinedAt;

    public TournamentSquadPlayer() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getTournamentTeamId() { return tournamentTeamId; }
    public void setTournamentTeamId(UUID tournamentTeamId) { this.tournamentTeamId = tournamentTeamId; }

    public UUID getPlayerId() { return playerId; }
    public void setPlayerId(UUID playerId) { this.playerId = playerId; }

    public String getPurchaseType() { return purchaseType; }
    public void setPurchaseType(String purchaseType) { this.purchaseType = purchaseType; }

    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(BigDecimal purchasePrice) { this.purchasePrice = purchasePrice; }

    public Boolean getRetained() { return retained; }
    public void setRetained(Boolean retained) { this.retained = retained; }

    public Boolean getCaptain() { return captain; }
    public void setCaptain(Boolean captain) { this.captain = captain; }

    public Boolean getViceCaptain() { return viceCaptain; }
    public void setViceCaptain(Boolean viceCaptain) { this.viceCaptain = viceCaptain; }

    public Boolean getImpactPlayer() { return impactPlayer; }
    public void setImpactPlayer(Boolean impactPlayer) { this.impactPlayer = impactPlayer; }

    public LocalDateTime getJoinedAt() { return joinedAt; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }

}