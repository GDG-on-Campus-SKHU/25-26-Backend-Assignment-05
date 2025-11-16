package gdg.metrogame.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class UserInfoDto {

    private String id;
    private String email;

    @SerializedName("verified_email")
    private Boolean verifiedEmail;

    private String name;

    @SerializedName("given_name")
    private String givenName;

    @SerializedName("family_name")
    private String familyName;

    @SerializedName("picture")
    private String pictureUrl; // 프사 Url

    private String locale; // 얘는 뭐지
}
