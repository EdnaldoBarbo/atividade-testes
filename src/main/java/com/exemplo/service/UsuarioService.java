package com.exemplo.service;

import com.exemplo.domain.Usuario;
import com.exemplo.repository.UsuarioRepository;

public class UsuarioService {

    private UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (usuario.getEndereco() == null || usuario.getEndereco().isEmpty()) {
            throw new IllegalArgumentException("Endereço não pode ser vazio");
        }
        if (usuario.getSenha() == null || usuario.getSenha().length() < 8) {
            throw new IllegalArgumentException("Senha deve ter no mínimo 8 caracteres");
        }
        if (usuario.getCpf() == null || usuario.getCpf().length() != 11) {
            throw new IllegalArgumentException("CPF deve ter exatamente 11 dígitos");
        }
        if (repository.existePorEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        if (repository.existePorCpf(usuario.getCpf())) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }
        repository.salvar(usuario);
    }

    public void deletarUsuario(String cpf) {
        if (!repository.existePorCpf(cpf)) {
            throw new IllegalArgumentException("Usuário não encontrado para deleção");
        }
        repository.deletarPorCpf(cpf);
    }
}