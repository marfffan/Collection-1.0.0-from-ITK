import java.util.Arrays;
import java.util.function.Function;

public class ArrayMapper {

    public static <T> T[] arrayMapping(T[] array, Function<T, T> function) {
        // Проверка на null
        if (array == null || function == null) {
            throw new IllegalArgumentException("Массив и функция не могут быть null");
        }

        // С помощью рефлексии создаём новый массив того же типа и размера
        @SuppressWarnings("unchecked") // говорим что не надо агриться на непроверяемые исключения
        T[] result = (T[]) java.lang.reflect.Array.newInstance(
                array.getClass().getComponentType(),
                array.length
        );

        // Применяем функцию к каждому элементу
        for (int i = 0; i < array.length; i++) {
            result[i] = function.apply(array[i]);
        }

        return result;
    }
}
