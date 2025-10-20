package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.esprim.gestionfoyer.entity.Universite;
@Repository
public interface UniversiteRepository extends JpaRepository<Universite,Long> {
}
