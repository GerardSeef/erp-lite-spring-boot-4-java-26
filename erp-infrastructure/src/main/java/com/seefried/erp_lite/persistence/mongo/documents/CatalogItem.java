package com.seefried.erp_lite.persistence.mongo.documents;

import lombok.Builder;

@Builder
public record CatalogItem(

        String id,
        String code,
        String value,
        String description,
        Integer displayOrder,
        CatalogItemMetadata metadata
) {
}