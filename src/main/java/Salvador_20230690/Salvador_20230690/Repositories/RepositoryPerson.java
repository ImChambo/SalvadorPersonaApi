package Salvador_20230690.Salvador_20230690.Repositories;

import Salvador_20230690.Salvador_20230690.Entities.EntityPerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryPerson extends JpaRepository<EntityPerson, Long> {
}
