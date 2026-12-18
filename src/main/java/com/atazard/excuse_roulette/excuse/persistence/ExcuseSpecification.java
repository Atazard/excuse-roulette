package com.atazard.excuse_roulette.excuse.persistence;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCriteria;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import org.springframework.data.jpa.domain.Specification;

public class ExcuseSpecification {

    ExcuseSpecification() {}

    static Specification<Excuse> hasCategory(ExcuseCategory excuseCategory) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("excuseCategory"), excuseCategory));
    }

    static Specification<Excuse> hasSeverity(ExcuseSeverity excuseSeverity) {
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("excuseSeverity"), excuseSeverity));
    }

    public static Specification<Excuse> matching(ExcuseCriteria excuseCriteria) {
        Specification<Excuse> specification = Specification.unrestricted();

        if (excuseCriteria.excuseCategory() != null) {
            specification = specification.and(ExcuseSpecification.hasCategory(excuseCriteria.excuseCategory()));
        }

        if (excuseCriteria.excuseSeverity() != null) {
            specification = specification.and(ExcuseSpecification.hasSeverity(excuseCriteria.excuseSeverity()));
        }

        return specification;
    }
}
