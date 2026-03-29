package ma.fst.security.spring_jwt_api.repositories;


import ma.fst.security.spring_jwt_api.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByName(String name);
    //Cette méthode permet de trouver un rôle par son nom (name). Elle retourne un objet Role, ce qui signifie que le résultat sera le rôle correspondant au nom spécifié. Si aucun rôle avec ce nom n'est trouvé, la méthode retournera null.
}
