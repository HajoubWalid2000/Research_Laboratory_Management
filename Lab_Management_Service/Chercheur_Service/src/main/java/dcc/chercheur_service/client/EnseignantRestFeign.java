package dcc.chercheur_service.client;


import dcc.chercheur_service.dto.ResponseDtoEnseignant;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Enseignant-Service",url = "http://localhost:8081")
public interface EnseignantRestFeign {

    @GetMapping("v1/enseignants/{id}")
    ResponseDtoEnseignant Enseignant_ByID(@PathVariable Long id);

}
