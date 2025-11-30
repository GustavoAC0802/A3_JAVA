package com.autobots.automanager.dto;

import java.util.Date;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CredencialDto {

    private Long id;
    private String tipo;
    private String nomeUsuario;
    private String senha;
    private Date criacao;
    private Date ultimoAcesso;
    private boolean inativo;

    // Construtor usado pelo GET
    public CredencialDto(Long id, Date criacao, Date ultimoAcesso, boolean inativo) {
        this.id = id;
        this.criacao = criacao;
        this.ultimoAcesso = ultimoAcesso;
        this.inativo = inativo;
    }

    // Construtor vazio obrigatório para o Spring
    public CredencialDto() {}
}
