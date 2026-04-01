package com.dormrepairing;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    @Test
    public void JwtTestGenerate(){
        Map<String,Object> dataMap = new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");

        String jwt=Jwts.builder().signWith(SignatureAlgorithm.HS256,"a1b2c3d4e5f67890abcdef1234567890a1b2c3d4e5f67890 ")
                .addClaims(dataMap).
                setExpiration(new Date((System.currentTimeMillis()+3600*1000)))
                .compact();
        System.out.println(jwt);


    }
}
