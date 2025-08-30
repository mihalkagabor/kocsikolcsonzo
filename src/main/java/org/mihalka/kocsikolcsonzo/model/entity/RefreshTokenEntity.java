package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * {@code RefreshTokenEntity} entitás a JWT refresh tokenek tárolásáért felel.
 * <p>
 * Minden token kapcsolódik egy felhasználóhoz (FelhasznaloAdatai),
 * és rendelkezik egy lejárati dátummal az érvényesség kezeléséhez.
 * </p>
 */
@Entity
@Table(name = "refresh_tokens")
public class RefreshTokenEntity {

    // Token azonosító (auto-increment)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="refresh_token_id")
    private Long id;

    // A token értéke (egyedi, nem lehet null)
    @Column(nullable = false, unique = true)
    private String token;

    // A token lejárati ideje (nem lehet null)
    @Column(nullable = false)
    private Instant expiryDate;

    // Kapcsolat a felhasználóval (ManyToOne, lazy fetch)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "felhasznalo_id", nullable = false)
    private FelhasznaloAdatai user;



    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Instant getExpiryDate() { return expiryDate; }
    public void setExpiryDate(Instant expiryDate) { this.expiryDate = expiryDate; }

    public FelhasznaloAdatai getUser() { return user; }
    public void setUser(FelhasznaloAdatai user) { this.user = user; }
}
