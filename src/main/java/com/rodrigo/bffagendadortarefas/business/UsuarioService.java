package com.rodrigo.bffagendadortarefas.business;

import com.rodrigo.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.rodrigo.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.rodrigo.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.rodrigo.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.rodrigo.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.rodrigo.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.rodrigo.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import com.rodrigo.bffagendadortarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient client;

    public UsuarioDTOResponse salvaUsuario(UsuarioDTORequest usuarioDTO) {

        return client.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginRequestDTO usuarioDTO) {

        return client.login(usuarioDTO);
    }


    public UsuarioDTOResponse buscarUsuarioPorEmail(String email, String token) {

        return client.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token) {

        client.deletaUsuarioPorEmail(email, token);
    }

    public UsuarioDTOResponse atualizarDadosUsuario(UsuarioDTORequest dto, String token) {

        return client.atualizarDadosUsuario(dto, token);

    }

    public EnderecoDTOResponse atualizaEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token) {

        return client.atualizaEndereco(enderecoDTO, idEndereco, token);
    }

    public TelefoneDTOResponse atualizaTelefone(Long idTelefone, TelefoneDTORequest dto, String token) {

        return client.atualizaTelefone(dto, idTelefone,token);
    }

    public EnderecoDTOResponse cadastraEndereco(EnderecoDTORequest dto, String token) {
        return client.cadastaEndereco(dto,token);
    }

    public TelefoneDTOResponse cadastraTelefone(TelefoneDTORequest dto, String token) {

        return client.cadastraTelefone(dto,token);
    }


}


