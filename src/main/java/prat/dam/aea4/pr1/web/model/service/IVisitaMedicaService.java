package prat.dam.aea4.pr1.web.model.service;

import java.util.List;

import prat.dam.aea4.pr1.web.model.domain.VisitaMedica;

public interface IVisitaMedicaService {

    VisitaMedica afegir(VisitaMedica visitaMedica);

    VisitaMedica modificar(VisitaMedica visitaMedica);

    void eliminarPerId(Long id);

    VisitaMedica buscarPerId(Long id);

    List<VisitaMedica> totes();
}
