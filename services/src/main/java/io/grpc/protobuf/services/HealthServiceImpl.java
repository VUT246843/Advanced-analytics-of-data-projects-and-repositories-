}
  void removeWatcher(String service, StreamObserver<HealthCheckResponse> responseObserver) {
      if (serviceWatchers != null) {
import io.grpc.stub.StreamObserver;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          }
    if (status == null) {

 *

import java.util.HashMap;
      for (String service : statusMap.keySet()) {
    }
  private boolean terminal;
 * Unless required by applicable law or agreed to in writing, software
      ServingStatus prevStatus = statusMap.remove(service);
  }
        }
    synchronized (watchLock) {

  }
  @GuardedBy("watchLock")
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.annotations.VisibleForTesting;
          removeWatcher(service, responseObserver);
  private static HealthCheckResponse getResponseForWatch(@Nullable ServingStatus recordedStatus) {

    Context.current().addListener(
        watchers.get(service);
          watchers.get(service);
            removeWatcher(service, responseObserver);
  private static final Logger logger = Logger.getLogger(HealthServiceImpl.class.getName());
      }
    // Copy of what Go and C++ do.
  @GuardedBy("watchLock")
        logger.log(Level.WARNING, "Already terminating", new RuntimeException());


        ((ServerCallStreamObserver) responseObserver).setOnCancelHandler(() -> {
    synchronized (watchLock) {
        new CancellationListener() {
import javax.annotation.Nullable;
        if (serviceWatchers.isEmpty()) {
  @GuardedBy("watchLock")
  @Override
      responseObserver.onNext(response);

  @Override
  void clearStatus(String service) {
    synchronized (watchLock) {
  }
  private final Object watchLock = new Object();
import io.grpc.health.v1.HealthCheckResponse;
      IdentityHashMap<StreamObserver<HealthCheckResponse>, Boolean> serviceWatchers =
      if (terminal) {
              watchers.get(service);
    if (serviceWatchers != null) {
        return 0;
  // would rather not have the Guava collections dependency.
      if (prevStatus != null) {
  }
      ServingStatus status = statusMap.get(service);
      responseObserver.onCompleted();
        logger.log(Level.FINE, "Ignoring status clearing for {}", new Object[]{service});
    }
      }
import io.grpc.Status;
    }
      }
import java.util.IdentityHashMap;
package io.grpc.protobuf.services;
  // such Multimap would require extra lines and the end result is not significantly simpler, thus I
    }
        return;
        recordedStatus == null ? ServingStatus.SERVICE_UNKNOWN : recordedStatus).build();
  }
import com.google.errorprone.annotations.concurrent.GuardedBy;
import io.grpc.health.v1.HealthGrpc;
      if (terminal) {
      final StreamObserver<HealthCheckResponse> responseObserver) {
  private final HashMap<String, IdentityHashMap<StreamObserver<HealthCheckResponse>, Boolean>>
  // Indicates if future status changes should be ignored.
      terminal = true;
    final String service = request.getService();
    synchronized (watchLock) {
    }
/*
 *
          // Called when the client has closed the stream

  private void notifyWatchers(String service, @Nullable ServingStatus status) {
          watchers.remove(service);

      return serviceWatchers.size();
  // user-defined equals() doesn't confuse our book-keeping of the StreamObservers.  Constructing

      serviceWatchers.put(responseObserver, Boolean.TRUE);
    synchronized (watchLock) {
        notifyWatchers(service, null);
 * limitations under the License.
      }
      IdentityHashMap<StreamObserver<HealthCheckResponse>, Boolean> serviceWatchers =
      watchers = new HashMap<>();
    ServingStatus status = statusMap.get(request.getService());
 *
        setStatusInternal(service, ServingStatus.NOT_SERVING);
  public void watch(HealthCheckRequest request,
  private final Map<String, ServingStatus> statusMap = new ConcurrentHashMap<>();
    } else {

 * You may obtain a copy of the License at
    }
import io.grpc.health.v1.HealthCheckRequest;


import java.util.logging.Level;
import java.util.concurrent.ConcurrentHashMap;
    IdentityHashMap<StreamObserver<HealthCheckResponse>, Boolean> serviceWatchers =


    ServingStatus prevStatus = statusMap.put(service, status);

          @Override
import io.grpc.Context.CancellationListener;
        serviceWatchers.remove(responseObserver);
      notifyWatchers(service, status);
  void setStatus(String service, ServingStatus status) {
  // However, need use ConcurrentHashMap to allow concurrent reading by check().
final class HealthServiceImpl extends HealthGrpc.HealthImplBase {
      responseObserver.onError(new StatusException(
  // Technically a Multimap<String, StreamObserver<HealthCheckResponse>>.  The Boolean value is not
    return HealthCheckResponse.newBuilder().setStatus(
        return;
  HealthServiceImpl() {
  }
  int numWatchersForTest(String service) {
      }
      setStatusInternal(service, status);
import io.grpc.stub.ServerCallStreamObserver;
        responseObserver.onNext(response);
  public void check(HealthCheckRequest request,
      }
        },
    }
    HealthCheckResponse response = getResponseForWatch(status);

        serviceWatchers = new IdentityHashMap<>();
      if (terminal) {
      if (serviceWatchers == null) {
import io.grpc.health.v1.HealthCheckResponse.ServingStatus;
        logger.log(Level.FINE, "Ignoring status {} for {}", new Object[]{status, service});
    if (prevStatus != status) {
  // used.  The StreamObservers need to be kept in a identity-equality set, to make sure
 * Copyright 2016 The gRPC Authors

  void enterTerminalState() {
      responseObserver.onNext(getResponseForWatch(status));
        return;
import java.util.Map;
      }
        watchers.put(service, serviceWatchers);
import io.grpc.Context;
 * you may not use this file except in compliance with the License.
  }
 * See the License for the specific language governing permissions and
      StreamObserver<HealthCheckResponse> responseObserver) {
  @VisibleForTesting
      }
  // Due to the latency of rpc calls, synchronization of the map does not help with consistency.
      }
      HealthCheckResponse response = HealthCheckResponse.newBuilder().setStatus(status).build();
        });
      if (responseObserver instanceof ServerCallStreamObserver) {
import io.grpc.StatusException;
      }
    statusMap.put(HealthStatusManager.SERVICE_NAME_ALL_SERVICES, ServingStatus.SERVING);

  }
  }
      IdentityHashMap<StreamObserver<HealthCheckResponse>, Boolean> serviceWatchers =
  }
        MoreExecutors.directExecutor());
    }
  }
import java.util.logging.Logger;
    }
          public void cancelled(Context context) {
          watchers.get(service);
  @GuardedBy("watchLock")
          Status.NOT_FOUND.withDescription("unknown service " + request.getService())));
    synchronized (watchLock) {
      if (serviceWatchers == null) {
      for (StreamObserver<HealthCheckResponse> responseObserver : serviceWatchers.keySet()) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
  private void setStatusInternal(String service, ServingStatus status) {
