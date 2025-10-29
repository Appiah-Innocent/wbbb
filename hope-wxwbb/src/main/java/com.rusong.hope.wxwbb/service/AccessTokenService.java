package com.example.wechat.service;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.Duration;
import java.util.Map;

@Service
public class AccessTokenService {

    @Value("${wechat.appid}")
    private String appId;

    @Value("${wechat.secret}")
    private String appSecret;

    private final RestTemplate restTemplate = new RestTemplate();
    private final Cache<String, String> tokenCache = Caffeine.newBuilder()
            .expireAfterWrite(Duration.ofMinutes(100)) // 1h40m
            .build();

    public String getAccessToken() {
        String cachedToken = tokenCache.getIfPresent("access_token");
        if (cachedToken != null) {
            return cachedToken;
        }

        String url = String.format(
                "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=%s&secret=%s",
                appId, appSecret);

        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        if (response != null && response.get("access_token") != null) {
            String token = (String) response.get("access_token");
            tokenCache.put("access_token", token);
            return token;
        } else {
            throw new RuntimeException("Failed to get access token: " + response);
        }
    }
}
