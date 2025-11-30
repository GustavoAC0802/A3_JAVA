package com.autobots.automanager.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VendaDto {
	private Long id;
	private String identificacao;
	private Date cadastro;
	private Long clienteId;
	private Long funcionarioId;
	private Long veiculoId;
}

