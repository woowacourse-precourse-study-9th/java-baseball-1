package baseball.view;

import baseball.model.Count;
import baseball.model.Result;

public class OutputView {

    public void printStart(){
        System.out.println("숫자 야구 게임을 시작합니다.");
    }

    public void printRoundResult(Result result) {

        if(result.isNothing()){
            System.out.print(Count.NONE.getKor());
            System.out.println();
            return ;
        }
        StringBuilder sb = new StringBuilder();

        for(Count count : result.getKeySet()){
            if(!sb.isEmpty()){
                sb.append(" ");
            }
            sb.append(result.get(count))
                    .append(count.getKor());

        }

        System.out.println(sb);

    }

    public void printRightAnswer() {
        System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 종료");
    }
}
