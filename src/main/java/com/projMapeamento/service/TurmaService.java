package com.projMapeamento.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projMapeamento.entity.TurmaEntity;
import com.projMapeamento.repository.TurmaRepository;

@Service
public class TurmaService {
	
	private final TurmaRepository turmaRepository;
	
	public TurmaService(TurmaRepository turmaRepository) {
		this.turmaRepository = turmaRepository;
	}

	public List<TurmaEntity> getAllTurma(){
		return turmaRepository.findAll();
	}
	
	public TurmaEntity getTurmaById(Long id) {
		Optional<TurmaEntity> turma = turmaRepository.findById(id);
		return turma.orElse(null);
	}
	
	public TurmaEntity saveTurma(TurmaEntity turma) {
		return turmaRepository.save(turma);
	}
	
	public TurmaEntity updateTurma(Long id, TurmaEntity alterarTurma) {
		Optional<TurmaEntity> existTurma = turmaRepository.findById(id);
			if(existTurma.isPresent()) {
				alterarTurma.setId(id);
				return turmaRepository.save(alterarTurma);
			}
			return null;
	}
	
	public boolean deleteTurma(Long id) {
		Optional<TurmaEntity> existTurma = turmaRepository.findById(id);
			if(existTurma.isPresent()) {
				turmaRepository.deleteById(id);
				return true;
			}
			return false;
	}
}
