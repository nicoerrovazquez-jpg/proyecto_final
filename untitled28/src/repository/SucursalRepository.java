package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import entity.Sucursal;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {
}
