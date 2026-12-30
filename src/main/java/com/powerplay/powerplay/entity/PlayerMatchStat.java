package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "player_match_stats")
public class PlayerMatchStat implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "match_id")
    private UUID matchId;

    @Column(name = "player_id")
    private UUID playerId;

    @Column(name = "team_id")
    private UUID teamId;

    @Column(name = "runs_scored")
    private Integer runsScored;

    @Column(name = "balls_faced")
    private Integer ballsFaced;

    @Column(name = "fours")
    private Integer fours;

    @Column(name = "sixes")
    private Integer sixes;

    @Column(name = "wickets_taken")
    private Integer wicketsTaken;

    @Column(name = "overs_bowled", precision = 12, scale = 2)
    private BigDecimal oversBowled;

    @Column(name = "runs_conceded")
    private Integer runsConceded;

    @Column(name = "catches")
    private Integer catches;

    @Column(name = "stumpings")
    private Integer stumpings;

    @Column(name = "run_outs")
    private Integer runOuts;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public PlayerMatchStat() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getMatchId() { return matchId; }
    public void setMatchId(UUID matchId) { this.matchId = matchId; }

    public UUID getPlayerId() { return playerId; }
    public void setPlayerId(UUID playerId) { this.playerId = playerId; }

    public UUID getTeamId() { return teamId; }
    public void setTeamId(UUID teamId) { this.teamId = teamId; }

    public Integer getRunsScored() { return runsScored; }
    public void setRunsScored(Integer runsScored) { this.runsScored = runsScored; }

    public Integer getBallsFaced() { return ballsFaced; }
    public void setBallsFaced(Integer ballsFaced) { this.ballsFaced = ballsFaced; }

    public Integer getFours() { return fours; }
    public void setFours(Integer fours) { this.fours = fours; }

    public Integer getSixes() { return sixes; }
    public void setSixes(Integer sixes) { this.sixes = sixes; }

    public Integer getWicketsTaken() { return wicketsTaken; }
    public void setWicketsTaken(Integer wicketsTaken) { this.wicketsTaken = wicketsTaken; }

    public BigDecimal getOversBowled() { return oversBowled; }
    public void setOversBowled(BigDecimal oversBowled) { this.oversBowled = oversBowled; }

    public Integer getRunsConceded() { return runsConceded; }
    public void setRunsConceded(Integer runsConceded) { this.runsConceded = runsConceded; }

    public Integer getCatches() { return catches; }
    public void setCatches(Integer catches) { this.catches = catches; }

    public Integer getStumpings() { return stumpings; }
    public void setStumpings(Integer stumpings) { this.stumpings = stumpings; }

    public Integer getRunOuts() { return runOuts; }
    public void setRunOuts(Integer runOuts) { this.runOuts = runOuts; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}