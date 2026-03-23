import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> giatrihoaqua = new ArrayList<>();
        giatrihoaqua.add("Chuoi");
        giatrihoaqua.add("Cam");
        giatrihoaqua.add("Xoai");

        giatrihoaqua.remove("Chuoi");
        // giatrihoaqua.clear();

        System.out.println(giatrihoaqua);

        giatrihoaqua.contains("Xoai");
        System.out.println(giatrihoaqua.contains("Xoai"));
    }
}