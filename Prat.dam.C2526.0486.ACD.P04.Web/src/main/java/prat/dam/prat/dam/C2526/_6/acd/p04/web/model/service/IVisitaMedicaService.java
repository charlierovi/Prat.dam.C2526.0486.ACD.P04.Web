package prat.dam.prat.dam.C2526._6.acd.p04.web.model.service;

import java.util.List;

import prat.dam.prat.dam.C2526._6.acd.p04.web.model.domain.VisitaMedica;

public interface IVisitaMedicaService {

	VisitaMedica afegir(VisitaMedica visita);

	VisitaMedica modificar(VisitaMedica visita);

	void eliminarPerId(Long id);

	VisitaMedica buscarPerId(Long id);

	List<VisitaMedica> totes();
}