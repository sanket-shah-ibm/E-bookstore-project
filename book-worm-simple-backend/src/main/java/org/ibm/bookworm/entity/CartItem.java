package org.ibm.bookworm.entity;
import jakarta.persistence.*;import java.util.UUID;
@Entity @Table(name="cart_items",uniqueConstraints=@UniqueConstraint(columnNames={"user_id","book_id"})) public class CartItem{
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
 @ManyToOne(optional=false) @JoinColumn(name="book_id") private Book book;
 @Column(nullable=false) private int quantity;
 public UUID getId(){return id;}public User getUser(){return user;}public void setUser(User v){user=v;}public Book getBook(){return book;}public void setBook(Book v){book=v;}public int getQuantity(){return quantity;}public void setQuantity(int v){quantity=v;}
}
