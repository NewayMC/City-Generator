package ru.newaymc.citygen.building;

import ru.newaymc.citygen.CityGenerator;
import ru.newaymc.citygen.building.utils.Color;
import ru.newaymc.citygen.building.utils.Utils;
import ru.newaymc.newaycore.files.database.*;

import java.nio.file.Path;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BuildingsDatabase {
    private static final Path storageDir = Path.of(CityGenerator.MOD_DIR);

    public static void addPreset(Color color, int length, int floors, int existsAmount) {
        try(DatabaseManager manager = new DatabaseManager()) {
            DatabaseConfig dbConfig = DatabaseConfig.builder("presets")
                    .directory(storageDir)
                    .credentials("citygen", "secret")
                    .build();

            DatabaseMain database = manager.openDatabase(dbConfig);
            database.createTable("presets", Column.builder("id", ColumnType.INTEGER).autoIncrement().build(),
                    Column.builder("color", ColumnType.TEXT).build(),
                    Column.builder("length", ColumnType.INTEGER).build(),
                    Column.builder("floors", ColumnType.INTEGER).build(),
                    Column.builder("existsAmount", ColumnType.INTEGER).build()
            );

            database.insert("presets", Map.of(
                "color", Utils.colorToString(color),
                "length", length,
                "floors", floors,
                "existsAmount", existsAmount
            ));

            manager.closeDatabase("presets");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void removePreset() {

    }

    public static void clearPresets() {

    }

    public static Building getBuilding() {
        return null;
    }

    private static List<Column> getTemplate() {
        List<Column> columns = new ArrayList<>();

        return null;
    }
}
