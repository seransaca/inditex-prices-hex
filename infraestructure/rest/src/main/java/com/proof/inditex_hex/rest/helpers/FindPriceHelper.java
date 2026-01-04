package com.proof.inditex_hex.rest.helpers;

import com.proof.inditex_hex.infraestructure.dto.FindPriceRequestDTO;
import com.proof.inditex_hex.infraestructure.dto.PriceDTO;
import org.springframework.http.ResponseEntity;

public interface FindPriceHelper {

  ResponseEntity<PriceDTO> findPrice(FindPriceRequestDTO findPriceRequest);

}
