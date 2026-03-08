    storedListener.messagesAvailable(

              public void run() {
    this.appListener = new ApplicationThreadDeframerListener(storedListener, transportExecutor);
    deframer.stopDelivery();

                } catch (Throwable t) {
    storedListener.messagesAvailable(
            new Runnable() {
  }
                  deframer.request(numMessages);
    }
              @Override

      super(runnable);
  interface TransportExecutor extends ApplicationThreadDeframerListener.TransportExecutor {}
              }

  public void setMaxInboundMessageSize(int messageSize) {


 * distributed under the License is distributed on an "AS IS" BASIS,
                }
                deframer.closeWhenComplete();
 *
  }

                deframer.close();
            new Runnable() {
        runnable.run();
                  appListener.deframeFailed(t);
  ApplicationThreadDeframer(
  }

  @Override

  private final MessageDeframer.Listener storedListener;
  public void closeWhenComplete() {
              }
              public void run() {
 *     http://www.apache.org/licenses/LICENSE-2.0
      implements Closeable {

                  deframer.deframe(data);
      closeable.close();
                  deframer.close(); // unrecoverable state
import java.io.IOException;
  @VisibleForTesting
/**
        new InitializingMessageProducer(
import java.io.Closeable;
  public void request(final int numMessages) {
  public void close() {
            new Runnable() {
              @Override
 */
package io.grpc.internal;
 * Sits between {@link AbstractStream.TransportState} and {@link MessageDeframer} to deframe in the
        new CloseableInitializingMessageProducer(
  }
  }
 *
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void deframe(final ReadableBuffer data) {
            }));
  @Override
                  appListener.deframeFailed(t);
    private void initialize() {
    }
      if (!initialized) {
}

  }

  @Override
 * Unless required by applicable law or agreed to in writing, software

      return appListener.messageReadQueuePoll();
    this.deframer = deframer;
    private final Closeable closeable;
            }));
      this.runnable = runnable;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return appListener;
  private class CloseableInitializingMessageProducer extends InitializingMessageProducer
                data.close();
              @Override
 * Copyright 2017 The gRPC Authors
              public void run() {

    }
    deframer.setDecompressor(decompressor);
    private final Runnable runnable;
 * client thread. Calls from the transport to the deframer are wrapped into an {@link
public class ApplicationThreadDeframer implements Deframer {
  public void setFullStreamDecompressor(GzipInflatingBuffer fullStreamDecompressor) {
                if (deframer.isClosed()) {

    @Nullable
    deframer.setListener(appListener);
  MessageDeframer.Listener getAppListener() {
      MessageDeframer deframer) {
                try {
                  deframer.close(); // unrecoverable state
import javax.annotation.Nullable;
              }

        new InitializingMessageProducer(
  private final ApplicationThreadDeframerListener appListener;
 * See the License for the specific language governing permissions and
  @Override
    private boolean initialized = false;
    private InitializingMessageProducer(Runnable runnable) {
    deframer.setFullStreamDecompressor(fullStreamDecompressor);
    this.storedListener =
                }
              public void run() {
    }
      initialize();
            }));

                } catch (Throwable t) {
 * you may not use this file except in compliance with the License.
            new Runnable() {
 * You may obtain a copy of the License at
    storedListener.messagesAvailable(
    public CloseableInitializingMessageProducer(Runnable runnable, Closeable closeable) {
              public void close() {
      TransportExecutor transportExecutor,
  @Override
    @Override
        new SquelchLateMessagesAvailableDeframerListener(checkNotNull(listener, "listener"));
      this.closeable = closeable;
  }

 * InitializingMessageProducer} and given back to the transport, where they will be run on the
import static com.google.common.base.Preconditions.checkNotNull;
    @Override
        new InitializingMessageProducer(
  }
 * TransportExecutor#runOnTransportThread} to run on the transport thread.
/*

  private final MessageDeframer deframer;
  }
                  return;
  public void setDecompressor(Decompressor decompressor) {
 * limitations under the License.
              @Override
              }
  }
              }
    deframer.setMaxInboundMessageSize(messageSize);
    public InputStream next() {

              @Override
 * client thread. Calls from the deframer back to the transport use {@link
  @Override
    public void close() throws IOException {
import io.grpc.Decompressor;
                try {
  private class InitializingMessageProducer implements StreamListener.MessageProducer {
            },
    }
import java.io.InputStream;

 */
    storedListener.messagesAvailable(
 *
  }
      MessageDeframer.Listener listener,
                }
        initialized = true;
            }));
      }
import com.google.common.annotations.VisibleForTesting;
            new Closeable() {
