package com.dbs.rental.repository;

import com.dbs.rental.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
//Interfaces that talk directly to the database (using Spring Data JPA). Example: EquipmentRepository,
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
