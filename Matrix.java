import java.util.*;

class Array1 {
    int a[], b[], c[], n1, n2;
    void get1() {
        Array2 ob = new Array2();
        System.out.print("enter length of first array : ");
        n1 = ob.sc.nextInt();
        System.out.print("enter length of second array : ");
        n2 = ob.sc.nextInt();
        a = new int[n1];
        b = new int[n2];
        c = new int[n1 + n2];

        System.out.println("enter elements in first 1D array");
        for (int i = 0; i < a.length; i++) {
            System.out.print("enter element " + i + " : ");
            a[i] = ob.sc.nextInt();
        }
        System.out.println("enter elements in second 1D array");
        for (int i = 0; i < b.length; i++) {
            System.out.print("enter element " + i + " : ");
            b[i] = ob.sc.nextInt();
        }
    }

    void merge() {
        for (int i = 0; i < c.length; i++) {
            if (i < a.length) {
                c[i] = a[i];
            } else {
                c[i] = b[i - a.length];
            }
        }
    }

    void display1() {
        System.out.println("\nthe merged array is : ");
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}

class Array2 extends Array1 {
    Scanner sc = new Scanner(System.in);
    int n, e[][], f[][], g[][];

    Array2() {
    } // default constructor

    Array2(int a) { // parameterized
        this.n = a;
    } //

    void get() {
        e = new int[n][n];
        f = new int[n][n];
        g = new int[n][n];

        System.out.println("enter elements in first 2D array");
        for (int i = 0; i < e.length; i++) {
            for (int j = 0; j < e.length; j++) {
                System.out.print("enter element[" + i + "," + j + "] :-");
                e[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter elements in second 2D array");
        for (int i = 0; i < f.length; i++) {
            for (int j = 0; j < f.length; j++) {
                System.out.print("enter element[" + i + "," + j + "] :-");
                f[i][j] = sc.nextInt();
            }
        }
    }

    void multiply() {
        for (int i = 0; i < e.length; i++) {
            for (int j = 0; j < e.length; j++) {
                g[i][j] = 0;
                for (int k = 0; k < e.length; k++) {
                    g[i][j] += e[i][k] * f[k][j];
                }
            }
        }
    }

    void display() {
        System.out.println("\n\nthe multiplied array is : ");
        for (int i = 0; i < e.length; i++) {
            for (int j = 0; j < e.length; j++) {
                System.out.print(g[i][j] + " ");
            }
            System.out.println();
        }
    }

    void output() {
        get1();
        get();
        merge();
        multiply();
        display1();
        display();
    }
}

class Matrix {
    public static void main(String[] args) {
        Array2 ob1 = new Array2();
        System.out.print("enter length of 2D array : ");
        ob1.n = ob1.sc.nextInt();
        Array2 ob2 = new Array2(ob1.n);
        ob2.output();
    }
}
