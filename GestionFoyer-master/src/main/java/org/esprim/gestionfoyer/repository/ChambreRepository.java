package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.esprim.gestionfoyer.entity.Chambre;
@Repository
public interface ChambreRepository extends JpaRepository<Chambre,Long> {
}
