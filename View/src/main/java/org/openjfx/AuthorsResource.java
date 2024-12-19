package org.openjfx;

import java.util.ListResourceBundle;

public class AuthorsResource extends ListResourceBundle {

    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                {"authors", "Authors"},
                {"author1", "Mateusz Kupis"},
                {"author2", "Maja Mejza"}
        };
    }
}
