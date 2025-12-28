package bridge.service;

import bridge.domain.BridgeDTO;
import bridge.domain.BridgeGame;
import bridge.domain.BridgeMaker;

public class BridgeService {
    private final BridgeMaker bridgeMaker;
    private BridgeGame bridgeGame;

    public BridgeService(BridgeMaker bridgeMaker) {
        this.bridgeMaker = bridgeMaker;
    }

    public void createBridge(int bridgeSize) {
        bridgeGame = new BridgeGame(bridgeMaker.makeBridge(bridgeSize));
    }

    public void bridgeMoveService(String selectUpDown) {
        bridgeGame.move(selectUpDown);
    }

    public boolean isFinalService(int bridgeSize) {
       return bridgeGame.isFinal(bridgeSize);
    }

    public BridgeDTO getBridgeDTOService() {
        return new BridgeDTO(bridgeGame.getCurrentBridge(), bridgeGame.getBridge(), bridgeGame.getRetryCount());
    }

    public boolean isRetryService() {
        return bridgeGame.isFail();
    }

    public void resetService() {
        bridgeGame.retry();
    }
}
