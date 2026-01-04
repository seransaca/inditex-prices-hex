package com.proof.inditex_hex.mappers;


import com.proof.inditex_hex.domain.commons.ProductMapperConfig;
import com.proof.inditex_hex.domain.shared.Price;
import com.proof.inditex_hex.infraestructure.dto.FindPriceRequestDTO;
import com.proof.inditex_hex.infraestructure.dto.PriceDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = ProductMapperConfig.class)
public interface RestPriceMapper {

  @Mapping(source = "productId", target = "id")
  @Mapping(source = "date", target = "date", dateFormat = "yyyy-MM-dd HH:mm")
  @Mapping(target = "startDate", ignore = true)
  @Mapping(target = "endDate", ignore = true)
  @Mapping(target = "priceList", ignore = true)
  @Mapping(target = "price", ignore = true)
  Price mapDTOToPrice(FindPriceRequestDTO findPriceRequestDTO);

  @Mapping(source = "id", target = "productId")
  @Mapping(source = "priceList", target = "priceId")
  @Mapping(source = "startDate", target = "dateStart", dateFormat = "yyyy-MM-dd HH:mm:ss")
  @Mapping(source = "endDate", target = "dateEnd", dateFormat = "yyyy-MM-dd HH:mm:ss")
  PriceDTO mapPriceToPriceDTO(Price price);

}
