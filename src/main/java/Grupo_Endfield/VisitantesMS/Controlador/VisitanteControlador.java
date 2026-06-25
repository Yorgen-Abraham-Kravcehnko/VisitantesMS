package Grupo_Endfield.VisitantesMS.Controlador;

import Grupo_Endfield.VisitantesMS.Modelo.Visitante;
import Grupo_Endfield.VisitantesMS.Repositorio.VisitanteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/visitantes")
public class VisitanteControlador {

    @Autowired
    private VisitanteRepositorio visitanteRepositorio;

    @GetMapping
    public ResponseEntity<List<Visitante>> obtenerTodos() {
        return ResponseEntity.ok(visitanteRepositorio.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Visitante> obtenerPorId(@PathVariable Integer id) {
        return visitanteRepositorio.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}