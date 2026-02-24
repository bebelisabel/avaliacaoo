package br.com.senai.dev_store.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.dev_store.entity.Product;
import br.com.senai.dev_store.exceptions.Response;
import br.com.senai.dev_store.repository.ProductRepository;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @PostMapping
    public Response criaProduct(@RequestBody Product entity) {
        repository.save(entity);
        return new Response(201, "produto criado com sucesso");
    }

    @GetMapping
    public List<Product> retornaTodos() {
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public Response atualizaProduct(@PathVariable Long id, @RequestBody Product entity) {

        if (!repository.existsById(id)) {
            return new Response(404, "Produto não encontrado");
        }
        Product productAntigo = repository.findById(id).get();

        if (entity.getDescricao() != null) {
            productAntigo.setDescricao(entity.getDescricao());
        }

        if (entity.getDataCadastro() != null) {
            productAntigo.setDataCadastro(entity.getDataCadastro());
        }

        if (entity.getPreco() != null) {
            productAntigo.setPreco(entity.getPreco());
        }

        repository.save(productAntigo);

        return new Response(200, "Produto atualizado");
    }

    @DeleteMapping("/{id}")
    public Response deleteProduto(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return new Response(404, "Produto não encontrado");
        }
        repository.deleteById(id);

        return new Response(204, "Produto deletado");
    }

}