package py.edu.snpp.control_asistencia.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import py.edu.snpp.control_asistencia.dto.MarcacionRequest;
import py.edu.snpp.control_asistencia.model.Marcacion;
import py.edu.snpp.control_asistencia.service.MarcacionService;

@RestController
@RequestMapping("/api/marcaciones")
@RequiredArgsConstructor
@Tag(name = "Marcaciones", description = "Registro de entradas y salidas")
public class MarcacionController {

    private final MarcacionService marcacionService;

    @GetMapping
    @Operation(summary = "Listar todas las marcaciones")
    public List<Marcacion> listarTodas() {
        return marcacionService.listarTodas();
    }

    @GetMapping("/empleado/{empleadoId}")
    @Operation(summary = "Listar las marcaciones de un empleado")
    public List<Marcacion> listarPorEmpleado(@PathVariable Long empleadoId) {
        return marcacionService.listarPorEmpleado(empleadoId);
    }

    @GetMapping("/fecha")
    @Operation(summary = "Listar las marcaciones de una fecha (formato AAAA-MM-DD)")
    public List<Marcacion> listarPorFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return marcacionService.listarPorFecha(fecha);
    }

    @PostMapping("/entrada")
    @Operation(summary = "Registrar la entrada de un empleado")
    public ResponseEntity<Marcacion> registrarEntrada(
            @Valid @RequestBody MarcacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(marcacionService.registrarEntrada(request));
    }

    @PostMapping("/salida")
    @Operation(summary = "Registrar la salida de un empleado")
    public ResponseEntity<Marcacion> registrarSalida(
            @Valid @RequestBody MarcacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(marcacionService.registrarSalida(request));
    }
}