package com.example.bloque2Ej2.modelo;


import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
@Entity
public class Libro {
    // l.getId(), l.getTitulo(), l.getAutor(),
    //l.getCategoria()

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String titulo;
    private String autor;

    // atributo obligatorio, el nombre de la columna y se borrara la categoria,no el libro
    @ManyToOne(optional = false)
    // esto se pone solo en los many to one
    // se pilla de aqui el mapped by
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

}
