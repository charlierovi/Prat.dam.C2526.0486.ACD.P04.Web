package prat.dam.prat.dam.C2526._6.acd.p04.web.model.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import prat.dam.prat.dam.C2526._6.acd.p04.web.model.domain.VisitaMedica;
import prat.dam.prat.dam.C2526._6.acd.p04.web.model.repository.VisitaMedicaRepository;

@Service
public class VisitaMedicaService implements IVisitaMedicaService {

	@Autowired
	VisitaMedicaRepository visitaMedicaRepository;

	@Override
	public VisitaMedica afegir(VisitaMedica visita) {
		return visitaMedicaRepository.save(visita);
	}

	@Override
	public VisitaMedica modificar(VisitaMedica visita) {
		return visitaMedicaRepository.save(visita);
	}

	@Override
	public void eliminarPerId(Long id) {
		visitaMedicaRepository.deleteById(id);
	}

	@Override
	public VisitaMedica buscarPerId(Long id) {
		VisitaMedica visita = null;
		Optional<VisitaMedica> optVisita = visitaMedicaRepository.findById(id);
		if (optVisita.isPresent()) {
			visita = optVisita.get();
		}
		return visita;
	}

	@Override
	public List<VisitaMedica> totes() {
		return visitaMedicaRepository.findAll();
	}
}