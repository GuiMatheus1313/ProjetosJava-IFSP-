package com.govarzea.gestao_time.service;

import com.govarzea.gestao_time.dto.EventoRequest;
import com.govarzea.gestao_time.dto.TimeDTO;
import com.govarzea.gestao_time.model.Evento;
import com.govarzea.gestao_time.repository.EventoRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Transient;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class EventoService {
    @Autowired
    private EventoRepo eventoRepo;

    private ModelMapper mapper = new ModelMapper();

    @Autowired
    private RestTemplate loadRestTemplate;

    // CREATE
    @Transient
    public Evento insert(EventoRequest dto) {
        Evento evento = new Evento();
        mapper.map(dto, evento);
        evento.setId(null);

        // Buscar Time
        String urlGetTime = "http://social/v1/time/" + dto.getTimeId();
        TimeDTO time = loadRestTemplate.getForObject(urlGetTime, TimeDTO.class);
        evento.setTimeId(time.getIdTime());

        return eventoRepo.save(evento);
    }

    // READ - por ID
    public Evento findById(Long id) {
        return eventoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento não encontrado com ID: " + id));
    }

    // READ - todos
    public List<Evento> findAll() {
        return eventoRepo.findAll();
    }

    // UPDATE
    @Transient
    public Evento update(Long id, EventoRequest dto) {
        Evento eventoDb = eventoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento não encontrado com ID: " + id));

        eventoDb.setTitulo(dto.getTitulo());
        eventoDb.setConteudo(dto.getConteudo());
        eventoDb.setData(dto.getData());
        //eventoDb.setFoto(dto.getFoto());

        if (dto.getTimeId() != null) {
            String urlGetTime = "http://social/v1/time/" + dto.getTimeId();
            TimeDTO time = loadRestTemplate.getForObject(urlGetTime, TimeDTO.class);
            eventoDb.setTimeId(time.getIdTime());
        }

        return eventoRepo.save(eventoDb);
    }

    // DELETE
    @Transient
    public void delete(Long id) {
        if (!eventoRepo.existsById(id)) {
            throw new EntityNotFoundException("Evento não encontrado com ID: " + id);
        }
        eventoRepo.deleteById(id);
    }
}
