package pl.wtx.symfonia.api.client.config;
import java.time.LocalDate;
import java.time.OffsetDateTime;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.Strictness;

public class GsonConfig {

    // Setup for ignoring not recognized fields in the response message and setup date format parsing.
    public static Gson createGson() {
    
        return new GsonBuilder()
                .setStrictness(Strictness.LENIENT)
                .registerTypeAdapter(OffsetDateTime.class, new OffsetDateTimeAdapter())
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                // Adapter for the oneOf response of GET /Contractors (single Contractor or list of Contractors).
                .registerTypeAdapterFactory(new pl.wtx.symfonia.api.client.model.GetContractors200Response.CustomTypeAdapterFactory())
                .create();
    
    }

}