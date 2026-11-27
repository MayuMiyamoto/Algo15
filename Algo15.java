import java.util.*;

class Algo15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] d = new int[n];
        for(int i = 0; i < n; i++) {
            d[i] = sc.nextInt();
        }

        //制限時間が短い順にソート
        Arrays.sort(d);

        int time = 0;

        for(int i = 0; i < n; i++) {
            if(time < d[i] ) {
                time++;
            }
        }
        System.out.println(time);   
    }
}