package controller;

import dao.ProjetoDao;
import java.util.List;
import model.Projeto;

public class ProjetoController {

    private ProjetoDao dao = new ProjetoDao();

    public void salvar(Projeto projeto) {
        dao.salvar(projeto);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public List<Projeto> listar() {
        return dao.listar();
    }

    public boolean possuiTarefas(int idProjeto) {
        return dao.possuiTarefas(idProjeto);
    }

}