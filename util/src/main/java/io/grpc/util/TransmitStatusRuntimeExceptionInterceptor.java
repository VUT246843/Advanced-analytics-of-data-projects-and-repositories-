        throw new RuntimeException(ERROR_MSG, e);
          SerializingServerCall.super.setMessageCompression(enabled);
      }
 * if all clients are trusted.
 * Licensed under the Apache License, Version 2.0 (the "License");
        try {

import java.util.concurrent.ExecutionException;
    }
        Metadata metadata = t.getTrailers();
    @Override
      super(delegate);
          closeWithException(e);
        throw new RuntimeException(ERROR_MSG, e);
      serializingExecutor.execute(new Runnable() {
        try {
      }
import io.grpc.ForwardingServerCallListener;

    public void setCompression(final String compressor) {
      }
          SerializingServerCall.super.sendHeaders(headers);
      serializingExecutor.execute(new Runnable() {
        }

   * A {@link ServerCall} that wraps around a non thread safe delegate and provides thread safe
        @Override
        }
          closeWithException(e);
      }
/**
      public void onReady() {
    @Override
        public void run() {
      } catch (ExecutionException e) {
 * Copyright 2017 The gRPC Authors
  }
        @Override
/*
      });
            SerializingServerCall.super.close(status, trailers);
        }
        try {
      public void onComplete() {
        } catch (StatusRuntimeException e) {
        @Override
        serverCall.close(t.getStatus(), metadata);
        return retVal.get();
    SerializingServerCall(ServerCall<ReqT, RespT> delegate) {
    private boolean closeCalled = false;
    public void setOnReadyThreshold(final int numBytes) {
    @Override
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
          metadata = new Metadata();
        }
        }
   * access by serializing everything on an executor.
    }
        @Override
        throw new RuntimeException(ERROR_MSG, e);
          SerializingServerCall.super.setCompression(compressor);
        @Override
    }
        }
        return retVal.get();
        @Override
      } catch (InterruptedException e) {
 *
 *
    public void setMessageCompression(final boolean enabled) {
    @Override
    final ServerCall<ReqT, RespT> serverCall = new SerializingServerCall<>(call);
        }
          if (!closeCalled) {
        } catch (StatusRuntimeException e) {
        }
    @Override
      serializingExecutor.execute(new Runnable() {
      }
    @Override
 * You may obtain a copy of the License at
          super.onReady();
    @Nullable
        new SerializingExecutor(MoreExecutors.directExecutor());
      serializingExecutor.execute(new Runnable() {
      final SettableFuture<Attributes> retVal = SettableFuture.create();
          }
      @Override

      } catch (InterruptedException e) {
      serializingExecutor.execute(new Runnable() {
    public void sendHeaders(final Metadata headers) {
      final SettableFuture<Boolean> retVal = SettableFuture.create();
        } catch (StatusRuntimeException e) {
      }
      });
        @Override
 * to the client.

        } catch (StatusRuntimeException e) {

    }
 * state information, and generally should not be sent to clients. Only install this interceptor
          closeWithException(e);
  @Override
      }
      @Override
    public void sendMessage(final RespT message) {

 * limitations under the License.
          closeWithException(e);
}
import io.grpc.ServerCall;
      });
      try {
    @Override
import io.grpc.ServerInterceptor;
        @Override
        throw new RuntimeException(ERROR_MSG, e);
 * <p>Without this interceptor, gRPC will strip all details and close the {@link ServerCall} with
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2189")
import com.google.common.util.concurrent.SettableFuture;
      } catch (ExecutionException e) {
        }
  }
        public void run() {
      public void onCancel() {
      @Override
import io.grpc.ExperimentalApi;
    }
    ServerCall.Listener<ReqT> listener = next.startCall(serverCall, headers);
    @Override
      });
        try {
    @Override

 *
        public void run() {

 *
 *
  /**
    }
 * See the License for the specific language governing permissions and
        }
import io.grpc.ServerCallHandler;
        public void run() {
        }
      } catch (InterruptedException e) {
      @Override
 * a generic {@link Status#UNKNOWN} code.
      serializingExecutor.execute(new Runnable() {
    private final SerializingExecutor serializingExecutor =
      });
import io.grpc.Status;

  private TransmitStatusRuntimeExceptionInterceptor() {
public final class TransmitStatusRuntimeExceptionInterceptor implements ServerInterceptor {
        }
  private static class SerializingServerCall<ReqT, RespT> extends
 */
      public void onHalfClose() {
      } catch (InterruptedException e) {

        return retVal.get();
          retVal.set(SerializingServerCall.super.getAuthority());
    };
        }
      final SettableFuture<Boolean> retVal = SettableFuture.create();
    @Override
          super.onCancel();
        @Override
          super.onHalfClose();
        throw new RuntimeException(ERROR_MSG, e);
        public void run() {
    public String getAuthority() {
    }
 * you may not use this file except in compliance with the License.
      try {
      });
import io.grpc.internal.SerializingExecutor;
      ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    }
          SerializingServerCall.super.sendMessage(message);
    }
      }
        public void run() {
        public void run() {
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
      ForwardingServerCall.SimpleForwardingServerCall<ReqT, RespT> {
    public void close(final Status status, final Metadata trailers) {
import io.grpc.Metadata;
      serializingExecutor.execute(new Runnable() {
      public void onMessage(ReqT message) {
  }
          retVal.set(SerializingServerCall.super.isCancelled());
      serializingExecutor.execute(new Runnable() {
      } catch (ExecutionException e) {
    }
 * A class that intercepts uncaught exceptions of type {@link StatusRuntimeException} and handles


          retVal.set(SerializingServerCall.super.isReady());
      }
      final SettableFuture<String> retVal = SettableFuture.create();

import io.grpc.ForwardingServerCall;
   */
 *     http://www.apache.org/licenses/LICENSE-2.0
          SerializingServerCall.super.setOnReadyThreshold(numBytes);

    public void request(final int numMessages) {

      serializingExecutor.execute(new Runnable() {
          retVal.set(SerializingServerCall.super.getAttributes());
 * distributed under the License is distributed on an "AS IS" BASIS,
        public void run() {
    public boolean isCancelled() {
            closeCalled = true;
        public void run() {
 */
    }
        }
          SerializingServerCall.super.request(numMessages);
          super.onMessage(message);
import io.grpc.StatusRuntimeException;
  }
        public void run() {
    return new TransmitStatusRuntimeExceptionInterceptor();
          closeWithException(e);
        throw new RuntimeException(ERROR_MSG, e);
        @Override
      } catch (ExecutionException e) {

          super.onComplete();

        }
import javax.annotation.Nullable;

 * Unless required by applicable law or agreed to in writing, software
      try {
        }
      });
    }

      serializingExecutor.execute(new Runnable() {
    @Override
      });
  public static ServerInterceptor instance() {
      try {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


      });
        @Override

      @Override
      serializingExecutor.execute(new Runnable() {
    public Attributes getAttributes() {
package io.grpc.util;
        return retVal.get();
      private void closeWithException(StatusRuntimeException t) {
        try {
    private static final String ERROR_MSG = "Encountered error during serialized access";
 * them by closing the {@link ServerCall}, and transmitting the exception's status and metadata
import io.grpc.Attributes;
import com.google.common.util.concurrent.MoreExecutors;
      });
        public void run() {
        }
        if (metadata == null) {
    public boolean isReady() {
    return new ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT>(listener) {
      });
        throw new RuntimeException(ERROR_MSG, e);
        } catch (StatusRuntimeException e) {
 * <p>Security warning: the {@link Status} and {@link Metadata} may contain sensitive server-side
        throw new RuntimeException(ERROR_MSG, e);

      }
