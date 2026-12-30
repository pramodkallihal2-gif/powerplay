package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tournaments")
public class Tournament implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "creator_id")
    private UUID creatorId;

    @Column(name = "tournament_format")
    private String tournamentFormat;

    @Column(name = "max_teams")
    private Integer maxTeams;

    @Column(name = "max_human_teams")
    private Integer maxHumanTeams;

    @Column(name = "status")
    private String status;

    @Column(name = "auction_enabled")
    private Boolean auctionEnabled;

    @Column(name = "ai_fill_enabled")
    private Boolean aiFillEnabled;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Tournament() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public UUID getCreatorId() { return creatorId; }
    public void setCreatorId(UUID creatorId) { this.creatorId = creatorId; }

    public String getTournamentFormat() { return tournamentFormat; }
    public void setTournamentFormat(String tournamentFormat) { this.tournamentFormat = tournamentFormat; }

    public Integer getMaxTeams() { return maxTeams; }
    public void setMaxTeams(Integer maxTeams) { this.maxTeams = maxTeams; }

    public Integer getMaxHumanTeams() { return maxHumanTeams; }
    public void setMaxHumanTeams(Integer maxHumanTeams) { this.maxHumanTeams = maxHumanTeams; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Boolean getAuctionEnabled() { return auctionEnabled; }
    public void setAuctionEnabled(Boolean auctionEnabled) { this.auctionEnabled = auctionEnabled; }

    public Boolean getAiFillEnabled() { return aiFillEnabled; }
    public void setAiFillEnabled(Boolean aiFillEnabled) { this.aiFillEnabled = aiFillEnabled; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}