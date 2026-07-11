package com.example.ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecommerce.Model.ClientModel;

@Repository
public interface  ClientRepo  extends JpaRepository<ClientModel, Long> {
	 ClientModel findByEmail(String email);
}
