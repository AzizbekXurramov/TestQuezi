import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<SavollarData> data = new ArrayList<>();
        data.add(new SavollarData(
                "Mustaqillik bayrami qachon?",
                "4-senatbr",
                "1-sentabr",
                "1-oktabr",
                "1-sentabr"));
        data.add(new SavollarData(
                "Yangi yil bayrami qachon?",
                "1-yanvar",
                "1-sentabr",
                "1-oktabr",
                "1-yanvar"));
        data.add(new SavollarData(
                "Zahiriddin Muhammad Bobur qachon tug'ulgan?",
                "1494-y",
                "1497-y",
                "1483-y",
                "1483-y"));
        Scanner scanner = new Scanner(System.in);
        int tugrilar=0;
        int xatolar=0;
        for (SavollarData savol:data) {
            System.out.println(savol.getSavol());
            String javob = scanner.nextLine();
            if (savol.tekshirish(javob)){
                tugrilar++;
            }else {
                xatolar++;
            }
        }
        System.out.println(tugrilar+"-ta javob tugri");
        System.out.println(xatolar+"-ta xato");
    }
}