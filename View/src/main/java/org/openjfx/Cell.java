package org.openjfx;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.adapter.JavaBeanBooleanProperty;
import javafx.beans.property.adapter.JavaBeanBooleanPropertyBuilder;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.util.StringConverter;
import javafx.util.converter.BooleanStringConverter;
import org.example.GameOfLifeCell;

import java.util.Objects;

public class Cell extends Rectangle {
    private final StringProperty color;
    private final JavaBeanBooleanProperty alive;

    public Cell(GameOfLifeCell cell) {
        super(20, 20);
        Objects.requireNonNull(cell);
        color = new SimpleStringProperty();
        JavaBeanBooleanPropertyBuilder builder = JavaBeanBooleanPropertyBuilder.create();


        try {
            alive = builder
                    .bean(cell)
                    .name("cellValue")
                    .setter("setValue")
                    .getter("getValue")
                    .build();
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
        color.bindBidirectional(alive, new StringConverter<>() {
            @Override
            public String toString(Boolean aBoolean) {
                return aBoolean ? "#000000" : "#ffffff";
            }

            @Override
            public Boolean fromString(String s) {
                return s.equals("#000000");
            }
        });
        setFill(Paint.valueOf(color.get()));
        setOnMouseClicked(mouseEvent -> alive.set(!alive.get()));
        alive.addListener(
                (observableValue, aBoolean,
                 t1) -> setFill(Paint.valueOf(color.get()))
        );
        cell.addValueListener(evt -> alive.set((boolean) evt.getNewValue()));
    }


}
