import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;


public class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void createGame() {
        assertThat(game).isNotNull();
    }

    @Test
    void throwIllegalArgumentExceptionInvalidInput() {
        assertIllegalArgument(null);
        assertIllegalArgument("12");
        assertIllegalArgument("1234");
        assertIllegalArgument("ss1");
        assertIllegalArgument("121");

    }

    private void assertIllegalArgument(String guessNumber) {
        try {
            game.guess(guessNumber);
            fail("IllegalArgumentException");
        } catch (IllegalArgumentException e) {

        }
    }

    @Test
    void returnSolvedResultMatchedNumber() {
        generateQuestion("123");
        assertMatchedNumber(game.guess("123"), true, 3, 0);

    }

    @Test
    void returnSolvedResultUnMatchedNumber() {
        generateQuestion("123");

        assertMatchedNumber(game.guess("456"), false, 0, 0);
    }

    private void generateQuestion(String questionNumber) {
        game.question = questionNumber;
    }

    private static void assertMatchedNumber(GuessResult result, boolean solved, int strikes, int balls) {
        assertThat(result).isNotNull();
        assertThat(result.isSolved()).isEqualTo(solved);
        assertThat(result.getStrikes()).isEqualTo(strikes);
        assertThat(result.getBalls()).isEqualTo(balls);
    }

    @Test
    void testQuestion_123_Guess_124() {
        generateQuestion("123");

        assertMatchedNumber(game.guess("124"), false, 2, 0);
    }

    @Test
    void testQuestion_123_Guess_132() {
        generateQuestion("123");

        assertMatchedNumber(game.guess("132"), false, 1, 2);
    }


}
