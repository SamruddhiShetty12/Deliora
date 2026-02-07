package com.deliora.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deliora.model.Restaurant;
@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant,Integer> {

}
