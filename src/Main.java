public class Main {

    public static void main(String[] args) {

        // Crear 3 carros
        carros1 carro1 = new carros1("Toyota", "P123ABC", "Corolla", "Blanco", 2022);
        carros1 carro2 = new carros1("Honda", "P456DEF", "Civic", "Negro", 2021);
        carros1 carro3 = new carros1("Ford", "P789GHI", "Mustang", "Rojo", 2023);

        // Mostrar carro 1
        System.out.println("=== Carro 1 ===");
        System.out.println("Marca: " + carro1.getMarca());
        System.out.println("Placa: " + carro1.getPlaca());
        System.out.println("Modelo: " + carro1.getModelo());
        System.out.println("Color: " + carro1.getColor());
        System.out.println("Año: " + carro1.getAnio());

        System.out.println();

        // Mostrar carro 2
        System.out.println("=== Carro 2 ===");
        System.out.println("Marca: " + carro2.getMarca());
        System.out.println("Placa: " + carro2.getPlaca());
        System.out.println("Modelo: " + carro2.getModelo());
        System.out.println("Color: " + carro2.getColor());
        System.out.println("Año: " + carro2.getAnio());

        System.out.println();

        // Mostrar carro 3
        System.out.println("=== Carro 3 ===");
        System.out.println("Marca: " + carro3.getMarca());
        System.out.println("Placa: " + carro3.getPlaca());
        System.out.println("Modelo: " + carro3.getModelo());
        System.out.println("Color: " + carro3.getColor());
        System.out.println("Año: " + carro3.getAnio());
    }
}