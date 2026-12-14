import java.util.*;

public class KeyTrap 
{
    static class Point 
    {
        int x, y;
        Point(int x, int y) {this.x = x; this.y = y;}
    
        @Override
        public boolean equals(Object o) 
        {
            return o instanceof Point p && p.x == x && p.y == y;
        }
        //hashCode() is required to be overridden when equals() is overridden
        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public static void main(String[] args) 
    {
        Set<Point> set = new HashSet<>();
        set.add(new Point(1, 2));
        System.out.println(set.contains(new Point(1, 2))); // false
    }
}