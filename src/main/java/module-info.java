
module DigitalWalletSystem {

    requires javafx.controls;
    requires javafx.fxml;

    opens edu.auw.wallet to javafx.graphics, javafx.fxml;

    exports edu.auw.wallet;
}
