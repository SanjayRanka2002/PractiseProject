package com.example.ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecommerce.Model.CategoryModel;

@Repository
public interface CategoryRepo extends JpaRepository< CategoryModel, Long> {
	boolean existsByCatname(String catname);
}
