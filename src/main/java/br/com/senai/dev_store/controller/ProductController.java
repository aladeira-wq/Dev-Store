package br.com.senai.dev_store.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.senai.dev_store.Repository.ProductRepository;
import br.com.senai.dev_store.entity.Product;
import br.com.senai.dev_store.exception.Response;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/products")
public class ProductController {

  @Autowired
  private ProductRepository repository;

  @PostMapping //
  public Response criaProduto(@RequestBody Product entity) {
    repository.save(entity);
    return new Response(201, "Produto criado com sucesso");
  }

  @GetMapping
  public List<Product> retornaTodos() {
    return repository.findAll();

  }

  @PutMapping("/{id}")
  public Response Atualizar(@PathVariable Long id, @RequestBody Product entity) {

    if (!repository.existsById(id)) {
      return new Response(404, "Produto não encontrado");
    }

    Product productAntigo = repository.findById(id).get();

    if (entity.getDescricao() != null) {
      productAntigo.setDescricao(entity.getDescricao());
    }

    if (entity.getDescricao() != null) {
      productAntigo.setDataCadastro(entity.getDataCadastro());
    }

    if (entity.getDescricao() != null) {
      productAntigo.setPreco(entity.getPreco());
    }

    repository.save(productAntigo);

    return new Response(200, "produto atualizado!");

  }

  @DeleteMapping("/{id}")
  public Response deleteProduto(@PathVariable long id) {
    if (!repository.existsById(id)) {
      return new Response(404, "Produto não encontrado");
    }

    repository.deleteById(id);

    ResponseEntity.noContent().build();

    return new Response(404, "Produto deletado");

  }

}
