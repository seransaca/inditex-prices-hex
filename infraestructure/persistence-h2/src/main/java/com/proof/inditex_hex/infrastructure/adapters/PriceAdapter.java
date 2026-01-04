package com.proof.inditex_hex.infrastructure.adapters;

import com.proof.inditex_hex.domain.exceptions.BrandNotFoundException;
import com.proof.inditex_hex.domain.exceptions.PricesNotFoundException;
import com.proof.inditex_hex.domain.exceptions.ProductNotFoundException;
import com.proof.inditex_hex.domain.shared.Price;
import com.proof.inditex_hex.infrastructure.entities.PricesEntity;
import com.proof.inditex_hex.infrastructure.mappers.DomainPriceMapper;
import com.proof.inditex_hex.infrastructure.repositories.PriceRepository;
import java.time.LocalDateTime;
import java.util.Comparator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class PriceAdapter implements PricePort {

  private PriceRepository priceRepository;
  private DomainPriceMapper domainPriceMapper;

  @Override
  public Price findPrice(Long productId, Long brandId, LocalDateTime date) {

    if (!priceRepository.existsByProductId(productId)) {
      throw new ProductNotFoundException(productId);
    }

    if (!priceRepository.existsByBrandId(brandId)) {
      throw new BrandNotFoundException(brandId);
    }

    return priceRepository.findByProductIdAndBrandIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            productId, brandId, date, date)
        .stream()
        .sorted(Comparator.comparing(PricesEntity::getStartDate).reversed())
        .max(Comparator.comparing(PricesEntity::getPriority))
        .map(priceEntity -> domainPriceMapper.mapProductEntityToProduct(priceEntity, date))
        .orElseThrow(() -> new PricesNotFoundException(productId, brandId, date));
  }

}
