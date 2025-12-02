package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import lombok.experimental.UtilityClass;

import java.util.regex.Pattern;

@UtilityClass
public class Constants {

    public static final Pattern NUMBERED_VARIABLE_PATTERN = Pattern.compile("(.+)(\\d)$");
    public static final Pattern PDR_VARIABLE_PATTERN = Pattern.compile("(.+)PDR$");
    public static final  Pattern REP_VARIABLE_PATTERN = Pattern.compile("(.+)REP$");
    public static final String ENTITY_FOYER = "FOYER";
    public static final String ENTITY_INDIVIDU = "INDIVIDU";
    public static final String ENTITY_EQUIPEMENT = "EQUIPEMENT";
    public static final String TYPE_SYSTEM_QUESTIONNAIRE = "QUESTIONNAIRE";
    public static final String TYPE_SYSTEM_ANIMATION = "ANIMATION";
    public static final String TYPE_SYSTEM_GFR = "GFR";
    public static final String FILE_LABEL_CATI = "CATI";
    public static final String FILE_LABEL_CAWI = "CAWI";
    public static final String PDR_COLUMN = "PDR";
    public static final String REP_COLUMN = "IND_AIP";
}
