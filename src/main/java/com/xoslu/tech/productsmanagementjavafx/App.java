package com.xoslu.tech.productsmanagementjavafx;

import com.xoslu.tech.productsmanagementjavafx.entities.User;
import com.xoslu.tech.productsmanagementjavafx.services.UserService;
import com.xoslu.tech.productsmanagementjavafx.services.impl.UserServiceImpl;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent parent = FXMLLoader.load(getClass().getResource("/pages/products.fxml"));
        Scene scene = new Scene(parent);
        stage.setTitle("Connexion");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        /*UserService userService = new UserServiceImpl();
        User user = new User();
        user.setUsername("user");
        user.setPassword("passer");
        user.setFirstName("Mohamed");
        user.setLastName("SARR");
        userService.createUser(user);*/
        launch();
    }
}
