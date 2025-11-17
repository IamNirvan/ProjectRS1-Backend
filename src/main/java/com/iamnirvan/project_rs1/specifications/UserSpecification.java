package com.iamnirvan.project_rs1.specifications;

import com.iamnirvan.project_rs1.data.entity.core.User;
import com.iamnirvan.project_rs1.data.models.dto.request.core.FilterUserRequest;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserSpecification {
    public static Specification<User> userSpecification(FilterUserRequest request) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            Optional.ofNullable(request.getEmail())
                    .ifPresent(email -> predicates.add(
                            criteriaBuilder.like(criteriaBuilder.lower(root.get("email")),
                                    "%" + email.toLowerCase() + "%")
                    ));

            Optional.ofNullable(request.getRoleId())
                    .ifPresent(roleId -> predicates.add(
                            criteriaBuilder.equal(root.get("role").get("id"), roleId)
                    ));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
