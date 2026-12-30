package com.powerplay.powerplay.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "auction_bids")
public class AuctionBid implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "auction_state_id")
    private UUID auctionStateId;

    @Column(name = "player_id")
    private UUID playerId;

    @Column(name = "team_id")
    private UUID teamId;

    @Column(name = "bid_amount", precision = 12, scale = 2)
    private BigDecimal bidAmount;

    @Column(name = "is_ai_bid")
    private Boolean aiBid;

    @Column(name = "bid_status")
    private String bidStatus;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public AuctionBid() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getAuctionStateId() { return auctionStateId; }
    public void setAuctionStateId(UUID auctionStateId) { this.auctionStateId = auctionStateId; }

    public UUID getPlayerId() { return playerId; }
    public void setPlayerId(UUID playerId) { this.playerId = playerId; }

    public UUID getTeamId() { return teamId; }
    public void setTeamId(UUID teamId) { this.teamId = teamId; }

    public BigDecimal getBidAmount() { return bidAmount; }
    public void setBidAmount(BigDecimal bidAmount) { this.bidAmount = bidAmount; }

    public Boolean getAiBid() { return aiBid; }
    public void setAiBid(Boolean aiBid) { this.aiBid = aiBid; }

    public String getBidStatus() { return bidStatus; }
    public void setBidStatus(String bidStatus) { this.bidStatus = bidStatus; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}