package br.com.carstore.runner;

import br.com.carstore.dao.CarJpaDAO;
import br.com.carstore.model.CarDTO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final CarJpaDAO car;

    public StartupRunner(CarJpaDAO Car) {

        this.car = Car;

    }

    @Override
    public void run(String... args) throws Exception {
        car.save(new CarDTO("Fusca", "Azul"));
        car.save(new CarDTO("Civic", "Preto"));
        System.out.println(car.findAll());
    }
}