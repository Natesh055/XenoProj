package com.example.crm.CrmApplication.repository;




import com.example.crm.CrmApplication.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> { }
