package org.openjfx;

import javafx.beans.property.adapter.JavaBeanBooleanProperty;
import javafx.beans.property.adapter.JavaBeanBooleanPropertyBuilder;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.example.GameOfLifeCell;

import java.util.Objects;

public class Cell extends Rectangle {
    private final JavaBeanBooleanProperty alive;

    public Cell(GameOfLifeCell cell) {
        super(20, 20);
        Objects.requireNonNull(cell);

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
        setFill(cell.getValue() ? Color.BLACK : Color.WHITE);

        setOnMouseClicked(mouseEvent -> alive.set(!alive.get()));
        alive.addListener(
                (observableValue, aBoolean,
                 t1) -> setFill(t1 ? Color.BLACK : Color.WHITE)
        );
        cell.addValueListener(evt -> alive.set((boolean) evt.getNewValue()));
    }


}
