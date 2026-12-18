package com.atazard.excuse_roulette.excuse.persistence;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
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
