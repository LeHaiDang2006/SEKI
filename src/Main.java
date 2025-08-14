//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class App {
    public static void main(String[] args) throws Exception {
        // Bài 1: Tính diện tích hình tròn khi biết bán kính.
        double radius = 5.0;
        double circleArea = Math.PI * radius * radius;

        System.out.printf("Dien tich hinh tron co duong kinh bang %.1f là %.2f\n", radius, circleArea);

        // Bài 2: Tính tổng các số từ 1 đến n.
        int n = 100;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Tong cac so tu 1 den n bang  " + n + " = " + sum);
    }
}