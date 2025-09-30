package br.com.hackathon.notificationservice.adapters.out.directory;

import br.com.hackathon.notificationservice.application.port.out.UserDirectory;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class StaticUserDirectory implements UserDirectory {

    private static final Map<String, String> PHONES = Map.of(
            "12345678900", "+5511999990000",
            "11122233344", "+5511888883344"
    );
    private static final Map<String, String> TOKENS = Map.of(
            "12345678900", "device-token-123",
            "11122233344", "device-token-11122233344"
    );

    @Override
    public String findPhoneByCpf(String cpf) {
        return PHONES.get(cpf);
    }

    @Override
    public String findPushTokenByCpf(String cpf) {
        return TOKENS.get(cpf);
    }
}
