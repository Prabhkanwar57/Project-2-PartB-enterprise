package com.trading.order.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.*;

/**
 * Order domain model stored in MongoDB.
 * Now tolerant of extra JSON fields via @JsonIgnoreProperties(ignoreUnknown = true).
 */
@Document("orders")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Order {

  @Id
  private String id;

  @Positive private int orderId;
  @Positive private int quantity;

  @NotBlank private String tickerSymbol;

  private boolean addMoreAsRequired;

  @PositiveOrZero private double orderPrice;

  private String attribute;
  private String feeId;

  @NotBlank private String orderType_BuyOrSell; // BUY | SELL

  @PastOrPresent
  private Instant orderDateTime = Instant.now();

  // --- getters/setters ---
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }

  public int getOrderId() { return orderId; }
  public void setOrderId(int orderId) { this.orderId = orderId; }

  public int getQuantity() { return quantity; }
  public void setQuantity(int quantity) { this.quantity = quantity; }

  public String getTickerSymbol() { return tickerSymbol; }
  public void setTickerSymbol(String tickerSymbol) { this.tickerSymbol = tickerSymbol; }

  public boolean isAddMoreAsRequired() { return addMoreAsRequired; }
  public void setAddMoreAsRequired(boolean addMoreAsRequired) { this.addMoreAsRequired = addMoreAsRequired; }

  public double getOrderPrice() { return orderPrice; }
  public void setOrderPrice(double orderPrice) { this.orderPrice = orderPrice; }

  public String getAttribute() { return attribute; }
  public void setAttribute(String attribute) { this.attribute = attribute; }

  public String getFeeId() { return feeId; }
  public void setFeeId(String feeId) { this.feeId = feeId; }

  public String getOrderType_BuyOrSell() { return orderType_BuyOrSell; }
  public void setOrderType_BuyOrSell(String orderType_BuyOrSell) { this.orderType_BuyOrSell = orderType_BuyOrSell; }

  public Instant getOrderDateTime() { return orderDateTime; }
  public void setOrderDateTime(Instant orderDateTime) { this.orderDateTime = orderDateTime; }

  // UML stubs (no-op)
  public void BuyOrder(String parameter) {}
  public void SellOrder() {}
}
