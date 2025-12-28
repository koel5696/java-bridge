package bridge;

import bridge.controller.BridgeController;
import bridge.domain.BridgeMaker;
import bridge.domain.generator.BridgeRandomNumberGenerator;
import bridge.service.BridgeService;
import bridge.view.InputView;
import bridge.view.OutputView;

public class Application {

    public static void main(String[] args) {
        BridgeController bridgeController = new BridgeController(
                new OutputView(),
                new InputView(),
                new BridgeService(new BridgeMaker(new BridgeRandomNumberGenerator())));
        bridgeController.run();
    }
}
