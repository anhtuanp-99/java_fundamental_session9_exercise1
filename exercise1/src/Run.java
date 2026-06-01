public class Run {
    public static void main(String[] args) {
        int MAX = 3;

        Rectangle[] rect = new Rectangle[MAX];
//        Rectangle rect = new Rectangle();
        for (int i = 0; i < MAX; i++){
            System.out.println("\n==== Nhập thông tin hình thứ " + (i + 1) + " ====");
            rect[i] = new Rectangle();
            rect[i].setWidth();
            rect[i].setHeight();
        }

        for (int i = 0; i < MAX; i++){
            System.out.print("\nKết quả hình thứ " + (i + 1));
            rect[i].printInfo();
        }
//        rect.setHeight(3.5);
//        rect.setWidth(2.6);
//
//        rect.printInfo();

    }
}
