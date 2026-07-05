package meu.projeto.springbanco.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import meu.projeto.springbanco.dto.TransacaoDTO;
import meu.projeto.springbanco.service.TransacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transacoes")
@CrossOrigin(origins = "*")
public class TransacaoController {

    @Autowired
    private TransacaoService service;


    @GetMapping
    public ResponseEntity<List<TransacaoDTO>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }


    @GetMapping("/{id}")
    public ResponseEntity<TransacaoDTO> buscar(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping
    public ResponseEntity<TransacaoDTO> criar(@RequestBody TransacaoDTO dto) {
        TransacaoDTO novaTransacao = service.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaTransacao);
    }


    @PutMapping("/{id}")
    public ResponseEntity<TransacaoDTO> atualizar(@PathVariable Long id, @RequestBody TransacaoDTO dto) {
        try {
            TransacaoDTO atualizada = service.atualizar(id, dto);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /transacoes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            service.excluir(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}