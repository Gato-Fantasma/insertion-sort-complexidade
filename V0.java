public class V0 {
    void insercao(int v[], int n) {
        for (int i = 1; i < n; i++) {
            int j = i;
            while (j > 0 && v[j - 1] > v[j]) {
                int aux = v[j];
                v[j] = v[j - 1];
                v[j - 1] = aux;
                j--;
            }
        }
    }

}
