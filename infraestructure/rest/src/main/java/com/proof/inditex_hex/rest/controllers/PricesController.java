package com.proof.inditex_hex.rest.controllers;


import com.proof.inditex_hex.infraestructure.dto.FindPriceRequestDTO;
import com.proof.inditex_hex.infraestructure.dto.PriceDTO;
import com.proof.inditex_hex.infraestructure.web.api.PriceApi;
import com.proof.inditex_hex.rest.helpers.FindPriceHelper;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class PricesController implements PriceApi {

  private FindPriceHelper findPriceHelper;

  @Override
  public ResponseEntity<PriceDTO> findPrice(FindPriceRequestDTO findPriceRequest) {
    return findPriceHelper.findPrice(findPriceRequest);
  }

}
