package ua.edu.ucu.apps.week8seminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ua.edu.ucu.apps.week8seminar.model.Flower;
@Repository
public interface  FlowerRepository extends JpaRepository<Flower, Integer> {

}
