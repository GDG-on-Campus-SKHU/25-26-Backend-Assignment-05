package com.gdg.oauthgoogleloginexample.service;

import com.gdg.oauthgoogleloginexample.domain.Role;
import com.gdg.oauthgoogleloginexample.domain.User;
import com.gdg.oauthgoogleloginexample.dto.TokenDto;
import com.gdg.oauthgoogleloginexample.dto.userDto.UserInfoResponseDto;
import com.gdg.oauthgoogleloginexample.exception.CustomErrorCode;
import com.gdg.oauthgoogleloginexample.exception.CustomException;
import com.gdg.oauthgoogleloginexample.jwt.TokenProvider;
import com.gdg.oauthgoogleloginexample.repository.UserRepository;
import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.security.Principal;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final String GOOGLE_TOKEN_URL = "https://oauth2.googleapis.com/token";
    @Value("${google.client-id}")
    private String googleClientId;
    @Value("${google.client-secret}")
    private String googleClientSecret;
    private final String GOOGLE_REDIRECT_URI = "http://localhost:8080/api/oauth2/callback/google";

    private final UserRepository userRepository;
    private final TokenProvider tokenProvider;

    public String getGoogleAccessToken(String code) {
        RestTemplate restTemplate = new RestTemplate();
        Map<String, String> params = Map.of(
                "code", code,
                "scope", "https://www.googleapis.com/auth/userinfo.profile https://www.googleapis.com/auth/userinfo.email",
                "client_id", googleClientId,
                "client_secret", googleClientSecret,
                "redirect_uri", GOOGLE_REDIRECT_URI,
                "grant_type", "authorization_code"
        );

        ResponseEntity<String> responseEntity = restTemplate.postForEntity(GOOGLE_TOKEN_URL, params, String.class);

        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            String json = responseEntity.getBody();
            Gson gson = new Gson();

            return gson.fromJson(json, TokenDto.class).getAccessToken();
        }

        throw new CustomException(CustomErrorCode.GOOGLE_ACCESS_TOKEN_FETCH_FAILED);
    }

    public TokenDto loginOrSignUp(String googleAccessToken) {
        UserInfoResponseDto userInfoResponseDto = getUserInfo(googleAccessToken);

        if (!userInfoResponseDto.getVerifiedEmail()) {
            throw new CustomException(CustomErrorCode.EMAIL_NOT_AUTHORIZED);
        }

        User user = userRepository.findByEmail(userInfoResponseDto.getEmail()).orElseGet(() ->
                userRepository.save(User.builder()
                        .email(userInfoResponseDto.getEmail())
                        .name(userInfoResponseDto.getName())
                        .pictureUrl(userInfoResponseDto.getPictureUrl())
                        .role(Role.ROLE_ADMIN)
                        .build())
        );

        return tokenProvider.createToken(user);
    }

    public UserInfoResponseDto getUserInfo(String accessToken) {
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://www.googleapis.com/oauth2/v2/userinfo?access_token=" + accessToken;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        RequestEntity<Void> requestEntity = new RequestEntity<>(headers, HttpMethod.GET, URI.create(url));
        ResponseEntity<String> responseEntity = restTemplate.exchange(requestEntity, String.class);

        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            String json = responseEntity.getBody();
            Gson gson = new Gson();
            return gson.fromJson(json, UserInfoResponseDto.class);
        }

        throw new CustomException(CustomErrorCode.GOOGLE_USER_INFO_FETCH_FAILED);
    }

    public User getUser(Principal principal) {
        Long id = Long.parseLong(principal.getName());

        return userRepository.findById(id)
                .orElseThrow(() -> new CustomException(CustomErrorCode.USER_NOT_FOUND));
    }
}
