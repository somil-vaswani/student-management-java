import java.util.*;



public class PolySub {
    static class Polynomial {
    int order, coefficient;
    Polynomial(int order, int coefficient) {
        this.order = order;
        this.coefficient = coefficient;
    }

}
    public static void main(String[] args) {
        String an="Geeks";
        String bn="geeks";
        System.out.println(an.compareTo(bn));
        List<Polynomial> l1 = new ArrayList<>();
        l1.add(new Polynomial(3, 5));// 5x^3
        l1.add(new Polynomial(2, 1));// x^2
        l1.add(new Polynomial(0, 2));// 2
        List<Polynomial> l2 = new ArrayList<>(10);
        
        l2.add(new Polynomial(2, 4));// 4x^2
        l2.add(new Polynomial(1, 1));// x
        l2.add(new Polynomial(0, 3));// 3
        List<Polynomial> l3 = new ArrayList<>();
        int a = 0, b = 0;
        while (a < l1.size() && b < l2.size()) {// l1=5x^3+x^2+2 , l2=4x^2+x+3
            if (l1.get(a).order > l2.get(b).order) {
                l3.add(new Polynomial(l1.get(a).order, l1.get(a).coefficient));
                a++;
            }
            if (l1.get(a).order < l2.get(b).order) {
                l3.add(new Polynomial(l2.get(b).order, -l2.get(b).coefficient));
                b++;
            }
            if (l1.get(a).order == l2.get(b).order) {
                l3.add(new Polynomial(l2.get(b).order, -l2.get(b).coefficient + l1.get(a).coefficient));
                b++;
                a++;
            }
        }
        
        while (a<l1.size()) {
            l3.add(new Polynomial(l1.get(a).order, l1.get(a).coefficient));
            a++;
        }
        while (b<l2.size()) {
            l3.add(new Polynomial(l2.get(b).order, -l2.get(b).coefficient));
            b++;
        }
        Iterator<Polynomial> itr=l3.iterator();
        while (itr.hasNext()) {
            Polynomial o=itr.next();
            if(o.coefficient<0){
                System.out.print(" - "+-1*o.coefficient+"x^"+o.order);
            }
            else if(o.coefficient>0){
                System.out.print(" + "+o.coefficient+"x^"+o.order);
            }
        }

    }
}