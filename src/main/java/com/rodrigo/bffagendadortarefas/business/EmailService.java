package com.rodrigo.bffagendadortarefas.business;


import com.rodrigo.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.rodrigo.bffagendadortarefas.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor

public class EmailService {

    private final EmailClient emailClient;

    public void enviaEmail(TarefasDTOResponse dto) {

        emailClient.enviarEmail(dto);
    }


}