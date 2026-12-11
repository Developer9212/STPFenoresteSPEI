package fenoreste.spei.modeloSalida;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegistraCuentaPFRequestVo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String cuenta;
    private String empresa;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String rfcCurp;
    private String fechaNacimiento;
    private String genero;
    private String entidadFederativa;
    private String actividadEconomica;
    private String calle;
    private String numExterior;
    private String numInterior;
    private String colonia;
    private String alcaldiaMunicipio;
    private String codigoPostal;
    private String paisNacimiento;
    private String email;
    private String idIdentificacion;
    private String telefono;
    private String firma;
}
