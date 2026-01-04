package com.proof.inditex_hex.usecases.impl;


import com.proof.inditex_hex.domain.shared.Price;
import com.proof.inditex_hex.infraestructure.dto.FindPriceRequestDTO;
import com.proof.inditex_hex.infraestructure.dto.PriceDTO;
import com.proof.inditex_hex.infrastructure.adapters.PricePort;
import com.proof.inditex_hex.mappers.RestPriceMapper;
import com.proof.inditex_hex.rest.helpers.FindPriceHelper;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class FindPriceHelperImpl implements FindPriceHelper {

  private RestPriceMapper restPriceMapper;
  private PricePort pricePort;

  @Override
  public ResponseEntity<PriceDTO> findPrice(FindPriceRequestDTO findProductRequest) {

    Price price = restPriceMapper.mapDTOToPrice(findProductRequest);

    Price priceReturned = pricePort.findPrice(price.getId(), price.getBrandId(),
        price.getDate());

    return ResponseEntity.ok(restPriceMapper.mapPriceToPriceDTO(priceReturned));
  }
}
