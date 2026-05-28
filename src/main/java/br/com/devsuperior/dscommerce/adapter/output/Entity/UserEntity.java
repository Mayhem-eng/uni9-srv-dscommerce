package br.com.devsuperior.dscommerce.adapter.output.Entity;

import br.com.devsuperior.dscommerce.application.domain.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Set;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_user")
@Entity
public class UserEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private String phone;

    private LocalDate birthDate;

    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "tb_user_role",
            joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private Set<Role> role;


    public Boolean isLoginCorrect(String passwordRequest, PasswordEncoder passwordEncoder) {
        return passwordEncoder.matches(passwordRequest, this.password);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if(role.contains(Role.ADMIN)) return List.of(
                new SimpleGrantedAuthority("AUTHORITY_USER"),
                new  SimpleGrantedAuthority("AUTHORITY_ADMIN"));
        else return List.of(new SimpleGrantedAuthority("AUTHORITY_USER"));
    }

    @Override
    public String getUsername() {
        return this.email;
    }
}
