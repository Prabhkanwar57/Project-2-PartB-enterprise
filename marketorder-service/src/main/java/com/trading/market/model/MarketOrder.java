package com.trading.market.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.*;

@Document("marketOrders")
public class MarketOrder {

  @Id private String id;

  @Positive private int orderId;
  @Positive private int transactionId;

  @NotBlank private String symbol;
  private String feedId;

  @PositiveOrZero private double bid;
  @PositiveOrZero private double ask;
  private Double previous;
  private Double last;

  @PositiveOrZero private double price;
  @PositiveOrZero private int availableQty;

  private String typeOfExchange_NYSE_TSE_Montreal;
  private String confirmationStatus;

  private Instant lastUpdated = Instant.now();

  // getters/setters
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }
  public int getOrderId() { return orderId; }
  public void setOrderId(int orderId) { this.orderId = orderId; }
  public int getTransactionId() { return transactionId; }
  public void setTransactionId(int transactionId) { this.transactionId = transactionId; }
  public String getSymbol() { return symbol; }
  public void setSymbol(String symbol) { this.symbol = symbol; }
  public String getFeedId() { return feedId; }
  public void setFeedId(String feedId) { this.feedId = feedId; }
  public double getBid() { return bid; }
  public void setBid(double bid) { this.bid = bid; }
  public double getAsk() { return ask; }
  public void setAsk(double ask) { this.ask = ask; }
  public Double getPrevious() { return previous; }
  public void setPrevious(Double previous) { this.previous = previous; }
  public Double getLast() { return last; }
  public void setLast(Double last) { this.last = last; }
  public double getPrice() { return price; }
  public void setPrice(double price) { this.price = price; }
  public int getAvailableQty() { return availableQty; }
  public void setAvailableQty(int availableQty) { this.availableQty = availableQty; }
  public String getTypeOfExchange_NYSE_TSE_Montreal() { return typeOfExchange_NYSE_TSE_Montreal; }
  public void setTypeOfExchange_NYSE_TSE_Montreal(String v) { this.typeOfExchange_NYSE_TSE_Montreal = v; }
  public String getConfirmationStatus() { return confirmationStatus; }
  public void setConfirmationStatus(String confirmationStatus) { this.confirmationStatus = confirmationStatus; }
  public Instant getLastUpdated() { return lastUpdated; }
  public void setLastUpdated(Instant lastUpdated) { this.lastUpdated = lastUpdated; }

  // UML stub
  public void OrderTransactionConfirmation() {}
}
