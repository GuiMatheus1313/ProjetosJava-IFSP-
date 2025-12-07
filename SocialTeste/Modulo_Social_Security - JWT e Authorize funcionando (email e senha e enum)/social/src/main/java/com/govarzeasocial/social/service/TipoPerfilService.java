package com.govarzeasocial.social.service;

import com.govarzeasocial.social.model.Dirigente;
import com.govarzeasocial.social.repository.DirigenteRepo;
import com.govarzeasocial.social.repository.JogadorRepo;
import org.springframework.stereotype.Service;

@Service
public class TipoPerfilService {
    private JogadorRepo jogadorRepo;

    private DirigenteRepo dirigenteRepo;
}
