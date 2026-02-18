package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
