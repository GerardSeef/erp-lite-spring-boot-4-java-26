package com.seefried.erp_lite.persistence.mongo.documents;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record CatalogItemMetadata(

        String icon,
        String color,
        List<String> nextStatuses,
        BigDecimal fee
) {
}