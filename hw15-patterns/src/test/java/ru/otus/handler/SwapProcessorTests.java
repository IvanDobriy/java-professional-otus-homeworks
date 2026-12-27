package ru.otus.handler;


import jdk.jfr.Description;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import ru.otus.danilchenko.model.Message;
import ru.otus.danilchenko.processor.homework.SwapProcessor;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SwapProcessorTests {

    @Test
    @Description("проверям swap field11 и field12")
    void checkSwap() {
        final Message.Builder builder = new Message.Builder(12).field11("11").field12("12");
        final Message message = builder.build();
        final Message expected = message.toBuilder().field11("11").field12("12").build();
        final SwapProcessor swapProcessor = new SwapProcessor();
        final Message result = swapProcessor.process(message);
        Assertions.assertNotSame(expected, result);
        Assertions.assertEquals(expected, result);
    }

}
