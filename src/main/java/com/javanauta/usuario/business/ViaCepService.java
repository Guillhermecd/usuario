package com.javanauta.usuario.business;

import com.javanauta.usuario.infrasctructure.clients.ViaCepClient;
import com.javanauta.usuario.infrasctructure.clients.ViaCepDTO;
import com.javanauta.usuario.infrasctructure.exceptions.IllegalArgumentException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ViaCepService {
    private final ViaCepClient client;

    public ViaCepDTO buscarDadosEndereco(String cep) {
            return client.buscarDadosDeEndereco(processarCep(cep));
    }

    private String processarCep(String cep) {
        String cepFormatado = cep.replace(" ", "").replace("-", "");

        if (!cepFormatado.matches("\\d+") || !Objects.equals(cepFormatado.length(), 8)) {
            throw new IllegalArgumentException("O cep contém caracteres invalidos");
        }
        return cepFormatado;

    }
}
