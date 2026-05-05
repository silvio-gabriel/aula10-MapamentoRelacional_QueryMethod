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

import com.projMapeamento.entity.TurmaEntity;
import com.projMapeamento.service.TurmaService;

@RestController
@RequestMapping("/turma")
public class TurmaController {

	private final TurmaService turmaService;

	public TurmaController(TurmaService turmaService) {
		this.turmaService = turmaService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<TurmaEntity> getTurmaById(@PathVariable Long id) {
		TurmaEntity turma = turmaService.getTurmaById(id);
			if (turma != null) {
				return ResponseEntity.ok(turma);
			} else {
				return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<TurmaEntity>> getAllTurma() {
		List<TurmaEntity> turma = turmaService.getAllTurma();
		return ResponseEntity.ok(turma);
	}

	@PostMapping("/")
	public ResponseEntity<TurmaEntity> saveTurma(@RequestBody TurmaEntity turma) {
		TurmaEntity saveTurma = turmaService.saveTurma(turma);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveTurma);
	}

	@PutMapping("/{id}")
	public ResponseEntity<TurmaEntity> updateTurma(@PathVariable Long id, @RequestBody TurmaEntity turma) {
		TurmaEntity updateTurma = turmaService.updateTurma(id, turma);
			if (updateTurma != null) {
				return ResponseEntity.ok(updateTurma);
			} else {
				return ResponseEntity.notFound().build();
			}
	}
}
