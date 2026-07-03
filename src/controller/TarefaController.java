package controller;

import dao.TarefaDao;
import java.util.List;

import dao.TarefaDao;
import model.Tarefa;

public class TarefaController {

    private TarefaDao dao = new TarefaDao();

    public void salvar(Tarefa tarefa) {
        dao.salvar(tarefa);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public List<Tarefa> listar() {
        return dao.listar();
    }

    public boolean tituloExiste(String titulo, int projetoId) {
        return dao.tituloExiste(titulo, projetoId);
    }

}