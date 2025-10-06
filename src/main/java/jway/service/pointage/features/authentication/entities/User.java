package jway.service.pointage.features.authentication.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "jw_user")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "enabled")
    private Boolean enabled;

    @Column(name = "isUsing2FA")
    private Boolean isUsing2FA;

    @Column(name = "secret")
    private String secret;

    @Column(name = "admin")
    private Boolean admin;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "firstName")
    private String firstName;

    @Column(name = "lastName")
    private String lastName;

    @Column(name = "login")
    private String login;

    @Column(name = "finance")
    private Boolean finance;

    @Column(name = "token")
    private String token;

    @Column(name = "active")
    private Boolean active;

    @Column(name = "entrepot_id")
    private Long entrepotId;

    @Column(name = "key_code")
    private String keyCode;

    @Column(name = "pin")
    private String pin;

    // ⚠️ Missing @ManyToOne field here (probably Role)
    // private Role role;

    @ManyToMany
    @JoinTable(
            name = "jw_account_societe",
            joinColumns = @JoinColumn(name = "fk_account"),
            inverseJoinColumns = @JoinColumn(name = "fk_societe")
    )
    private List<Societe> societes;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }


    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled != null ? enabled : true;
    }
}
