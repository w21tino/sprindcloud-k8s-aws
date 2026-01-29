package org.nordin.ms.cursos.ms.cursos.service;

import org.nordin.ms.cursos.ms.cursos.models.Usuario;
import org.nordin.ms.cursos.ms.cursos.models.entity.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoService {
    List<Curso> listar();
    Optional<Curso> porId(Long id);
    Curso guardar(Curso curso);
    void eliminar(Long id);

    Optional<Usuario> asignarUsuario (Usuario usuario,Long id);
    Optional<Usuario> crearUsuario (Usuario usuario,Long cursoId);
    Optional<Usuario> eliminarUsuario (Usuario usuario,Long cursoId);

    Optional<Curso> porIdConUsuarios(Long id);

    void eliminarCursoUsuarioPorId(Long id);
}
