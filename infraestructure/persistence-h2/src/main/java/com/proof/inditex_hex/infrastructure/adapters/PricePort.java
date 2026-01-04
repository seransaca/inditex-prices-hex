package com.proof.inditex_hex.infrastructure.adapters;

import com.proof.inditex_hex.domain.shared.Price;
import java.time.LocalDateTime;

public interface PricePort {

  Price findPrice(Long productId, Long brandId, LocalDateTime date);

}
