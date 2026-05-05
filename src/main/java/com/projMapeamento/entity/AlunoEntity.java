package com.projMapeamento.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "aluno")
public class AlunoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column
	@NotNull
	@NotBlank
	private String cidade;

	@Column
	@Email
	@NotNull
	@NotBlank
	private String email;

	@Column
	@NotNull
	@NotBlank
	private String nome;

	@Column
	@NotNull
	@NotBlank
	private String ra;

	@Column
	@NotNull
	private Double renda;

	@Column
	@NotNull
	@NotBlank
	private String telefone;

	@ManyToOne
	@JoinColumn(name = "turma_id")
	private TurmaEntity turma;
}
