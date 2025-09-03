package br.edu.catolica.ppi.ms_product.service;

import br.edu.catolica.ppi.ms_product.domain.Product;
import br.edu.catolica.ppi.ms_product.dto.ProductDTO;
import br.edu.catolica.ppi.ms_product.exception.NotFoundException;
import br.edu.catolica.ppi.ms_product.exception.ProductAlreadyExistsException;
import br.edu.catolica.ppi.ms_product.mapper.ProductMapper;
import br.edu.catolica.ppi.ms_product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductDTO create(ProductDTO dto) {

        repository.findByDescriptionAndMaker(dto.getDescription(), dto.getMaker())
                .ifPresent(p -> { throw new ProductAlreadyExistsException("Produto já cadastrado para este fabricante"); });

        Product saved = repository.save(mapper.dtoToEntity(dto));
        return mapper.entityToDto(saved);
    }

    public List<ProductDTO> findAll() {
        return mapper.entityListToDto(repository.findAll());
    }

    public ProductDTO findById(Long id) {
        Product p = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));
        return mapper.entityToDto(p);
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        Product existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));


        repository.findByDescriptionAndMaker(dto.getDescription(), dto.getMaker())
                .filter(p -> !p.getId().equals(id))
                .ifPresent(p -> { throw new ProductAlreadyExistsException("Produto já cadastrado para este fabricante"); });

        existing.setDescription(dto.getDescription());
        existing.setMaker(dto.getMaker());
        existing.setPrice(dto.getPrice());

        return mapper.entityToDto(repository.save(existing));
    }

    public void delete(Long id) {
        Product p = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));
        repository.delete(p);
    }
}

