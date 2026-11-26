public class V4 {
    static void insercao(int[] v, int n) {
        if (n < 2) return;                    // NOVO: vetor vazio ou com 1 elemento já está ordenado

        // NOVO: sentinela. Acha o menor e coloca em v[0]
        int m = 0;
        for (int k = 1; k < n; k++) {
            if (v[k] < v[m]) m = k;
        }
        int aux = v[0];
        v[0] = v[m];
        v[m] = aux;

        for (int i = 2; i < n; i++) {         // MUDOU: começa em 2
            int x = v[i];
            int j = i - 1;
            while (v[j] > x) {                // MUDOU: saiu o j >= 0
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = x;
        }
    }
}