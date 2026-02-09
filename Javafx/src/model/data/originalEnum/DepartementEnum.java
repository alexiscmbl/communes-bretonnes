package model.data.originalEnum;
public enum DepartementEnum {
    
    MORBIHAN("MORBIHAN"), 
    ILLE_ET_VILAINE("ILLE-ET-VILAINE"), 
    COTES_D_ARMOR("COTES-D'ARMOR"), 
    FINISTERE("FINISTERE");

    private String nom;

    DepartementEnum(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return this.nom;
    }
}

