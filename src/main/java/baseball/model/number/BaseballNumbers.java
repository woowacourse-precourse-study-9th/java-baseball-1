package baseball.model.number;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class BaseballNumbers {


    private static final int NUMBERS_LENGTH = 3;
    private final List<BaseballNumber> baseballNumbers;

    public BaseballNumbers(List<Integer> numbers) {
        this.baseballNumbers = transferNumbers(numbers);
    }

    private List<BaseballNumber> transferNumbers(List<Integer> numbers) {
        List<BaseballNumber> baseballNumberList = new ArrayList<>();

        validateNumber(numbers);

        for (int number : numbers) {
            baseballNumberList.add(new BaseballNumber(number));
        }

        return baseballNumberList;

    }


    public int countStrike(BaseballNumbers others) {
        return (int) IntStream.range(0, NUMBERS_LENGTH)
                .filter(index -> isSameNumberAndIndex(others, index))
                .count();
    }

    private boolean isSameNumberAndIndex(BaseballNumbers others, int index) {

        return getNumber(index).isSame(others.getNumber(index));

    }

    private BaseballNumber getNumber(int index) {
        return baseballNumbers.get(index);
    }


    public int countBall(BaseballNumbers others) {

        return (int) IntStream.range(0,NUMBERS_LENGTH)
                .filter(index -> isSameNumberNotSameIndex(others,index))
                .count();

    }

    private boolean isSameNumberNotSameIndex(BaseballNumbers others, int index) {

        return baseballNumbers.contains(others.getNumber(index)) && !isSameNumberAndIndex(others,index);
    }





    private void validateNumber(List<Integer> numbers) {
        validListSizeIs3(numbers);
        validDuplicate(numbers);
    }


    private void validListSizeIs3(List<Integer> list) {
        if (list.size() != NUMBERS_LENGTH) {
            throw new IllegalArgumentException("3자리를 입력해야 합니다.");
        }
    }


    private void validDuplicate(List<Integer> list) {

        int size = (int) list.stream()
                .distinct()
                .count();

        if (size != list.size()) {
            throw new IllegalArgumentException("숫자를 중복하여 입력했습니다.");
        }
    }

}
