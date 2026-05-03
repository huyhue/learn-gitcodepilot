package com.example.copilot.api.workflow;

import com.example.copilot.api.BaseIntegrationTest;
import com.example.copilot.core.dto.CreateOrderRequestDTO;
import com.example.copilot.core.dto.OrderDTO;
import com.example.copilot.core.dto.OrderItemRequestDTO;
import com.example.copilot.core.entity.Product;
import com.example.copilot.core.entity.User;
import com.example.copilot.core.enums.OrderStatus;
import com.example.copilot.service.repository.ProductRepository;
import com.example.copilot.service.repository.UserRepository;
import com.example.copilot.service.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class E2EWorkflowTest extends BaseIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderService orderService;

    @Test
    public void testFullOrderWorkflow() {
        // 1. Create a User
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john.e2e@example.com");
        user.setPassword("secret");
        user = userRepository.save(user);

        // 2. Create a Product
        Product product = new Product();
        product.setName("Gaming Laptop");
        product.setPrice(new BigDecimal("1500.00"));
        product.setStockQuantity(10);
        product = productRepository.save(product);

        // 3. Place an Order for that product
        CreateOrderRequestDTO request = new CreateOrderRequestDTO();
        request.setUserId(user.getId());
        
        OrderItemRequestDTO itemRequest = new OrderItemRequestDTO();
        itemRequest.setProductId(product.getId());
        itemRequest.setQuantity(2);
        request.setItems(Collections.singletonList(itemRequest));

        OrderDTO order = orderService.placeOrder(request);

        // 4. Verify order status and product stock
        assertNotNull(order.getId());
        assertEquals(OrderStatus.PENDING, order.getStatus());

        Product updatedProduct = productRepository.findById(product.getId()).orElseThrow();
        assertEquals(8, updatedProduct.getStockQuantity());
    }
}
