package baseball.domain;

public record GameResult(int ballCount, int strikeCount) {
    public boolean isCorrect() {
        return strikeCount == BaseballRules.NUMBER_COUNT;
    }
}
