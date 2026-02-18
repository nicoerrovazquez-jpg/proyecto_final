package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import entity.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}
