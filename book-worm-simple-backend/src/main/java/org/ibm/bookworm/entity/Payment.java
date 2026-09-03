package org.ibm.bookworm.entity;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="payments") public class Payment{
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @OneToOne(optional=false) @JoinColumn(name="order_id",unique=true) private CustomerOrder order;
 @Column(name="idempotency_key",nullable=false,unique=true) private String idempotencyKey;
 @Column(nullable=false) private String method="DEMO_CARD";
 @Column(name="last_four",nullable=false,length=4) private String lastFour;
 @Column(nullable=false) private String status;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal amount;
 @Column(name="transaction_reference",nullable=false,unique=true) private String transactionReference;
 @Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
 public void setOrder(CustomerOrder v){order=v;}public void setIdempotencyKey(String v){idempotencyKey=v;}public String getStatus(){return status;}public void setStatus(String v){status=v;}public void setLastFour(String v){lastFour=v;}public void setAmount(BigDecimal v){amount=v;}public void setTransactionReference(String v){transactionReference=v;}public String getTransactionReference(){return transactionReference;}
}

