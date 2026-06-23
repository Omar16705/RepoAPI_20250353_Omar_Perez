package SystemITR.OmarPerez.Departamentos.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter @Setter @ToString

public class DepartamentoDTO
{
    private Long id;
    @NotBlank (message = "El nombre del departamento es obligaorio")
    @Size(max = 50, min = 5, message = "El maximo permitido es de 50 y el minimo es de 5")
    private String nombreDepto;
    @Size(max = 5,  message = "Error al crear la abreviacion")
    private String abreviacion;
    private String ubicacion;


}
