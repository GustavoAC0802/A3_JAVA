
package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autobots.automanager.entidades.Credencial;
import com.autobots.automanager.dto.CredencialDto;
import com.autobots.automanager.repositorios.RepositorioCredencial;
import com.autobots.automanager.modelos.CredencialSelecionador;
import com.autobots.automanager.modelos.AdicionadorLinkCredencial;

@RestController
@RequestMapping("/credencial")
public class CredencialControle {

    @Autowired
    private RepositorioCredencial repositorio;

    @Autowired
    private CredencialSelecionador selecionador;

    @Autowired
    private AdicionadorLinkCredencial adicionadorLink;

    // ---------------------- GET por ID ----------------------
    @GetMapping("/{id}")
    public ResponseEntity<Credencial> obterCredencial(@PathVariable long id) {
        List<Credencial> credenciais = repositorio.findAll();
        Credencial credencial = selecionador.selecionar(credenciais, id);

        if (credencial == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        adicionadorLink.adicionarLink(credencial);
        return new ResponseEntity<>(credencial, HttpStatus.OK);
    }

    // ---------------------- LISTAR TODAS ----------------------
    @GetMapping("/credenciais")
    public ResponseEntity<List<CredencialDto>> obterCredenciais() {
        List<Credencial> credenciais = repositorio.findAll();

        if (credenciais.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        List<CredencialDto> dtos = credenciais.stream()
                .map(c -> new CredencialDto(
                        c.getId(),
                        c.getCriacao(),
                        c.getUltimoAcesso(),
                        c.isInativo()))
                .collect(Collectors.toList());

        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    // ---------------------- CADASTRAR ----------------------
    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastrarCredencial(@RequestBody CredencialDto dto) {
        try {
            Credencial credencial = selecionador.selecionar(dto);

            repositorio.save(credencial);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Credencial cadastrada com sucesso");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro ao criar credencial: " + e.getMessage());
        }
    }

    // ---------------------- ATUALIZAR ----------------------
    @PutMapping("/atualizar")
    public ResponseEntity<?> atualizarCredencial(@RequestBody Credencial atualizacao) {
        if (atualizacao.getId() == null) {
            return new ResponseEntity<>("ID não fornecido", HttpStatus.BAD_REQUEST);
        }

        Credencial existente = repositorio.findById(atualizacao.getId()).orElse(null);

        if (existente == null) {
            return new ResponseEntity<>("Credencial não encontrada", HttpStatus.NOT_FOUND);
        }

        repositorio.save(atualizacao);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // ---------------------- EXCLUIR ----------------------
    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<?> excluirCredencial(@PathVariable long id) {
        Credencial credencial = repositorio.findById(id).orElse(null);

        if (credencial == null) {
            return new ResponseEntity<>("Credencial não encontrada", HttpStatus.NOT_FOUND);
        }

        repositorio.delete(credencial);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
