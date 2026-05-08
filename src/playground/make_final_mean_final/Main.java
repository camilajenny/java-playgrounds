package playground.make_final_mean_final;

import java.lang.reflect.Field;

@SuppressWarnings("StringOperationCanBeSimplified")
class Example {
    private final String message = new String("¡Original");

    public String getMessage() {
        return message;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Example example = new Example();

        System.out.println("Before: " + example.getMessage());

        // Get the field
        Field field = Example.class.getDeclaredField("message");
        field.setAccessible(true);

        // Modify the field
        field.set(example, "Modified");

        System.out.println("After: " + example.getMessage());
    }
}