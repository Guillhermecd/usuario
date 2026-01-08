package com.javanauta.usuario.infrasctructure.clients;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "via-cep", url = "${viacep.url}")

public interface ViaCepClient {

    //buscar onde o findByEmail está buscando na API usuario
    @GetMapping("/ws/{cep}/json/")
    public ViaCepDTO buscarDadosDeEndereco(@PathVariable("cep") String cep);

}
