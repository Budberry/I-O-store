package com.Ecommerce.I.O_Store.Entity;

import com.Ecommerce.I.O_Store.Enums.AuthProvider;
import com.Ecommerce.I.O_Store.Enums.Role;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String password;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String mobile;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Boolean active;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private AuthProvider authProvider;
}