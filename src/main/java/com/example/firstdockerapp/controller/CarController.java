package com.example.firstdockerapp.controller;

import com.example.firstdockerapp.model.Car;
import com.example.firstdockerapp.repository.CarRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @GetMapping
    public List<Car> getAll(){
        return carRepository.findAll();
    }

    @GetMapping("/{id}")
    @Cacheable(value = "carCache", key = "#id")
    public Car getById(@PathVariable Long id){
        System.out.println("This is reading from DB !");
        return carRepository.findById(id).orElseThrow(()->new IllegalStateException("Car not found!"));
    }

    @PostMapping
    public String create(@RequestBody Car car){
        Car newCar  = new Car();
        newCar.setBrand(car.getBrand());
        newCar.setModel(car.getModel());
        newCar.setProductionYear(car.getProductionYear());
        carRepository.save(car);
        return "Car successfully added!";
    }


    @DeleteMapping("/{id}")
    public String create(@PathVariable Long id){
        carRepository.deleteById(id);
        return "Car successfully deleted!";
    }

}
