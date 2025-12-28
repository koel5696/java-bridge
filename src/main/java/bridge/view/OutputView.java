package bridge.view;

import bridge.domain.BridgeDTO;

/**
 * 사용자에게 게임 진행 상황과 결과를 출력하는 역할을 한다.
 */
public class OutputView {

    /**
     * 현재까지 이동한 다리의 상태를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printMap(BridgeDTO bridgeDTO) {
        Formatter.printFormatter(bridgeDTO);
        System.out.println(Formatter.getUpBuilder());
        System.out.println(Formatter.getDownBuilder());
    }

    /**
     * 게임의 최종 결과를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printResult(BridgeDTO resultDTO, int bridgeSize) {
        Formatter.printFormatter(resultDTO);

        System.out.println();
        System.out.println("최종 게임 결과");
        System.out.println(Formatter.getUpBuilder());
        System.out.println(Formatter.getDownBuilder());
        System.out.println();
        System.out.print("게임 성공 여부: ");
        if (resultDTO.currentBridge().size() == bridgeSize) {
            System.out.println("성공");
        } else {
            System.out.println("실패");
        }
        System.out.println("총 시도한 횟수: " + resultDTO.totalTryCount());
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
