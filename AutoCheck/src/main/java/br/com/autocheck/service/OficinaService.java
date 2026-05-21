/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.autocheck.service;

import br.com.autocheck.domain.*;
import br.com.autocheck.repository.*;
import java.util.List;

public class OficinaService {
    private final ClienteRepository clienteRepo = new ClienteRepository();
    private final VeiculoRepository veiculoRepo = new VeiculoRepository();
    private final OrdemServicoRepositor osRepo = new OrdemServicoRepositor();

    // ==========================================
    // CASO DE USO 1: Cadastrar Cliente
    // ==========================================
    public void cadastrarCliente(Cliente cliente) {
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new NegocioException("O nome do cliente é obrigatório.");
        }
        if (cliente.getCpf() == null || cliente.getCpf().length() != 11) {
            throw new NegocioException("CPF inválido. Deve conter 11 dígitos.");
        }
        
        Cliente clienteExistente = clienteRepo.buscarPorCpf(cliente.getCpf());
        if (clienteExistente != null) {
            throw new NegocioException("Já existe um cliente cadastrado com este CPF.");
        }
        
        clienteRepo.salvar(cliente);
    }

    // ==========================================
    // CASO DE USO 2: Registrar Veículo
    // ==========================================
    public void registrarVeiculo(Veiculo veiculo) {
        if (veiculo.getPlaca() == null || veiculo.getPlaca().trim().isEmpty()) {
            throw new NegocioException("A placa do veículo é obrigatória.");
        }
        if (veiculo.getProprietario() == null || veiculo.getProprietario().getId() == null) {
            throw new NegocioException("O veículo deve ser vinculado a um cliente cadastrado.");
        }
        
        Veiculo veiculoExistente = veiculoRepo.buscarPorPlaca(veiculo.getPlaca());
        if (veiculoExistente != null) {
            throw new NegocioException("Esta placa já está registrada no sistema AutoCheck.");
        }

        veiculoRepo.salvar(veiculo);
    }

    // ==========================================
    // CASO DE USO 3: Abrir Ordem de Serviço
    // ==========================================
    public void abrirOrdemServico(Long veiculoId, String descricao) {
        Veiculo veiculo = veiculoRepo.buscarPorId(veiculoId);
        if (veiculo == null) {
            throw new NegocioException("Veículo não encontrado para abertura de O.S.");
        }
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new NegocioException("A descrição do problema do veículo é obrigatória.");
        }

        OrdemServico novaOS = new OrdemServico();
        novaOS.setVeiculo(veiculo);
        novaOS.setDescricaoProblema(descricao);
        novaOS.setValorTotal(0.0); // Começa zerada antes do diagnóstico do mecânico
        novaOS.setStatus(StatusOS.ABERTA);

        osRepo.salvar(novaOS);
    }

    // Métodos auxiliares de listagem exigidos pelo escopo para alimentar a Main
    public List<Cliente> listarClientes() { return clienteRepo.listarTodos(); }
    public List<Veiculo> listarVeiculos() { return veiculoRepo.listarTodos(); }
    public List<OrdemServico> listarOrdensServico() { return osRepo.listarTodos(); }
}
