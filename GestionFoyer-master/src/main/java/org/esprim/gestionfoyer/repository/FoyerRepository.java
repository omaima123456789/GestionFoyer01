package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.esprim.gestionfoyer.entity.Foyer;
@Repository
public interface FoyerRepository extends JpaRepository<Foyer,Long> {
}
