    public void shutdown(Status status) {
            @Override
    delegate.close();
      }
  }
        return delegate.newStream(method, headers, callOptions, tracers);
            }
import io.grpc.ChannelLogger;
        }
      super.shutdownNow(status);
  @Override
          // InternalMayRequireSpecificExecutor
 * limitations under the License.
  }
    private final String authority;
        super.shutdown(maybeShutdown);
      Status maybeShutdownNow;
            }

    @Override
  }

      }
      if (maybeShutdown != null) {
        if (pendingApplier.get() < 0) {
    private Status savedShutdownStatus;
    return delegate.getSupportedSocketAddressTypes();
      }
        MetadataApplierImpl applier = new MetadataApplierImpl(
      SocketAddress serverAddress, ClientTransportOptions options, ChannelLogger channelLogger) {
        if (pendingApplier.get() != 0) {
  @Override
        }
    @Override
        savedShutdownNowStatus = null;
      checkNotNull(status, "status");
        creds = channelCallCredentials;
        if (pendingApplier.decrementAndGet() == 0) {
    }
        if (pendingApplier.incrementAndGet() > 0) {

  public SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCreds) {
    return new CallCredentialsApplyingTransport(
          if (creds instanceof InternalMayRequireSpecificExecutor
          pendingApplier.addAndGet(Integer.MAX_VALUE);
      @Override
/*
            }
          creds.applyRequestMetadata(requestInfo, executor, applier);
        delegate.newClientTransport(serverAddress, options, channelLogger), options.getAuthority());
        } catch (Throwable t) {
      Executor appExecutor) {
          //
import io.grpc.SecurityLevel;
package io.grpc.internal;
import io.grpc.MethodDescriptor;
    return delegate.getScheduledExecutorService();
    }
 * You may obtain a copy of the License at
import java.util.Collection;
    CallCredentialsApplyingTransport(ConnectionClientTransport delegate, String authority) {
  CallCredentialsApplyingTransportFactory(
 * Unless required by applicable law or agreed to in writing, software
    // TODO(zivy): cancel pending applier here.
  @Override
import java.util.concurrent.Executor;
          };
  public ScheduledExecutorService getScheduledExecutorService() {
  }
  @Override
    };
  public ConnectionClientTransport newClientTransport(
      this.delegate = checkNotNull(delegate, "delegate");
          }
  public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
          return new FailingClientStream(shutdownStatus, tracers);
import static com.google.common.base.MoreObjects.firstNonNull;
import java.util.concurrent.atomic.AtomicInteger;
          return;
            public MethodDescriptor<?, ?> getMethodDescriptor() {
    @GuardedBy("this")
    @SuppressWarnings("deprecation")
 * distributed under the License is distributed on an "AS IS" BASIS,

  }
        if (pendingApplier.get() >= 0) {
    }
    // Negative value means transport active, non-negative value indicates shutdown invoked.
      ClientTransportFactory delegate, CallCredentials channelCallCredentials,
        maybeShutdown = savedShutdownStatus;
import io.grpc.CallCredentials.RequestInfo;
            executor = callOptions.getExecutor();
                  SecurityLevel.NONE);
  private final CallCredentials channelCallCredentials;
              return callOptions;
    this.delegate = checkNotNull(delegate, "delegate");

          maybeShutdown();
                  delegate.getAttributes().get(GrpcAttributes.ATTR_SECURITY_LEVEL),
        savedShutdownStatus = null;
      }

        ClientStreamTracer[] tracers) {

        if (pendingApplier.get() != 0) {
import io.grpc.internal.MetadataApplierImpl.MetadataApplierListener;
              return firstNonNull(callOptions.getAuthority(), authority);
          applier.fail(Status.UNAUTHENTICATED
import io.grpc.ChannelCredentials;
      CallCredentials creds = callOptions.getCredentials();
import io.grpc.Attributes;
      synchronized (this) {
      }
          // Hack to allow appengine to work when using AppEngineCredentials (b/244209681)
          return;
      if (creds != null) {
          savedShutdownNowStatus = status;
import java.util.concurrent.ScheduledExecutorService;
        }
              return firstNonNull(
    private volatile Status shutdownStatus;

          shutdownStatus = status;

import io.grpc.CallCredentials;
          return;
        try {
            }
            @Override
      super.shutdown(status);

    this.appExecutor = checkNotNull(appExecutor, "appExecutor");
      }
    @GuardedBy("this")
  public void close() {
    throw new UnsupportedOperationException();
        RequestInfo requestInfo = new RequestInfo() {
 * you may not use this file except in compliance with the License.
          Executor executor;
              && callOptions.getExecutor() != null) {
 *
            executor = appExecutor;
import static com.google.common.base.Preconditions.checkNotNull;

      checkNotNull(status, "status");
 *
      } else if (channelCallCredentials != null) {
import io.grpc.InternalMayRequireSpecificExecutor;
      }
    }
    private Status savedShutdownNowStatus;
}
          return;
  private final ClientTransportFactory delegate;
      }
 *
      public void onComplete() {
    public void shutdownNow(Status status) {
          // Ideally would always use appExecutor and we could eliminate the interface
      return delegate;
      synchronized (this) {
    public ClientStream newStream(
        final MethodDescriptor<?, ?> method, Metadata headers, final CallOptions callOptions,
    protected ConnectionClientTransport delegate() {
    private void maybeShutdown() {
        }

        }
import io.grpc.CallOptions;
        }
          } else {
              .withCause(t));
        creds = new CompositeCallCredentials(channelCallCredentials, creds);
    @Override

            public CallOptions getCallOptions() {
      if (maybeShutdownNow != null) {
    private final MetadataApplierListener applierListener = new MetadataApplierListener() {
              return delegate.getAttributes();
    private final ConnectionClientTransport delegate;
        return applier.returnStream();
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
      this.authority = checkNotNull(authority, "authority");
            public String getAuthority() {

            delegate, method, headers, callOptions, applierListener, tracers);
        } else if (savedShutdownNowStatus != null) {

          pendingApplier.addAndGet(Integer.MAX_VALUE);
          applierListener.onComplete();
          return new FailingClientStream(shutdownStatus, tracers);
          savedShutdownStatus = status;
      synchronized (this) {
    @Override
          // TODO(zivy): propagate shutdownNow to the delegate immediately.

  }

 * Copyright 2016,2022 The gRPC Authors
 * See the License for the specific language governing permissions and
  }
    this.channelCallCredentials = channelCallCredentials;


import io.grpc.Status;
            public Attributes getTransportAttrs() {
  private class CallCredentialsApplyingTransport extends ForwardingConnectionClientTransport {
        }
    }
            @Override
              return method;
            @Override
            public SecurityLevel getSecurityLevel() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        }
            }
              .withDescription("Credentials should use fail() instead of throwing exceptions")
        super.shutdownNow(maybeShutdownNow);

    private final AtomicInteger pendingApplier = new AtomicInteger(Integer.MIN_VALUE + 1);
      } else {
          shutdownStatus = status;
  @Override
              && ((InternalMayRequireSpecificExecutor)creds).isSpecificExecutorRequired()
          // since processing must happen on a specific thread.
          return;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import io.grpc.ClientStreamTracer;
        if (pendingApplier.get() < 0) {
    }
            @Override
        maybeShutdownNow = savedShutdownNowStatus;
        if (pendingApplier.get() != 0) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.CompositeCallCredentials;
      if (creds == null) {
  private final Executor appExecutor;
final class CallCredentialsApplyingTransportFactory implements ClientTransportFactory {
        }
import java.net.SocketAddress;
import io.grpc.Metadata;
        } else {

      Status maybeShutdown;
