package com.generation.hospital.enums;

public enum RepartoRicovero {
    // Reparti di base
    MEDICINA_INTERNA("Medicina Interna"),
    CHIRURGIA_GENERALE("Chirurgia Generale"),
    ORTOPEDIA_TRAUMATOLOGIA("Ortopedia e Traumatologia"),
    GINECOLOGIA_OSTETRICIA("Ginecologia e Ostetricia"),
    PEDIATRIA("Pediatria"),
    PRONTO_SOCCORSO("Pronto Soccorso"),
    TERAPIA_INTENSIVA("Terapia Intensiva"),

    // Reparti specialistici medici
    CARDIOLOGIA("Cardiologia"),
    NEUROLOGIA("Neurologia"),
    PNEUMOLOGIA("Pneumologia"),
    NEFROLOGIA("Nefrologia"),
    GASTROENTEROLOGIA("Gastroenterologia"),
    ENDOCRINOLOGIA("Endocrinologia"),
    DERMATOLOGIA("Dermatologia"),
    REUMATOLOGIA("Reumatologia"),
    ONCOLOGIA("Oncologia"),
    EMATOLOGIA("Ematologia"),
    MALATTIE_INFETTIVE("Malattie Infettive"),
    ALLERGOLOGIA_IMMUNOLOGIA("Allergologia e Immunologia");

    private final String label;

    RepartoRicovero(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}