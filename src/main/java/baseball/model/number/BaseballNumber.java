package baseball.model.number;

import java.util.Objects;

public class BaseballNumber {

    private final int number;

    public BaseballNumber(int number) {

        validNumber(number);

        this.number = number;

    }

    private void validNumber(int number) {
        if(!isRange1to9(number)){
            throw new IllegalArgumentException("입력 숫자는 1~9 사이여야 합니다.");
        }
    }



    public boolean isSame(BaseballNumber other) {
        return this.number == other.number;
    }


    private static boolean isRange1to9(int number) {
        return 0 < number && number < 10;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BaseballNumber baseballNumber1 = (BaseballNumber) o;
        return number == baseballNumber1.number;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }
}
