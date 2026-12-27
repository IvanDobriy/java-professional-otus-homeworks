package ru.otus.handler;


import jdk.jfr.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import ru.otus.danilchenko.model.Message;
import ru.otus.danilchenko.model.ObjectForMessage;
import ru.otus.danilchenko.processor.homework.SwapProcessor;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SwapProcessorTests {

    private static void msgContentEqualsCheck(Message expected, Message result) {
        Assertions.assertEquals(expected.getField1(), result.getField1());
        Assertions.assertEquals(expected.getField2(), result.getField2());
        Assertions.assertEquals(expected.getField3(), result.getField3());
        Assertions.assertEquals(expected.getField4(), result.getField4());
        Assertions.assertEquals(expected.getField5(), result.getField5());
        Assertions.assertEquals(expected.getField6(), result.getField6());
        Assertions.assertEquals(expected.getField7(), result.getField7());
        Assertions.assertEquals(expected.getField8(), result.getField8());
        Assertions.assertEquals(expected.getField9(), result.getField9());
        Assertions.assertEquals(expected.getField10(), result.getField10());
        Assertions.assertEquals(expected.getField11(), result.getField11());
        Assertions.assertEquals(expected.getField12(), result.getField12());
        Assertions.assertEquals(expected.getField13().getData(), result.getField13().getData());
    }


    private static void objMsgContentCheck(ObjectForMessage expected, ObjectForMessage result) {

    }

    @Test
    @Description("проверям swap field11 и field12")
    void checkSwap() {
        final long expectedId = 12;
        final Message.Builder builder = new Message.Builder(expectedId).field11("11").field12("12");
        final Message message = builder.build();
        final SwapProcessor swapProcessor = new SwapProcessor();
        final Message result = swapProcessor.process(message);

        Assertions.assertNotSame(message, result);

        Assertions.assertEquals(expectedId, result.getId());
        Assertions.assertEquals("12", result.getField11());
        Assertions.assertEquals("11", result.getField12());


        Assertions.assertNull(result.getField1());
        Assertions.assertNull(result.getField2());
        Assertions.assertNull(result.getField3());
        Assertions.assertNull(result.getField4());
        Assertions.assertNull(result.getField5());
        Assertions.assertNull(result.getField6());
        Assertions.assertNull(result.getField7());
        Assertions.assertNull(result.getField8());
        Assertions.assertNull(result.getField9());
        Assertions.assertNull(result.getField10());
        Assertions.assertNull(result.getField13());
    }

}
