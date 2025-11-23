package com.gdg.oauthgoogleloginexample.dto.userDto;

import com.gdg.oauthgoogleloginexample.domain.Role;
import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class UserInfoResponseDto {

    private String id;
    private String email;

    @SerializedName("verified_email")
    private Boolean verifiedEmail;

    private String name;

    @SerializedName("given_name")
    private String givenName;

    @SerializedName("family_name")
    private String familyName;

    private Role role;

    @SerializedName("picture")
    private String pictureUrl;

    private String locale;
}
