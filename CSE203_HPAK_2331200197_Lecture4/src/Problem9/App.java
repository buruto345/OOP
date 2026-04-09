package Problem9;

public class App {
    public static void main(String[] args) {
        // Trường hợp không bị tính phí 
        // balance vẫn còn active sau khi rút tiền
        SavingAccound accound1 = new SavingAccound(1000, 0.12);
        for (int i = 0; i < 3; i++) {
            accound1.withdraw(300);
        }
        accound1.monthlyProcess();
        //System.out.println(accound1);
        
        // Trường hợp không bị tính phí 
        // balance vẫn còn active sau khi rút tiền
        // số tiền muốn rút lớn số dư
        SavingAccound accound2 = new SavingAccound(1000, 0.12);
        for (int i = 0; i < 3; i++) {
            accound2.withdraw(400);
        }
        accound2.monthlyProcess();
        //System.out.println(accound2);

        // Trường hợp bị tính phí 
        // balance vẫn còn active sau khi rút tiền
        SavingAccound accound3 = new SavingAccound(1000, 0.12);
        for (int i = 0; i < 5; i++) {
            accound3.withdraw(100);
        }
        accound3.monthlyProcess();
        System.out.println(accound3);

    }
}
