package org.spring_pe_official.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "user_accounts")
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    Long id;


    @Column(name = "username")
    String username;

    @Column(name = "password")
    String password;

    @Column(name = "role")
    int role;
//    1- manager
//    2- staff
//    3- guest

    public UserAccount(String username, String password, int role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
}
