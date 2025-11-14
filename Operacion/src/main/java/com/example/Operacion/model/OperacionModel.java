package com.example.Operacion.model;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "operacion")
public class OperacionModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idOperacion")
    private Integer idOperacion;

    @Column(name = "idCliente")
    private Integer idCliente;
    @Column(name = "tipoOperacion")
    private String tipoOperacion;
    
    @Column(name = "total")
    private double total;
    
}
