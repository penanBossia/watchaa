package fr.mediametrie.panel.transverse.pivotpanel.common.dto;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;

public class RecodeTypeDeserializer extends JsonDeserializer<RecodeType> {

    @Override
    public RecodeType deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String value = p.getText().toUpperCase();
        try {
            return RecodeType.valueOf(value);
        } catch (IllegalArgumentException e) {
            return RecodeType.NO_RECODE;
        }
    }
}