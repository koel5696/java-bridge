package bridge.domain;

import java.util.List;

public record BridgeDTO(
        List<String> currentBridge,
        List<String> bridge,
        int totalTryCount
) {

}
