package com.seefried.erp_lite.persistence.mongo.documents;

import lombok.Builder;

@Builder
public record ProductSpecifications(

        String processor,
        String ram,
        String storage,
        String display,
        String weight
) {
}