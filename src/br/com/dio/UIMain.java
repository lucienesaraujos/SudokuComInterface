package br.com.dio;

import br.com.dio.ui.custom.screen.MainScreen;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import static br.com.dio.util.GameConfig.defaultPositions;
import static javax.swing.SwingUtilities.invokeLater;

public class UIMain {

    private static final int EXPECTED_POSITIONS = 81;

    public static void main(String[] args) {
        try {
            final var gameConfig = buildGameConfig(args);
            invokeLater(() -> {
                var mainScreen = new MainScreen(gameConfig);
                mainScreen.buildMainScreen();
            });
        } catch (IllegalArgumentException ex) {
            System.err.println(ex.getMessage());
            System.err.println("Use o formato: coluna,linha;valor,fixo");
            System.err.println("Exemplo: 0,0;4,true 0,1;7,false ... ate completar as 81 posicoes.");
        }
    }

    private static Map<String, String> buildGameConfig(final String[] args) {
        if (args.length == 0) {
            return defaultPositions();
        }

        if (args.length != EXPECTED_POSITIONS) {
            throw new IllegalArgumentException(
                    "Configuracao invalida: informe exatamente 81 posicoes, mas foram recebidas " + args.length + "."
            );
        }

        final var gameConfig = new HashMap<String, String>();
        Stream.of(args).forEach(arg -> {
            var parts = arg.split(";");
            if (parts.length != 2 || parts[0].isBlank() || parts[1].isBlank()) {
                throw new IllegalArgumentException("Configuracao invalida para a posicao: " + arg);
            }
            gameConfig.put(parts[0], parts[1]);
        });
        return gameConfig;
    }

}
