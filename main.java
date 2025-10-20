import java.time.Year;
public class main {

    public static car[] getCarByBrend(car[] cars, String brend) {


        int count = 0;
        for (car car : cars) {
            if (car.getbrend().equals(brend)) {
                count++;
            }
        }

        car[] result = new car[count];
        int index = 0;
        for (car car : cars) {
            if (car.getbrend().equals(brend)) {
                result[index] = car;
                index++;
            }
        }
        return result;
    }

    public static car[] getCarByBrendAndYear(car[] cars, String brend, int years) {
        int count = 0;
        int currentYear = Year.now().getValue();

        // Подсчет
        for (car car : cars) {
            if (car.getbrend().equals(brend) &&
                (currentYear - car.getyear()) > years) {
                count++;
            }
        }


        car[] result = new car[count];
        int index = 0;
        for (car car : cars) {
            if (car.getbrend().equals(brend) &&
                (currentYear - car.getyear()) > years) {
                result[index] = car;
                index++;
            }
        }
        return result;
    }

    public static void main(String[] args) {

        car[] cars = {
            new car(1, "Toyota", "Camry", 2023, "Black", 30000, "b123bhb"),
            new car(2, "Honda", "Civic", 2018, "White", 10000, "p456ptg"),
            new car(3, "Toyota", "Corolla", 2017, "Red", 20000, "r342ufh"),
            new car(4, "Skoda", "Rapid", 2025, "Green", 40000, "t678ufh")
        };


        car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Найдено Toyota: " + toyotaCars.length);

        car[] oldToyotaCars = getCarByBrendAndYear(cars, "Toyota", 5);
        System.out.println("Toyota старше 5 лет: " + oldToyotaCars.length);
    }
}
