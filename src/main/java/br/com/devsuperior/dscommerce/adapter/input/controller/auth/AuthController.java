package br.com.devsuperior.dscommerce.adapter.input.controller.auth;

import br.com.devsuperior.dscommerce.adapter.input.dto.authDto.LoginRequest;
import br.com.devsuperior.dscommerce.adapter.input.dto.authDto.LoginResponse;
import br.com.devsuperior.dscommerce.adapter.input.mapper.UserMapper.UserMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.UserEntity;
import br.com.devsuperior.dscommerce.application.port.input.user.FindByEmailUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.ZoneId;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/auth")
public class AuthController {

    private final JwtEncoder jwtEncoder;

    private final AuthenticationManager authenticationManager;

    @PostMapping(path = "/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest) {

        var authenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password());

        var authentication = authenticationManager.authenticate(authenticationToken);


        UserEntity userEntity = (UserEntity) authentication.getPrincipal();

        Instant expireIn = Instant.now().atZone(ZoneId.systemDefault()).plusHours(3).toInstant();

        var scopes = userEntity.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());


        var claims = JwtClaimsSet.builder()
                .issuer("dscommerce-backend")
                .subject(userEntity.getEmail())
                .claim("scope", scopes)
                .issuedAt(Instant.now())
                .expiresAt(expireIn)
                .build();

        String jwtValue =  jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();


        return ResponseEntity.ok(new LoginResponse(jwtValue, expireIn));
    }

}

