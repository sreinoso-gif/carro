public class carros1 {

    // Atributos
    private String marca;
    private String placa;
    private String modelo;
    private String color;
    private int anio;

    // Constructor
    public carros1(String marca, String placa, String modelo, String color, int anio) {
        this.marca = marca;
        this.placa = placa;
        this.modelo = modelo;
        this.color = color;
        this.anio = anio;
    }

    // Getters
    public String getMarca() {
        return marca;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public int getAnio() {
        return anio;
    }
}