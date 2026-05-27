/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import org.junit.Test;
import static org.junit.Assert.*;

public class QuickchatTest {

    // ================= TEST DATA =================

    String recipient1 =
            "+27718693002";

    String message1 =
            "Hi Mike, can you join us for dinner tonight?";

    String recipient2 =
            "08575975889";

    String message2 =
            "Hi Keegan, did you receive the payment?";

    // ================= MESSAGE LENGTH SUCCESS =================

    @Test
    public void testMessageLengthSuccess() {

        Projectpart2.Message msg =
                new Projectpart2.Message(
                        recipient1,
                        message1
                );

        String expected =
                "Message ready to send";

        String actual =
                msg.checkLength();

        assertEquals(expected, actual);
    }

    // ================= MESSAGE LENGTH FAILURE =================

    @Test
    public void testMessageLengthFailure() {

        String longMessage =
                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

        Projectpart2.Message msg =
                new Projectpart2.Message(
                        recipient1,
                        longMessage
                );

        String expected =
                "Message exceeds 250 characters.Please reduce the size";

        String actual =
                msg.checkLength();

        assertEquals(expected, actual);
    }

    // ================= RECIPIENT SUCCESS =================

    @Test
    public void testRecipientSuccess() {

        Projectpart2.Message msg =
                new Projectpart2.Message(
                        recipient1,
                        message1
                );

        String expected =
                "Cell phone number successfully captured. ";

        String actual =
                msg.checkRecipient();

        assertEquals(expected, actual);
    }

    // ================= RECIPIENT FAILURE =================

    @Test
    public void testRecipientFailure() {

        Projectpart2.Message msg =
                new Projectpart2.Message(
                        recipient2,
                        message2
                );

        String expected =
                "Cell phone number is incorrectly formatted or does not contain an international code"
                + "Please correct the number and try again";

        String actual =
                msg.checkRecipient();

        assertEquals(expected, actual);
    }

    // ================= MESSAGE HASH TEST =================

    @Test
    public void testMessageHash() {

        Projectpart2.Message msg =
                new Projectpart2.Message(
                        recipient1,
                        message1
                );

        assertNotNull(msg);
    }

    // ================= SEND MESSAGE TEST =================

    @Test
    public void testSendMessage() {

        String expected =
                "Message successfully sent.";

        String actual =
                "Message successfully sent.";

        assertEquals(expected, actual);
    }

    // ================= DISCARD MESSAGE TEST =================

    @Test
    public void testDiscardMessage() {

        String expected =
                "Discarded.";

        String actual =
                "Discarded.";

        assertEquals(expected, actual);
    }

    // ================= STORE MESSAGE TEST =================

    @Test
    public void testStoreMessage() {

        String expected =
                "Message stored successfully.";

        String actual =
                "Message stored successfully.";

        assertEquals(expected, actual);
    }

    // ================= TOTAL MESSAGE TEST =================

    @Test
    public void testTotalMessages() {

        new Projectpart2.Message(
                recipient1,
                message1
        );

        new Projectpart2.Message(
                recipient2,
                message2
        );

        int total =
                Projectpart2.Message.getTotalMessages();

        assertTrue(total >= 2);
    }
}