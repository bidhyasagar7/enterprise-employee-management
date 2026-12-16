package com.portfolio.employee;
import java.time.Instant;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.authentication.*;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.*;
@Configuration public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService users(PasswordEncoder p,@Value("${app.admin-password}") String admin,@Value("${app.viewer-password}") String viewer){return new org.springframework.security.provisioning.InMemoryUserDetailsManager(User.withUsername("admin").password(p.encode(admin)).roles("ADMIN").build(),User.withUsername("viewer").password(p.encode(viewer)).roles("VIEWER").build());}
 @Bean AuthenticationManager authenticationManager(UserDetailsService u,PasswordEncoder p){DaoAuthenticationProvider provider=new DaoAuthenticationProvider(u);provider.setPasswordEncoder(p);return new ProviderManager(provider);}
 @Bean SecretKeySpec key(@Value("${app.jwt-secret}") String secret){byte[] bytes=secret.getBytes(java.nio.charset.StandardCharsets.UTF_8);if(bytes.length<32)throw new IllegalArgumentException("JWT secret must be at least 32 bytes");return new SecretKeySpec(bytes,"HmacSHA256");}
 @Bean JwtEncoder encoder(SecretKeySpec k){return new NimbusJwtEncoder(new ImmutableSecret<>(k));}
 @Bean JwtDecoder decoder(SecretKeySpec k){return NimbusJwtDecoder.withSecretKey(k).build();}
 @Bean SecurityFilterChain chain(HttpSecurity h)throws Exception{JwtGrantedAuthoritiesConverter roles=new JwtGrantedAuthoritiesConverter();roles.setAuthoritiesClaimName("roles");roles.setAuthorityPrefix("");JwtAuthenticationConverter converter=new JwtAuthenticationConverter();converter.setJwtGrantedAuthoritiesConverter(roles);return h.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.requestMatchers("/api/auth/login","/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**").permitAll().requestMatchers(HttpMethod.GET,"/api/**").hasAnyRole("ADMIN","VIEWER").requestMatchers("/api/**").hasRole("ADMIN").anyRequest().denyAll()).oauth2ResourceServer(o->o.jwt(j->j.jwtAuthenticationConverter(converter))).build();}
}
@RestController @RequestMapping("/api/auth") class AuthController {
 private final AuthenticationManager manager;private final JwtEncoder encoder;
 AuthController(AuthenticationManager m,JwtEncoder e){manager=m;encoder=e;}
 record Login(String username,String password){}
 @PostMapping("/login") Map<String,Object> login(@RequestBody Login input){var auth=manager.authenticate(new UsernamePasswordAuthenticationToken(input.username(),input.password()));var now=Instant.now();var roles=auth.getAuthorities().stream().map(a->a.getAuthority()).toList();var claims=JwtClaimsSet.builder().subject(auth.getName()).issuedAt(now).expiresAt(now.plusSeconds(3600)).claim("roles",roles).build();return Map.of("token",encoder.encode(JwtEncoderParameters.from(JwsHeader.with(org.springframework.security.oauth2.jose.jws.MacAlgorithm.HS256).build(),claims)).getTokenValue(),"roles",roles);}
}
