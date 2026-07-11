package com.example.ecommerce.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categories")
public class CategoryModel {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private Long id;
private String  catname;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getCatname() {
	return catname;
}
public void setCatname(String catname) {
	this.catname = catname;
}


}
