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

import ifmt.cba.restaurante.dto.ProdutoDTO;
import ifmt.cba.restaurante.exception.NotFoundException;
import ifmt.cba.restaurante.exception.NotValidDataException;
import ifmt.cba.restaurante.negocio.ProdutoNegocio;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoNegocio produtoNegocio;

    // GET - Buscar todos os produtos
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ProdutoDTO> buscarTodos() throws NotFoundException {
        return produtoNegocio.pesquisaTodos();
    }

    // GET - Buscar produto por código
    @GetMapping(value = "/codigo/{codigo}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ProdutoDTO buscarPorCodigo(@PathVariable("codigo") int codigo) throws NotFoundException {
        return produtoNegocio.pesquisaCodigo(codigo);
    }

    // GET - Buscar produto por nome
    @GetMapping(value = "/nome/{nome}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ProdutoDTO buscarPorNome(@PathVariable("nome") String nome) throws NotFoundException {
        return produtoNegocio.pesquisaPorNome(nome);
    }

    // GET - Buscar produtos abaixo do estoque mínimo
    @GetMapping(value = "/estoque-baixo", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ProdutoDTO> buscarProdutosAbaixoEstoqueMinimo() throws NotFoundException {
        return produtoNegocio.pesquisaProdutoAbaixoEstoqueMinimo();
    }

    // POST - Inserir novo produto
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ProdutoDTO inserir(@RequestBody ProdutoDTO produtoDTO) throws NotValidDataException {
        return produtoNegocio.inserir(produtoDTO);
    }

    // PUT - Alterar produto existente
    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ProdutoDTO alterar(@RequestBody ProdutoDTO produtoDTO) throws NotFoundException, NotValidDataException {
        return produtoNegocio.alterar(produtoDTO);
    }

    // DELETE - Excluir produto por código
    @DeleteMapping(value = "/{codigo}")
    public ResponseEntity<?> excluir(@PathVariable("codigo") int codigo) throws NotFoundException, NotValidDataException {
        produtoNegocio.excluir(codigo);
        return ResponseEntity.noContent().build();
    }
}