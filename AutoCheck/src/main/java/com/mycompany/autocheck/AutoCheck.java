/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.autocheck;

import br.com.autocheck.domain.*;
import br.com.autocheck.service.OficinaService;
import br.com.autocheck.service.NegocioException;

public class AutoCheck {
    public static void main(String[] args) {
        OficinaService oficina = new OficinaService();

        System.out.println("==================================================");
        System.out.println("      SISTEMA AUTOCHECK - OFICINA MECÂNICA        ");
        System.out.println("==================================================\n");

        try {
        
            System.out.println("[Caso de Uso 1] Cadastrando Clientes...");
            Cliente c1 = new Cliente(null, "Carlos Silva", "12345678901", "11999998888");
            Cliente c2 = new Cliente(null, "Mariana Costa", "98765432100", "11977776666");
            oficina.cadastrarCliente(c1);
            oficina.cadastrarCliente(c2);
            System.out.println("✓ Clientes cadastrados com sucesso!");

        
            System.out.println("\nTentando cadastrar cliente com CPF duplicado para teste de validação...");
            Cliente cDuplicado = new Cliente(null, "Invasor", "12345678901", "11000000000");
            oficina.cadastrarCliente(cDuplicado);

        } catch (NegocioException e) {
            System.out.println("🛑 Validação do Service funcionou: " + e.getMessage());
        }

        System.out.println("\n--------------------------------------------------");

        try {
            // 2. Executando Caso de Uso 2: Registrar Veículos
            System.out.println("[Caso de Uso 2] Registrando Veículos...");
            
            // Buscando o cliente criado (id 1 que foi gerado no repositório)
            Cliente dono = oficina.listarClientes().get(0); 
            
            Veiculo v1 = new Veiculo(null, "ABC3D12", "Chevrolet", "Onix", dono);
            oficina.registrarVeiculo(v1);
            System.out.println("✓ Veículo " + v1.getModelo() + " [" + v1.getPlaca() + "] vinculado ao cliente " + dono.getNome());

        } catch (NegocioException e) {
            System.out.println("🛑 Erro no registro do veículo: " + e.getMessage());
        }

        System.out.println("\n--------------------------------------------------");

        try {
            // 3. Executando Caso de Uso 3: Abrir Ordem de Serviço
            System.out.println("[Caso de Uso 3] Abrindo nova Ordem de Serviço...");
            
            Veiculo veiculoCadastrado = oficina.listarVeiculos().get(0);
            oficina.abrirOrdemServico(veiculoCadastrado.getId(), "Barulho persistente na suspensão dianteira ao passar por lombadas.");
            
            System.out.println("✓ Ordem de Serviço registrada com sucesso no AutoCheck!");

        } catch (NegocioException e) {
            System.out.println("🛑 Erro na abertura da O.S.: " + e.getMessage());
        }

        System.out.println("\n==================================================");
        System.out.println("          RELATÓRIO DA BANCA GERAL                ");
        System.out.println("==================================================");
        
        System.out.println("\nClientes Cadastrados no Sistema:");
        for (Cliente c : oficina.listarClientes()) {
            System.out.println("ID: " + c.getId() + " | Nome: " + c.getNome() + " | CPF: " + c.getCpf());
        }

        System.out.println("\nOrdens de Serviço Abertas:");
        for (OrdemServico os : oficina.listarOrdensServico()) {
            System.out.println("O.S. ID: " + os.getId() + 
                               " | Veículo: " + os.getVeiculo().getModelo() + 
                               " (" + os.getVeiculo().getPlaca() + ")" +
                               " | Problema: " + os.getDescricaoProblema() + 
                               " | Status: " + os.getStatus());
        }
        System.out.println("\n==================================================");
    }
}
