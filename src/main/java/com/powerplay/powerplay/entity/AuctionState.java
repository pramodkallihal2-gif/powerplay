package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "auction_states")
public class AuctionState implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "tournament_id")
    private UUID tournamentId;

    @Column(name = "auction_type")
    private String auctionType;

    @Column(name = "status")
    private String status;

    @Column(name = "current_player_id")
    private UUID currentPlayerId;

    @Column(name = "current_bid", precision = 12, scale = 2)
    private BigDecimal currentBid;

    @Column(name = "highest_bidder_team_id")
    private UUID highestBidderTeamId;

    @Column(name = "base_price", precision = 12, scale = 2)
    private BigDecimal basePrice;

    @Column(name = "bid_start_time")
    private LocalDateTime bidStartTime;

    @Column(name = "bid_deadline")
    private LocalDateTime bidDeadline;

    @Column(name = "total_players_sold")
    private Integer totalPlayersSold;

    @Column(name = "total_players_unsold")
    private Integer totalPlayersUnsold;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public AuctionState() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getTournamentId() { return tournamentId; }
    public void setTournamentId(UUID tournamentId) { this.tournamentId = tournamentId; }

    public String getAuctionType() { return auctionType; }
    public void setAuctionType(String auctionType) { this.auctionType = auctionType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public UUID getCurrentPlayerId() { return currentPlayerId; }
    public void setCurrentPlayerId(UUID currentPlayerId) { this.currentPlayerId = currentPlayerId; }

    public BigDecimal getCurrentBid() { return currentBid; }
    public void setCurrentBid(BigDecimal currentBid) { this.currentBid = currentBid; }

    public UUID getHighestBidderTeamId() { return highestBidderTeamId; }
    public void setHighestBidderTeamId(UUID highestBidderTeamId) { this.highestBidderTeamId = highestBidderTeamId; }

    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }

    public LocalDateTime getBidStartTime() { return bidStartTime; }
    public void setBidStartTime(LocalDateTime bidStartTime) { this.bidStartTime = bidStartTime; }

    public LocalDateTime getBidDeadline() { return bidDeadline; }
    public void setBidDeadline(LocalDateTime bidDeadline) { this.bidDeadline = bidDeadline; }

    public Integer getTotalPlayersSold() { return totalPlayersSold; }
    public void setTotalPlayersSold(Integer totalPlayersSold) { this.totalPlayersSold = totalPlayersSold; }

    public Integer getTotalPlayersUnsold() { return totalPlayersUnsold; }
    public void setTotalPlayersUnsold(Integer totalPlayersUnsold) { this.totalPlayersUnsold = totalPlayersUnsold; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}