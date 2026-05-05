package com.projMapeamento.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projMapeamento.entity.AlunoEntity;
import com.projMapeamento.repository.AlunoRepository;

@Service
public class AlunoService {

	private final AlunoRepository alunoRepository;

	public AlunoService(AlunoRepository alunoRepository) {
		this.alunoRepository = alunoRepository;
	}

	public List<AlunoEntity> buscarAlunosPorCidade(String cidade){
		return alunoRepository.findByCidade(cidade);
	}
	
	public List<AlunoEntity> getAllAluno() {
		return alunoRepository.findAll();
	}

	public AlunoEntity getAlunoById(Long id) {
		Optional<AlunoEntity> aluno = alunoRepository.findById(id);
		return aluno.orElse(null);
	}

	public AlunoEntity saveAluno(AlunoEntity aluno) {
		return alunoRepository.save(aluno);
	}

	public AlunoEntity updateAluno(Long id, AlunoEntity alterarAlu) {
		Optional<AlunoEntity> existAlu = alunoRepository.findById(id);
			if (existAlu.isPresent()) {
				alterarAlu.setId(id);
				return alunoRepository.save(alterarAlu);
			}
			return null;
	}
	
	public boolean deleteAluno(Long id) {
		Optional<AlunoEntity> existAlu = alunoRepository.findById(id);
			if(existAlu.isPresent()) {
				alunoRepository.deleteById(id);
				return true;
			}
			return false;
	}
}
