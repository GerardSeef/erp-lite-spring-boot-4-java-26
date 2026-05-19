package com.seefried.erp_lite.persistence.mongo.documents;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "product_documents")
public class ProductInCatalogDocument {

    @Id
    private String id;

    private Boolean active;

    private String sku;

    private String name;

    private String description;

    private String categoryId;

    private String categoryName;

    private BigDecimal price;

    private String currency;

    private Integer stock;

    private String imageUrl;

    private ProductSpecifications specifications;

    private List<String> tags;

    private Instant createdAt;

    private Instant updatedAt;
}