package com.indrugs.indrugs.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data                   // genera getters y setters automáticamente
@NoArgsConstructor       // constructor vacío
@AllArgsConstructor      // constructor con todos los campos
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String correo;
    private String password;
}
