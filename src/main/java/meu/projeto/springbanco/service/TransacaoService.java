package meu.projeto.springbanco.service;

import meu.projeto.springbanco.dto.TransacaoDTO;
import meu.projeto.springbanco.model.Despesa;
import meu.projeto.springbanco.model.Receita;
import meu.projeto.springbanco.model.Transacao;
import meu.projeto.springbanco.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository repository;


    public List<TransacaoDTO> listarTodas() {
        return repository.findAll().stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }


    public TransacaoDTO buscarPorId(Long id) {
        Transacao transacao = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transação com ID " + id + " não encontrada."));
        return converterParaDTO(transacao);
    }


    public TransacaoDTO salvar(TransacaoDTO dto) {
        Transacao transacao = converterParaEntidade(dto);
        Transacao salva = repository.save(transacao);
        return converterParaDTO(salva);
    }


    public TransacaoDTO atualizar(Long id, TransacaoDTO dto) {
        Transacao existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transação com ID " + id + " não encontrada para atualização."));

        existente.setDescricao(dto.getDescricao());
        existente.setValor(dto.getValor());
        existente.setData(dto.getData());

        Transacao atualizada = repository.save(existente);
        return converterParaDTO(atualizada);
    }


    public void excluir(Long id) {
        Transacao existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transação com ID " + id + " não encontrada para exclusão."));
        repository.delete(existente);
    }


    private TransacaoDTO converterParaDTO(Transacao t) {
        String tipo = (t instanceof Receita) ? "RECEITA" : "DESPESA";
        return new TransacaoDTO(t.getId(), t.getDescricao(), t.getValor(), t.getData(), tipo);
    }


    private Transacao converterParaEntidade(TransacaoDTO dto) {
        if (dto.getTipo() != null && dto.getTipo().equalsIgnoreCase("RECEITA")) {
            return new Receita(dto.getDescricao(), dto.getValor(), dto.getData());
        } else {
            return new Despesa(dto.getDescricao(), dto.getValor(), dto.getData());
        }
    }
}