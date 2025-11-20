package main.java.lotto;

public class Application {
    public static void main(String[] args) {
        try {
            new App().run();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("[ERROR] 출력 중 문제가 발생했습니다.");
        }
    }
}
