import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestRunner {

    public static void main(String[] args) throws Exception {
        Class<?>[] testClasses = new Class<?>[] {
                InventoryTest.class,
                TurnCounterTest.class,
                RuleEngineTest.class,
                GameFactoryTest.class,
                GameTest.class
        };

        int passed = 0;
        int failed = 0;

        for (Class<?> testClass : testClasses) {
            Object instance = testClass.getDeclaredConstructor().newInstance();
            for (Method method : testClass.getDeclaredMethods()) {
                if (!method.isAnnotationPresent(SimpleTest.class)) continue;
                try {
                    method.invoke(instance);
                    passed++;
                } catch (InvocationTargetException ex) {
                    failed++;
                    Throwable cause = ex.getTargetException();
                    System.err.println(testClass.getSimpleName() + "." + method.getName()
                            + " failed: " + cause.getMessage());
                }
            }
        }

        System.out.println("Tests run: " + (passed + failed));
        System.out.println("Passed:    " + passed);
        System.out.println("Failed:    " + failed);

        if (failed > 0) {
            throw new IllegalStateException("Some tests failed.");
        }
    }
}
