package br.com.dio.service;

import br.com.dio.model.Board;
import br.com.dio.model.GameStatusEnum;
import br.com.dio.model.Space;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BoardService {

    private static final int BOARD_LIMIT = 9;
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 9;

    private final Board board;

    public BoardService(final Map<String, String> gameConfig) {
        this.board = new Board(initBoard(gameConfig));
    }

    public List<List<Space>> getSpaces(){
        return board.getSpaces();
    }

    public void reset(){
        board.reset();
    }

    public boolean hasErrors(){
        return board.hasErrors();
    }

    public GameStatusEnum getStatus(){
        return board.getStatus();
    }

    public boolean gameIsFinished(){
        return board.gameIsFinished();
    }

    private List<List<Space>> initBoard(final Map<String, String> gameConfig) {
        List<List<Space>> spaces = new ArrayList<>();
        for (int i = 0; i < BOARD_LIMIT; i++) {
            spaces.add(new ArrayList<>());
            for (int j = 0; j < BOARD_LIMIT; j++) {
                var positionConfig = gameConfig.get("%s,%s".formatted(i, j));
                var config = parsePositionConfig(positionConfig, i, j);
                var expected = config.expected();
                var fixed = config.fixed();
                var currentSpace = new Space(expected, fixed);
                spaces.get(i).add(currentSpace);
            }
        }

        return spaces;
    }

    private PositionConfig parsePositionConfig(final String positionConfig, final int col, final int row) {
        if (positionConfig == null) {
            throw new IllegalArgumentException("Configuracao ausente para a posicao %s,%s.".formatted(col, row));
        }

        var configParts = positionConfig.split(",");
        if (configParts.length != 2) {
            throw new IllegalArgumentException(
                    "Configuracao invalida para a posicao %s,%s: %s.".formatted(col, row, positionConfig)
            );
        }

        var expected = parseExpectedValue(configParts[0], col, row);
        var fixed = parseFixedValue(configParts[1], col, row);
        return new PositionConfig(expected, fixed);
    }

    private int parseExpectedValue(final String value, final int col, final int row) {
        try {
            var expected = Integer.parseInt(value);
            if (expected < MIN_VALUE || expected > MAX_VALUE) {
                throw new NumberFormatException();
            }
            return expected;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Valor esperado invalido para a posicao %s,%s: %s. Use um numero de 1 a 9."
                            .formatted(col, row, value)
            );
        }
    }

    private boolean parseFixedValue(final String value, final int col, final int row) {
        if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException(
                    "Valor fixo invalido para a posicao %s,%s: %s. Use true ou false."
                            .formatted(col, row, value)
            );
        }
        return Boolean.parseBoolean(value);
    }

    private static class PositionConfig {

        private final int expected;
        private final boolean fixed;

        private PositionConfig(final int expected, final boolean fixed) {
            this.expected = expected;
            this.fixed = fixed;
        }

        private int expected() {
            return expected;
        }

        private boolean fixed() {
            return fixed;
        }

    }
}
