package com.exemplo.service;

import com.exemplo.domain.Usuario;
import com.exemplo.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @Test
    void deveCadastrarUsuarioComSucesso() {
        Usuario usuario = new Usuario("João", "joao@email.com", "12345678901", "Rua A", "senha123");
        when(repository.existePorEmail(anyString())).thenReturn(false);
        when(repository.existePorCpf(anyString())).thenReturn(false);

        service.cadastrarUsuario(usuario);

        verify(repository, times(1)).salvar(usuario);
    }

    @Test
    void deveDeletarUsuarioComSucesso() {
        String cpf = "12345678901";
        when(repository.existePorCpf(cpf)).thenReturn(true);

        service.deletarUsuario(cpf);

        verify(repository, times(1)).deletarPorCpf(cpf);
    }

    @Test
    void naoDeveCadastrarUsuarioComNomeVazio() {
        Usuario usuario = new Usuario("", "email@teste.com", "12345678901", "Rua A", "senha123");
        assertThrows(IllegalArgumentException.class, () -> service.cadastrarUsuario(usuario));
        verify(repository, never()).salvar(any());
    }

    @Test
    void naoDeveCadastrarUsuarioComEmailDuplicado() {
        Usuario usuario = new Usuario("Maria", "duplicado@teste.com", "12345678901", "Rua A", "senha123");
        when(repository.existePorEmail(usuario.getEmail())).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> service.cadastrarUsuario(usuario));
        verify(repository, never()).salvar(any());
    }

    @Test
    void naoDeveCadastrarUsuarioComCpfDuplicado() {
        Usuario usuario = new Usuario("Maria", "maria@teste.com", "12345678901", "Rua A", "senha123");
        when(repository.existePorEmail(usuario.getEmail())).thenReturn(false);
        when(repository.existePorCpf(usuario.getCpf())).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> service.cadastrarUsuario(usuario));
        verify(repository, never()).salvar(any());
    }

    @Test
    void naoDeveCadastrarUsuarioComCpfInvalido() {
        Usuario usuario = new Usuario("Teste", "teste@email.com", "123", "Rua A", "senha123");
        assertThrows(IllegalArgumentException.class, () -> service.cadastrarUsuario(usuario));
        verify(repository, never()).salvar(any());
    }

    @Test
    void naoDeveCadastrarUsuarioComSenhaFraca() {
        Usuario usuario = new Usuario("Teste", "teste@email.com", "12345678901", "Rua A", "123");
        assertThrows(IllegalArgumentException.class, () -> service.cadastrarUsuario(usuario));
        verify(repository, never()).salvar(any());
    }

    @Test
    void naoDeveCadastrarUsuarioComEnderecoVazio() {
        Usuario usuario = new Usuario("Teste", "teste@email.com", "12345678901", "", "senha123");
        assertThrows(IllegalArgumentException.class, () -> service.cadastrarUsuario(usuario));
        verify(repository, never()).salvar(any());
    }

    @Test
    void naoDeveDeletarUsuarioInexistente() {
        String cpf = "00000000000";
        when(repository.existePorCpf(cpf)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> service.deletarUsuario(cpf));
        verify(repository, never()).deletarPorCpf(any());
    }
}