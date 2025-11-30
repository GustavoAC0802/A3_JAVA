package com.autobots.automanager.modelos;

import org.springframework.stereotype.Component;

import com.autobots.automanager.dto.CredencialDto;
import com.autobots.automanager.entidades.Credencial;
import com.autobots.automanager.entidades.CredencialUsuarioSenha;

@Component
public class CredencialSelecionador {

    // Seleciona credencial a partir de um DTO (para POST e PUT)
    public Credencial selecionar(CredencialDto dto) {

        if (dto.getTipo() == null) {
            throw new RuntimeException("Campo 'tipo' é obrigatório no DTO");
        }

        switch (dto.getTipo().toLowerCase()) {

            case "usuariosenha":
            case "usuario-senha":
            case "credencialusuariosenha":
                CredencialUsuarioSenha c1 = new CredencialUsuarioSenha();
                c1.setNomeUsuario(dto.getNomeUsuario());
                c1.setSenha(dto.getSenha());
                c1.setCriacao(dto.getCriacao());
                c1.setUltimoAcesso(dto.getUltimoAcesso());
                c1.setInativo(dto.isInativo());
                return c1;

            default:
                throw new RuntimeException("Tipo de credencial inválido: " + dto.getTipo());
        }
    }

    // Seleciona por ID dentro de uma lista (para GET)
    public Credencial selecionar(Iterable<Credencial> credenciais, long id) {
        for (Credencial c : credenciais) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
}
