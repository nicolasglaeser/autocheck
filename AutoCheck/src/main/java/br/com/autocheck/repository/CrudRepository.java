/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.autocheck.repository;

import java.util.List;

public interface CrudRepository<T, ID> {
    void salvar(T entidade);
    void atualizar(T entidade);
    void deletar(ID id);
    T buscarPorId(ID id);
    List<T> listarTodos();
}