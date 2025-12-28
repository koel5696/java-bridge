package bridge.view;

import bridge.domain.BridgeDTO;
import java.util.ArrayList;
import java.util.List;

public class Formatter {
    private static List<String> upBridge;
    private static List<String> downBridge;

    public static void printFormatter(BridgeDTO bridgeDTO) {
        upBridge = new ArrayList<>();
        downBridge = new ArrayList<>();
        List<String> currentBridge = bridgeDTO.currentBridge();
        for (String bridgeLocation : currentBridge) {
            if(bridgeLocation.equals("x")) {
                validateFail(bridgeDTO);
                continue;
            }
            if (bridgeLocation.equals("U")) {
                upBridge.add("O");
                downBridge.add(" ");
            } else {
                downBridge.add("O");
                upBridge.add(" ");
            }
        }
    }

    private static void validateFail(BridgeDTO bridgeDTO) {
        int failLocation = bridgeDTO.currentBridge().size() - 1;
        if(bridgeDTO.currentBridge().contains("x")) {
            if (bridgeDTO.bridge().get(failLocation).equals("U")) {
                downBridge.add("X");
                upBridge.add(" ");
            } else {
                upBridge.add("X");
                downBridge.add(" ");
            }
        }
    }

    public static String getUpBuilder() {
        String upResult = String.join(" | ", upBridge);
        return "[ " + upResult + " ]";
    }

    public static String getDownBuilder() {
        String downResult = String.join(" | ", downBridge);
        return "[ " + downResult + " ]";
    }
}
