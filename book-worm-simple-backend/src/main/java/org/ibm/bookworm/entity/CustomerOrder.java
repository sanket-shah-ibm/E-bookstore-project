package org.ibm.bookworm.entity;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.*;
@Entity @Table(name="customer_orders") public class CustomerOrder{
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(name="order_number",nullable=false,unique=true) private String orderNumber;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
 @Column(nullable=false) private String status="PLACED";
 @Column(name="shipping_name",nullable=false) private String shippingName;
 @Column(name="shipping_phone",nullable=false) private String shippingPhone;
 @Column(name="shipping_address",nullable=false,length=700) private String shippingAddress;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal subtotal;
 @Column(name="tax_amount",nullable=false,precision=10,scale=2) private BigDecimal taxAmount;
 @Column(name="total_amount",nullable=false,precision=10,scale=2) private BigDecimal totalAmount;
 @Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
 @Column(name="cancelled_at") private Instant cancelledAt;
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER) private List<OrderItem> items=new ArrayList<>();
 @OneToOne(mappedBy="order",cascade=CascadeType.ALL) private Payment payment;
 public UUID getId(){return id;}public String getOrderNumber(){return orderNumber;}public void setOrderNumber(String v){orderNumber=v;}public User getUser(){return user;}public void setUser(User v){user=v;}public String getStatus(){return status;}public void setStatus(String v){status=v;}public String getShippingName(){return shippingName;}public void setShippingName(String v){shippingName=v;}public String getShippingPhone(){return shippingPhone;}public void setShippingPhone(String v){shippingPhone=v;}public String getShippingAddress(){return shippingAddress;}public void setShippingAddress(String v){shippingAddress=v;}public BigDecimal getSubtotal(){return subtotal;}public void setSubtotal(BigDecimal v){subtotal=v;}public BigDecimal getTaxAmount(){return taxAmount;}public void setTaxAmount(BigDecimal v){taxAmount=v;}public BigDecimal getTotalAmount(){return totalAmount;}public void setTotalAmount(BigDecimal v){totalAmount=v;}public Instant getCreatedAt(){return createdAt;}public Instant getCancelledAt(){return cancelledAt;}public void setCancelledAt(Instant v){cancelledAt=v;}public List<OrderItem> getItems(){return items;}public Payment getPayment(){return payment;}public void setPayment(Payment v){payment=v;}
}
