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

import ifmt.cba.restaurante.dto.ClienteDTO;
import ifmt.cba.restaurante.exception.NotFoundException;
import ifmt.cba.restaurante.exception.NotValidDataException;
import ifmt.cba.restaurante.negocio.ClienteNegocio;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteNegocio clienteNegocio;

    // GET - Buscar todos os clientes
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ClienteDTO> buscarTodos() throws NotFoundException {
        return clienteNegocio.pesquisaTodos();
    }

    // GET - Buscar cliente por código
    @GetMapping(value = "/codigo/{codigo}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ClienteDTO buscarPorCodigo(@PathVariable("codigo") int codigo) throws NotFoundException {
        return clienteNegocio.pesquisaCodigo(codigo);
    }

    // GET - Buscar cliente por nome
    @GetMapping(value = "/nome/{nome}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ClienteDTO buscarPorNome(@PathVariable("nome") String nome) throws NotFoundException {
        return clienteNegocio.pesquisaPorNome(nome);
    }

    // POST - Inserir novo cliente
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ClienteDTO inserir(@RequestBody ClienteDTO clienteDTO) throws NotValidDataException {
        return clienteNegocio.inserir(clienteDTO);
    }

    // PUT - Alterar cliente existente
    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ClienteDTO alterar(@RequestBody ClienteDTO clienteDTO) throws NotFoundException, NotValidDataException {
        return clienteNegocio.alterar(clienteDTO);
    }

    // DELETE - Excluir cliente por código
    @DeleteMapping(value = "/{codigo}")
    public ResponseEntity<?> excluir(@PathVariable("codigo") int codigo) throws NotFoundException, NotValidDataException {
        clienteNegocio.excluir(codigo);
        return ResponseEntity.noContent().build();
    }
}