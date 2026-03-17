import com.example.HelloWorld;
import org.junit.Test;
import org.junit.Assert.*;

import static org.junit.Assert.assertEquals;

public class HelloTest {
    public void testmessage(){
        assertEquals("hello from jenkins pipeline",HelloWorld.message());
    }
}
