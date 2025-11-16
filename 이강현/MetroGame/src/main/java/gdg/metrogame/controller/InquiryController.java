package gdg.metrogame.controller;

import gdg.metrogame.domain.User;
import gdg.metrogame.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
public class InquiryController {

    private final AuthService authService;

    @GetMapping("/inquiry")
    public User inquiry(Principal principal) {
        return authService.inquiry(principal);
    }
}