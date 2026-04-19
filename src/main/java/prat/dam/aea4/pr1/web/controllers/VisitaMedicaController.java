package prat.dam.aea4.pr1.web.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import prat.dam.aea4.pr1.web.model.domain.VisitaMedica;
import prat.dam.aea4.pr1.web.model.service.IVisitaMedicaService;

@Controller
@RequestMapping("/visites")
public class VisitaMedicaController {

    @Autowired
    private IVisitaMedicaService visitaService;

    @GetMapping({ "", "/", "/index" })
    public ModelAndView inici() {
        return new ModelAndView("index");
    }

    @GetMapping("/crudVisites")
    public ModelAndView mostraCrudVisites() {
        List<VisitaMedica> visites = visitaService.totes();

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("key_llista_visites", visites);
        modelAndView.setViewName("llistaVisites");
        return modelAndView;
    }

    @GetMapping("/NovaVisita")
    public ModelAndView crearVisita() {
        VisitaMedica visita = new VisitaMedica();

        ModelAndView mv = new ModelAndView();
        mv.addObject("key_visita_formulari", visita);
        mv.setViewName("EditaVisita");
        return mv;
    }

    @GetMapping("/ConsultaVisita/{id}")
    public ModelAndView veureVisita(@PathVariable Long id) {
        VisitaMedica visita = visitaService.buscarPerId(id);

        ModelAndView mv = new ModelAndView();
        mv.addObject("key_visita_formulari", visita);
        mv.setViewName("ConsultaVisita");
        return mv;
    }

    @GetMapping("/ModificaVisita/{id}")
    public ModelAndView canviarVisita(@PathVariable Long id) {
        VisitaMedica visita = visitaService.buscarPerId(id);

        ModelAndView mv = new ModelAndView();
        mv.addObject("key_visita_formulari", visita);
        mv.setViewName("EditaVisita");
        return mv;
    }

    @GetMapping("/EliminaVisita/{id}")
    public ModelAndView esborraVisita(@PathVariable Long id) {
        visitaService.eliminarPerId(id);
        return mostraCrudVisites();
    }

    @PostMapping("/GuardarVisita")
    public ModelAndView guardarVisita(@ModelAttribute("key_visita_formulari") VisitaMedica visita) {
        if (visita.getIdVisita() == null || visita.getIdVisita() <= 0) {
            visitaService.afegir(visita);
        } else {
            visitaService.modificar(visita);
        }

        return mostraCrudVisites();
    }
}
