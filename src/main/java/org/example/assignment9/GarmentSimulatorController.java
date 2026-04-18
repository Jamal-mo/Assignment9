package org.example.assignment9;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.assignment9.Factories.CasualFactory;
import org.example.assignment9.Factories.GarmentFactory;
import org.example.assignment9.Factories.PartyFactory;
import org.example.assignment9.Factories.ProfessionalFactory;

public class GarmentSimulatorController {

    @FXML private ComboBox<String> styleBox;
    @FXML private ImageView topView;
    @FXML private ImageView pantsView;
    @FXML private ImageView shoesView;

    @FXML
    public void initialize() {

        styleBox.getItems().addAll("Professional", "Casual", "Party");
        styleBox.setValue("Professional");

        setSize(topView);
        setSize(pantsView);
        setSize(shoesView);

        styleBox.setOnAction(e -> loadOutfit(styleBox.getValue()));

        loadOutfit("Professional");
    }

    private void setSize(ImageView view) {
        view.setFitWidth(150);
        view.setFitHeight(180);
        view.setPreserveRatio(true);
    }

    private void loadOutfit(String style) {

        GarmentFactory factory;

        switch (style) {
            case "Casual" -> factory = new CasualFactory();
            case "Party" -> factory = new PartyFactory();
            default -> factory = new ProfessionalFactory();
        }

        topView.setImage(loadImage(factory.createTop().getImagePath()));
        pantsView.setImage(loadImage(factory.createPants().getImagePath()));
        shoesView.setImage(loadImage(factory.createShoes().getImagePath()));
    }

    private Image loadImage(String path) {
        return new Image(getClass().getResourceAsStream(path));
    }
}
