package py.edu.snpp.control_asistencia.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;
import py.edu.snpp.control_asistencia.model.Empleado;
import py.edu.snpp.control_asistencia.repository.EmpleadoRepository;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    public List<Empleado> listarActivos() {
        return empleadoRepository.findByActivoTrue();
    }

    public Empleado buscarPorId(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Empleado no encontrado: " + id));
    }

    public Empleado registrarEmpleado(Empleado empleado) {
        if (empleadoRepository.existsByCedula(empleado.getCedula())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ya existe un empleado con la cédula " + empleado.getCedula());
        }
        empleado.setId(null);
        empleado.setActivo(true);
        return empleadoRepository.save(empleado);
    }

    public Empleado actualizarEmpleado(Long id, Empleado datos) {
        Empleado existente = buscarPorId(id);
        boolean cambioCedula = !existente.getCedula().equals(datos.getCedula());
        if (cambioCedula && empleadoRepository.existsByCedula(datos.getCedula())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ya existe un empleado con la cédula " + datos.getCedula());
        }
        existente.setCedula(datos.getCedula());
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setCargo(datos.getCargo());
        return empleadoRepository.save(existente);
    }

    public Empleado desactivarEmpleado(Long id) {
        Empleado existente = buscarPorId(id);
        existente.setActivo(false);
        return empleadoRepository.save(existente);
    }
}