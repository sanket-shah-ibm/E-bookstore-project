package org.ibm.bookworm.entity;
import jakarta.persistence.*;import java.time.Instant;import java.util.UUID;
@Entity @Table(name="users") public class User{
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false,length=120) private String name;
 @Column(nullable=false,unique=true,length=255) private String email;
 @Column(name="password_hash",nullable=false,length=255) private String passwordHash;
 @Column(nullable=false,length=20) private String role="MEMBER";
 @Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
 public UUID getId(){return id;}public String getName(){return name;}public void setName(String v){name=v;}public String getEmail(){return email;}public void setEmail(String v){email=v;}public String getPasswordHash(){return passwordHash;}public void setPasswordHash(String v){passwordHash=v;}public String getRole(){return role;}public void setRole(String v){role=v;}
}
