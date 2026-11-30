package baseball;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    @Test
    void 게임종료_후_재시작() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("246", "135", "1", "597", "589", "2");
                    assertThat(output()).contains("낫싱", "3스트라이크", "1볼 1스트라이크", "3스트라이크", "게임 종료");
                },
                1, 3, 5, 5, 8, 9
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1234"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 재시작해도_시작_문구는_한_번만_출력한다() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("425", "1", "135", "2");
                    assertThat(output()).containsOnlyOnce("숫자 야구 게임을 시작합니다.");
                },
                4, 2, 5, 1, 3, 5
        );
    }

    @Test
    void 결과_줄_끝에는_공백이_없다() {
        assertRandomNumberInRangeTest(
                () -> {
                    run("159", "135", "2");
                    assertThat(output()).contains("1볼 1스트라이크" + System.lineSeparator());
                },
                1, 3, 5
        );
    }
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
