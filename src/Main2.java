public class Main2 {
    public static void main(String[] args) {
        System.out.println("---- Prueba de Figuras ----");

        Rectangulo rectangulo = new Rectangulo(5, 3);
        Circulo circulo = new Circulo(4);

        System.out.println("Rectángulo:");
        System.out.println("Área: " + rectangulo.calcularArea());
        System.out.println("Perímetro: " + rectangulo.calcularPerimetro());

        System.out.println("\nCírculo:");
        System.out.println("Área: " + String.format("%.2f", circulo.calcularArea()));
        System.out.println("Perímetro: " + String.format("%.2f", circulo.calcularPerimetro()));
    }
}