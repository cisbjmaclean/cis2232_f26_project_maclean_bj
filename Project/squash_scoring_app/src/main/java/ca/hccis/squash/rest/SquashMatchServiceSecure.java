package ca.hccis.squash.rest;

import ca.hccis.squash.jpa.entity.SquashMatch;
import ca.hccis.squash.repositories.SquashMatchRepository;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/apisecure/squashmatches/v1")
public class SquashMatchServiceSecure {

    private final SquashMatchRepository repo;

    @Autowired
    public SquashMatchServiceSecure(SquashMatchRepository repo) {
        this.repo = repo;
    }

    @Operation(summary = "Secured Service to get all the squash matches")
    @GetMapping("/")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<List<SquashMatch>> getAll() {

        Iterable<SquashMatch> squashMatchesIterable = repo.findAll();
        List<SquashMatch> squashMatches = new ArrayList<>();
        squashMatchesIterable.forEach(squashMatches::add);

        if (squashMatches == null || squashMatches.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(squashMatches);
    }




    @GetMapping("/user-profile")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public Map<String, Object> getUserProfile(@AuthenticationPrincipal Jwt jwt) {
        // Pull standard user traits out of the verified claims payload
        String googleId = jwt.getSubject();
        String email = jwt.getClaimAsString("email");
        String name = jwt.getClaimAsString("name");
        String picture = jwt.getClaimAsString("picture");

        return Map.of(
                "status", "Authenticated via Google!",
                "googleId", googleId,
                "email", email,
                "name", name,
                "avatar", picture
        );
    }
}
