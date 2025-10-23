import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // قوائم لتخزين مؤشرات الطلاب لكل مهارة
        List<Integer> programmers = new ArrayList<>();
        List<Integer> mathematicians = new ArrayList<>();
        List<Integer> sportsmen = new ArrayList<>();

        // قراءة مهارات الطلاب وتصنيفهم
        for (int i = 1; i <= n; i++) {
            int skill = scanner.nextInt();
            if (skill == 1) {
                programmers.add(i);
            } else if (skill == 2) {
                mathematicians.add(i);
            } else if (skill == 3) {
                sportsmen.add(i);
            }
        }

        // عدد الفرق = الحد الأدنى لعدد الطلاب في أي مهارة
        int teams = Math.min(programmers.size(),
                Math.min(mathematicians.size(), sportsmen.size()));

        System.out.println(teams);

        // تكوين الفرق
        for (int i = 0; i < teams; i++) {
            System.out.println(programmers.get(i) + " " +
                    mathematicians.get(i) + " " +
                    sportsmen.get(i));
        }

        scanner.close();
    }
}