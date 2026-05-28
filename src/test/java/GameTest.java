import org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void createGame() {
        Assertions.assertNotNull(game);
    }

    @Test
    void throwExceptionWhenInputIsNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            game.guess(null);
        });
    }
}
