package ifmt.cba.restaurante.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ifmt.cba.restaurante.dto.GrupoAlimentarDTO;
import ifmt.cba.restaurante.exception.NotFoundException;
import ifmt.cba.restaurante.exception.NotValidDataException;
import ifmt.cba.restaurante.negocio.GrupoAlimentarNegocio;

@RestController
@RequestMapping("/grupo-alimentar")
public class GrupoAlimentarController {

    @Autowired
    private GrupoAlimentarNegocio grupoAlimentarNegocio;

    // GET - Buscar todos os grupos alimentares
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<GrupoAlimentarDTO> buscarTodos() throws NotFoundException {
        return grupoAlimentarNegocio.pesquisaTodos();
    }

    // GET - Buscar grupo alimentar por código
    @GetMapping(value = "/codigo/{codigo}", produces = MediaType.APPLICATION_JSON_VALUE)
    public GrupoAlimentarDTO buscarPorCodigo(@PathVariable("codigo") int codigo) throws NotFoundException {
        return grupoAlimentarNegocio.pesquisaCodigo(codigo);
    }

    // GET - Buscar grupo alimentar por nome
    @GetMapping(value = "/nome/{nome}", produces = MediaType.APPLICATION_JSON_VALUE)
    public GrupoAlimentarDTO buscarPorNome(@PathVariable("nome") String nome) throws NotFoundException {
        return grupoAlimentarNegocio.pesquisaPorNome(nome);
    }

    // POST - Inserir novo grupo alimentar
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public GrupoAlimentarDTO inserir(@RequestBody GrupoAlimentarDTO grupoAlimentarDTO) throws NotValidDataException {
        return grupoAlimentarNegocio.inserir(grupoAlimentarDTO);
    }

    // PUT - Alterar grupo alimentar existente
    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public GrupoAlimentarDTO alterar(@RequestBody GrupoAlimentarDTO grupoAlimentarDTO) throws NotFoundException, NotValidDataException {
        return grupoAlimentarNegocio.alterar(grupoAlimentarDTO);
    }

    // DELETE - Excluir grupo alimentar por código
    @DeleteMapping(value = "/{codigo}")
    public ResponseEntity<?> excluir(@PathVariable("codigo") int codigo) throws NotFoundException, NotValidDataException {
        grupoAlimentarNegocio.excluir(codigo);
        return ResponseEntity.noContent().build();
    }
}