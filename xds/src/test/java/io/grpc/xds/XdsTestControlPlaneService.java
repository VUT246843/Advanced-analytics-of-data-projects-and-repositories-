  }

    return responseBuilder.build();
          && xdsResources.get(resourceType).containsKey(resourceName)) {
 *
 * xds config set.
            subscribers.get(resourceType).put(responseObserver, requestedResourceNames);

  );
    for (String type : subscribers.keySet()) {
      }
 * Version stores the latest version number per each resource type. It is simply bumped up on each
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
                  value.getResourceNamesList());
              entry.getValue());
  private ImmutableMap<String, Map<StreamObserver<DiscoveryResponse>, Set<String>>> subscribers
            DiscoveryResponse response = generateResponse(resourceType,
  private final ImmutableMap<String, Map<StreamObserver<DiscoveryResponse>, AtomicInteger>>
        syncContext.execute(new Runnable() {
  private final Map<String, HashMap<String, Message>> xdsResources = new HashMap<>();
          }
    return (hashMap != null) ? ImmutableMap.copyOf(hashMap) : ImmutableMap.of();
/*
      "type.googleapis.com/envoy.config.cluster.v3.Cluster";
    HashMap<String, Message> hashMap = xdsResources.get(type);
      "type.googleapis.com/envoy.config.endpoint.v3.ClusterLoadAssignment";
  static final String ADS_TYPE_URL_EDS =
 * 1) Original: an initial xDS request.
            }
  // type when any of them change.
    DiscoveryResponse.Builder responseBuilder = DiscoveryResponse.newBuilder()
            String resourceType = value.getTypeUrl();

                && !String.valueOf(xdsNonces.get(resourceType).get(responseObserver))
  static final String ADS_TYPE_URL_RDS =

        .setVersionInfo(version)
  // treat all the resource types as state-of-the-world, send back all resources of a particular
* A bidi-stream service that acts as a local xDS Control Plane.
      ADS_TYPE_URL_LDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, AtomicInteger>(),

            responseObserver.onNext(response);

    final class AdsStreamObserver implements StreamObserver<DiscoveryRequest> {
 * <p>The service maintains lookup tables:
          xdsNonces.get(type).remove(responseObserver);
        String newVersionInfo = String.valueOf(xdsVersions.get(type).getAndIncrement());
                .equals(value.getResponseNonce())) {
              logger.log(Level.FINEST, "control plane received ack for resource: {0}",
      = ImmutableMap.of(
  static final String ADS_TYPE_URL_LDS =
 * <p>xDS protocol requires version/nonce to avoid various race conditions. In this impl:
            if (subscribers.get(resourceType).containsKey(responseObserver)
                                             Set<String> resourceNames) {
      final StreamObserver<DiscoveryResponse> responseObserver) {
        }
      public void onNext(final DiscoveryRequest value) {
                    .equals(requestedResourceNames)) {
      });
import com.google.protobuf.Message;
        for (String type : subscribers.keySet()) {
    return new AdsStreamObserver();
 *



  public <T extends Message> void setXdsConfig(final String type, final Map<String, T> resources) {

  static final String ADS_TYPE_URL_CDS =
      ADS_TYPE_URL_CDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, Set<String>>(),
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse;
  //must run in syncContext
 * limitations under the License.
  );
import io.grpc.SynchronizationContext;
      ADS_TYPE_URL_CDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, AtomicInteger>(),
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
        responseBuilder.addResources(Any.pack(xdsResources.get(resourceType).get(resourceName),
        logger.log(Level.FINE, "Control plane error: {0} ", t);
            subscribers.get(type).entrySet()) {
      "type.googleapis.com/envoy.config.listener.v3.Listener";
import java.util.logging.Logger;
 * 3) ACK an xDS response.
      @Override
      @Override
    Map<String, Integer> subscriberCounts = new HashMap<>();
                  new Object[]{value.getResourceNamesList(), value.getErrorDetail()});
import io.grpc.stub.StreamObserver;
              return;
  }
    AggregatedDiscoveryServiceGrpc.AggregatedDiscoveryServiceImplBase {
      public void run() {
  private final SynchronizationContext syncContext = new SynchronizationContext(

        xdsResources.put(type, copyResources);
 */
        for (Map.Entry<StreamObserver<DiscoveryResponse>, Set<String>> entry :
              return;
  }
  ImmutableMap<String, Message> getCurrentConfig(String type) {
      ADS_TYPE_URL_EDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, AtomicInteger>()
import java.util.HashSet;
 * distributed under the License is distributed on an "AS IS" BASIS,
        @Override
            if (!value.getResponseNonce().isEmpty() && xdsNonces.containsKey(resourceType)
  @Override
            resourceType));

  }
  private DiscoveryResponse generateResponse(String resourceType, String version, String nonce,
        .setNonce(nonce);

import io.envoyproxy.envoy.service.discovery.v3.AggregatedDiscoveryServiceGrpc;
      ADS_TYPE_URL_EDS, new AtomicInteger(1)
      subscriberCounts.put(type, subscribers.get(type).size());
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest;

      }
              String.valueOf(xdsNonces.get(type).get(entry.getKey()).incrementAndGet()),

    }
 * Resources table: store the resources in raw proto message.
            }

 * share the same proto message type but may at different resources update phases:
              xdsNonces.get(resourceType).put(responseObserver, new AtomicInteger(0));
              return;

  public Map<String, Integer> getSubscriberCounts() {
  private static final Logger logger = Logger.getLogger(XdsTestControlPlaneService.class.getName());
 *
          public void run() {
          DiscoveryResponse response = generateResponse(type, newVersionInfo,
            }
 */
          @Override
            if (!xdsNonces.get(resourceType).containsKey(responseObserver)) {
      ADS_TYPE_URL_EDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, Set<String>>());
      ADS_TYPE_URL_LDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, Set<String>>(),
    }
  }
 *
      public void onCompleted() {
    syncContext.execute(new Runnable() {
          subscribers.get(type).remove(responseObserver);
                && subscribers.get(resourceType).get(responseObserver)
/**
      }
            logger.log(Level.FINEST, "control plane received request {0}", value);
        });
 * names set.
}

 *

    }
import com.google.protobuf.Any;
      ADS_TYPE_URL_RDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, AtomicInteger>(),
      "type.googleapis.com/envoy.config.route.v3.RouteConfiguration";
                requestedResourceNames);
            if (value.hasErrorDetail()) {
import java.util.logging.Level;
        public void uncaughtException(Thread t, Throwable e) {
      new Thread.UncaughtExceptionHandler() {
import java.util.Set;
 * It accepts xDS config injection through a method call {@link #setXdsConfig}. Handling AdsStream
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
      ADS_TYPE_URL_RDS, new ConcurrentHashMap<StreamObserver<DiscoveryResponse>, Set<String>>(),
      @Override
 * 2) NACK an xDS response.
  public StreamObserver<DiscoveryRequest> streamAggregatedResources(
        responseObserver.onCompleted();
        }
import com.google.common.collect.ImmutableMap;
 * Nonce stores the nonce number for each resource type and for each client. Incoming xDS requests
    logger.log(Level.FINE, "setting config {0} {1}", new Object[]{type, resources});
        }
              logger.log(Level.FINE, "control plane received nack resource {0}, error {1}",

            Set<String> requestedResourceNames = new HashSet<>(value.getResourceNamesList());
      xdsNonces = ImmutableMap.of(
        onCompleted();

      @Override
  private final ImmutableMap<String, AtomicInteger> xdsVersions = ImmutableMap.of(
import java.util.Map;
                String.valueOf(xdsVersions.get(resourceType)),
      ADS_TYPE_URL_RDS, new AtomicInteger(1),
            }
 * Copyright 2021 The gRPC Authors
      if (xdsResources.containsKey(resourceType)
    });
 * Subscriber table: map from each resource type, to a map from each client to subscribed resource
      ADS_TYPE_URL_LDS, new AtomicInteger(1),
package io.grpc.xds;
          throw new AssertionError(e);
import java.util.concurrent.ConcurrentHashMap;
              logger.log(Level.FINE, "Resource nonce does not match, ignore.");
                String.valueOf(xdsNonces.get(resourceType).get(responseObserver).addAndGet(1)),
        HashMap<String, Message> copyResources =  new HashMap<>(resources);
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
          entry.getKey().onNext(response);
import java.util.concurrent.atomic.AtomicInteger;
 * The service is capable of distinguish these cases when handling the request.
      ADS_TYPE_URL_CDS, new AtomicInteger(1),

 * response or updating xds config are run in syncContext.
    for (String resourceName: resourceNames) {
    return subscriberCounts;
        .setTypeUrl(resourceType)
final class XdsTestControlPlaneService extends
      public void onError(Throwable t) {
import java.util.HashMap;
