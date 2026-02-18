package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import entity.VentaDetalle;

public interface VentaDetalleRepository extends JpaRepository<VentaDetalle, Long> {
}
