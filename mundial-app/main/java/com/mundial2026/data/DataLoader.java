package com.mundial2026.data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mundial2026.model.Team;
import com.mundial2026.model.Stadium;
import com.mundial2026.model.Referee;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataLoader {
    private static final Gson gson = new Gson();
    private static final Logger LOGGER = Logger.getLogger(DataLoader.class.getName());

    public static List<Team> loadTeams() {
        return loadJson("/data/teams.json", new TypeToken<List<Team>>(){}.getType());
    }

    public static List<Stadium> loadStadiums() {
        return loadJson("/data/stadiums.json", new TypeToken<List<Stadium>>(){}.getType());
    }

    public static List<Referee> loadRefs() {
        return loadJson("/data/refs.json", new TypeToken<List<Referee>>(){}.getType());
    }

    // Método genérico para cargar cualquier JSON
    private static <T> List<T> loadJson(String path, java.lang.reflect.Type type) {
        try {
            InputStream stream = DataLoader.class.getResourceAsStream(path);
            if (stream == null) {
                LOGGER.warning("No se encontró el archivo: " + path);
                return Collections.emptyList();
            }
            try (InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
                return gson.fromJson(reader, type);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al cargar " + path, e);
            return Collections.emptyList();
        }
    }
}
