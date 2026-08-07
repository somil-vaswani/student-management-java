import java.util.*;

class UndergroundSystem {
    class Syste {
        int id, ti, to;
        String istationName, ostationName;

        Syste(int id, int ti, int to, String istationName, String ostationName) {
            this.id = id;
            this.ti = ti;
            this.to = to;
            this.ostationName = ostationName;
            this.istationName = istationName;
        }
    }

    List<Syste> ll = new ArrayList<Syste>();

    public void checkIn(int id, String istationName, int t) {
        ll.add(new Syste(id, t, 0, istationName, null));
    }

    public void checkOut(int id, String ostationName, int t) {
        for (int i = 0; i < ll.size(); i++) {
            if (ll.get(i).id == id) {
                ll.add(new Syste(id, ll.get(i).ti, t, ll.get(i).istationName, ostationName));
                ll.remove(i);
                break;
            }
        }

    }

    public double getAverageTime(String startStation, String endStation) {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < ll.size(); i++) {
            if (ll.get(i).istationName == startStation && ll.get(i).ostationName == endStation) {
                count++;
                sum += (ll.get(i).to - ll.get(i).ti);
            }
        }
        return (double) sum / count;
    }

    public static void main(String[] args) {
        UndergroundSystem obj = new UndergroundSystem();
        obj.checkIn(45, "stationName", 3);
        obj.checkOut(45, "tationName", 11);
        obj.checkIn(27, "stationName", 4);
        obj.checkOut(27, "tationName", 11);
        obj.checkIn(4, "stationName", 5);
        obj.checkOut(4, "tationName", 11);
        double param_3 = obj.getAverageTime("stationName", "tationName");
        System.out.println(param_3);
    }
}
