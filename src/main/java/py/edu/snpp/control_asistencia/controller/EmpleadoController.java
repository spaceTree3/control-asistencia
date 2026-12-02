package py.edu.snpp.control_asistencia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import py.edu.snpp.control_asistencia.model.Empleado;
import py.edu.snpp.control_asistencia.service.EmpleadoService;

@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor
@Tag(name = "Empleados", description = "Registro y consulta del personal")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @GetMapping
    @Operation(summary = "Listar todos los empleados")
    public List<Empleado> listarTodos() {
        return empleadoService.listarTodos();
    }

    @GetMapping("/activos")
    @Operation(summary = "Listar empleados activos")
    public List<Empleado> listarActivos() {
        return empleadoService.listarActivos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un empleado por id")
    public Empleado buscarPorId(@PathVariable Long id) {
        return empleadoService.buscarPorId(id);
    }

    @PostMapping
    @Operation(summary = "Registrar un empleado")
    public ResponseEntity<Empleado> registrarEmpleado(@Valid @RequestBody Empleado empleado) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(empleadoService.registrarEmpleado(empleado));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar los datos de un empleado")
    public Empleado actualizarEmpleado(@PathVariable Long id,
                                       @Valid @RequestBody Empleado empleado) {
        return empleadoService.actualizarEmpleado(id, empleado);
    }

    @PatchMapping("/{id}/desactivar")
    @Operation(summary = "Desactivar un empleado")
    public Empleado desactivarEmpleado(@PathVariable Long id) {
        return empleadoService.desactivarEmpleado(id);
    }
}