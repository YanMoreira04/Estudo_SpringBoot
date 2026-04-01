package br.com.yan.spring_boot_essentials.Controller;


import br.com.yan.spring_boot_essentials.database.model.ProdutoEntity;
import br.com.yan.spring_boot_essentials.dto.ProdutoDto;
import br.com.yan.spring_boot_essentials.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import java.util.List;
@RequestController
@RequestMapping
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoservice;

    @GetMapping
    @ResponseStatus(HttpStauts.ok)
    public List<ProdutoEntity> findAll(){
        return produtoservice.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoEntity createProduct(@RequestBody ProdutoDto produtoDto){
        return produtoservice.crateProduct(produtoDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoEntity updateProduct(@PathVariable Integer id, @RequestBody ProdutoDto produtoDto) throws NotFoundException{
        return produtoservice.atualizarProduto(produtoDto,id );
    }
}
