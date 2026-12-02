package py.edu.snpp.control_asistencia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import py.edu.snpp.control_asistencia.model.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    boolean existsByCedula(String cedula);

    List<Empleado> findByActivoTrue();
}