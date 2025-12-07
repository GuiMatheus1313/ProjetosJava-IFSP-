package com.govarzea.gestao_time.service;

import com.govarzea.gestao_time.dto.MuralAvisoRequest;
import com.govarzea.gestao_time.dto.TimeDTO;
import com.govarzea.gestao_time.model.MuralAviso;
import com.govarzea.gestao_time.repository.MuralAvisoRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Transient;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class MuralAvisoService {
    @Autowired
    private MuralAvisoRepo muralAvisoRepo;

    private ModelMapper mapper = new ModelMapper();

    @Autowired
    private RestTemplate loadRestTemplate;

    String ipSocial = "167.234.248.188";


    @Transient
    public MuralAviso insert(MuralAvisoRequest dto){
        MuralAviso muralAviso = new MuralAviso();
        mapper.map(dto, muralAviso);
        muralAviso.setId(null); //Controle de ID

        //parte times
        //String urlGetTime = "http://" + ipSocial + ":8080/v1/time/ " + dto.getIdTime();
        String urlGetTime = "http://social/v1/time/" + dto.getIdTime();

        TimeDTO time = loadRestTemplate.getForObject(urlGetTime, TimeDTO.class);

        muralAviso.setIdTime(time.getIdTime());

        return muralAvisoRepo.save(muralAviso);
    }

    // READ - por ID
    public MuralAviso findById(Long id) {
        MuralAviso muralAviso = muralAvisoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Mural não encontrado com ID: " + id));
        return muralAviso;
    }

    public List<MuralAviso> findAll(){
        List<MuralAviso> muralAvisos = muralAvisoRepo.findAll();
        return muralAvisos;
    }

    public MuralAviso update(Long id, MuralAvisoRequest dto) {
        MuralAviso muraldb = muralAvisoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Mural não encontrado com ID: " + id));

        muraldb.setTitulo(dto.getTitulo());
        muraldb.setConteudo(dto.getConteudo());

        return muralAvisoRepo.save(muraldb);
    }

    // DELETE
    public void delete(Long id) {
        if (!muralAvisoRepo.existsById(id)) {
            throw new EntityNotFoundException("Mural não encontrado com ID: " + id);
        }
        muralAvisoRepo.deleteById(id);
    }
}
