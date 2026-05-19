//package folders.layers.controllers;
//
//import folders.Dtos.AuthDto.JwtResponse;
//import folders.Dtos.AuthDto.LoginRequest;
//import folders.layers.services.JwtService;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api-v1/auth")
//@RequiredArgsConstructor
//public class AuthController {
//
//    private final AuthenticationManager authenticationManager;
//    private final JwtService jwtService;
//
//    @PostMapping("/login")
//    public ResponseEntity<JwtResponse> login(@RequestBody @Valid LoginRequest loginRequest) {
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        loginRequest.getUsername(),
//                        loginRequest.getPassword()
//                )
//        );
//
//        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//        String token = jwtService.generateToken(userDetails);
//
//        return ResponseEntity.ok(new JwtResponse(
//                token,
//                "Bearer",
//                userDetails.getUsername(),
//                jwtService.getJwtExpirationMs()
//        ));
//    }
//}
