package bridge.validator;

import java.math.BigInteger;

public class BridgeInputValidator {
    private static final String BRIDGE_SIZE_REGEX = "[0-9]+";
    private static final String UP_DOWN_REGEX = "^[UD]$";
    private static final String GAME_COMMAND_REGEX = "^[RQ]$";

    public static int validateBridgeSize(String inputBridgeSize) {
        if(!inputBridgeSize.matches(BRIDGE_SIZE_REGEX)) {
            throw new IllegalArgumentException("[ERROR] 다리 길이는 숫자로 입력해주세요.");
        }
        overflowValidate(inputBridgeSize);
        int bridgeSize = Integer.parseInt(inputBridgeSize);
        if(bridgeSize < 3 || bridgeSize > 20) {
            throw new IllegalArgumentException("[ERROR] 다리 길이는 3~20까지만 가능합니다.");
        }
        return bridgeSize;
    }

    private static void overflowValidate(String inputBridgeSize) {
        BigInteger amountBridgeSize = new BigInteger(inputBridgeSize);
        BigInteger maxInt = BigInteger.valueOf(Integer.MAX_VALUE);

        if(amountBridgeSize.compareTo(maxInt) > 0) {
            throw new IllegalArgumentException("[ERROR] 너무 큰 값입니다.");
        }
    }

    public static String validateUpOrDown(String selectUpDown) {
        if(!selectUpDown.matches(UP_DOWN_REGEX)) {
            throw new IllegalArgumentException("[ERROR] 이동할 칸 입력은 U(위)과 D(아래)만 가능합니다.");
        }
        return selectUpDown;
    }

    public static String validateGameCommand(String gameCommand) {
        if(!gameCommand.matches(GAME_COMMAND_REGEX)) {
            throw new IllegalArgumentException("[ERROR] 재시도 여부 입력은 R(재시도)과 Q(종료)만 가능합니다.");
        }
        return gameCommand;
    }
}
