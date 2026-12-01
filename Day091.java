public class Days91 {
    public static void main(String[] args) {
        double[] angka = {4.2, 4.5, 4.8,};

        System.out.println("Angka\tceil\tfloor\tround");
        for (double x : angka) {
            System.out.println(x + "\t" + Math.ceil(x) + "\t" + Math.floor(x) + "\t" + Math.round(x));
        }
    }
}
