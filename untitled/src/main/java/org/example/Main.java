package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

class StarTreeCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of vertices
        int[] degree = new int[n + 1]; // to count connections of each vertex

// A tree has n-1 edges
        for (int i = 0; i < n - 1; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            degree[a]++;
            degree[b]++;
        }

// A star must have exactly one vertex with degree n-1
        boolean isStar = false;
        for (int i = 1; i <= n; i++) {
            if (degree[i] == n - 1) {
                isStar = true;
                break;
            }
        }

        System.out.println(isStar ? "yes" : "no");
    }
}
