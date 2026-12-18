package com.atazard.excuse_roulette.excuse;

import org.springframework.data.jpa.domain.Specification;

public class ExcuseSpecification {

    private ExcuseSpecification() {}

    public static Specification<Excuse> hasCategory(ExcuseCategory excuseCategory) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("excuseCategory"), excuseCategory));
    }

    public static Specification<Excuse> hasSeverity(ExcuseSeverity excuseSeverity) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("excuseSeverity"), excuseSeverity));
    }
}
