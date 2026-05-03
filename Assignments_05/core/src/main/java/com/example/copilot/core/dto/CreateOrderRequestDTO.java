package com.example.copilot.core.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequestDTO {
    private Long userId; // Simple representation assuming we pass userId, normally we get from security context
    private List<OrderItemRequestDTO> items;
}
