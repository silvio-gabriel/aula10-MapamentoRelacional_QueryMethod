package com.projMapeamento.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projMapeamento.entity.AlunoEntity;
import com.projMapeamento.service.AlunoService;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

	private final AlunoService alunoService;

	public AlunoController(AlunoService alunoService) {
		this.alunoService = alunoService;
	}

//	query method
	@GetMapping("/cidade/{cidade}")
	public ResponseEntity<List<AlunoEntity>> buscarAlunosPorcidade(@PathVariable String cidade) {
		List<AlunoEntity> alunos = alunoService.buscarAlunosPorCidade(cidade);
		return ResponseEntity.ok(alunos);
	}

	@GetMapping("/{id}")
	public ResponseEntity<AlunoEntity> getAlunoById(@PathVariable Long id) {
		AlunoEntity aluno = alunoService.getAlunoById(id);
		if (aluno != null) {
			return ResponseEntity.ok(aluno);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<AlunoEntity>> getAllAluno() {
		List<AlunoEntity> aluno = alunoService.getAllAluno();
		return ResponseEntity.ok(aluno);
	}

	@PostMapping("/")
	public ResponseEntity<AlunoEntity> saveAluno(@RequestBody AlunoEntity aluno) {
		AlunoEntity saveAluno = alunoService.saveAluno(aluno);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveAluno);
	}

	@PutMapping("/{id}")
	public ResponseEntity<AlunoEntity> updateAluno(@PathVariable Long id, @RequestBody AlunoEntity aluno) {
		AlunoEntity updateAluno = alunoService.updateAluno(id, aluno);
		if (updateAluno != null) {
			return ResponseEntity.ok(updateAluno);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
