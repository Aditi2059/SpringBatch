package com.batch.example.bootBatchExample.config;

import com.batch.example.bootBatchExample.model.Product;
import com.sun.source.tree.TryTree;
import org.springframework.batch.item.ItemProcessor;

public class CustomItemProcessor implements ItemProcessor<Product, Product> {
    @Override
    public Product process(Product item) throws Exception {

        try{
            int discountPer = Integer.parseInt(item.getDiscount().trim());
            double orgPrice = Double.parseDouble(item.getPrice().trim());
            double discount = (discountPer/100)*orgPrice;
            double finalPrice = orgPrice - discount;
            item.setDiscounted_price(String.valueOf(finalPrice));
        }
        catch (NumberFormatException ex) {
            ex.printStackTrace();
        }
        return item;
    }
}
