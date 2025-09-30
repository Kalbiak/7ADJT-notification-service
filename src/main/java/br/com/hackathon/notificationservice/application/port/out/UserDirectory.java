package br.com.hackathon.notificationservice.application.port.out;

public interface UserDirectory {
    String findPhoneByCpf(String cpf);

    String findPushTokenByCpf(String cpf);
}
