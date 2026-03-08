    }
    int size = (int) source.size();
}
  public StreamState createState(Stream stream, int streamId) {
 * distributed under the License is distributed on an "AS IS" BASIS,
import static io.grpc.okhttp.Utils.CONNECTION_STREAM_ID;


     * Writes up to the number of bytes from the pending queue.
    int writeBytes(int bytes, WriteStatus writeStatus) {
 * limitations under the License.

    } catch (IOException e) {
      WriteStatus writeStatus = new WriteStatus();
  public interface Stream {
   */
 * you may not use this file except in compliance with the License.
    } else {
import okio.Buffer;

    boolean framesAlreadyQueued = state.hasPendingData();
    }

    int incrementStreamWindow(int delta) {
    void clearAllocatedBytes() {
      state.enqueueData(source, (int) source.size(), outFinished);
  public final class StreamState {
        }

          connectionWindow -= bytesForStream;
  }
        stream.onSentBytes(frameBytes);
      window += delta;
      this.streamId = streamId;
      updatedWindow = connectionState.incrementStreamWindow(delta);

package io.grpc.okhttp;
   * Writes as much data for all the streams as possible given the current flow control windows.

    }
  /**

import static java.lang.Math.max;
    try {
      flush();
        writeStatus.incrementNumWrites();
      // Using a do/while loop because if the buffer is empty we still need to call
      return window;
   */
    /**
      } while (bytesToWrite > 0);
  }
          throw new RuntimeException(e);
      this.pendingWriteBuffer.write(buffer, size);

 *     http://www.apache.org/licenses/LICENSE-2.0
   */
    private final int streamId;
    int delta = newWindowSize - initialWindowSize;
      state.notifyWhenNoPendingData(noPendingDataRunnable);
    }
    // Now take one last pass through all of the streams and write any allocated bytes.

   * Simple status that keeps track of the number of writes performed.
    }
    private int allocatedBytes;
  public interface Transport {
    for (int numStreams = states.length; numStreams > 0 && connectionWindow > 0;) {
    int connectionWindow = connectionState.window();
        bytesToWrite -= frameBytes;
    }
   *
 * Copyright 2014 The gRPC Authors
      this.pendingBufferHasEndOfStream |= endOfStream;
      numWrites++;
    }
  private static final class WriteStatus {
    private final Stream stream;
    }
  }
    /**
          // pass.

   */
import static java.lang.Math.min;
   * Must be called with holding transport lock.
      return min(window, connectionState.window());
    } else {
      }
    this.transport = Preconditions.checkNotNull(transport, "transport");
    }
     */
      return numWrites > 0;
   * Adjusts outbound window size requested by peer. When window size is increased, it does not send
      allocatedBytes += bytes;
    int writableWindow() {
      numStreams = nextNumStreams;
    } else {
   *
      while (hasPendingData() && maxBytes > 0) {
/**
      Preconditions.checkState(
        incrementStreamWindow(-frameBytes);
    initialWindowSize = newWindowSize;
    Preconditions.checkNotNull(source, "source");
    if (!framesAlreadyQueued && window >= size) {
      state.writeBytes(state.writableWindow(), writeStatus);
      throw new RuntimeException(e);
    }
     * Writes the frame and decrements the stream and connection window sizes. If the frame is in
    int window() {
import com.google.common.base.Preconditions;
   * Update the outbound window for given stream, or for the connection if stream is null. Returns
    void enqueueData(Buffer buffer, int size, boolean endOfStream) {


  }

  public void writeStreams() {
    void write(Buffer buffer, int bytesToSend, boolean endOfStream) {
    return delta > 0;
    StreamState[] states = transport.getActiveStreams();
    }
        if (bytesForStream > 0) {

      int maxBytes = min(bytes, writableWindow());
      flush();
 */
      // Window size is large enough to send entire data frame
    }
    }

        flush();
    final int updatedWindow;
        throw new IllegalArgumentException("Window size overflow for stream: " + streamId);
     */
    }
      if (delta > 0 && Integer.MAX_VALUE - delta < window) {
      if (!framesAlreadyQueued && window > 0) {
      }


  }
 *

    connectionState = new StreamState(CONNECTION_STREAM_ID, DEFAULT_WINDOW_SIZE, null);
  /**
  }
   */
      state.clearAllocatedBytes();
 * streams.
    Collections.shuffle(Arrays.asList(states));
    if (state.hasPendingData()) {
     * Returns the maximum writable window (minimum of the stream and connection windows).
      int windowSlice = (int) ceil(connectionWindow / (float) numStreams);
        } catch (IOException e) {
import static io.grpc.okhttp.Utils.DEFAULT_WINDOW_SIZE;
    void allocateBytes(int bytes) {
/*
     * the pending queue, the written bytes are removed from this branch of the priority tree. If
      this.stream = stream;
      updatedWindow = state.incrementStreamWindow(delta);
      // Update the connection window and write any pending frames for all streams.
          // Window size is large enough to send entire data frame
    private final Buffer pendingWriteBuffer = new Buffer();

        noPendingDataRunnable.run();
    }
      // Update the stream window and write any pending frames for the stream.

  public void data(boolean outFinished, StreamState state, Buffer source, boolean flush) {
  }
   * <p>Must be called with holding transport lock.
      }
      // the writer once to send the empty frame.
        int frameBytes = min(bytesToWrite, frameWriter.maxDataLength());

        noPendingDataRunnable = null;
  /**
  /**
      int bytesAttempted = 0;
    }
 */

    void onSentBytes(int frameBytes);
    }
      int nextNumStreams = 0;
 * See the License for the specific language governing permissions and
  private final StreamState connectionState;
      // Queue remaining data in the buffer
        try {
      // send partial data
          states[nextNumStreams++] = state;
   * Transport lock must be held when calling.
    if (writeStatus.hasWritten()) {
  private final Transport transport;

 *
    int allocatedBytes() {

        StreamState state = states[index];
        int bytesForStream = min(connectionWindow, min(state.unallocatedBytes(), windowSlice));
    boolean hasPendingData() {
    StreamState(int streamId, int initialWindowSize, Stream stream) {
          // endOfStream is set for the last chunk of data marked as endOfStream
          boolean isEndOfStream = buffer.size() == frameBytes && endOfStream;
        }
     * value.
  public void flush() {
    /**
import io.grpc.okhttp.internal.framed.FrameWriter;
      if (writeStatus.hasWritten()) {
    this.frameWriter = Preconditions.checkNotNull(frameWriter, "frameWriter");
    if (flush) {
    }
 * Unless required by applicable law or agreed to in writing, software
    }
   */
      return allocatedBytes;
          // There is more data to process for this stream. Add it to the next
 * You may obtain a copy of the License at
      return max(0, min(window, (int) pendingWriteBuffer.size()));
   * <p>Must be called with holding transport lock.
        }
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    }
   */
          this.noPendingDataRunnable == null, "pending data notification already requested");
    void notifyWhenNoPendingData(Runnable noPendingDataRunnable) {
   * The outbound flow control state for a single stream.
      frameWriter.flush();
    if (newWindowSize < 0) {
      state.incrementStreamWindow(delta);

    int numWrites;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        if (maxBytes >= pendingWriteBuffer.size()) {
      return pendingWriteBuffer.size() > 0;

 * Simple outbound flow controller that evenly splits the connection window across all existing
      window = initialWindowSize;

      if (!hasPendingData() && noPendingDataRunnable != null) {
    int window = state.writableWindow();
      state.write(source, size, outFinished);
  }
    private boolean pendingBufferHasEndOfStream = false;
  /**
     */
 *
class OutboundFlowController {

   * <p>Must be called with holding transport lock.

  }
      noPendingDataRunnable.run();
    }
import java.io.IOException;
     */
      }
        streamId, initialWindowSize, Preconditions.checkNotNull(stream, "stream"));
        }
   * the new value of the window size.
    /**
        maxBytes = min(bytes - bytesAttempted, writableWindow());
        state.write(source, window, false);
      state.writeBytes(state.allocatedBytes(), writeStatus);
    }
        // Update the threshold.
  private int initialWindowSize;
      }

import java.util.Collections;
        connectionState.incrementStreamWindow(-frameBytes);
      do {


    }
  }
    void incrementNumWrites() {
import java.util.Arrays;

     * Indicates whether or not there are frames in the pending queue.
      }
      return window;
    StreamState[] getActiveStreams();
import static java.lang.Math.ceil;
  }
    int streamableBytes() {
      return streamableBytes() - allocatedBytes;
  public int windowUpdate(@Nullable StreamState state, int delta) {
    }
      allocatedBytes = 0;
     * Increments the flow control window for this stream by the given delta and returns the new
    return new StreamState(
  private final FrameWriter frameWriter;
   * any pending frames. If this method returns {@code true}, the caller should call {@link
    boolean hasWritten() {
        } else {

      for (int index = 0; index < numStreams && connectionWindow > 0; ++index) {
          write(pendingWriteBuffer, (int) pendingWriteBuffer.size(), pendingBufferHasEndOfStream);

import javax.annotation.Nullable;
    for (StreamState state : transport.getActiveStreams()) {
    this.initialWindowSize = DEFAULT_WINDOW_SIZE;
  }
  public OutboundFlowController(Transport transport, FrameWriter frameWriter) {
          state.allocateBytes(bytesForStream);

   * #writeStreams()} after settings ack.
      throw new IllegalArgumentException("Invalid initial window size: " + newWindowSize);
      int bytesToWrite = bytesToSend;
          write(pendingWriteBuffer, maxBytes, false);
    private int window;
   * @return true, if new window size is increased, false otherwise.

   *
   *
    if (state == null) {
      this.noPendingDataRunnable = noPendingDataRunnable;
    WriteStatus writeStatus = new WriteStatus();
          bytesAttempted += maxBytes;

     */

          bytesAttempted += (int) pendingWriteBuffer.size();
     * the window size is smaller than the frame, it sends partial frame.
  /**
    private Runnable noPendingDataRunnable;
          frameWriter.data(isEndOfStream, streamId, buffer, frameBytes);
        if (state.unallocatedBytes() > 0) {
    for (StreamState state : transport.getActiveStreams()) {
  /**
    }
      writeStreams();
    int unallocatedBytes() {

    Preconditions.checkNotNull(noPendingDataRunnable, "noPendingDataRunnable");
      return bytesAttempted;
  public boolean initialOutboundWindowSize(int newWindowSize) {

    return updatedWindow;
  public void notifyWhenNoPendingData(StreamState state, Runnable noPendingDataRunnable) {
    /**
