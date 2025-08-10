package com.trading.acct.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.*;

@Document("accountTransactions")
public class AcctTransaction {

  @Id private String id;

  @Positive private int transactionId;
  @Positive private int orderId;
  @NotBlank private String transactionType;
  @NotBlank private String tickerSymbol;
  @PositiveOrZero private double transactionPrice;

  @PastOrPresent private Instant orderDateTime = Instant.now();

  @PositiveOrZero private double orderAmt;
  private double balanceAmt;

  // getters/setters
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }
  public int getTransactionId() { return transactionId; }
  public void setTransactionId(int transactionId) { this.transactionId = transactionId; }
  public int getOrderId() { return orderId; }
  public void setOrderId(int orderId) { this.orderId = orderId; }
  public String getTransactionType() { return transactionType; }
  public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
  public String getTickerSymbol() { return tickerSymbol; }
  public void setTickerSymbol(String tickerSymbol) { this.tickerSymbol = tickerSymbol; }
  public double getTransactionPrice() { return transactionPrice; }
  public void setTransactionPrice(double transactionPrice) { this.transactionPrice = transactionPrice; }
  public Instant getOrderDateTime() { return orderDateTime; }
  public void setOrderDateTime(Instant orderDateTime) { this.orderDateTime = orderDateTime; }
  public double getOrderAmt() { return orderAmt; }
  public void setOrderAmt(double orderAmt) { this.orderAmt = orderAmt; }
  public double getBalanceAmt() { return balanceAmt; }
  public void setBalanceAmt(double balanceAmt) { this.balanceAmt = balanceAmt; }

  // UML stubs
  public void ConfirmBuyTransaction() {}
  public void ConfirmSellTransaction() {}
}
