package ExamNotesAI.Security;

import ExamNotesAI.Model.Users;
import ExamNotesAI.Repository.UsersRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {
    private final JwtUtils jwtUtils;
    private final UsersRepository  usersRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException
    {

        OAuth2AuthenticationToken  token = (OAuth2AuthenticationToken) authentication;
        OAuth2User  Authuser = token.getPrincipal();

        String email = Authuser.getAttribute("email");

        Users user = usersRepository.findByEmail(email);
        if(user==null){
            user = new Users();
            user.setEmail(email);
            usersRepository.save(user);
        }
        String jwt = jwtUtils.generateToken(email,user.getId());

        Cookie cookie = new Cookie("token", jwt);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(7 * 24 * 60 * 60);

        // use true in production HTTPS
        cookie.setSecure(false);

        response.addCookie(cookie);

        response.sendRedirect("https://examnotes-ai-frontend.onrender.com/");

    }
}
