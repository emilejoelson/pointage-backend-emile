package jway.service.pointage.features.authentication.services.implementation;

import jway.service.pointage.core.exception.AuthenticationException;
import jway.service.pointage.features.authentication.dto.request.LoginRequest;
import jway.service.pointage.features.authentication.dto.response.LoginResponse;
import jway.service.pointage.features.authentication.entities.Societe;
import jway.service.pointage.features.authentication.entities.User;
import jway.service.pointage.features.authentication.repository.UserRepo;
import jway.service.pointage.features.authentication.services.interfaces.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private JwtService jwtService;



    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        try {
            // 1. Authentifier avec email et password
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            // 2. Trouver l'utilisateur avec la societe
            User user = userRepository.findByEmailAndSocieteId(request.getEmail(), request.getSocieteId())
                    .orElseThrow(() -> new RuntimeException(
                            "Utilisateur non trouvé ou non autorisé pour cette société"
                    ));

            // 3. Vérifier l'accès à la société
            boolean hasAccessToSociete = user.getSocietes().stream()
                    .anyMatch(s -> s.getSocieteId().equals(request.getSocieteId()));

            if (!hasAccessToSociete) {
                throw new RuntimeException("L'utilisateur n'a pas accès à cette société");
            }

            // 4. Générer le TOKEN JWT
            String token = jwtService.generateToken(user, request.getSocieteId());


            // 6. Récupérer les infos de la société
            Societe societe = user.getSocietes().stream()
                    .filter(s -> s.getSocieteId().equals(request.getSocieteId()))
                    .findFirst()
                    .orElse(null);

            // 7. Logger l'authentification
            String action = String.format(
                    "Authentification depuis (%s) de : %s %s [Email : %s] [Societe : %s]",
                    request.getFrom() != null ? request.getFrom() : "Unknown",
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    societe != null ? societe.getSocieteNom() : "Unknown"
            );

            // 8. Construire la réponse avec le TOKEN
            return LoginResponse.builder()
                    .id(user.getId())
                    .email(user.getEmail())
                    .firstName(user.getFirstName())
                    .lastName(user.getLastName())
                    .login(user.getLogin())
                    .admin(user.getAdmin())
                    .finance(user.getFinance())
                    .enabled(user.getEnabled())
                    .serviceId(user.getServiceId())
                    .entrepotId(user.getEntrepotId())
                    .keyCode(user.getKeyCode())
                    .pin(user.getPin())
                    .token(token) // ★★★ LE TOKEN EST ICI ★★★

                    .societeId(societe != null ? societe.getSocieteId() : null)
                    .societeNom(societe != null ? societe.getSocieteNom() : null)

                    .build();

        } catch (AuthenticationException e) {
            throw new RuntimeException("Email ou mot de passe invalide");
        } catch (Exception e) {
            throw new RuntimeException("Échec de la connexion: " + e.getMessage());
        }
    }
}

