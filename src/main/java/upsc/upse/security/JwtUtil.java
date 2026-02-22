package upsc.upse.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expirationTime;
    
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    /* ================= TOKEN GENERATION ================= */

    public String generateToken(String email, String role) {

        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + expirationTime)
                )
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /* ================= TOKEN EXTRACTION ================= */

    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }

    public Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /* ================= TOKEN VALIDATION ================= */

    public boolean validateToken(String token) {

        try {
            Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token);

            return true;

        } catch (SecurityException ex) {
            System.out.println("Invalid JWT signature");

        } catch (MalformedJwtException ex) {
            System.out.println("Invalid JWT token");

        } catch (ExpiredJwtException ex) {
            System.out.println("Expired JWT token");

        } catch (UnsupportedJwtException ex) {
            System.out.println("Unsupported JWT token");

        } catch (IllegalArgumentException ex) {
            System.out.println("JWT claims string is empty");
        }

        return false;
    }

    /* ================= OPTIONAL HELPERS ================= */

    public boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }
}
