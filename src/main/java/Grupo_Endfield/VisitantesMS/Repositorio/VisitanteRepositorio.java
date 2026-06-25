package Grupo_Endfield.VisitantesMS.Repositorio;

import Grupo_Endfield.VisitantesMS.Modelo.Visitante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VisitanteRepositorio extends JpaRepository<Visitante, Integer> {
}