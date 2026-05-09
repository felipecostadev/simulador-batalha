package org.ucsal.model;

public enum TipoElemental {

    FOGO,
    AGUA,
    TERRA,
    AR,
    LUZ,
    TREVAS;

    public double getVantagem(TipoElemental defensor) {

        if (this == FOGO && defensor == TERRA)
            return 2.0;

        if (this == AGUA && defensor == FOGO)
            return 2.0;

        if (this == TERRA && defensor == AR)
            return 2.0;

        if (this == AR && defensor == AGUA)
            return 2.0;

        if (this == LUZ && defensor == TREVAS)
            return 2.0;

        if (this == TREVAS && defensor == LUZ)
            return 2.0;

        //

        if (this == TERRA && defensor == FOGO)
            return 0.5;

        if (this == FOGO && defensor == AGUA)
            return 0.5;

        if (this == AR && defensor == TERRA)
            return 0.5;

        if (this == AGUA && defensor == AR)
            return 0.5;

        return 1.0;
    }

}