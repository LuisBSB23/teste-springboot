package br.edu.listatarefas.service;

import br.edu.listatarefas.dto.ResumoTarefasDTO;
import br.edu.listatarefas.model.Tarefa;
import br.edu.listatarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    public Tarefa salvar(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    public List<Tarefa> listarTodas() {
        return repository.findAll();
    }

    public Optional<Tarefa> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Tarefa atualizar(Long id, Tarefa tarefaAtualizada) {
        return repository.findById(id).map(tarefa -> {
            tarefa.setDescricao(tarefaAtualizada.getDescricao());
            tarefa.setConcluida(tarefaAtualizada.isConcluida());
            return repository.save(tarefa);
        }).orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public ResumoTarefasDTO obterResumo() {
        long total = repository.count();
        long concluidas = repository.countByConcluidaTrue();
        return new ResumoTarefasDTO(total, concluidas);
    }
}