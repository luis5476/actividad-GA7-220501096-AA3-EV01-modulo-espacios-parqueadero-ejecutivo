package com.parqueadero.parqueadero.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "espacios")
public class Espacio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_espacio")
    private Integer idEspacio;

    // 🔥 SOLO PLACA
    @NotBlank(message = "La placa es obligatoria")
    @Size(max = 10, message = "Máximo 10 caracteres")
    private String placa;

    @NotBlank(message = "El tipo es obligatorio")
    @Pattern(regexp = "automovil|motocicleta|camion",
            message = "Tipo inválido (automovil, motocicleta, camion)")
    private String tipo;

    @NotBlank(message = "La zona es obligatoria")
    @Pattern(regexp = "norte|sur|centro",
            message = "Zona inválida (norte, sur, centro)")
    private String zona;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "vacio|ocupado|mantenimiento",
            message = "Estado inválido (vacio, ocupado, mantenimiento)")
    private String estado;

    private boolean preferencial;
    private boolean disponible;

    public Espacio() {}

    public Integer getIdEspacio() {
        return idEspacio;
    }

    public void setIdEspacio(Integer idEspacio) {
        this.idEspacio = idEspacio;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isPreferencial() {
        return preferencial;
    }

    public void setPreferencial(boolean preferencial) {
        this.preferencial = preferencial;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
