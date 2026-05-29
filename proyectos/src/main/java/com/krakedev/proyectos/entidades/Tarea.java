package com.krakedev.proyectos.entidades;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tareas")
public class Tarea {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false, length = 200)
	private String descripcion;

	@Column(nullable = false)
	private LocalDate fechaLimite;

	@Column(nullable = false)
	private double costoEstimado;

	@ManyToOne
	@JoinColumn(name = "proyecto_id", nullable = false)
	private Proyecto proyecto;
	@ManyToMany
	@JoinTable(
	    name = "tarea_empleados",
	    joinColumns = @JoinColumn(name = "tarea_id"),
	    inverseJoinColumns = @JoinColumn(name = "empleado_id")
	)
	private List<Empleado> empleados;
}
