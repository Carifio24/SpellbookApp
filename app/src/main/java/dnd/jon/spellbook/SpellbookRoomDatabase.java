package dnd.jon.spellbook;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import java.io.File;

public abstract class SpellbookRoomDatabase extends RoomDatabase {
    private static volatile SpellbookRoomDatabase INSTANCE;
    private static final String DB_NAME = "spellbook";
    private static final String DB_ASSET_FILE = "spellbook.db";
    private static final String DB_DIR = "databases";
    private static final File DB_PATH = new File(DB_DIR, DB_NAME);

    // Database tables
    static final String SPELLS_TABLE = "spells";
    static final String SOURCES_TABLE = "sources";
    static final String CLASSES_TABLE = "classes";

    public static SpellbookRoomDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (SpellbookRoomDatabase.class) {
                if (INSTANCE == null) {
                    createDatabaseFileIfNeeded(context);
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(), SpellbookRoomDatabase.class, DB_NAME)
                            .allowMainThreadQueries()
                            .createFromFile(DB_PATH)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static void createDatabaseFileIfNeeded(Context context) {
        if (!(DB_PATH.exists() && DB_PATH.isFile())) {
            // TODO: Implement this
        }
    }

    public static void destroyInstance() {
        INSTANCE = null;
    }
}
