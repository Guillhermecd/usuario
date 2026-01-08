package com.javanauta.usuario.infrasctructure.clients;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ViaCepDTO {
    public String cep;
    public String logradouro;
    public String complemento;
    public String bairro;
    public String localidade;
    public String unidade;
    public String uf;
    public String ibge;
    public String gia;
    public String estado;
    public String regiao;
    public String siafi;
    public String ddd;
}
