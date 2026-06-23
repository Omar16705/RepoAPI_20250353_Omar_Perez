package SystemITR.OmarPerez.Departamentos.Controller;

import SystemITR.OmarPerez.Departamentos.DTO.DepartamentoDTO;
import SystemITR.OmarPerez.Response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/empleados")

public class DepartarmentoController
{
    @PostMapping
    public ResponseEntity<ApiResponse<DepartamentoDTO>> nuevoDepartamento(@Valid  @RequestBody DepartamentoDTO json)
    {
        ApiResponse<DepartamentoDTO> apiResponse = new ApiResponse<>(json,"Proseso completado",true);
        return ResponseEntity.ok(apiResponse);
    }

}
