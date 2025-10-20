public class main{
    public static car[] getCarByBrend(car[] cars, String brend) {
        int k = 0;
        for (car car : cars) {
            if (car.getbrand().equals(brend)) {
                k++;
            }
        }

        car[] result = new car[k];
        int i = 0;
        for (car car : cars) {
            if (car.getbrand().equals(brend)) {
                result[i++] = car;
            }
        }
        return result;
    }

    public static void main(String[] args) {

        car[] cars = {
            new car(1, "Toyota", "Camry", 7, "Black", 30000, "b123bhb"),
            new car(2, "Honda", "Civic", 8, "White", 10000, "p456ptg"),
            new car(3, "Toyota", "Corolla", 9, "Red", 20000, "r342ufh")
        };

        car[] toyotacars = getCarByBrend(cars, "Toyota");
        System.out.println("Найдено Toyota: " + toyotacars.length);
    }
}
