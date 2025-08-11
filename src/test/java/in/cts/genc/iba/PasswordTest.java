package in.cts.genc.iba;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootTest
public class PasswordTest {
    
    @Test
    public void generatePasswordHash() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "password";
        String hash = encoder.encode(password);
        System.out.println("===========================================");
        System.out.println("Password: " + password);
        System.out.println("Generated Hash: " + hash);
        System.out.println("===========================================");
        
        // Test with the hash from sample_data.sql
        String sampleHash = "$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.";
        System.out.println("Sample hash verification: " + encoder.matches(password, sampleHash));
        System.out.println("New hash verification: " + encoder.matches(password, hash));
        System.out.println("===========================================");
    }
}
