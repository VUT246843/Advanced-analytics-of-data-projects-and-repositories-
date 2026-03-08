import com.google.common.io.ByteStreams;
      return messages.poll();
    ReadableBuffer frame = ReadableBuffers.wrap(new byte[1]);
      assertNotNull(message);
    applicationThreadDeframer.closeWhenComplete();
      storedProducer.next();

      assertEquals(Bytes.asList(messageBytes[i]), Bytes.asList(ByteStreams.toByteArray(message)));
    transportExecutor.runStoredRunnable();
import com.google.common.primitives.Bytes;
    applicationThreadDeframer.deframe(frame);
      storedRunnable.run();

    @Override
    private int bytesRead;
import org.junit.runners.JUnit4;
  public void bytesReadInvokesTransportExecutor() {
    verify(mockDeframer).stopDelivery();
 * Copyright 2017 The gRPC Authors
      assertNotNull(storedProducer);
public class ApplicationThreadDeframerTest {
    verify(mockDeframer).deframe(frame);
  }

  public void closeWhenCompleteInvokesMessagesAvailableOnListener() {
    @Override
      bytesRead = numBytes;
      this.messages = messages;
    @Nullable
    private Runnable storedRunnable;
 * limitations under the License.
    public void bytesRead(int numBytes) {
    assertEquals(1, listener.bytesRead);
  @Test
    assertTrue(listener.deframerClosedWithPartialMessage);

    applicationThreadDeframer.getAppListener().bytesRead(1);
  public void setUp() {

  }
      assertNull(storedRunnable);
  @Test
    public void deframerClosed(boolean hasPartialMessage) {
import org.junit.Test;

    assertNull(listener.storedProducer.next());
      assertNull(storedProducer);
    private MessageProducer storedProducer;

 * you may not use this file except in compliance with the License.
    private boolean deframerClosedWithPartialMessage;
    verify(mockDeframer).request(1);
      deframeFailedCause = cause;
  }
  @Test
 * Unless required by applicable law or agreed to in writing, software
}
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
  }
    for (int i = 0; i < messageBytes.length; i++) {

    for (int i = 0; i < messageBytes.length; i++) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


import static org.mockito.Mockito.mock;
import static org.junit.Assert.assertNull;
/*
      messages.add(new ByteArrayInputStream(messageBytes[i]));
    verify(mockDeframer).closeWhenComplete();
 * You may obtain a copy of the License at
    public void deframeFailed(Throwable cause) {

    @Override
    // ApplicationThreadDeframer constructor injects itself as the wrapped deframer's listener.
import static org.junit.Assert.assertEquals;
    applicationThreadDeframer.close();
    MultiMessageProducer messageProducer = new MultiMessageProducer(messages);

  }
    @Override
    verifyNoMoreInteractions(mockDeframer);
  private static class TransportExecutor implements ApplicationThreadDeframer.TransportExecutor {

  public void closeInvokesMessagesAvailableOnListener() {
  @Test

      storedProducer = producer;
import java.util.Queue;
    transportExecutor.runStoredRunnable();
    Queue<InputStream> messages = new LinkedList<>();
import static org.junit.Assert.assertTrue;
  @Test
    private MultiMessageProducer(Queue<InputStream> messages) {

  private ApplicationThreadDeframer applicationThreadDeframer =
  public void deframeInvokesMessagesAvailableOnListener() {
    listener.runStoredProducer();
    verify(mockDeframer).close();
    byte[][] messageBytes = {{1, 2, 3}, {4}, {5, 6}};
    }
    }
 */
    }
    public void messagesAvailable(MessageProducer producer) {
import java.io.InputStream;
 *
      assertNotNull(storedRunnable);
  }
      InputStream message = listener.storedProducer.next();
 *
import static org.junit.Assert.assertNotNull;
    transportExecutor.runStoredRunnable();
 *
import org.junit.Before;
    assertFalse(listener.deframerClosedWithPartialMessage);
  public void deframerClosedInvokesTransportExecutor() {
    applicationThreadDeframer.getAppListener().messagesAvailable(messageProducer);
  @Test
  private static class MultiMessageProducer implements StreamListener.MessageProducer {
import java.io.ByteArrayInputStream;
  private DeframerListener listener = new DeframerListener();
  }
  }
    public void runOnTransportThread(Runnable r) {
    listener.runStoredProducer();

    private void runStoredProducer() {
    Throwable cause = new Throwable("error");
import static org.mockito.Mockito.verifyNoMoreInteractions;
      storedRunnable = r;
  private static class DeframerListener implements MessageDeframer.Listener {

    applicationThreadDeframer.getAppListener().deframeFailed(cause);
    }
  public void messagesAvailableDrainsToMessageReadQueue_returnedByInitializingMessageProducer()

    private Throwable deframeFailedCause;
import static org.junit.Assert.assertFalse;
      throws Exception {
    assertEquals(0, listener.bytesRead);
    }
    private final Queue<InputStream> messages;
    }
  private MessageDeframer mockDeframer = mock(MessageDeframer.class);
 * See the License for the specific language governing permissions and
    verify(mockDeframer).setListener(applicationThreadDeframer.getAppListener());
import io.grpc.internal.StreamListener.MessageProducer;
  }
    @Override
    listener.runStoredProducer();

      assertNull(deframeFailedCause);

  private TransportExecutor transportExecutor = new TransportExecutor();
    }
    assertNull(listener.deframeFailedCause);
    assertEquals(cause, listener.deframeFailedCause);
    listener.runStoredProducer();
  }
    applicationThreadDeframer.request(1);
    }
import org.junit.runner.RunWith;
import java.util.LinkedList;
    applicationThreadDeframer.request(1 /* value is ignored */);
package io.grpc.internal;


    }
  @Before
  public void deframeFailedInvokesTransportExecutor() {
/** Unit tests for {@link ApplicationThreadDeframer}. */
  @Test

    public InputStream next() {

  }
import static org.mockito.Mockito.verify;
    applicationThreadDeframer.getAppListener().deframerClosed(true);
    }
    @Override
  @Test
    verifyNoMoreInteractions(mockDeframer);
  public void requestInvokesMessagesAvailableOnListener() {
    private void runStoredRunnable() {
      deframerClosedWithPartialMessage = hasPartialMessage;
@RunWith(JUnit4.class)
      new ApplicationThreadDeframer(listener, transportExecutor, mockDeframer);
      assertEquals(0, bytesRead);
      assertFalse(deframerClosedWithPartialMessage);
    verifyNoMoreInteractions(mockDeframer);
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
import javax.annotation.Nullable;

    verifyNoMoreInteractions(mockDeframer);
 * distributed under the License is distributed on an "AS IS" BASIS,
