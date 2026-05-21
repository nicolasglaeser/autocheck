/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.autocheck.repository;

import br.com.autocheck.domain.Veiculo;
import java.util.ArrayList;
import java.util.List;

public class VeiculoRepository implements CrudRepository<Veiculo, Long> {
    private static final List<Veiculo> bancoDados = new ArrayList<>();
    private static long geradorId = 1;

    @Override
    public void salvar(Veiculo veiculo) {
        veiculo.setId(geradorId++);
        bancoDados.add(veiculo);
    }

    @Override
    public void atualizar(Veiculo veiculo) {
        Veiculo existente = buscarPorId(veiculo.getId());
        if (existente != null) {
            existente.setPlaca(veiculo.getPlaca());
            existente.setMarca(veiculo.getMarca());
            existente.setModelo(veiculo.getModelo());
            existente.setProprietario(veiculo.getProprietario());
        }
    }

    @Override
    public void deletar(Long id) {
        bancoDados.removeIf(v -> v.getId().equals(id));
    }

    @Override
    public List<Veiculo> listarTodos() {
        return new ArrayList<>(bancoDados);
    }

    @Override
    public Veiculo buscarPorId(Long id) {
        return bancoDados.stream().filter(v -> v.getId().equals(id)).findFirst().orElse(null);
    }

    public Veiculo buscarPorPlaca(String placa) {
        return bancoDados.stream().filter(v -> v.getPlaca().equalsIgnoreCase(placa)).findFirst().orElse(null);
    }
}
