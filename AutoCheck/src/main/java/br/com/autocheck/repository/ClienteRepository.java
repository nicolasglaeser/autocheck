/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.autocheck.repository;

import br.com.autocheck.domain.Cliente;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository implements CrudRepository<Cliente, Long> {
    private static final List<Cliente> bancoDados = new ArrayList<>();
    private static long geradorId = 1;

    @Override
    public void salvar(Cliente cliente) {
        cliente.setId(geradorId++);
        bancoDados.add(cliente);
    }

    @Override
    public void atualizar(Cliente cliente) {
        Cliente existente = buscarPorId(cliente.getId());
        if (existente != null) {
            existente.setNome(cliente.getNome());
            existente.setCpf(cliente.getCpf());
            existente.setTelefone(cliente.getTelefone());
        }
    }

    @Override
    public void deletar(Long id) {
        bancoDados.removeIf(c -> c.getId().equals(id));
    }

    @Override
    public ArrayList<Cliente> listarTodos() {
        return new ArrayList<>(bancoDados);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return bancoDados.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }
    
    public Cliente buscarPorCpf(String cpf) {
        return bancoDados.stream().filter(c -> c.getCpf().equals(cpf)).findFirst().orElse(null);
    }
}
