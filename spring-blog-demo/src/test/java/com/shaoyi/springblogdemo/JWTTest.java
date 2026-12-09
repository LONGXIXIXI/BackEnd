package com.shaoyi.springblogdemo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;
import org.springframework.boot.test.context.SpringBootTest;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest
public class JWTTest {
    //过期时常 24小时
    private long Expiration = 24 * 60 * 60 * 1000;
    //密钥
    private String secretString = "TcDfW/zooP/hiUodILaBsi7xRnpmZDDan7uv+6ogmcs=";
    //生成安全密钥
    private Key key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretString));

    //生成令牌
    @Test
    public void genJwt(){
        Map<String,Object> claim = new HashMap<>();
        claim.put("id",1);
        claim.put("username","zhangsan");
        String jwt = Jwts.builder()
                .setClaims(claim)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + Expiration))
                .signWith(key)
                .compact();
        System.out.println(jwt);

    }

    @Test
    public void genKey(){
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String secretString = Encoders.BASE64.encode(key.getEncoded());
        System.out.println(secretString);
    }

    //校验令牌
    @Test
    public void parseJWT(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJ6aGFuZ3NhbiIsImlhdCI6MTc5NjUyNjE4MSwiZXhwIjoxNzk2NjEyNTgxfQ._OonLCj3tD_B8uzLu0cxyCrJYxW1za6ZxL4GfrqcSHk";

        // 创建解析器，设置签名密钥
        JwtParserBuilder jwtParserBuilder = Jwts.parserBuilder().setSigningKey(key);

        //解析token
        Claims claims = jwtParserBuilder.build().parseClaimsJws(token).getBody();

        System.out.println(claims);
    }

}
