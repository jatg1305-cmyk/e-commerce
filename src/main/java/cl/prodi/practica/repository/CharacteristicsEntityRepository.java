package cl.prodi.practica.repository;


import cl.prodi.practica.entity.CharacteristicsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CharacteristicsEntityRepository extends JpaRepository<CharacteristicsEntity, Long> {
}
