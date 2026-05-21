/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.autocheck.repository;

import br.com.autocheck.domain.OrdemServico;
import java.util.ArrayList;
import java.util.List;

public class OrdemServicoRepositor implements CrudRepository<OrdemServico, Long> {
    private static final List<OrdemServico> bancoDados = new ArrayList<>();
    private static long geradorId = 1;

    @Override
    public void salvar(OrdemServico os) {
        os.setId(geradorId++);
        bancoDados.add(os);
    }

    @Override
    public void atualizar(OrdemServico os) {
        OrdemServico existente = buscarPorId(os.getId());
        if (existente != null) {
            existente.setDescricaoProblema(os.getDescricaoProblema());
            existente.setValorTotal(os.getValorTotal());
            existente.setStatus(os.getStatus());
        }
    }

    @Override
    public void deletar(Long id) {
        bancoDados.removeIf(os -> os.getId().equals(id));
    }

    @Override
    public List<OrdemServico> listarTodos() {
        return new ArrayList<>(bancoDados);
    }

    @Override
    public OrdemServico buscarPorId(Long id) {
        return bancoDados.stream().filter(os -> os.getId().equals(id)).findFirst().orElse(null);
    }
}
