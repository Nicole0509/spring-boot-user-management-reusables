package org.example.usermanagementreusables.Services;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {
    private final String secretKey = "Z2CUX889AL8BeQGjd08rej+H2qfEuLTJg4VvBfRogN8=Y/zX3ZRVCdoSsnmLgSte8t0hUs9ikuBE3+ZKWkuKopY=";

    public String generateToken(String email) {
        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() * 60 * 60 * 60))
                .and()
                .signWith(getKey())
                .compact();
    }

    private Key getKey() {
        byte[] key = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(key);
//        return new SecretKeySpec(secretKey.getBytes(), 0, secretKey.getBytes().length, "AES");
    }
}
