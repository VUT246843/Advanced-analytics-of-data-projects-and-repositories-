 * Server that manages startup/shutdown of a {@code Greeter} server.
          return null;
          EchoResponse response
  }
        //   context.fork().call(() -> futureStub.unaryEcho(request));
      System.out.println("Unary RPC completed");
    });

import java.util.concurrent.Future;
    server.awaitTermination();
    /** {@code scheduler} must be single-threaded. */
 * <p>Any abort of an ongoing RPC is considered "cancellation" of that RPC. The common causes of
            echo.cancel(false);
          // If onCompleted() hasn't been called by this point, then this method and onError are
      System.out.println("\nUnary RPC started: " + request.getMessage());
     * Repeatedly echos each request until the client has no more requests. It performs all work
    public void unaryEcho(EchoRequest request, StreamObserver<EchoResponse> responseObserver) {
 * Copyright 2023 The gRPC Authors

 * StreamObserver callbacks, so the application may not need thread-safe handling. Both APIs have
          server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
          System.out.println("Bidi RPC failed: " + Status.fromThrowable(t));
 * thread-safe isCancelled() polling methods.
 *
        }
          responseObserver.onError(
import io.grpc.examples.echo.EchoResponse;
    }
 */
import io.grpc.Status;
  }
      responseObserver.onNext(
          System.out.println("Bidi RPC received request: " + request.getMessage());
 * you may not use this file except in compliance with the License.
          System.out.println("Unary RPC cancelled");
        @Override

      // Runnable is not run at the same time as other RPC callback methods (including this method),


            stopEchos(echosCopy);
    public SlowEcho(ScheduledExecutorService scheduler) {
 * service is not informed the reason for the cancellation.
          stopEchos(echos);
        public void onCancel() {
    if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
          echos.add(scheduler.scheduleAtFixedRate(echo, delayMs, delayMs, TimeUnit.MILLISECONDS));
 * See the License for the specific language governing permissions and
import io.grpc.Server;
        // InputStream or interrupting the thread. We can use a Context listener to call that API
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        FutureTask<Void> task = new FutureTask<>(() -> {
import com.google.common.util.concurrent.MoreExecutors;
      // callbacks are racy and the response still has to be sent to the client. Use
 * <p>There are two APIs for services to be notified of RPC cancellation: io.grpc.Context and
public class CancellationServer {
      EchoObserver requestObserver = new EchoObserver();
          List<Future<?>> echosCopy = new ArrayList<>(echos);

        // Context.isCancelled() is similar, but also returns true when the RPC completes normally.
        });
    scheduler.shutdown();
      Context currentContext = Context.current();
 * You may obtain a copy of the License at
          Thread.sleep(100); // Do some work
      }
          return;
      // If the service is truly asynchronous, using ServerCallStreamObserver to receive
          EchoResponse.newBuilder().setMessage(request.getMessage()).build());
 * ServerCallStreamObserver. Context listeners are called on a different thread, so need to be
    }

    /**
            System.out.println("Bidi RPC completed");
  public static void main(String[] args) throws IOException, InterruptedException {
import io.grpc.stub.StreamObserver;
        .start();
        // Some Java blocking APIs have a method to cancel an ongoing operation, like closing an
import java.util.logging.Logger;
import java.util.concurrent.FutureTask;
      public void run() {
        private void stopEchos(List<Future<?>> echos) {
          System.out.println("Bidi RPC client finished");
        Context.CancellationListener listener = (Context context) -> task.cancel(true);
 * distributed under the License is distributed on an "AS IS" BASIS,
     */

    }
     * Echos the request after a delay. It processes the request in-line within the callback. It
          stopEchos(echos);
        //   Context.ROOT.call(() -> futureStub.unaryEcho(request));
          scheduler.execute(() -> responseObserver.onError(t));
import java.util.concurrent.TimeUnit;
    Runtime.getRuntime().addShutdownHook(new Thread() {
    private final ScheduledExecutorService scheduler;
        @Override
      responseObserver.onCompleted();
    /**
          System.out.println("Bidi RPC cancelled");
      ServerCallStreamObserver<EchoResponse> responseCallObserver =
    int port = 50051;
import io.grpc.examples.echo.EchoRequest;
import java.util.concurrent.ScheduledExecutorService;
import java.util.List;
          for (Future<?> echo : echos) {
        } catch (InterruptedException e) {
      }
        // gRPC stubs observe io.grpc.Context cancellation, so cancellation is automatically
import java.util.concurrent.Executors;
        public void onError(Throwable t) {
        .build()
 *
      // cancellation notifications tends to work well.
        }
    }
        try {
     */
          echos.add(scheduler.schedule(complete, 2*delayMs, TimeUnit.MILLISECONDS));
        // ServerCallStreamObserver.isCancelled() returns true only if the RPC is cancelled.
        // propagated when performing an RPC. You can use a different Context or use Context.fork()
        // from another thread if the RPC is cancelled.
        // It doesn't matter which API is used here.
        .addService(new SlowEcho(scheduler))
      // It is safe to cast the provided observer to ServerCallStreamObserver.
package io.grpc.examples.cancellation;
import io.grpc.InsecureServerCredentials;
     * asynchronously on a single thread. It uses ServerCallStreamObserver to be notified of RPC
        }
      // this method only returns once it has a result. ServerCallStreamObserver guarantees the

      System.out.println("\nBidi RPC started");
            responseObserver.onCompleted();
      // onCancel() can be called even after the service completes or fails the RPC, because
              Status.CANCELLED.withDescription("RPC cancelled").asRuntimeException());
        }
          Runnable echo = () -> responseObserver.onNext(response);
}
              = EchoResponse.newBuilder().setMessage(request.getMessage()).build();
 * Unless required by applicable law or agreed to in writing, software
        if (currentContext.isCancelled()) {
      // the server is able to tell).
      scheduler.shutdownNow();
          // Let each echo happen two more times, and then stop.
      @Override
      // ServerCallStreamObserver.setOnCancelHandler(Runnable) is not useful for this method, since
          (ServerCallStreamObserver<EchoResponse>) responseObserver;
    public StreamObserver<EchoRequest> bidirectionalStreamingEcho(
 * cancellation are the client explicitly cancelling, the deadline expires, and I/O failures. The
        }
      return requestObserver;
 * thread-safe. The ServerCallStreamObserver cancellation callback is called like other
/**
        task.run(); // A cancellable operation
      // so the cancellation notification would be guaranteed to occur too late.
 * limitations under the License.
      // setOnCloseHandler() to be notified when the RPC completed without cancellation (as best as
      this.scheduler = scheduler;
import io.grpc.examples.echo.EchoGrpc;
          Runnable complete = () -> {
        }
import java.io.IOException;
import io.grpc.Grpc;

          e.printStackTrace(System.err);

    @Override
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  static class SlowEcho extends EchoGrpc.EchoImplBase {
        public void onNext(EchoRequest request) {
      // Let's start a multi-part operation. We can check cancellation periodically.

        public void onCompleted() {
        Context.current().removeListener(listener);
          };
        }

     * uses Context to be notified of RPC cancellation.
          // both called. If onCompleted() has been called, then just this method is called.
      for (int i = 0; i < 10; i++) {
    System.out.println("Server started, listening on " + port);
      class EchoObserver implements StreamObserver<EchoRequest> {
        // to disable the automatic propagation. For example,
        private final List<Future<?>> echos = new ArrayList<>();
import java.util.ArrayList;
     * cancellation.

 */
          }

      responseCallObserver.setOnCancelHandler(requestObserver::onCancel);
        StreamObserver<EchoResponse> responseObserver) {
      }
 *
 *
import io.grpc.stub.ServerCallStreamObserver;
        private static final int delayMs = 200;
import io.grpc.Context;
 * Licensed under the Apache License, Version 2.0 (the "License");
    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        Context.current().addListener(listener, MoreExecutors.directExecutor());

    @Override
    Server server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
/*
        @Override
