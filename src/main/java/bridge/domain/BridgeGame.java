package bridge.domain;

import java.util.ArrayList;
import java.util.List;

public class BridgeGame {
    private final List<String> bridge;
    private List<String> currentBridge = new ArrayList<>();
    private int retryCount;

    public BridgeGame(List<String> bridge) {
        this.bridge = bridge;
        retryCount = 1;
    }

    public void move(String selectUpDown) {
        if(bridge.get(currentBridge.size()).equals(selectUpDown)) { // 다리위치가 성립하면 건넌다.
            currentBridge.add(selectUpDown);
        } else
            currentBridge.add("x");
    }

    // 재시도 시 이 메서드를 사용해야 함, 기존에 준 코드 애는 초기화하고 다시할 준비를 하면 됨.
    public void retry() {
        currentBridge = new ArrayList<>();
        retryCount++;
    }

    public boolean isFinal(int bridgeSize) {
        return currentBridge.size() == bridgeSize && !isFail();
    }

    public boolean isFail() {
        return currentBridge.contains("x");
    }


    public List<String> getBridge() {
        return bridge;
    }

    public List<String> getCurrentBridge() {
        return List.copyOf(currentBridge);
    }

    public int getRetryCount() {
        return retryCount;
    }
}
