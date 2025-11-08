package com.batch.example.bootBatchExample.config;

import com.batch.example.bootBatchExample.model.Product;
import org.springframework.batch.item.ItemProcessor;

public class CustomItemProcessor implements ItemProcessor<Product, Product> {
    @Override
    public Product process(Product item) throws Exception {
        int discountPer = Integer.parseInt(item.getDiscount());
        double orgPrice = Double.parseDouble(item.getPrice());
        double discount = (discountPer/100)*orgPrice;
        double finalPrice = orgPrice-discount;
        item.setDiscounted_price(String.valueOf(finalPrice));
        return item;
    }
}
