import java.util.*;

public class PolyMul {
    static class Polynomial {
        int order, coefficient;

        Polynomial(int order, int coefficient) {
            this.order = order;
            this.coefficient = coefficient;
        }
    }

    public static void main(String[] args) {
        List<Polynomial> l1 = new ArrayList<>();
        l1.add(new Polynomial(3, 5));// 5x^3
        l1.add(new Polynomial(2, 1));// x^2
        l1.add(new Polynomial(0, 2));// 2
        List<Polynomial> l2 = new ArrayList<>();
        l2.add(new Polynomial(2, 4));// 4x^2
        l2.add(new Polynomial(1, 1));// x
        l2.add(new Polynomial(0, 3));// 3
        List<Polynomial> l3 = new ArrayList<>();
        for (int i = 0; i < l1.size(); i++) {
            for (int j = 0; j < l2.size(); j++) {
                l3.add(new Polynomial(l1.get(i).order + l2.get(j).order,
                        l1.get(i).coefficient * l2.get(j).coefficient));
            }
        }
        for (int i = l1.get(0).order + l2.get(0).order; i >= 0; i--) {
            int coefficient = 0;
            for (int j = 0; j < l3.size(); j++) {
                if (i == l3.get(j).order) {
                    coefficient += l3.get(j).coefficient;
                }
            }

            if (coefficient < 0) {
                System.out.print(" - " + -1 * coefficient + "x^" + i);
            } else if (coefficient > 0) {
                System.out.print(" + " + coefficient + "x^" + i);
            }
        }
    }
}
