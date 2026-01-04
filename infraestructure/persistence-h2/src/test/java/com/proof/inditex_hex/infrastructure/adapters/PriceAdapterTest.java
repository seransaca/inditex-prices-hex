package com.proof.inditex_hex.infrastructure.adapters;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import com.proof.inditex_hex.domain.exceptions.BrandNotFoundException;
import com.proof.inditex_hex.domain.exceptions.PricesNotFoundException;
import com.proof.inditex_hex.domain.exceptions.ProductNotFoundException;
import com.proof.inditex_hex.domain.shared.Price;
import com.proof.inditex_hex.infrastructure.entities.PricesEntity;
import com.proof.inditex_hex.infrastructure.mappers.DomainPriceMapper;
import com.proof.inditex_hex.infrastructure.repositories.PriceRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class PriceAdapterTest {

  @Mock
  private PriceRepository priceRepository;

  @Mock
  private DomainPriceMapper domainPriceMapper;

  @InjectMocks
  private PriceAdapter priceAdapter;

  @Test
  public void testFindPrice() {
    LocalDateTime now = LocalDateTime.now();
    List<PricesEntity> list = new ArrayList<>();
    PricesEntity entity = PricesEntity.builder()
        .productId(1L)
        .brandId(1L)
        .startDate(now)
        .endDate(now.plusHours(2))
        .priceList(1)
        .priority(1)
        .price(10.00)
        .curr("EUR")
        .build();
    list.add(entity);

    when(priceRepository.existsByProductId(anyLong())).thenReturn(true);
    when(priceRepository.existsByBrandId(anyLong())).thenReturn(true);
    when(
        priceRepository.findByProductIdAndBrandIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            anyLong(), anyLong(), any(LocalDateTime.class), any(LocalDateTime.class)))
        .thenReturn(list);

    when(domainPriceMapper.mapProductEntityToProduct(any(PricesEntity.class),
        any(LocalDateTime.class)))
        .thenReturn(Price.builder()
            .id(1L)
            .brandId(1L)
            .date(now)
            .priceList(1L)
            .price("10.00")
            .endDate(now.plusHours(2))
            .startDate(now)
            .build());

    Price price = priceAdapter.findPrice(1L, 1L, now);

    assertEquals(price.getId(), entity.getProductId());
    assertEquals(price.getBrandId(), entity.getBrandId());
    assertEquals(price.getDate(), now);
    assertEquals(price.getPriceList(), Long.valueOf(entity.getPriceList()));
    assertEquals(price.getPrice(), "10.00");
    assertEquals(price.getEndDate(), entity.getEndDate());
    assertEquals(price.getStartDate(), entity.getStartDate());
  }

  @Test
  public void testFindPriceWithMultiplePrices() {
    LocalDateTime now = LocalDateTime.now();
    List<PricesEntity> list = new ArrayList<>();
    PricesEntity entity = PricesEntity.builder()
        .productId(1L)
        .brandId(1L)
        .startDate(now)
        .endDate(now.plusHours(2))
        .priceList(1)
        .priority(1)
        .price(10.00)
        .curr("EUR")
        .build();
    PricesEntity entity2 = PricesEntity.builder()
        .productId(2L)
        .brandId(1L)
        .startDate(now)
        .endDate(now.plusHours(2))
        .priceList(1)
        .priority(2)
        .price(15.00)
        .curr("EUR")
        .build();
    list.add(entity);
    list.add(entity2);

    when(priceRepository.existsByProductId(anyLong())).thenReturn(true);
    when(priceRepository.existsByBrandId(anyLong())).thenReturn(true);
    when(
        priceRepository.findByProductIdAndBrandIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            anyLong(), anyLong(), any(LocalDateTime.class), any(LocalDateTime.class)))
        .thenReturn(list);

    when(domainPriceMapper.mapProductEntityToProduct(any(PricesEntity.class),
        any(LocalDateTime.class)))
        .thenReturn(Price.builder()
            .id(2L)
            .brandId(1L)
            .date(now)
            .priceList(1L)
            .price("15.00")
            .endDate(now.plusHours(2))
            .startDate(now)
            .build());

    Price price = priceAdapter.findPrice(1L, 1L, now);

    assertEquals(price.getId(), entity2.getProductId());
    assertEquals(price.getBrandId(), entity2.getBrandId());
    assertEquals(price.getDate(), now);
    assertEquals(price.getPriceList(), Long.valueOf(entity2.getPriceList()));
    assertEquals(price.getPrice(), "15.00");
    assertEquals(price.getEndDate(), entity2.getEndDate());
    assertEquals(price.getStartDate(), entity2.getStartDate());
  }

  @Test
  public void testFindPrice_throwsProductNotFoundException() {
    when(priceRepository.existsByProductId(anyLong())).thenReturn(false);

    Assertions.assertThrows(ProductNotFoundException.class,
        () -> priceAdapter.findPrice(1L, 1L, LocalDateTime.now()));
  }

  @Test
  public void testFindPrice_throwsBrandNotFoundException() {
    when(priceRepository.existsByProductId(anyLong())).thenReturn(true);
    when(priceRepository.existsByBrandId(anyLong())).thenReturn(false);

    Assertions.assertThrows(BrandNotFoundException.class,
        () -> priceAdapter.findPrice(1L, 1L, LocalDateTime.now()));
  }

  @Test
  public void testFindPrice_throwsPricesNotFoundException() {
    when(priceRepository.existsByProductId(anyLong())).thenReturn(true);
    when(priceRepository.existsByBrandId(anyLong())).thenReturn(true);
    when(
        priceRepository.findByProductIdAndBrandIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            anyLong(), anyLong(), any(LocalDateTime.class), any(LocalDateTime.class)))
        .thenReturn(List.of());

    Assertions.assertThrows(PricesNotFoundException.class,
        () -> priceAdapter.findPrice(1L, 1L, LocalDateTime.now()));
  }

}
