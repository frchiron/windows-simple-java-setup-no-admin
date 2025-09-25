import Hello.Hello;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloTest {

    @Test
    void should_say_hello() {
        Hello hello = new Hello();

        assertEquals("Hello World!", hello.sayHello());
    }


}
