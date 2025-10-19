public class Main {
    public static void main(String[] args) {
        GrosseZahlen gz = new GrosseZahlen();

        int[] sum = gz.addieren(
                new int[]{1,3,0,0,0,0,0,0,0},
                new int[]{8,7,0,0,0,0,0,0,0});
        int[] diff = gz.subtrahieren(
                new int[]{8,3,0,0,0,0,0,0,0},
                new int[]{5,4,0,0,0,0,0,0,0});
        int[] prod = gz.multiplizieren(
                new int[]{2,3,6,0,0,0,0,0,0}, 2);
        int[] div = gz.dividieren(
                new int[]{2,3,6,0,0,0,0,0,0}, 2);

        System.out.print("Summe: "); gz.printArray(sum);
        System.out.print("Differenz: "); gz.printArray(diff);
        System.out.print("Produkt: "); gz.printArray(prod);
        System.out.print("Division: "); gz.printArray(div);
    }
}