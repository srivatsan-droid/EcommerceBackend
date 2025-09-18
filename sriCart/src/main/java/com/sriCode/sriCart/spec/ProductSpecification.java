package com.sriCode.sriCart.spec;

import com.sriCode.sriCart.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.util.Locale;

public class ProductSpecification {

    public static Specification<Product> hasCategory(String category) {
        return (root, query, cb) -> {
            if (category == null || category.isEmpty()) {
                return cb.conjunction(); // no filtering if category is null/empty
            }
            return cb.equal(root.get("category"), category);
        };
    }

    public static Specification<Product> priceBetween(Double min, Double max) {
        return (root, query, cb) -> {
            if (min == null && max == null) {
                return cb.conjunction(); // no filtering
            }
            if (min != null && max != null) {
                return cb.between(root.get("price"), min, max);
            }
            if (min != null) {
                return cb.greaterThanOrEqualTo(root.get("price"), min);
            }
            return cb.lessThanOrEqualTo(root.get("price"), max);
        };
    }
    public static Specification<Product> hasNameOrDescriptionLike(String keyword) {
        return (root , query , cb) -> {
            if(keyword == null || keyword.isEmpty())
                return null;
            return cb.or(cb.like(root.get("name"),"%"+ keyword.toLowerCase() +"%"),cb.or(cb.like(root.get("description"),"%"+ keyword.toLowerCase() +"%"))
            );
        };
    }
    public static Specification<Product> hasMinRating(Double rating) {
        return (root, query, cb) -> {
            if (rating == null) {
                return cb.conjunction(); // no filtering
            }
            return cb.greaterThanOrEqualTo(root.get("rating"), rating);
        };
    }
}
