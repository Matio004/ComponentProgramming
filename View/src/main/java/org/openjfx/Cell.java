package org.openjfx;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.adapter.JavaBeanBooleanProperty;
import javafx.beans.property.adapter.JavaBeanBooleanPropertyBuilder;
import javafx.scene.shape.Rectangle;
import org.example.GameOfLifeCell;

import java.util.Objects;

public class Cell extends Rectangle {
    private JavaBeanBooleanProperty alive;

    public Cell(GameOfLifeCell cell) throws NoSuchMethodException {
        Objects.requireNonNull(cell);

        JavaBeanBooleanPropertyBuilder builder = JavaBeanBooleanPropertyBuilder.create();
        alive = builder.bean(cell).name("cellValue")
                .setter("updateState")
                .getter("getCellValue")
                .build();
    }
}
