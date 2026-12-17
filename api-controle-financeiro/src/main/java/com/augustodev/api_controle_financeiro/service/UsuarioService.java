package com.augustodev.api_controle_financeiro.service;

import com.augustodev.api_controle_financeiro.dto.usuario.UsuarioGetDTO;
import com.augustodev.api_controle_financeiro.dto.usuario.UsuarioPostPutDTO;
import com.augustodev.api_controle_financeiro.dto.usuario.UsuarioRespostaDTO;
import com.augustodev.api_controle_financeiro.exception.UsuarioNaoEncontradoException;
import com.augustodev.api_controle_financeiro.models.TipoUsuario;
import com.augustodev.api_controle_financeiro.models.Usuario;
import com.augustodev.api_controle_financeiro.repository.UsuarioRepository;
import com.augustodev.api_controle_financeiro.security.AuthenticatedUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final AuthenticatedUser authenticatedUser;

    public UsuarioRespostaDTO salvar(UsuarioPostPutDTO dados) {
        Usuario usuario = new Usuario();

        usuario.setNome(dados.getNome());
        usuario.setEmail(dados.getEmail());
        usuario.setSenha(bCryptPasswordEncoder.encode(dados.getSenha()));
        usuario.setTipoUsuario(TipoUsuario.USUARIO);

        Usuario salvo = usuarioRepository.save(usuario);

        return new UsuarioRespostaDTO(salvo.getNome(), salvo.getEmail());
    }

    public UsuarioRespostaDTO atualizar(UsuarioPostPutDTO dados) {
        Usuario busca = usuarioRepository.findById(authenticatedUser.getId())
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Não foi possível encontrar o usuário com id: " + authenticatedUser.getId()));

        busca.setNome(dados.getNome());
        busca.setEmail(dados.getEmail());
        busca.setSenha(bCryptPasswordEncoder.encode(dados.getSenha()));

        Usuario atualizado = usuarioRepository.save(busca);

        System.out.println(atualizado.getNome() + atualizado.getEmail());

        return new UsuarioRespostaDTO(atualizado.getNome(), atualizado.getEmail());
    }

    public List<UsuarioGetDTO> buscarTodos() {
        List<Usuario> busca = usuarioRepository.findAll();
        List<UsuarioGetDTO> usuarios = new ArrayList<>();

        if (busca.isEmpty()) {
            return usuarios;
        } else {
            for (Usuario usuario : busca) {
                UsuarioGetDTO novo = new UsuarioGetDTO(usuario.getId(), usuario.getNome(),
                        usuario.getEmail(), usuario.getDataCadastro());
                usuarios.add(novo);
            }
        }

        return usuarios;
    }

    public UsuarioGetDTO buscarPorId(UUID id) {
        Usuario busca = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Não foi possível encontrar o usuário com id: " + id));
        UsuarioGetDTO usuario = new UsuarioGetDTO();

        usuario.setId(busca.getId());
        usuario.setNome(busca.getNome());
        usuario.setEmail(busca.getEmail());
        usuario.setDataCadastro(busca.getDataCadastro());

        return usuario;
    }

    public void deletar(UUID id) {
        Usuario busca = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Não foi possível encontrar o usuário com id: " + id));

        usuarioRepository.delete(busca);
    }

    public UsuarioGetDTO meusDados() {
        Usuario buscar = usuarioRepository.findById(authenticatedUser.getId())
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Não foi possível encontrar o usuário"));
        UsuarioGetDTO usuario = new UsuarioGetDTO();

        usuario.setId(buscar.getId());
        usuario.setNome(buscar.getNome());
        usuario.setEmail(buscar.getEmail());
        usuario.setDataCadastro(buscar.getDataCadastro());

        return usuario;
    }

}
