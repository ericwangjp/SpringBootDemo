package com.example.SpringBootDemo.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    // 密钥：HS256 算法要求密钥足够长(≥256bit)。学习期先写死一个长串；
    // 生产环境必须放配置文件、且保密，不能硬编码 plaintext。
    private final SecretKey key =
            Keys.hmacShaKeyFor("my-secret-key-which-is-long-enough-123456".getBytes());

    // 过期时间：1 小时（毫秒）
    private final long EXPIRE_MS = 3600_000L;

    // 生成 token：传入用户名和用户id，返回一段字符串
    public String generateToken(String username, Long userId) {
        return Jwts.builder()                // 起一个 builder
                .subject(username)           // payload 里放 sub=用户名
                .claim("uid", userId)        // 额外存 userId，稳定不变
                .issuedAt(new Date())        // 签发时间=现在
                .expiration(new Date(System.currentTimeMillis() + EXPIRE_MS)) // 过期时间
                .signWith(key)               // 用密钥签名（生成第三段 signature）
                .compact();                  // 拼成 "xxx.yyy.zzz" 字符串
    }

    // 验证 token 并取出用户名：token 合法返回用户名，非法/过期会抛异常
    public String parseUsername(String token) {
        return Jwts.parser()                // 起一个解析器
                .verifyWith(key)            // 用同一个密钥验签
                .build()
                .parseSignedClaims(token)   // 验签+解析
                .getPayload()               // 取 payload
                .getSubject();              // 取 sub（我们存的 username）
    }

    // 取出 userId
    public Long parseUserId(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("uid", Long.class);
    }
}
