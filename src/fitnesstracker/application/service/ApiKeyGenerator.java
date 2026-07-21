package fitnesstracker.application.service;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.HexFormat;

@Service
public class ApiKeyGenerator {

    private final SecureRandom RANDOM = new SecureRandom();

    public String generate(int length) {
        byte[] bytes = new byte[length / 2];
        RANDOM.nextBytes(bytes);
        return HexFormat.of().formatHex(bytes);
    }
}
