package Service;

import Models.Car;

public interface CRUD {
//    C-Create
    String createCar();
//    R-Reade
    Car getCarById(Long id);
    Car []getAllCars();
//    U-Update
    String updateCar(Long id, Car car);
//    D-Delete
    String deleteCarByid(Long id);
}
