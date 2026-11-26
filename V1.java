public class V1 {
    static void insercao(int[] v, int n) {
        for (int i = 1; i < n; i++) {
            int x = v[i];
            int j = i;
            while (j > 0 && v[j - 1] > x) {
                v[j] = v[j - 1];
                v[j - 1] = x;
                j--;
            }
        }
    }
}
