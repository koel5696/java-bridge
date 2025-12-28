package bridge.controller;

import bridge.service.BridgeService;
import bridge.validator.BridgeInputValidator;
import bridge.view.InputView;
import bridge.view.OutputView;

public class BridgeController {
    private final InputView inputView;
    private final OutputView outputView;
    private final BridgeService bridgeService;

    public BridgeController(OutputView outputView, InputView inputView, BridgeService bridgeService) {
        this.outputView = outputView;
        this.inputView = inputView;
        this.bridgeService = bridgeService;
    }

    public void run() {
       int bridgeSize = bridgeSizeInput();
       bridgeService.createBridge(bridgeSize);
       selectMoveUpDown(bridgeSize);
    }

    private int bridgeSizeInput() {
        while(true) {
            try {
                return BridgeInputValidator.validateBridgeSize(inputView.readBridgeSize());
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private void selectMoveUpDown(int bridgeSize) {
        while (true) {
            try {
                String selectUpDown = BridgeInputValidator.validateUpOrDown(inputView.readMoving());

                bridgeService.bridgeMoveService(selectUpDown);
                outputView.printMap(bridgeService.getBridgeDTOService());
                if(bridgeService.isFinalService(bridgeSize)) {
                    outputView.printResult(bridgeService.getBridgeDTOService(), bridgeSize);
                    return;
                }

                if(bridgeService.isRetryService()) { // 만약 x가 있다면
                    if(!retry()) {
                        outputView.printResult(bridgeService.getBridgeDTOService(), bridgeSize);
                        return;
                    }
                    bridgeService.resetService();
                }
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private boolean retry() {
        while (true) {
            try {
                String gameCommand = BridgeInputValidator.validateGameCommand(inputView.readGameCommand());
                return gameCommand.equals("R");
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
