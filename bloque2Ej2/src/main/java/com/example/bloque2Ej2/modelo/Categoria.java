package com.example.bloque2Ej2.modelo;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Entity
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    // indicar que un valor de la columna es obligatorio y unico
    @Column(nullable = false, unique = true)
    private String categoria;

    // los one to many no van con un joinCoulmn
    // el nombre del mappedBy
    @OneToMany(mappedBy = "categoria")
    private List<Libro> libros = new ArrayList<>();
}
