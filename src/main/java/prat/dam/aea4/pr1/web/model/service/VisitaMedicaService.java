package prat.dam.aea4.pr1.web.model.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import prat.dam.aea4.pr1.web.model.domain.VisitaMedica;
import prat.dam.aea4.pr1.web.model.repository.VisitaMedicaRepository;

@Service
public class VisitaMedicaService implements IVisitaMedicaService {

    @Autowired
    private VisitaMedicaRepository visitaMedicaRepository;

    @Override
    public VisitaMedica afegir(VisitaMedica visitaMedica) {
        return visitaMedicaRepository.save(visitaMedica);
    }

    @Override
    public VisitaMedica modificar(VisitaMedica visitaMedica) {
        return visitaMedicaRepository.save(visitaMedica);
    }

    @Override
    public void eliminarPerId(Long id) {
        visitaMedicaRepository.deleteById(id);
    }

    @Override
    public VisitaMedica buscarPerId(Long id) {
        Optional<VisitaMedica> visita = visitaMedicaRepository.findById(id);
        return visita.orElse(null);
    }

    @Override
    public List<VisitaMedica> totes() {
        return visitaMedicaRepository.findAll();
    }
}
