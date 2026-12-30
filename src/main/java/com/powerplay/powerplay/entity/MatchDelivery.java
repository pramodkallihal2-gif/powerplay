package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "match_deliveries")
public class MatchDelivery implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "match_id")
    private UUID matchId;

    @Column(name = "innings_number")
    private Integer inningsNumber;

    @Column(name = "over_number")
    private Integer overNumber;

    @Column(name = "ball_number")
    private Integer ballNumber;

    @Column(name = "batting_team_id")
    private UUID battingTeamId;

    @Column(name = "bowling_team_id")
    private UUID bowlingTeamId;

    @Column(name = "striker_id")
    private UUID strikerId;

    @Column(name = "non_striker_id")
    private UUID nonStrikerId;

    @Column(name = "bowler_id")
    private UUID bowlerId;

    @Column(name = "runs_scored")
    private Integer runsScored;

    @Column(name = "extras")
    private Integer extras;

    @Column(name = "extra_type")
    private String extraType;

    @Column(name = "is_wicket")
    private Boolean wicket;

    @Column(name = "dismissed_player_id")
    private UUID dismissedPlayerId;

    @Column(name = "wicket_type")
    private String wicketType;

    @Column(name = "commentary", columnDefinition = "text")
    private String commentary;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public MatchDelivery() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getMatchId() { return matchId; }
    public void setMatchId(UUID matchId) { this.matchId = matchId; }

    public Integer getInningsNumber() { return inningsNumber; }
    public void setInningsNumber(Integer inningsNumber) { this.inningsNumber = inningsNumber; }

    public Integer getOverNumber() { return overNumber; }
    public void setOverNumber(Integer overNumber) { this.overNumber = overNumber; }

    public Integer getBallNumber() { return ballNumber; }
    public void setBallNumber(Integer ballNumber) { this.ballNumber = ballNumber; }

    public UUID getBattingTeamId() { return battingTeamId; }
    public void setBattingTeamId(UUID battingTeamId) { this.battingTeamId = battingTeamId; }

    public UUID getBowlingTeamId() { return bowlingTeamId; }
    public void setBowlingTeamId(UUID bowlingTeamId) { this.bowlingTeamId = bowlingTeamId; }

    public UUID getStrikerId() { return strikerId; }
    public void setStrikerId(UUID strikerId) { this.strikerId = strikerId; }

    public UUID getNonStrikerId() { return nonStrikerId; }
    public void setNonStrikerId(UUID nonStrikerId) { this.nonStrikerId = nonStrikerId; }

    public UUID getBowlerId() { return bowlerId; }
    public void setBowlerId(UUID bowlerId) { this.bowlerId = bowlerId; }

    public Integer getRunsScored() { return runsScored; }
    public void setRunsScored(Integer runsScored) { this.runsScored = runsScored; }

    public Integer getExtras() { return extras; }
    public void setExtras(Integer extras) { this.extras = extras; }

    public String getExtraType() { return extraType; }
    public void setExtraType(String extraType) { this.extraType = extraType; }

    public Boolean getWicket() { return wicket; }
    public void setWicket(Boolean wicket) { this.wicket = wicket; }

    public UUID getDismissedPlayerId() { return dismissedPlayerId; }
    public void setDismissedPlayerId(UUID dismissedPlayerId) { this.dismissedPlayerId = dismissedPlayerId; }

    public String getWicketType() { return wicketType; }
    public void setWicketType(String wicketType) { this.wicketType = wicketType; }

    public String getCommentary() { return commentary; }
    public void setCommentary(String commentary) { this.commentary = commentary; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}