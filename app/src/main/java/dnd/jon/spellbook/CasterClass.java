package dnd.jon.spellbook;

import android.util.SparseArray;
import androidx.annotation.Keep;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.function.Predicate;

public enum CasterClass implements NameDisplayable {
    ARTIFICER(8, R.string.artificer, "Artificer", true),
    BARD(0, R.string.bard, "Bard", true),
    CLERIC(1, R.string.cleric, "Cleric", true),
    DRUID(2, R.string.druid, "Druid", true),
    PALADIN(3, R.string.paladin, "Paladin", true),
    RANGER(4, R.string.ranger, "Ranger", true),
    SORCERER(5, R.string.sorcerer, "Sorcerer", true),
    WARLOCK(6, R.string.warlock, "Warlock", true),
    WIZARD(7, R.string.wizard, "Wizard", true),

    DEATH_KNIGHT(9, R.string.death_knight, "Death Knight", false),
    DEMON_HUNTER(10, R.string.demon_hunter, "Demon Hunter", false),
    DRUID_WOW(11, R.string.druid_wow, "Druid (WoW)", false),
    EVOKER(12, R.string.evoker, "Evoker", false),
    HUNTER(13, R.string.hunter, "Hunter", false),
    MAGE(14, R.string.mage, "Mage", false),
    MONK(15, R.string.monk, "Monk", false),
    PALADIN_WOW(16, R.string.paladin_wow, "Paladin (WoW)", false),
    PRIEST(17, R.string.priest, "Priest", false),
    ROGUE_WOW(18, R.string.rogue_wow, "Rogue (WoW)", false),
    SHAMAN(19, R.string.shaman, "Shaman (WoW)", false),
    WARLOCK_WOW(20, R.string.warlock_wow, "Warlock (WoW)", false),
    WARRIOR(21, R.string.warrior, "Warrior", false);


    final private int value;
    final private int displayNameID;
    final private String internalName;
    final private boolean core;

    int getValue() { return value; }
    public int getDisplayNameID() { return displayNameID; }
    public String getInternalName() { return internalName; }
    boolean isCore() { return core; }

    CasterClass(int value, int displayNameID, String internalName, boolean core) {
        this.value = value;
        this.displayNameID = displayNameID;
        this.internalName = internalName;
        this.core = core;
    }

    private static final SparseArray<CasterClass> _valueMap = new SparseArray<>();
    private static final Map<String,CasterClass> _nameMap = new HashMap<>();
    static {
        for (CasterClass cc : CasterClass.values()) {
            _valueMap.put(cc.value, cc);
            _nameMap.put(cc.internalName, cc);
        }
    }

    static CasterClass fromValue(int value) {
        return _valueMap.get(value);
    }

    @Keep
    public static CasterClass fromInternalName(String name) { return _nameMap.get(name); }

    private static CasterClass[] filteredClasses(Predicate<CasterClass> filter) {
        return Arrays.stream(CasterClass.values()).filter(filter).toArray(CasterClass[]::new);
    }

    static CasterClass[] coreClasses() {
        return filteredClasses(cls -> cls.core);
    }

    static CasterClass[] nonCoreClasses() {
        return filteredClasses(cls -> !cls.core);
    }

}
