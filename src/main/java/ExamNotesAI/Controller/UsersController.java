package ExamNotesAI.Controller;

import ExamNotesAI.DTO.EmailRequest;
import ExamNotesAI.DTO.VerifyOtpRequest;
import ExamNotesAI.Response.AIResponse;
import ExamNotesAI.Service.NotifyService;
import ExamNotesAI.Service.UserSevice;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UsersController {

    private final UserSevice  userSevice;
    private final NotifyService notifyService;

    @PostMapping("/auth/login")
    public ResponseEntity<AIResponse> getAuth(@RequestBody VerifyOtpRequest request ,
                                              HttpServletResponse response){
        try{
            String token  = userSevice.validateOTP(request.getEmail(),
                    request.getCode());

            if(token == null){
                throw new Exception("Invalid OTP");
            }

            Cookie cookie = new Cookie("token",token);
            cookie.setHttpOnly(true);
            cookie.setPath("/");
            cookie.setMaxAge(7*24*60*60);
            cookie.setSecure(false);
            response.addCookie(cookie);

            return ResponseEntity.ok(new AIResponse("logged in successfully", null));
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new  AIResponse("Invalid OTP", null));

        }
    }

    @GetMapping("/profile")
    public ResponseEntity<AIResponse> getProfile(HttpServletRequest request){

        String email = (String) request.getAttribute("email");

        if(email == null){
            return new ResponseEntity<>(new AIResponse("Invalid email", null),
                    HttpStatus.UNAUTHORIZED);
        }
        return ResponseEntity.ok(new AIResponse("logged in successfully", null));
    }


    @GetMapping("/logout")
    public ResponseEntity<?> logout(){
        ResponseCookie cookie = ResponseCookie.from("token","")
                .httpOnly(true)
                .path("/")
                .maxAge(0)
                .secure(false)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Logged out");
    }


    @PostMapping("/otp/sender")
    public ResponseEntity<AIResponse> otpService(@RequestBody EmailRequest request){
        try{
            notifyService.send(request.getEmail());
            return ResponseEntity.ok(new AIResponse("otp sent", null));
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return ResponseEntity.ok(new AIResponse("Mail failed", null));
        }
    }
}
