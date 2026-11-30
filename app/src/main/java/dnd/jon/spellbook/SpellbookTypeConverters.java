package dnd.jon.spellbook;

import androidx.room.TypeConverter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

public class SpellbookTypeConverters {
    static <T> String convertIterableToString(
            Iterable<T> iterable,
            CharSequence separator,
            Function<T,String> stringifier) {
        final Iterator<T> iterator = iterable.iterator();
        if (!iterator.hasNext()) {
            return "";
        }

        final StringBuilder builder = new StringBuilder();
        while (iterator.hasNext()) {
            builder
                .append(separator)
                .append(stringifier.apply(iterator.next()));
        }
        return builder.toString();
    }

    static <C extends Collection<T>,T> C convertStringToCollection(
            String string,
            String separator,
            Function<String,T> deserializer,
            Supplier<C> collectionCreator) {
        final String[] strings = string.split(separator);
        final C collection = collectionCreator.get();
        for (String item : strings) {
            collection.add(deserializer.apply(item));
        }
        return collection;
    }

    public static <T> List<T> convertStringToList(String string, String separator, Function<String,T> deserializer) {
        return convertStringToCollection(string, separator, deserializer, ArrayList::new);
    }

    public static <T> Set<T> convertStringToSet(String string, String separator, Function<String,T> deserializer) {
        return convertStringToCollection(string, separator, deserializer, HashSet::new);
    }

    public static <T extends Enum<T>> EnumSet<T> convertStringToEnumSet(String string, String separator, Class<T> type, Function<String,T> deserializer) {
        return convertStringToCollection(string, separator, deserializer, () -> EnumSet.noneOf(type));
    }
}
