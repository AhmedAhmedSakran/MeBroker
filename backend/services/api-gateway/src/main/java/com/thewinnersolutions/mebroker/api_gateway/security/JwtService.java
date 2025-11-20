package com.thewinnersolutions.mebroker.api_gateway.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    // JWTVerifier يتم تهيئته مرة واحدة عند إنشاء الـ Bean
    private final JWTVerifier verifier;

    /**
     * يقوم بتهيئة الخدمة باستخدام المفتاح السري والمُصدر (Issuer) من ملفات
     * الإعدادات.
     * 
     * @param secret المفتاح السري المستخدم للتوقيع (jwt.secret).
     * @param issuer اسم المُصدر للرمز (jwt.issuer).
     */
    public JwtService(@Value("${jwt.secret}") String secret,
            @Value("${jwt.issuer}") String issuer) {

        // بناء الـ Algorithm باستخدام المفتاح السري كـ HMAC256
        // هذا هو الجزء الذي كان يفشل في الاختبارات لعدم وجود المفتاح
        Algorithm algorithm = Algorithm.HMAC256(secret.getBytes());

        this.verifier = JWT.require(algorithm)
                .withIssuer(issuer)
                .build();
    }

    /**
     * يقوم بالتحقق من صحة الرمز المميز (Token) وإرجاع الـ DecodedJWT.
     * 
     * @param token الرمز المميز (JWT) المراد التحقق منه.
     * @return كائن DecodedJWT يحتوي على البيانات المشفرة.
     * @throws JWTVerificationException إذا كان الرمز غير صالح أو منتهي الصلاحية.
     */
    public DecodedJWT validateToken(String token) throws JWTVerificationException {
        return verifier.verify(token);
    }
}
