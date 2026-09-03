package org.ibm.bookworm.entity;
import jakarta.persistence.*;import java.math.BigDecimal;import java.util.UUID;
@Entity @Table(name="books") public class Book{
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false) private String title; @Column(nullable=false) private String author;
 @Column(nullable=false,length=1500) private String description; @Column(nullable=false) private String category;
 @Column(nullable=false) private String format; @Column(nullable=false) private String language;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal price;
 @Column(name="cover_url",nullable=false) private String coverUrl; @Column(nullable=false) private int stock;
 @Column(nullable=false) private String section;
 public UUID getId(){return id;}public String getTitle(){return title;}public void setTitle(String v){title=v;}public String getAuthor(){return author;}public void setAuthor(String v){author=v;}public String getDescription(){return description;}public void setDescription(String v){description=v;}public String getCategory(){return category;}public void setCategory(String v){category=v;}public String getFormat(){return format;}public void setFormat(String v){format=v;}public String getLanguage(){return language;}public void setLanguage(String v){language=v;}public BigDecimal getPrice(){return price;}public void setPrice(BigDecimal v){price=v;}public String getCoverUrl(){return coverUrl;}public void setCoverUrl(String v){coverUrl=v;}public int getStock(){return stock;}public void setStock(int v){stock=v;}public String getSection(){return section;}public void setSection(String v){section=v;}
}
