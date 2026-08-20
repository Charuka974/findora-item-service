package com.findora.services.item_service.dto;

import com.findora.services.item_service.enums.ItemType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemRequest {
    private String title;
    private String description;
    private String category;
    private ItemType type;
    private String location;
    private LocalDateTime date;
    private String imageUrl;
    private Long reportedBy;
}