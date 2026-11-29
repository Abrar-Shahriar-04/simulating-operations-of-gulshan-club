package util;

import javafx.scene.control.Label;

/** Small helper to show red error / green success messages in a status label. */
public final class StatusUtil {
    private StatusUtil() {
    }

    public static void error(Label label, String message) {
        label.setStyle("-fx-text-fill: #b00020; -fx-font-weight: bold;");
        label.setText(message);
    }

    public static void success(Label label, String message) {
        label.setStyle("-fx-text-fill: #1b7f4b; -fx-font-weight: bold;");
        label.setText(message);
    }
}
