package org.example;

import org.example.Point;

import java.util.*;

public class PathFinder
{

    private static final int[][] DIRS = {{1,0}, {-1,0}, {0,1}, {0,-1}};

    public static List<Point> findPath(List<Point> points, int n , int m) {
        // מילון מהיר לבדיקה האם יש נקודה לבנה
        Map<String, Point> map = new HashMap<>();
        for (Point p : points) {
            if (p.isWhite()) {
                map.put(p.getX() + "," + p.getY(), p);
            }
        }

        // אם נקודת התחלה או יעד לא קיימות או לא לבנות – אין מסלול
        if (!map.containsKey("0,0") || !map.containsKey(n + "," + m)) {
            return new ArrayList<>();
        }

        Queue<Point> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        Point start = map.get("0,0");
        q.add(start);
        visited.add("0,0");

        while (!q.isEmpty()) {
            Point curr = q.poll();
            int x = curr.getX();
            int y = curr.getY();

            if (x == n && y == m) {
                // מצאנו את היעד → בונים מסלול
                return buildPath(curr, map);
            }

            // מעבר על שכנים
            for (int[] d : DIRS) {
                int nx = x + d[0];
                int ny = y + d[1];
                String key = nx + "," + ny;

                if (map.containsKey(key) && !visited.contains(key)) {
                    Point next = map.get(key);
                    next.setFather(curr); // שומרים מי האב
                    visited.add(key);
                    q.add(next);
                }
            }
        }

        return new ArrayList<>(); // לא נמצא מסלול
    }

    private static List<Point> buildPath(Point end, Map<String, Point> map) {
        List<Point> path = new ArrayList<>();
        Point curr = end;
        while (curr != null) {
            path.add(curr);
            curr = curr.getFather();
        }
        Collections.reverse(path);
        return path;
    }
}
