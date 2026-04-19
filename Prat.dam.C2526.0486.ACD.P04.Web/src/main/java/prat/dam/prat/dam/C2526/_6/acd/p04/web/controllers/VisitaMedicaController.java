package prat.dam.prat.dam.C2526._6.acd.p04.web.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import prat.dam.prat.dam.C2526._6.acd.p04.web.model.domain.VisitaMedica;
import prat.dam.prat.dam.C2526._6.acd.p04.web.model.service.IVisitaMedicaService;

@Controller
@RequestMapping("/visites")
public class VisitaMedicaController {

	@Autowired
	IVisitaMedicaService iVisitaMedicaService;

	@GetMapping({ "", "/", "/index", "/inici" })
	public ModelAndView inici() {
		return new ModelAndView("index");
	}

	@GetMapping({ "/crud", "/Crud" })
	public ModelAndView mostraCrudVisites() {
		List<VisitaMedica> visites = iVisitaMedicaService.totes();

		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("key_llista_visites", visites);
		modelAndView.setViewName("llistaVisites");
		return modelAndView;
	}

	@GetMapping("/Nova")
	public ModelAndView crearVisita() {
		VisitaMedica visita = new VisitaMedica();
		ModelAndView mv = new ModelAndView();
		mv.addObject("key_visita_formulari", visita);
		mv.setViewName("EditaVisita");
		return mv;
	}

	@GetMapping("/Consulta/{id}")
	public ModelAndView veureVisita(@PathVariable Long id) {
		VisitaMedica visita = iVisitaMedicaService.buscarPerId(id);
		ModelAndView mv = new ModelAndView();
		mv.addObject("key_visita_formulari", visita);
		mv.setViewName("ConsultaVisita");
		return mv;
	}

	@GetMapping("/Modifica/{id}")
	public ModelAndView canviarVisita(@PathVariable Long id) {
		VisitaMedica visita = iVisitaMedicaService.buscarPerId(id);
		ModelAndView mv = new ModelAndView();
		mv.addObject("key_visita_formulari", visita);
		mv.setViewName("EditaVisita");
		return mv;
	}

	@GetMapping("/Elimina/{id}")
	public ModelAndView esborraVisita(@PathVariable Long id) {
		iVisitaMedicaService.eliminarPerId(id);
		return mostraCrudVisites();
	}

	@PostMapping("/Guardar")
	public ModelAndView guardarVisita(@ModelAttribute("key_visita_formulari") VisitaMedica visita) {
		if (visita.getIdVisita() == null || visita.getIdVisita() <= 0) {
			iVisitaMedicaService.afegir(visita);
		} else {
			iVisitaMedicaService.modificar(visita);
		}
		return mostraCrudVisites();
	}
}