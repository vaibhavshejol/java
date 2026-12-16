package com.practice.puzzle;

public class RobberCatch {
	
	static final int N = 100;

	public static void main(String[] args) {
		
        // alive[h] = a robber could be in house h (0-based) at the start of the day
        boolean[] aliveHouse = new boolean[N];
        java.util.Arrays.fill(aliveHouse, true);        // robber may start anywhere

        int day = 0;
        int limit = 100000;                         // guard: if exceeded, robber escapes forever
        while (day < limit) {
            day++;
            int policeFirstHouse = (2 * (day - 1)) % N;            // first checked house (0-based)
            int policeSecondHouse = (policeFirstHouse + 1) % N;                    // second checked house; police stay here
            aliveHouse[policeFirstHouse] = false;                       // robber caught in a checked house
            aliveHouse[policeSecondHouse] = false;

            boolean[] nextAliveHouse = new boolean[N];
            boolean robberInAnyHouse = false;
            for (int h = 0; h < N; h++) {
                if (!aliveHouse[h]) continue;
                for (int d : new int[]{-1, 1}) {
                    int robberMoveToHouse = (h + d + N) % N;
                    if (robberMoveToHouse == policeSecondHouse) continue;           // cannot move into the police's house
                    nextAliveHouse[robberMoveToHouse] = true;
                    robberInAnyHouse = true;
                }
            }
            if (!robberInAnyHouse) {                             // no robber survives: last one caught today
                System.out.println("Maximum days needed: " + day);
                return;
            }
            aliveHouse = nextAliveHouse;
        }
        System.out.println("Robber can evade forever");
	}

}
