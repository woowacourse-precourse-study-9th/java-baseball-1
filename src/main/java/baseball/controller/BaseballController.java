package baseball.controller;

import baseball.model.JudgeTryAgain;
import baseball.model.Result;
import baseball.model.number.BaseballNumbers;
import baseball.model.number.RandomIntegersGenerator;
import baseball.view.InputView;
import baseball.view.OutputView;

import java.util.List;

import static baseball.model.StringParser.parseIntegers;


public class BaseballController {

    private final InputView inputView;
    private final OutputView outputView;
    public BaseballController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }


    public void run() {

        outputView.printStart();
        JudgeTryAgain retry = new JudgeTryAgain();

        do {
            BaseballNumbers answerBaseballNumbers = createAnswerNumbers();
            playGame(answerBaseballNumbers);
            outputView.printRightAnswer();
            retry.checkTry(parseIntegers(inputView.readRestartRequest()));
        } while (retry.shouldRetry());

    }


    private void playGame(BaseballNumbers answerBaseballNumbers) {

        Result result;
        do {

            result = playRound(answerBaseballNumbers);
            outputView.printRoundResult(result);

        } while (!result.hasThreeStrike());

    }

    private Result playRound(BaseballNumbers answerBaseballNumbers) {

        BaseballNumbers baseBallNumbers = createNumbers();
        return new Result(answerBaseballNumbers, baseBallNumbers);

    }

    private BaseballNumbers createNumbers() {
        return new BaseballNumbers(readIntegers());
    }

    private List<Integer> readIntegers() {
        return parseIntegers(inputView.readUserNumber());
    }

    private BaseballNumbers createAnswerNumbers() {

        return new BaseballNumbers(RandomIntegersGenerator.generate());

    }
}
