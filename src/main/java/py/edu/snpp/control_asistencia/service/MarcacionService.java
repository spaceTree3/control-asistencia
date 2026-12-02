package py.edu.snpp.control_asistencia.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import py.edu.snpp.control_asistencia.dto.MarcacionRequest;
import py.edu.snpp.control_asistencia.model.Empleado;
import py.edu.snpp.control_asistencia.model.Marcacion;
import py.edu.snpp.control_asistencia.model.TipoMarcacion;
import py.edu.snpp.control_asistencia.repository.MarcacionRepository;

@Service
@RequiredArgsConstructor
public class MarcacionService {

    private static final ZoneId ZONA_PARAGUAY = ZoneId.of("America/Asuncion");

    private final MarcacionRepository marcacionRepository;
    private final EmpleadoService empleadoService;

    public List<Marcacion> listarTodas() {
        return marcacionRepository.findAll(Sort.by(Sort.Direction.DESC, "fechaHora"));
    }

    public List<Marcacion> listarPorEmpleado(Long empleadoId) {
        empleadoService.buscarPorId(empleadoId);
        return marcacionRepository.findByEmpleadoIdOrderByFechaHoraDesc(empleadoId);
    }

    public List<Marcacion> listarPorFecha(LocalDate fecha) {
        LocalDateTime inicio = fecha.atStartOfDay();
        LocalDateTime fin = fecha.atTime(LocalTime.MAX);
        return marcacionRepository.findByFechaHoraBetweenOrderByFechaHoraAsc(inicio, fin);
    }

    @Transactional
    public Marcacion registrarEntrada(MarcacionRequest request) {
        Empleado empleado = obtenerEmpleadoActivo(request.empleadoId());
        Optional<Marcacion> ultima =
                marcacionRepository.findTopByEmpleadoIdOrderByFechaHoraDesc(empleado.getId());

        if (ultima.isPresent() && ultima.get().getTipo() == TipoMarcacion.ENTRADA) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El empleado ya tiene una entrada registrada sin salida");
        }
        return guardarMarcacion(empleado, TipoMarcacion.ENTRADA, request.observacion());
    }

    @Transactional
    public Marcacion registrarSalida(MarcacionRequest request) {
        Empleado empleado = obtenerEmpleadoActivo(request.empleadoId());
        Optional<Marcacion> ultima =
                marcacionRepository.findTopByEmpleadoIdOrderByFechaHoraDesc(empleado.getId());

        if (ultima.isEmpty() || ultima.get().getTipo() == TipoMarcacion.SALIDA) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El empleado no tiene una entrada pendiente de salida");
        }
        return guardarMarcacion(empleado, TipoMarcacion.SALIDA, request.observacion());
    }

    private Empleado obtenerEmpleadoActivo(Long empleadoId) {
        Empleado empleado = empleadoService.buscarPorId(empleadoId);
        if (!Boolean.TRUE.equals(empleado.getActivo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El empleado " + empleadoId + " está inactivo y no puede marcar");
        }
        return empleado;
    }

    private Marcacion guardarMarcacion(Empleado empleado, TipoMarcacion tipo,
                                       String observacion) {
        Marcacion marcacion = new Marcacion(
                null,
                empleado,
                tipo,
                LocalDateTime.now(ZONA_PARAGUAY),
                observacion);
        return marcacionRepository.save(marcacion);
    }
}