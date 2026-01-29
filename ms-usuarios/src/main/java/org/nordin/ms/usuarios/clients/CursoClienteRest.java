package org.nordin.ms.usuarios.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

// este ejemplo es para local
//@FeignClient(name="ms-cursos", url = "172.17.0.1:8002")

// este es cuando ya esta contedor y se comunicaran por network
//@FeignClient(name="ms-cursos", url = "${mscursos.url}")
// para k8s ya solo va el name que debe coincidir con el
@FeignClient(name="ms-cursos")
public interface CursoClienteRest {

    @DeleteMapping("/eliminar-curso-usuario/{id}")
    void eliminarCursoUsuarioPorId(@PathVariable Long id);


}
