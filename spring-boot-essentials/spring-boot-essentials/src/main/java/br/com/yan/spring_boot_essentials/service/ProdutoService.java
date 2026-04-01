package br.com.yan.spring_boot_essentials.service;

import br.com.yan.spring_boot_essentials.database.model.ProdutoEntity;
import br.com.yan.spring_boot_essentials.dto.ProdutoDto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProdutoService {

    private static final List<ProdutoEntity> PRODUTOS = new ArrayList<>()

            static{
            PRODUTOS.add(ProdutoEntity.builder()
                    .id(1)
                    .nome("Notebook")
                    .preco(new BigDecimal(5000))
                    .quantidade(10)
                    .build());
            PRODUTOS.add(ProdutoEntity.builder()
                    .id(2)
                    .nome("Notebook")
                    .preco(new BigDecimal(7000))
                    .quantidade(10)
                    .build());
            PRODUTOS.add(ProdutoEntity.builder()
                    .id(3)
                    .nome("Notebook")
                    .preco(new BigDecimal(500))
                    .quantidade(10)
                    .build());

}

    public static List<ProdutoEntity> findAll() {
        return new ArrayList<>(PRODUTOS);
    }

    public ProdutoEntity createProduct(ProdutoDto produtoDto){

        Integer identificador = PRODUTOS.stream()
                .mapToInt(ProdutoEntity::getId)
                .max()
                .orElse(0) + 1;

        ProdutoEntity novoProduct = ProdutoEntity.buider()
                .id(identificador)
                .nome(produtoDto.getNome())
                .preco(produtoDto.getPreco())
                .quantidade(produtoDto.getQuantidade())
                .build()

                PRODUTOS.add(novoProduct);
        return novoProduct;
    }

    public ProdutoEntity atualizarProduto(ProdutoDto produtoDto, Integer id){
        ProdutoEntity produto = PRODUTOS.stream()
                .filter( p -> p.getId().equals(id))
                .findAny()
                .orElseThrow(() -> new RuntimeException("Produto nao ncontrado"));

        produto.setNome(produtoDto.getNome());
        produto.setPreco(produtoDto.getPreco());
        produto.setQuantidade(produtoDto.getQuantidade());

        return produto;
    }
}
