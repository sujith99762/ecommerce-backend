package com.sujith.shop;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {"spring.datasource.url=jdbc:h2:mem:test", "shop.import=false"})
class ShopApplicationTests {
    @Test
    void contextLoads() {
    }
}
