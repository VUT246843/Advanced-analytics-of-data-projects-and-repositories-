    }
    ServerCallStreamObserver<SimpleResponse> obs =

      }
      }
    }
    }
import com.google.common.collect.Queues;
        echoRequestMetadataInHeaders(Util.ECHO_INITIAL_METADATA_KEY),
                  Status.ABORTED.withDescription("server service interrupted").withCause(ex)));
    new ResponseDispatcher(responseObserver).enqueue(toChunkQueue(request)).completeInput();
   * Constructs a controller using the given executor for scheduling response stream chunks.
  public StreamObserver<Messages.StreamingOutputCallRequest> fullDuplexCall(
 * Licensed under the Apache License, Version 2.0 (the "License");

        echoRequestMetadataInTrailers(Util.ECHO_TRAILING_METADATA_KEY));
          Payload.newBuilder()
  @Override
        }
  }
      public void onNext(StreamingOutputCallRequest request) {
        }
import io.grpc.ServerInterceptor;
          dispatcher.cancel();
import java.util.Map;
        obs.setCompression("gzip");
          final Metadata requestHeaders,
    public ResponseDispatcher(StreamObserver<StreamingOutputCallResponse> responseStream) {
            scheduled = false;
    };
   * Generates a payload of desired type and size. Reads compressableBuffer or
        }
    }
    /**

    private StreamingOutputCallResponse toResponse() {
    responseObserver.onCompleted();

        // only one orca_oob test client to run at a time to avoid conflicts.
  public StreamObserver<Messages.StreamingInputCallRequest> streamingInputCall(
 */
import java.util.concurrent.TimeUnit;
  public TestServiceImpl(ScheduledExecutorService executor, MetricRecorder metricRecorder) {
    /**
    };
    }
        if (request.hasOrcaOobReport()) {
          ServerCall<ReqT, RespT> call,
 *     http://www.apache.org/licenses/LICENSE-2.0
          }

import io.grpc.Metadata;
    private final StreamObserver<StreamingOutputCallResponse> responseStream;
  }
    }
      obs.onError(Status.fromCodeValue(req.getResponseStatus().getCode())
      @Override
      public void onCompleted() {
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        echoRequestHeadersInterceptor(Util.METADATA_KEY),
    Queue<Chunk> chunkQueue = new ArrayDeque<>();
    final Queue<Chunk> chunks = new ArrayDeque<>();
        failure = e;
          final Metadata requestHeaders,

   * Given a request that specifies chunk size and interval between responses, creates and schedules
   * the next response chunk is scheduled for delivery to the client. When no more chunks are
      StreamObserver<StreamingOutputCallResponse> responseObserver) {
    // Create and start the response dispatcher.
   */
     */
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
    final ResponseDispatcher dispatcher = new ResponseDispatcher(responseObserver);
      @Override
      }
    public ResponseDispatcher completeInput() {
    };
    for (Map.Entry<String, Double> entry : report.getUtilizationMap().entrySet()) {
      ByteString payload = generatePayload(compressableBuffer, offset, length);
      public void onError(Throwable cause) {
      return this;
import io.grpc.internal.LogExceptionRunnable;
/**
        }
      @Override
  /** Returns interceptors necessary for full service implementation. */
      }
          ServerCallHandler<ReqT, RespT> next) {
import java.util.Random;
    } catch (IllegalArgumentException e) {

     */

      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
              return;
 * Unless required by applicable law or agreed to in writing, software
              lock.acquire();
  }
    for (Map.Entry<String, Double> entry : report.getRequestCostMap().entrySet()) {
  private class Chunk {
          public void sendHeaders(Metadata responseHeaders) {
      this.offset = offset;
import com.google.common.base.Preconditions;
        try {
      this.length = length;

            oobTestLocked = true;
          ServerCall<ReqT, RespT> call,
  private final MetricRecorder metricRecorder;
                responseHeaders.merge(requestHeaders, keySet);
              .withDescription(request.getResponseStatus().getMessage())
      return this;
  }
   */
   */
      }
    SimpleResponse.Builder responseBuilder = SimpleResponse.newBuilder();
          }
    }
    if (req.hasOrcaPerQueryReport()) {
     * Dispatches the current response chunk to the client. This is only called by the executor. At
    private synchronized void dispatchChunk() {
        throw new IllegalStateException("Stream already failed", failure);
    return chunkQueue;
      @Override
            trailers.merge(requestHeaders, keySet);
import java.util.HashMap;
   * be converted to a streaming response proto. A chunk just references it's payload in the
import io.grpc.Status;
  }
 *
      recorder.recordUtilizationMetric(entry.getKey(), entry.getValue());
        if (nextChunk != null && !executor.isShutdown()) {
      // TODO(wonderfly): whether or not this is a good approach needs further discussion.

   * size for all of the received requests.
  @Override
              responseObserver.onError(new StatusRuntimeException(
  private void echoMetricsFromPayload(TestOrcaReport report) {
    private Throwable failure;
      scheduleNextChunk();
import io.grpc.services.MetricRecorder;
  }
    return payload;
          Future<?> unused = executor.schedule(new LogExceptionRunnable(dispatchTask),
          .withCause(e)
          if (!oobTestLocked) {
          .asRuntimeException());
  @Override
        }

import io.grpc.testing.integration.Messages.TestOrcaReport;
   * uncompressableBuffer as a circular buffer.

  }
      final StreamObserver<Messages.StreamingInputCallResponse> responseObserver) {
 *
      return;

    };

import java.util.HashSet;

          final Metadata requestHeaders,
    // This offset would never pass the array boundary.

      chunks.clear();
    /**
}

        }
 * You may obtain a copy of the License at
      ByteString payload = generatePayload(compressableBuffer, offset, req.getResponseSize());
        dispatcher.enqueue(chunks).completeInput();

    /**
      final StreamObserver<Messages.StreamingOutputCallResponse> responseObserver) {
      @Override
        if (request.hasResponseStatus()) {
  /**
     * needed.
    }
      assertNotFailed();
      @SuppressWarnings("CatchAndPrintStackTrace")
      this.responseStream = responseStream;
      }
          dispatcher.completeInput();
    int end = 0;
          echoMetricsFromPayload(request.getOrcaOobReport());
  }
      chunks.addAll(moreChunks);
  private final Random random = new Random();
      // Increment the offset past this chunk. Buffer need to be circular.

          responseStream.onCompleted();

   * immediately.
  private final ScheduledExecutorService executor;
          // Dispatch the current chunk to the client.
    private final int offset;
      public void onError(Throwable cause) {
  }
    };
   */

        (ServerCallStreamObserver<SimpleResponse>) responseObserver;
        dispatcher.onError(cause);
import java.util.ArrayDeque;
          scheduled = true;
      metricRecorder.putUtilizationMetric(entry.getKey(), entry.getValue());
          // Dispatch task is already scheduled.
  }
     * directly on {@code responseStream} after it is provided to the {@link ResponseDispatcher}.
        if (chunk == completionChunk) {
    return new StreamObserver<StreamingOutputCallRequest>() {
import io.grpc.testing.integration.Messages.StreamingInputCallRequest;
      @Override
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
    return new ServerInterceptor() {
import com.google.protobuf.ByteString;
    }
          chunks.clear();
   */
          synchronized (ResponseDispatcher.this) {

  /**

 * Implementation of the business logic for the TestService. Uses an executor to schedule chunks
import java.util.Set;
          StreamingOutputCallResponse.newBuilder();
  /**
  /**
    this(executor, MetricRecorder.newInstance());
          // Schedule the next chunk if there is one.
    return new ServerInterceptor() {
  }
    private final Queue<Chunk> chunks;
import io.grpc.ServerCall;
    private final int delayMicroseconds;
     * Indicates that the input is completed and the currently enqueued response chunks are all that
  }
        obs.setCompression("identity");
              @Override
import java.util.concurrent.Future;
   * Similar to {@link #fullDuplexCall}, except that it waits for all streaming requests to be
      StreamingOutputCallResponse.Builder responseBuilder =
import io.grpc.testing.integration.Messages.StreamingInputCallResponse;
        if (oobTestLocked) {
        }


      offset = (offset + params.getSize()) % compressableBuffer.size();
      } catch (Throwable e) {
    }
   * True bi-directional streaming. Processes requests as they come in. Begins streaming results
          @Override
            }, requestHeaders);
    int begin = offset;
     * Convert this chunk into a streaming response proto.
      if (failure != null) {

    if (req.getResponseSize() != 0) {
    };
     * Adds the given chunks to the response stream and schedules the next chunk to be delivered if

    final Set<Metadata.Key<?>> keySet = new HashSet<>(Arrays.asList(keys));
  }
          @Override
          .asRuntimeException());
  /**
      @Override
        dispatcher.enqueue(toChunkQueue(request));
     */
   * #toResponse()} is called.
        } else {
  public final io.grpc.ServerServiceDefinition bindService() {
    private final Chunk completionChunk = new Chunk(0, 0, 0);
    final Set<Metadata.Key<?>> keySet = new HashSet<>(Arrays.asList(keys));
        .recordMemoryUtilizationMetric(report.getMemoryUtilization());
        if (Status.fromThrowable(e).getCode() == Status.CANCELLED.getCode()) {
          public void sendHeaders(Metadata responseHeaders) {
    public synchronized ResponseDispatcher enqueue(Queue<Chunk> moreChunks) {
   */
     * {@link StreamObserver} must be synchronized across threads, no further calls should be made
      Preconditions.checkState(!cancelled, "Dispatcher already cancelled");
  public StreamObserver<Messages.StreamingOutputCallRequest> halfDuplexCall(
      }

            } catch (InterruptedException ex) {
     */
          return;
  final Semaphore lock = new Semaphore(1);
  }
          } catch (RuntimeException e) {
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
          }
      return cancelled;
  public void unaryCall(SimpleRequest req, StreamObserver<SimpleResponse> responseObserver) {
      this.chunks = Queues.newLinkedBlockingQueue();
      public void onNext(StreamingInputCallRequest message) {
    metricRecorder.setCpuUtilizationMetric(report.getCpuUtilization());
     * any time, a given dispatch task should only be registered with the executor once.
  private static ServerInterceptor echoRequestHeadersInterceptor(final Metadata.Key<?>... keys) {
     * Allows the service to cancel the remaining responses.


import com.google.errorprone.annotations.concurrent.GuardedBy;
   * {@link #compressableBuffer} array. The payload isn't actually created until {@link
import io.grpc.testing.integration.Messages.Payload;
    }
  private static ServerInterceptor echoRequestMetadataInHeaders(final Metadata.Key<?>... keys) {

      }
  public Queue<Chunk> toChunkQueue(StreamingOutputCallRequest request) {
  }
        responseObserver.onNext(StreamingInputCallResponse.newBuilder()
      public void onError(Throwable cause) {
 * See the License for the specific language governing permissions and
      @Override
          ServerCall<ReqT, RespT> call,
            responseHeaders.merge(requestHeaders, keySet);
  /**
            scheduleNextChunk();
                trailers.merge(requestHeaders, keySet);
    public synchronized boolean isCancelled() {
      public void onCompleted() {
            try {
  /**
      this.delayMicroseconds = delayMicroseconds;

      responseBuilder.setPayload(
      if (req.hasResponseCompressed() && req.getResponseCompressed().getValue()) {

import io.grpc.stub.StreamObserver;

   * Breaks down the request and creates a queue of response chunks for the given request.
    final Set<Metadata.Key<?>> keySet = new HashSet<>(Arrays.asList(keys));
import io.grpc.testing.integration.Messages.ResponseParameters;
/*

      int offset = random.nextInt(compressableBuffer.size());
          // Tell the dispatcher that all input has been received.
      }
   * testing end-to-end metadata propagation.
        // Dispatch all of the chunks in one shot.
    }
      @Override
    this.compressableBuffer = ByteString.copyFrom(new byte[1024]);
      boolean oobTestLocked;
      end = Math.min(begin + bytesLeft, dataBuffer.size());
          oobTestLocked = false;
      }
    public synchronized void cancel() {
import io.grpc.testing.integration.Messages.SimpleResponse;
import java.util.Arrays;
package io.grpc.testing.integration;
      cancelled = true;
  private static void echoCallMetricsFromPayload(TestOrcaReport report) {
      begin = end % dataBuffer.size();
          // Stream was cancelled by client, responseStream.onError() might be called already or
          ServerCallHandler<ReqT, RespT> next) {
import java.util.List;
              .asRuntimeException());
        }
        return next.startCall(new SimpleForwardingServerCall<ReqT, RespT>(call) {
          public void close(Status status, Metadata trailers) {

   * Immediately responds with a payload of the type and size specified in the request.
    return new StreamObserver<StreamingOutputCallRequest>() {
            synchronized (ResponseDispatcher.this) {
          try {
        // Schedule the next response chunk if there is one.
        if (oobTestLocked) {
        // to facilitate multiple clients running orca_oob test in parallel, the server allows
      @Override
        }, requestHeaders);
  /**
 * limitations under the License.
            super.close(status, trailers);
   * Schedules the dispatch of a queue of chunks. Whenever chunks are added or input is completed,
   * Echoes request headers with the specified key(s) from a client into response headers only.
import io.grpc.testing.integration.Messages.StreamingOutputCallResponse;
              public void sendHeaders(Metadata responseHeaders) {
            super.sendHeaders(responseHeaders);
  }
     */
  public TestServiceImpl(ScheduledExecutorService executor) {
    int bytesLeft = size;
   */
     */
  public void streamingOutputCall(StreamingOutputCallRequest request,
  private ByteString generatePayload(ByteString dataBuffer, int offset, int size) {
          lock.release();
     * The {@link StreamObserver} will be used to send the queue of response chunks. Since calls to
import java.util.concurrent.ScheduledExecutorService;
          }
      // ByteString.substring returns the substring from begin, inclusive, to end, exclusive.
    return Arrays.asList(
    this.executor = executor;
              }

        dispatcher.onError(cause);
     * are no more chunks in the queue, the stream is closed.
                super.sendHeaders(responseHeaders);
import io.grpc.services.CallMetricRecorder;
          }
                super.close(status, trailers);
      responseStream.onError(cause);
    int offset = 0;
        responseObserver.onCompleted();
    responseObserver.onNext(responseBuilder.build());
    /**
            .setAggregatedPayloadSize(totalPayloadSize).build());
import io.grpc.testing.integration.TestServiceGrpc.AsyncService;
      }

      @Override

        // Pop off the next chunk and send it to the client.
        Chunk nextChunk = chunks.peek();
            dispatchChunk();
   */
        if (!dispatcher.isCancelled()) {
      StreamObserver<EmptyProtos.Empty> responseObserver) {
  @Override
    private boolean scheduled;
  /**

      chunks.add(completionChunk);
          // will be called soon by inbounding StreamObserver.
   * the response stream.
            super.sendHeaders(responseHeaders);
      private int totalPayloadSize;
        responseObserver.onError(cause);

  }
          .withDescription(req.getResponseStatus().getMessage())
   * Waits until we have received all of the request messages and then returns the aggregate payload
  @Override
    return TestServiceGrpc.bindService(this);
            throw e;
  }
    private void scheduleNextChunk() {
  public void emptyCall(EmptyProtos.Empty request,
              .setBody(payload));
 * Copyright 2014 The gRPC Authors
      return;
          return;
import java.util.concurrent.Semaphore;
    private final int length;

          lock.release();
        return;
          @Override
 */
    responseObserver.onCompleted();
        .recordCpuUtilizationMetric(report.getCpuUtilization())
    responseObserver.onNext(EmptyProtos.Empty.getDefaultInstance());

    if (req.hasResponseStatus()) {
   * Echoes request headers with the specified key(s) from a client into response trailers only.
        }
      obs.onError(Status.UNIMPLEMENTED
import io.grpc.StatusRuntimeException;
      echoCallMetricsFromPayload(req.getOrcaPerQueryReport());
import io.grpc.ServerCallHandler;
        totalPayloadSize += message.getPayload().getBody().size();
    }
              public void close(Status status, Metadata trailers) {
   */
      @Override
      synchronized (this) {
      recorder.recordRequestCostMetric(entry.getKey(), entry.getValue());
   */

   */


      }
    /**
  @Override
    }
  private class ResponseDispatcher {

          }
    for (Map.Entry<String, Double> entry : report.getUtilizationMap().entrySet()) {
              }
    metricRecorder.setMemoryUtilizationMetric(report.getMemoryUtilization());
      final StreamObserver<Messages.StreamingOutputCallResponse> responseObserver) {
      }
              scheduled = false;
 * you may not use this file except in compliance with the License.
        return next.startCall(new SimpleForwardingServerCall<ReqT, RespT>(call) {
            // Indicate that nothing is scheduled and re-throw.
    this.metricRecorder = metricRecorder;
public class TestServiceImpl implements io.grpc.BindableService, AsyncService {
    /**
        chunks.addAll(toChunkQueue(request));
          ServerCallHandler<ReqT, RespT> next) {
    for (ResponseParameters params : request.getResponseParametersList()) {
        }
      } else {
      scheduleNextChunk();
      }
      @Override
    private void assertNotFailed() {
      assertNotFailed();
              nextChunk.delayMicroseconds, TimeUnit.MICROSECONDS);
      if (cancelled) {
      payload = payload.concat(dataBuffer.substring(begin, end));
     * remain to be scheduled for dispatch to the client.
  public static List<ServerInterceptor> interceptors() {
    final ResponseDispatcher dispatcher = new ResponseDispatcher(responseObserver);
    while (bytesLeft > 0) {
  /**
    return new ServerInterceptor() {
      }
    private Runnable dispatchTask = new Runnable() {
  /**
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
   */
      public void onNext(StreamingOutputCallRequest request) {
    metricRecorder.setAllUtilizationMetrics(new HashMap<>());
        }, requestHeaders);
          oobTestLocked = false;
  }
     */

  private final ByteString compressableBuffer;
   * received before starting the streaming responses.
          @Override
    }
          public void close(Status status, Metadata trailers) {
          Payload.newBuilder()
            super.close(status, trailers);

              .setBody(payload));
  private static ServerInterceptor echoRequestMetadataInTrailers(final Metadata.Key<?>... keys) {
      responseBuilder.setPayload(
      }
    ByteString payload = ByteString.EMPTY;
      public void run() {
      bytesLeft -= (end - begin);
  /**

          .withDescription("compression not supported.")
          }
    }
import io.grpc.stub.ServerCallStreamObserver;
      return responseBuilder.build();
          responseStream.onNext(chunk.toResponse());
    }
    @GuardedBy("this") private boolean cancelled;
          t.printStackTrace();
 *
        if (scheduled) {
            // Indicate that nothing is scheduled.
  @Override
            }
          // TODO(ejona): cancel future if RPC is cancelled
      // For consistency with the c++ TestServiceImpl, use a random offset for unary calls.
   * available, the stream is half-closed.
    public Chunk(int delayMicroseconds, int offset, int length) {
    }
      }
        return next.startCall(new SimpleForwardingServerCall<ReqT, RespT>(call) {
    return new StreamObserver<StreamingInputCallRequest>() {
   * Echo the request headers from a client into response headers and trailers. Useful for
import java.util.Queue;
        } catch (Throwable t) {
 * sent in response streams.
import io.grpc.testing.integration.Messages.SimpleRequest;
    };
          dispatcher.onError(Status.fromCodeValue(request.getResponseStatus().getCode())
      }
          responseStream.onError(e);


   * A single chunk of a response stream. Contains delivery information for the dispatcher and can
    try {
    private synchronized void onError(Throwable cause) {
      chunkQueue.add(new Chunk(params.getIntervalUs(), offset, params.getSize()));
      try {
        } else {
      public void onCompleted() {
              @Override
import io.grpc.testing.integration.Messages.StreamingOutputCallRequest;
    CallMetricRecorder recorder = CallMetricRecorder.getCurrent()
   */
     * Schedules the next response chunk to be dispatched. If all input has been received and there
            }
        Chunk chunk = chunks.remove();
