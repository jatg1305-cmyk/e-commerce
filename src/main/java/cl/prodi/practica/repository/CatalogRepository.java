package cl.prodi.practica.repository;

import cl.prodi.practica.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatalogRepository extends JpaRepository<ProductEntity,Long> {

}
