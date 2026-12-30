package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "match_lineups")
public class MatchLineup implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "match_id")
    private UUID matchId;

    @Column(name = "team_id")
    private UUID teamId;

    @Column(name = "player_id")
    private UUID playerId;

    @Column(name = "batting_position")
    private Integer battingPosition;

    @Column(name = "is_captain")
    private Boolean captain;

    @Column(name = "is_wicket_keeper")
    private Boolean wicketKeeper;

    @Column(name = "is_impact_player")
    private Boolean impactPlayer;

    @Column(name = "is_starting_xi")
    private Boolean startingXi;

    @Column(name = "selected_at")
    private LocalDateTime selectedAt;

    public MatchLineup() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getMatchId() { return matchId; }
    public void setMatchId(UUID matchId) { this.matchId = matchId; }

    public UUID getTeamId() { return teamId; }
    public void setTeamId(UUID teamId) { this.teamId = teamId; }

    public UUID getPlayerId() { return playerId; }
    public void setPlayerId(UUID playerId) { this.playerId = playerId; }

    public Integer getBattingPosition() { return battingPosition; }
    public void setBattingPosition(Integer battingPosition) { this.battingPosition = battingPosition; }

    public Boolean getCaptain() { return captain; }
    public void setCaptain(Boolean captain) { this.captain = captain; }

    public Boolean getWicketKeeper() { return wicketKeeper; }
    public void setWicketKeeper(Boolean wicketKeeper) { this.wicketKeeper = wicketKeeper; }

    public Boolean getImpactPlayer() { return impactPlayer; }
    public void setImpactPlayer(Boolean impactPlayer) { this.impactPlayer = impactPlayer; }

    public Boolean getStartingXi() { return startingXi; }
    public void setStartingXi(Boolean startingXi) { this.startingXi = startingXi; }

    public LocalDateTime getSelectedAt() { return selectedAt; }
    public void setSelectedAt(LocalDateTime selectedAt) { this.selectedAt = selectedAt; }

}