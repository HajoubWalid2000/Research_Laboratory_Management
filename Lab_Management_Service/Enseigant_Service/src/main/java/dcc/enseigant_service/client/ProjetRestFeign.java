package dcc.enseigant_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Projet-Service", url = "http://localhost:8083")
public interface ProjetRestFeign {

    @GetMapping("v1/projets/Enseignant/{id}")
    Long nb_Projet_Enseignant(@PathVariable Long id);

}
