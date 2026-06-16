package ExamNotesAI.Service;

import ExamNotesAI.Model.Users;
import ExamNotesAI.Repository.UsersRepository;
import ExamNotesAI.Security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserSevice {

    private final UsersRepository usersRepository;
    private final JwtUtils  jwtUtils;
    private final BCryptPasswordEncoder passwordEncoder;

    public String  validateOTP(String email, String otp) {
        try{
            System.out.println("email="+email+ " otp =" + otp );
           Users user = usersRepository.findByEmail(email);
           if(user==null){
               throw new Exception("User not found");
           }
           if(otp == null || user.getOTP()==null || user.getOtpSentAt()==null){
               throw new Exception("Invalid OTP");
           }
           boolean matches = passwordEncoder.matches(otp,user.getOTP());
           if(!matches){
               throw new Exception("Invalid OTP");
           }
           boolean lessThan10Minutes = Duration.between(LocalDateTime.now(),user.getOtpSentAt()).toMinutes() < 10;
           if(!lessThan10Minutes){
               throw new Exception("Invalid OTP");
           }
            // otp accepted
            System.out.println("otp is valid ");

            String token = jwtUtils.generateToken(email,user.getId());
            return token;


        }
        catch(Exception e){
            e.printStackTrace();
            throw new RuntimeException(e.getMessage());
        }
    }

}
