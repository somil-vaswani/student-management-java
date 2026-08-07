public class Hack {
    static int gene(String st) {
        int n = st.length() / 4;
        int arr[] = new int[4];
        for (int index = 0; index < st.length(); index++) {
            if (st.charAt(index) == 'G') {
                arr[0]++;
            } else if (st.charAt(index) == 'A') {
                arr[1]++;
            } else if (st.charAt(index) == 'C') {
                arr[2]++;
            } else
                arr[3]++;
        }
        int extra = 0;
        int k = 0;
        for (int i = 0; i < 4; i++) {
            if (arr[i] > n) {
                k += arr[i];
                arr[i] -= n;
                extra += arr[i];
            } else
                arr[i] = 0;
        }
        if (extra < 2) {
            return extra;
        }
        int finl = extra;
        int mini = 4 * n;
        int tot[] = new int[k];
        k = 0;
        for (int index = 0; index < st.length(); index++) {
            if (st.charAt(index) == 'G' && arr[0] > 0) {
                tot[k++] = 10 * index;
            } else if (st.charAt(index) == 'A' && arr[1] > 0) {
                tot[k++] = 10 * index + 1;
            } else if (st.charAt(index) == 'C' && arr[2] > 0) {
                tot[k++] = 10 * index + 2;
            } else if (st.charAt(index) == 'T' && arr[3] > 0) {
                tot[k++] = 10 * index + 3;
            }
            if (k == tot.length)
                break;
        }
        k = 0;
       
        for (int i = 0; i < tot.length; i++) {
            if (tot[i] % 10 == 0) {
                if (arr[0]-- > 0)
                    extra--;
            } else if (tot[i] % 10 == 1) {
                if (arr[1]-- > 0)
                    extra--;
            } else if (tot[i] % 10 == 2) {
                if (arr[2]-- > 0)
                    extra--;
            } else if (tot[i] % 10 == 3) {
                if (arr[3]-- > 0)
                    extra--;
            }
            if (extra == 0) {
                while (extra == 0) {
                    int ele = tot[k] % 10;
                    k++;
                    if (ele == 0){
                        arr[0]++;
                        if(arr[0]>0) extra++;
                    }
                    else if (ele == 1){
                        arr[1]++;
                        if(arr[1]>0) extra++;
                    }
                    else if (ele == 2){
                        arr[2]++;
                        if(arr[2]>0) extra++;
                    }
                    else if (ele == 3){
                        arr[3]++;
                        if(arr[3]>0) extra++;
                    }
                }
                mini = Math.min(mini, (tot[i] / 10) - (tot[k - 1] / 10) + 1);
                if(mini==finl) return finl;
            }
        } 
        return mini;
    }

    public static void main(String[] args) {
        String st = "CAAGGGTTGGATCGTTAGTGTAGCCTTAAAACGACC";//string multiple of 4
        System.out.println(gene(st));
    }
}
