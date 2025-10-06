package jway.service.pointage.features.authentication.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String login;
    private Boolean admin;
    private Boolean finance;
    private Boolean enabled;
    private Long serviceId;
    private Long entrepotId;
    private String keyCode;
    private String pin;
    private String token;
    private Long roleId;
    private String roleName;
    private Long societeId;
    private String societeNom;
    private List<Map<String, Object>> privileges;
}

