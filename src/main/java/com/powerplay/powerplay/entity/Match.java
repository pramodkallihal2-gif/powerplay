package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "matches")
public class Match implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tournament_id")
    private UUID tournamentId;

    @Column(name = "match_number")
    private Integer matchNumber;

    @Column(name = "team1_id")
    private UUID team1Id;

    @Column(name = "team2_id")
    private UUID team2Id;

    @Column(name = "venue")
    private String venue;

    @Column(name = "scheduled_at")
    private LocalDateTime scheduledAt;

    @Column(name = "status")
    private String status;

    @Column(name = "toss_winner_team_id")
    private UUID tossWinnerTeamId;

    @Column(name = "toss_decision")
    private String tossDecision;

    @Column(name = "batting_first_team_id")
    private UUID battingFirstTeamId;

    @Column(name = "batting_second_team_id")
    private UUID battingSecondTeamId;

    @Column(name = "winner_team_id")
    private UUID winnerTeamId;

    @Column(name = "result_summary", columnDefinition = "text")
    private String resultSummary;

    @Column(name = "overs_per_innings")
    private Integer oversPerInnings;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Match() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getTournamentId() { return tournamentId; }
    public void setTournamentId(UUID tournamentId) { this.tournamentId = tournamentId; }

    public Integer getMatchNumber() { return matchNumber; }
    public void setMatchNumber(Integer matchNumber) { this.matchNumber = matchNumber; }

    public UUID getTeam1Id() { return team1Id; }
    public void setTeam1Id(UUID team1Id) { this.team1Id = team1Id; }

    public UUID getTeam2Id() { return team2Id; }
    public void setTeam2Id(UUID team2Id) { this.team2Id = team2Id; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public UUID getTossWinnerTeamId() { return tossWinnerTeamId; }
    public void setTossWinnerTeamId(UUID tossWinnerTeamId) { this.tossWinnerTeamId = tossWinnerTeamId; }

    public String getTossDecision() { return tossDecision; }
    public void setTossDecision(String tossDecision) { this.tossDecision = tossDecision; }

    public UUID getBattingFirstTeamId() { return battingFirstTeamId; }
    public void setBattingFirstTeamId(UUID battingFirstTeamId) { this.battingFirstTeamId = battingFirstTeamId; }

    public UUID getBattingSecondTeamId() { return battingSecondTeamId; }
    public void setBattingSecondTeamId(UUID battingSecondTeamId) { this.battingSecondTeamId = battingSecondTeamId; }

    public UUID getWinnerTeamId() { return winnerTeamId; }
    public void setWinnerTeamId(UUID winnerTeamId) { this.winnerTeamId = winnerTeamId; }

    public String getResultSummary() { return resultSummary; }
    public void setResultSummary(String resultSummary) { this.resultSummary = resultSummary; }

    public Integer getOversPerInnings() { return oversPerInnings; }
    public void setOversPerInnings(Integer oversPerInnings) { this.oversPerInnings = oversPerInnings; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}