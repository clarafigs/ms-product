package br.edu.catolica.ppi.ms_product.mapper;

import br.edu.catolica.ppi.ms_product.domain.Product;
import br.edu.catolica.ppi.ms_product.dto.ProductDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product dtoToEntity(ProductDTO dto);
    ProductDTO entityToDto(Product entity);
    List<ProductDTO> entityListToDto(List<Product> entities);
}

