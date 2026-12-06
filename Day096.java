public class Days96 {
    static int faktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    } 
    public static void main(String[] args) {
        System.out.println(faktorial(5));
    }
}
