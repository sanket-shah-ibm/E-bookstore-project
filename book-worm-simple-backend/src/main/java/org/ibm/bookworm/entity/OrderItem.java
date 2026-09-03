package org.ibm.bookworm.entity;
import jakarta.persistence.*;import java.math.BigDecimal;import java.util.UUID;
@Entity @Table(name="order_items") public class OrderItem{
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(optional=false) @JoinColumn(name="order_id") private CustomerOrder order;
 @ManyToOne(optional=false) @JoinColumn(name="book_id") private Book book;
 @Column(nullable=false) private String title; @Column(nullable=false) private String author;
 @Column(name="unit_price",nullable=false,precision=10,scale=2) private BigDecimal unitPrice;
 @Column(nullable=false) private int quantity;
 public Book getBook(){return book;}public void setBook(Book v){book=v;}public void setOrder(CustomerOrder v){order=v;}public String getTitle(){return title;}public void setTitle(String v){title=v;}public String getAuthor(){return author;}public void setAuthor(String v){author=v;}public BigDecimal getUnitPrice(){return unitPrice;}public void setUnitPrice(BigDecimal v){unitPrice=v;}public int getQuantity(){return quantity;}public void setQuantity(int v){quantity=v;}
}

