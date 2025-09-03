import Enums.CarType;
import Models.Car;
import Service.CRUD;
import Service.IMLP.CarImpl;

import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CRUD carService = new CarImpl();
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("Car CRUD Menu");
            System.out.println("1-Добавить");
            System.out.println("2-Все машины");
            System.out.println("3-Искать по ID");
            System.out.println("4-Обновить инф-ю про машину");
            System.out.println("5-Удалить машину");
            System.out.println("0-Остановить");
            System.out.print("Выберите: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                if (choice == 1) {
                    System.out.println(carService.createCar());

                } else if (choice == 2) {
                    Car[] cars = carService.getAllCars();
                    if (cars.length == 0) {
                        System.out.println("Машин ещё нет");
                    } else {
                        for (Car car : cars) {
                            car.printInfo();
                        }
                    }

                } else if (choice == 3) {
                    try {
                        System.out.print("Введите ID машины: ");
                        Long id = Long.parseLong(scanner.nextLine());
                        Car car = carService.getCarById(id);
                        if (car != null) car.printInfo();
                        else System.out.println("Машины с таким ID нет");
                    } catch (NumberFormatException e) {
                        System.out.println("Введите только цифры!");
                    }

                } else if (choice == 4) {
                    try {
                        System.out.print("Введите ID машины что-бы обновить: ");
                        Long updateId = Long.parseLong(scanner.nextLine());
                        System.out.print("Новая модель: ");
                        String model = scanner.nextLine();
                        System.out.print("Новое имя: ");
                        String name = scanner.nextLine();
                        System.out.print("Новая цена: ");
                        double price = Double.parseDouble(scanner.nextLine());

                        LocalDate issuedDate = LocalDate.now();
                        CarType carType = CarType.SEDAN;
                        Car newCar = new Car(updateId, model, name, price, issuedDate, carType);

                        System.out.println(carService.updateCar(updateId, newCar));
                    } catch (NumberFormatException e) {
                        System.out.println("Введите только цифры!");
                    }

                } else if (choice == 5) {
                    try {
                        System.out.print("Введите ID машины что-бы удалить: ");
                        Long deleteId = Long.parseLong(scanner.nextLine());
                        System.out.println(carService.deleteCarByid(deleteId));
                    } catch (NumberFormatException e) {
                        System.out.println("Введите только цифры!");
                    }

                } else if (choice == 0) {
                    System.out.println("Остановлено");

                } else {
                    System.out.println("Непраильный выбор! Введите ещё раз");
                }

            } catch (NumberFormatException e) {
                System.out.println("Введите только цифры!");
            } catch (Exception e) {
                System.out.println("Неизвестная ошибка: " + e.getMessage());
            }
        }
    }
}
