module cse213.gulshan_club {
    requires javafx.controls;
    requires javafx.fxml;

    exports cse213.gulshan_club;
    exports user_2411839;
    exports user_2411839_model;
    exports user_2411839_controller;
    exports util;

    opens cse213.gulshan_club to javafx.fxml;
    opens user_2411839_controller to javafx.fxml;
    opens user_2411839_model to javafx.base, javafx.fxml;
}
