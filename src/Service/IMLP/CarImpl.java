package Service.IMLP;

import Enums.CarType;
import Models.Car;
import Service.CRUD;

import java.time.LocalDate;
import java.util.Scanner;

public class CarImpl implements CRUD {
    Car[] cars = new Car[100];
    int count = 0;
    Scanner scanner = new Scanner(System.in);

    @Override
    public String createCar() {
        if (count >= cars.length) {
            return "Склад заполнен";
        }
        System.out.print("Введите ID машины: ");
        Long id = Long.parseLong(scanner.nextLine());
        System.out.print("Введите модель машины: ");
        String model = scanner.nextLine();
        System.out.print("Введите имя машины: ");
        String name = scanner.nextLine();
        System.out.print("Введите цену машины: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Введите год производства машины: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите месц производства машины: ");
        int month = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите день когда была выпущена машина: ");
        int day = Integer.parseInt(scanner.nextLine());
        LocalDate issuedDate = LocalDate.of(year, month, day);

        System.out.println("Тип машины: 1-Седан, 2-Хэтчбэк, 3-Кроссовер, 4-Кабриолет");
        int typeChoice = Integer.parseInt(scanner.nextLine());
        CarType carType = switch (typeChoice) {
            case 1 -> CarType.SEDAN;
            case 2 -> CarType.HATCHBACK;
            case 3 -> CarType.CROSSOVER;
            case 4 -> CarType.CABRIOLET;
            default -> CarType.SEDAN;
        };

        cars[count] = new Car(id, model, name, price, issuedDate, carType);
        count++;
        return "Машина добавлена!";
    }


    @Override
    public Car getCarById(Long id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId().equals(id)) {
                return cars[i];
            }
        }
        return null;
    }

    @Override
    public Car[] getAllCars() {
        Car[] result = new Car[count];
        for (int i = 0; i < count; i++) {
            result[i] = cars[i];
        }
        return result;
    }

    @Override
    public String updateCar(Long id, Car newCar) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId().equals(id)) {
                cars[i].setModel(newCar.getModel());
                cars[i].setName(newCar.getName());
                cars[i].setPrice(newCar.getPrice());
                cars[i].setIssuedDate(newCar.getIssuedDate());
                cars[i].setCarType(newCar.getCarType());
                return "Инфа о машине обновлена!";
            }
        }
        return "Машина с ID " + id + " не найдена";
    }
    @Override
    public String deleteCarByid(Long id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId().equals(id)) {
                for (int j = i; j < count - 1; j++) {
                    cars[j] = cars[j + 1];
                }
                cars[count - 1] = null;
                count--;
                return "Машина успешно удалена";
            }
        }
        return "Машина с ID " + id + " не найдена";
    }
}
