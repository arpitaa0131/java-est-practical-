import java.util.*;
import java.util.stream.*;

// ---------- Employee ----------
class E {
    String n; int a; double s;
    E(String n,int a,double s){this.n=n;this.a=a;this.s=s;}
}

// ---------- Student ----------
class S {
    String n; int m;
    S(String n,int m){this.n=n;this.m=m;}
}

// ---------- Product ----------
class P {
    String n,c; double p;
    P(String n,String c,double p){this.n=n;this.c=c;this.p=p;}
}

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Employee Sorting ===");
        List<E> emp = Arrays.asList(
            new E("A",25,30000),
            new E("C",22,25000),
            new E("B",30,40000)
        );
        emp.stream()
           .sorted((x,y)->x.n.compareTo(y.n))
           .forEach(e->System.out.println(e.n+" "+e.a+" "+e.s));

        System.out.println("\n=== Students >75 ===");
        List<S> stu = Arrays.asList(
            new S("A",80), new S("B",60), new S("C",90)
        );
        stu.stream()
           .filter(x->x.m>75)
           .sorted((a,b)->b.m-a.m)
           .forEach(x->System.out.println(x.n));

        System.out.println("\n=== Product Operations ===");
        List<P> p = Arrays.asList(
            new P("Lap","E",50),
            new P("Mob","E",20),
            new P("Shirt","C",15)
        );

        System.out.println("Group: " +
            p.stream().collect(Collectors.groupingBy(a->a.c)));

        System.out.println("Max: " +
            p.stream().collect(Collectors.groupingBy(a->a.c,
                Collectors.maxBy(Comparator.comparingDouble(a->a.p)))));

        System.out.println("Avg Price: " +
            p.stream().collect(Collectors.averagingDouble(a->a.p)));
    }
}
