package com.app.raghu.entity;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.core.annotation.Order;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="probtab")
public class Product {
	
	@Id
	@Column(name="pid")
	private int probId;
	
	@Column(name="pcode")
	private String prodcode;
	
	@ElementCollection
	@CollectionTable(
			name="product_colors",
			joinColumns = @JoinColumn(name="piFk")
			)
	@OrderColumn(name="pos")//index
	@Column(name="data")
	private List<String> colors;
	
	@ElementCollection
	@CollectionTable(
			name="product_models",
			joinColumns = @JoinColumn(name="piFk")
            )
	@Column(name="model")
	private Set<String> models;
	
	@ElementCollection
	@CollectionTable(
			name="product_details",
			joinColumns = @JoinColumn(name="piFk")
			)
	@MapKeyColumn(name="code")
	@Column(name="detail")
	private Map<String,String> details;

}
