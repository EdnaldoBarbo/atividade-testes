package com.exemplo.repository;

import com.exemplo.domain.Usuario;

public interface UsuarioRepository {
    void salvar(Usuario usuario);
    void deletarPorCpf(String cpf);
    boolean existePorEmail(String email);
    boolean existePorCpf(String cpf);
    Usuario buscarPorCpf(String cpf);
}