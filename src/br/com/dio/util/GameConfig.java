package br.com.dio.util;

import java.util.HashMap;
import java.util.Map;

public final class GameConfig {

    private static final int BOARD_LIMIT = 9;

    private GameConfig() {}

    public static Map<String, String> defaultPositions() {
        int[][] expected = {
                {5, 3, 4, 6, 7, 8, 9, 1, 2},
                {6, 7, 2, 1, 9, 5, 3, 4, 8},
                {1, 9, 8, 3, 4, 2, 5, 6, 7},
                {8, 5, 9, 7, 6, 1, 4, 2, 3},
                {4, 2, 6, 8, 5, 3, 7, 9, 1},
                {7, 1, 3, 9, 2, 4, 8, 5, 6},
                {9, 6, 1, 5, 3, 7, 2, 8, 4},
                {2, 8, 7, 4, 1, 9, 6, 3, 5},
                {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        boolean[][] fixed = {
                {true, true, false, false, true, false, false, false, false},
                {true, false, false, true, true, true, false, false, false},
                {false, true, true, false, false, false, false, true, false},
                {true, false, false, false, true, false, false, false, true},
                {true, false, false, true, false, true, false, false, true},
                {true, false, false, false, true, false, false, false, true},
                {false, true, false, false, false, false, true, true, false},
                {false, false, false, true, true, true, false, false, true},
                {false, false, false, false, true, false, false, true, true}
        };

        Map<String, String> positions = new HashMap<>();
        for (int row = 0; row < BOARD_LIMIT; row++) {
            for (int col = 0; col < BOARD_LIMIT; col++) {
                positions.put("%s,%s".formatted(row, col), "%s,%s".formatted(expected[row][col], fixed[row][col]));
            }
        }
        return positions;
    }

}
