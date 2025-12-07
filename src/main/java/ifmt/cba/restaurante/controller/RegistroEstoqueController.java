package ifmt.cba.restaurante.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ifmt.cba.restaurante.dto.MovimentoEstoqueDTO;
import ifmt.cba.restaurante.dto.ProdutoDTO;
import ifmt.cba.restaurante.dto.RegistroEstoqueDTO;
import ifmt.cba.restaurante.entity.Produto;
import ifmt.cba.restaurante.exception.NotFoundException;
import ifmt.cba.restaurante.exception.NotValidDataException;
import ifmt.cba.restaurante.negocio.ProdutoNegocio;
import ifmt.cba.restaurante.negocio.RegistroEstoqueNegocio;

@RestController
@RequestMapping("/registro-estoque")
public class RegistroEstoqueController {

    @Autowired
    private RegistroEstoqueNegocio registroEstoqueNegocio;

    @Autowired
    private ProdutoNegocio produtoNegocio;

    // GET - Buscar registro de estoque por código
    @GetMapping(value = "/codigo/{codigo}", produces = MediaType.APPLICATION_JSON_VALUE)
    public RegistroEstoqueDTO buscarPorCodigo(@PathVariable("codigo") int codigo) throws NotFoundException {
        return registroEstoqueNegocio.pesquisaCodigo(codigo);
    }

    // GET - Buscar registros por tipo de movimento
    // Exemplo: /registro-estoque/movimento/COMPRA
    @GetMapping(value = "/movimento/{movimento}", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<RegistroEstoqueDTO> buscarPorMovimento(@PathVariable("movimento") MovimentoEstoqueDTO movimento) throws NotFoundException {
        return registroEstoqueNegocio.buscarPorMovimento(movimento);
    }

    // GET - Buscar registros por tipo de movimento e data
    // Exemplo: /registro-estoque/movimento/COMPRA/data/2025-01-15
    @GetMapping(value = "/movimento/{movimento}/data/{data}", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<RegistroEstoqueDTO> buscarPorMovimentoEData(
            @PathVariable("movimento") MovimentoEstoqueDTO movimento,
            @PathVariable("data") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) throws NotFoundException {
        return registroEstoqueNegocio.buscarPorMovimentoEData(movimento, data);
    }

    // GET - Buscar registros por produto (código do produto)
    // Exemplo: /registro-estoque/produto/1
    @GetMapping(value = "/produto/{codigoProduto}", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<RegistroEstoqueDTO> buscarPorProduto(@PathVariable("codigoProduto") int codigoProduto) throws NotFoundException {
        // Busca o produto completo usando o ProdutoNegocio
        ProdutoDTO produtoDTO = produtoNegocio.pesquisaCodigo(codigoProduto);
        
        // Converte para Entity para passar ao método do Negocio
        Produto produto = new Produto();
        produto.setCodigo(produtoDTO.getCodigo());
        produto.setNome(produtoDTO.getNome());
        produto.setCustoUnidade(produtoDTO.getCustoUnidade());
        produto.setValorEnergetico(produtoDTO.getValorEnergetico());
        produto.setEstoque(produtoDTO.getEstoque());
        produto.setEstoqueMinimo(produtoDTO.getEstoqueMinimo());
        
        return registroEstoqueNegocio.buscarPorProduto(produto);
    }

    // POST - Inserir novo registro de estoque (entrada ou saída)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public RegistroEstoqueDTO inserir(@RequestBody RegistroEstoqueDTO registroEstoqueDTO) throws NotValidDataException, NotFoundException {
        return registroEstoqueNegocio.inserir(registroEstoqueDTO);
    }

    // DELETE - Estornar registro de estoque (reverte a movimentação)
    // Nota: Este método estorna a quantidade no estoque mas NÃO exclui o registro do banco
    @DeleteMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RegistroEstoqueDTO> excluir(@RequestBody RegistroEstoqueDTO registroEstoqueDTO) throws NotValidDataException, NotFoundException {
        RegistroEstoqueDTO resultado = registroEstoqueNegocio.excluir(registroEstoqueDTO);
        return ResponseEntity.ok(resultado);
    }
}