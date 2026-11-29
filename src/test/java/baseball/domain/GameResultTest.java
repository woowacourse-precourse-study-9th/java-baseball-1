package baseball.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GameResultTest {
    @Test
    @DisplayName("3스트라이크이면 정답이다")
    void recognizeCorrectAnswer() {
        GameResult result = new GameResult(0, 3);

        assertThat(result.isCorrect()).isTrue();
    }

    @Test
    @DisplayName("3스트라이크가 아니면 정답이 아니다")
    void recognizeIncorrectAnswer() {
        GameResult result = new GameResult(1, 1);

        assertThat(result.isCorrect()).isFalse();
    }

    @Test
    @DisplayName("볼과 스트라이크가 모두 0이면 낫싱이다")
    void recognizeNothing() {
        GameResult result = new GameResult(0, 0);

        assertThat(result.isNothing()).isTrue();
    }

    @Test
    @DisplayName("볼이 있으면 낫싱이 아니다")
    void recognizeBallAsNotNothing() {
        GameResult result = new GameResult(1, 0);

        assertThat(result.isNothing()).isFalse();
    }

    @Test
    @DisplayName("스트라이크가 있으면 낫싱이 아니다")
    void recognizeStrikeAsNotNothing() {
        GameResult result = new GameResult(0, 1);

        assertThat(result.isNothing()).isFalse();
    }
}
