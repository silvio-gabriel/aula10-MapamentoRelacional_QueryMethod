package com.projMapeamento.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projMapeamento.entity.AlunoEntity;

public interface AlunoRepository extends JpaRepository<AlunoEntity, Long> {
	List<AlunoEntity> findByCidade(String cidade);
}
