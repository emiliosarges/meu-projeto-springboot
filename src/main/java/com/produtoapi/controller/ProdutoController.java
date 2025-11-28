package com.produtoapi.controller;

import com.produtoapi.model.Produto;
import com.produtoapi.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	@Autowired
	private ProdutoService produtoService;

	@GetMapping // READ
	public List<Produto> listarTodos() {
		return produtoService.listarTodos();
	}

	@PostMapping // CREATE
	public Produto salvar(@RequestBody Produto produto) {
		return produtoService.salvar(produto);
	}

	@PutMapping("/{id}")
	public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {
		return produtoService.atualizar(id, produto);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		produtoService.deletar(id);
	}

	@GetMapping("/{id}") // Lista um produto espefífico
	public Optional<Produto> findById(@PathVariable Long id) {
		return produtoService.findById(id);
	}

	// =================================================================================
	// ==========================BUSCAS DETALHADAS POR NOME DE
	// PRODUTO==================
	// =================================================================================
	@GetMapping("/buscarPorNome")
	public List<Produto> buscarPorNome(@RequestParam String valor) {
		return produtoService.findByNome(valor);
	}

	@GetMapping("/buscarPorNomeContendo")
	public List<Produto> buscaPorNomeContendo(@RequestParam String valor) {
		return produtoService.findByNomeContaining(valor);
	}

	@GetMapping("/buscarPorNomeEStatus")
	public List<Produto> buscaPornomeEStatus(@RequestParam String nome, @RequestParam String status) {
		return produtoService.findByNomeAndStatus(nome, status);
	}

	@GetMapping("/bucarPorNomeComecandoCom")
	public List<Produto> bucarPorNomeComecandoCom(@RequestParam String valor) {
		return produtoService.findByNomeStartingWith(valor);
	}

	@GetMapping("/buscarPorNomeTerminandoCom")
	public List<Produto> buscarPorNomeTerminandoCom(@RequestParam String valor) {
		return produtoService.findByNomeEndingWith(valor);
	}

	// =================================================================================
	// ==========================BUSCAS DETALHADAS POR PRECO DE
	// PRODUTO=================
	// =================================================================================

	@GetMapping("/buscarPorPreco")
	public List<Produto> buscarPorPreco(@RequestParam Double valor) {
		return produtoService.findByPreco(valor);
	}

	@GetMapping("/buscarPorPrecoMaiorQue")
	public List<Produto> buscarPorPrecoMaiorQue(@RequestParam Double valor) {
		return produtoService.findByPrecoGreaterThan(valor);
	}

	@GetMapping("/buscarPorPrecoMenorQue")
	public List<Produto> buscarPorPrecoMenorQue(@RequestParam Double valor) {
		return produtoService.findByPrecoLessThan(valor);
	}

	@GetMapping("/buscarTotalPreco")
	public Double buscarTotalPreco() {
		return produtoService.buscarTotalPreco();
	}
	
	// =================================================================================
	// ==========================BUSCAS DETALHADAS POR QUANTIDADE DE
	// PRODUTO=================
	// =================================================================================
	
	@GetMapping("/buscarPorQuantidade")
	public List<Produto> buscarPorQuantidade(@RequestParam Integer valor) {
		return produtoService.findByQuantidade(valor); 
	}
	
	@GetMapping("/buscarPorQuantidadeMaiorQue")
	public List<Produto> buscarPorQuantidadeMaiorQue(@RequestParam Integer valor) {
		return produtoService.findByQuantidadeGreaterThan(valor);
	}
	
	@GetMapping("/buscarPorQuantidadeMenorQue")
	public List<Produto> buscarPorQuantidadeMenorQue(@RequestParam Integer valor) {
		return produtoService.findByQuantidadeLessThan(valor);
	}
	
	@GetMapping("/buscarTotalQuantiadeProdutos")
	public Long buscarTotalQuantiade() {
		return produtoService.findTotalQuantidade();
	}
	
	// =================================================================================
	// ==========================BUSCAS DETALHADAS POR STATUS E PRECO
	// =================================================================================
	
	@GetMapping("/buscarPorStatus")
	public List<Produto> burcarPorStatus(@RequestParam(required = false) String valor) { 
		return produtoService.findByStatus(valor);
	}
	
	@GetMapping("/buscarPorStatusNulo")
	public List<Produto> buscarPorStatusNulo() {
		return produtoService.findByStatusIsNull();
	}
	
	@GetMapping("/buscarPorPrecoEStatus")
	public List<Produto> buscarPorPrecoEStatus(@RequestParam Double preco, @RequestParam String status) {
		return produtoService.findByPrecoAndStatus(preco, status); 
	}
	
	@GetMapping("/buscarTotalProduto")
	public Long buscarTotalProduto() {
		return produtoService.count();
	}
	
	@GetMapping("/buscarPorStatusPadrao")
	public List<Produto> buscarPorStatusPadrao(@RequestParam(defaultValue = "disponível") String valor) {
		return produtoService.findByStatus(valor);
	}
}
