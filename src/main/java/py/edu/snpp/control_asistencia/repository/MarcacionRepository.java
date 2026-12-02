package py.edu.snpp.control_asistencia.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import py.edu.snpp.control_asistencia.model.Marcacion;

@Repository
public interface MarcacionRepository extends JpaRepository<Marcacion, Long> {

    Optional<Marcacion>findTopByEmpleadoIdOrderByFechaHoraDesc(Long empleadoId);

    List<Marcacion> findByEmpleadoIdOrderByFechaHoraDesc(Long empleadoId);

    List<Marcacion>findByFechaHoraBetweenOrderByFechaHoraAsc(LocalDateTime inicio,
                                                             LocalDateTime fin);
}