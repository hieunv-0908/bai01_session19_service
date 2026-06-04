package re.bai01_session19_service;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TokenServiceTest {

    @Test
    public void tokenLifetimeIs15Minutes() {
        TokenService svc = new TokenService();
        String token = svc.generateAccessToken("testUser");
        Date issued = svc.getIssuedAtFromToken(token);
        Date expiry = svc.getExpiryDateFromToken(token);
        long diffMinutes = TimeUnit.MILLISECONDS.toMinutes(expiry.getTime() - issued.getTime());
        assertEquals(15, diffMinutes);
    }
}

