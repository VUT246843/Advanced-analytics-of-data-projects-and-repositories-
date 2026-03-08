          }

    put(to, "csm.remote_workload_canonical_service", remote.get(EXCHANGE_CANONICAL_SERVICE));
import io.opentelemetry.api.common.Attributes;
    // Can't inject env variables as ResourceConfiguration requires the large ConfigProperties API
          options.getOption(ClusterImplLoadBalancerProvider.FILTER_METADATA_CONSUMER);
  @Override

  private static final String EXCHANGE_NAMESPACE_NAME = "namespace_name";
      @Override
 * Copyright 2024 The gRPC Authors
    put(to, "csm.remote_workload_type", typeValue);
      put(struct, EXCHANGE_LOCATION,      location);
      AttributeKey.stringKey("k8s.cluster.name");
    private final Metadata.BinaryMarshaller<T> delegate;
      @Override
    class ClientStreamState implements ClientStreamPlugin {
      if (location == null) {
    public T parseAsciiString(String serialized) {
        .put("csm.workload_canonical_service", nullIsUnknown(canonicalService))
        && (authority == null || "traffic-director-global.xds.googleapis.com".equals(authority));
 */
  }
import io.opentelemetry.api.common.AttributesBuilder;

  private static final AttributeKey<String> CLOUD_PLATFORM =
  private static final String EXCHANGE_LOCATION = "location";
      return options.withOption(
  private static final AttributeKey<String> CLOUD_AVAILABILITY_ZONE =
}
 * and remote details to metrics.
            super.sendHeaders(headers);
 * you may not use this file except in compliance with the License.

    }
    value = nullIsUnknown(value);
  MetadataExchanger(Attributes platformAttributes, Lookup env) {
      receivedExchange = exchange;

    }

    this(
import com.google.protobuf.Value;
    String type = fromValue(typeValue);
  private static final Metadata.Key<Struct> RECV_KEY =
    return value == null ? "unknown" : value;
      public void addLabels(AttributesBuilder to) {
import io.grpc.ServerInterceptor;

      if (location == null) {

  }
    struct.putFields(key, Value.newBuilder().setStringValue(value).build());
      return BaseEncoding.base64().encode(delegate.toBytes(value));
  public MetadataExchanger() {
    private volatile Value serviceNamespace;
import io.grpc.protobuf.ProtoUtils;
    ServerStreamState(Struct exchange) {


          ProtoUtils.metadataMarshaller(Struct.getDefaultInstance())));
      public void inboundHeaders(Metadata headers) {
    private volatile Value serviceName;
        return next.startCall(call, headers);
          @Override
      AttributeKey.stringKey("cloud.availability_zone");
  private static final AttributeKey<String> K8S_CLUSTER_NAME =

    return builder.build();
      serviceName = struct.getFieldsMap().get("service_name");
    } catch (Exception ex) {
        put(to, "csm.service_name",           serviceName);

    }
  }
    }
    if (value == null) {
      serviceNamespace = struct.getFieldsMap().get("service_namespace");
        MetadataExchanger.this.addLabels(to, exchange);

  }
  }
    } else if (TYPE_GCE.equals(type)) {
    @Override
import io.grpc.Metadata;
      Consumer<Map<String, Struct>> existingConsumer =
      }
  public ServerStreamPlugin newServerStreamPlugin(Metadata inboundMetadata) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        location = platformAttributes.get(CLOUD_REGION);
final class MetadataExchanger implements InternalOpenTelemetryPlugin {
  @Override

  private static final Metadata.Key<String> SEND_KEY =
/*
          return; // Received headers
  private static final String EXCHANGE_TYPE = "type";
  }
      } else {
  final class ServerStreamState implements ServerStreamPlugin {
    @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Override
    @Override
    String authority = uri.getAuthority();
            headers.put(SEND_KEY, localMetadata);
  }
    public ClientStreamPlugin newClientStreamPlugin() {

 * OpenTelemetryPlugin implementing metadata-based workload property exchange for both client and
 * Licensed under the Apache License, Version 2.0 (the "License");

      put(to, "csm.remote_workload_project_id",     remote.get(EXCHANGE_PROJECT_ID));
          public void sendHeaders(Metadata headers) {
  private static final String TYPE_GKE = "gcp_kubernetes_engine";
    URI uri;


  }
 * limitations under the License.
  }
  private static String nullIsUnknown(String value) {
    @Override
    return "xds".equals(uri.getScheme())

            super.close(status, trailers);
        setExchange(headers);
              trailers.put(SEND_KEY, localMetadata);
    }


          private boolean headersSent;
  public ClientCallPlugin newClientCallPlugin() {
    return new ServerStreamState(inboundMetadata.get(RECV_KEY));

  }
  private static String fromValue(Value value) {
      put(struct, EXCHANGE_NAMESPACE_NAME, platformAttributes.get(K8S_NAMESPACE_NAME));
import io.grpc.xds.ClusterImplLoadBalancerProvider;
    @Override
    @Override
  }
        if (received == null) {
      put(struct, EXCHANGE_PROJECT_ID,    platformAttributes.get(CLOUD_ACCOUNT_ID));
        addOtelResourceAttributes(new GCPResourceProvider().getAttributes()),
    }
import io.grpc.ServerCall;
    return value.getStringValue();
        }

        Struct exchange = receivedExchange;
    Attributes envAttributes = ResourceConfiguration
import java.util.Map;


    }
        } else {
      put(struct, EXCHANGE_CLUSTER_NAME,   platformAttributes.get(K8S_CLUSTER_NAME));
  private final String localMetadata;
/**
      Metadata.Key.of("x-envoy-peer-metadata", Metadata.ASCII_STRING_MARSHALLER);
  private final Attributes localAttributes;

      put(to, "csm.remote_workload_cluster_name",   remote.get(EXCHANGE_CLUSTER_NAME));
import java.net.URI;
      MetadataExchanger.this.addLabels(to, receivedExchange);
      }
        struct = Struct.getDefaultInstance();
    put(struct, EXCHANGE_TYPE, type);
    String type = platformAttributes.get(CLOUD_PLATFORM);
  private static final String EXCHANGE_PROJECT_ID = "project_id";
    put(struct, EXCHANGE_CANONICAL_SERVICE, canonicalService);
          receivedExchange = received;

            existingConsumer.accept(clusterMetadata);
      public void inboundTrailers(Metadata trailers) {
      @Override
        put(to, "csm.service_namespace_name", serviceNamespace);
      put(to, "csm.remote_workload_namespace_name", remote.get(EXCHANGE_NAMESPACE_NAME));
  interface Supplier<T> {



        }
import io.grpc.ServerCallHandler;
  private void addLabels(AttributesBuilder to, Struct struct) {
    }
import io.grpc.CallOptions;
 * You may obtain a copy of the License at
    T get() throws Exception;
      String location = platformAttributes.get(CLOUD_AVAILABILITY_ZONE);
      put(struct, EXCHANGE_WORKLOAD_NAME,  env.get("CSM_WORKLOAD_NAME"));

    try {
import com.google.common.base.Preconditions;
      put(to, "csm.remote_workload_name",           remote.get(EXCHANGE_WORKLOAD_NAME));
      return false;
  public boolean enablePluginForChannel(String target) {
 * server. Is responsible for determining the metadata, communicating the metadata, and adding local
        setExchange(trailers);
        exchange = Struct.getDefaultInstance();
            headersSent = true;

      return new ClientStreamState();
    }
  private static Attributes addOtelResourceAttributes(Attributes platformAttributes) {
        if (receivedExchange != null) {
  final class ClientCallState implements ClientCallPlugin {
  private static final AttributeKey<String> K8S_NAMESPACE_NAME =
import io.opentelemetry.contrib.gcp.resource.GCPResourceProvider;
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
          }
      put(to, "csm.remote_workload_name",           remote.get(EXCHANGE_WORKLOAD_NAME));
      return delegate.parseBytes(BaseEncoding.base64().decode(serialized));
    private final Struct receivedExchange;
    Struct.Builder struct = Struct.newBuilder();
        .put("csm.mesh_id", nullIsUnknown(env.get("CSM_MESH_ID")))
      toMetadata.put(SEND_KEY, localMetadata);
    }
      AttributeKey.stringKey("k8s.namespace.name");
            if (!headersSent) {
import com.google.common.io.BaseEncoding;

 * See the License for the specific language governing permissions and
    public void addMetadata(Metadata toMetadata) {
import io.grpc.Status;
    }
        ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        Struct received = metadata.get(RECV_KEY);
      Metadata.Key.of("x-envoy-peer-metadata", new BinaryToAsciiMarshaller<>(
    // to inject our own values and a default implementation isn't provided. So this reads directly
  private static final AttributeKey<String> CLOUD_ACCOUNT_ID =

      return null;
    if (TYPE_GKE.equals(type)) {

        return next.startCall(new SimpleForwardingServerCall<ReqT, RespT>(call) {
      if (struct == null) {
    if (TYPE_GKE.equals(type)) {
  private static final AttributeKey<String> CLOUD_REGION =
  private static void put(Struct.Builder struct, String key, String value) {
          ClusterImplLoadBalancerProvider.FILTER_METADATA_CONSUMER,
      put(struct, EXCHANGE_WORKLOAD_NAME, env.get("CSM_WORKLOAD_NAME"));
    AttributesBuilder builder = platformAttributes.toBuilder();

    public void addLabels(AttributesBuilder to) {
      uri = new URI(target);
      AttributeKey.stringKey("cloud.account.id");
        System::getenv);
            metadataConsumer(clusterMetadata);
import com.google.protobuf.Struct;
  }
    public String toAsciiString(T value) {
    attributes.put(key, nullIsUnknown(fromValue(value)));
      Struct struct = clusterMetadata.get("com.google.csm.telemetry_labels");
        .build();
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;

  }
        .getAttributes();
  final class ServerCallInterceptor implements ServerInterceptor {
        .createEnvironmentResource()

    }
      put(struct, EXCHANGE_PROJECT_ID,     platformAttributes.get(CLOUD_ACCOUNT_ID));
        if (exchange == null) {
          });
  static final class BinaryToAsciiMarshaller<T> implements Metadata.AsciiMarshaller<T> {
  private static final String EXCHANGE_WORKLOAD_NAME = "workload_name";
    } else if (TYPE_GCE.equals(type)) {
      }
    }
        }
    String get(String name);
    serverBuilder.intercept(new ServerCallInterceptor());
 *
import io.grpc.ServerBuilder;
    to.putAll(localAttributes);
 * Unless required by applicable law or agreed to in writing, software
    Value typeValue = remote.get(EXCHANGE_TYPE);
      put(to, "csm.remote_workload_location",       remote.get(EXCHANGE_LOCATION));
package io.grpc.gcp.csm.observability;
  private static void put(AttributesBuilder attributes, String key, Value value) {
    private void metadataConsumer(Map<String, Struct> clusterMetadata) {
 *
  }
            }
      if (!headers.containsKey(RECV_KEY)) {

    }
    Map<String, Value> remote = struct.getFieldsMap();
      return null;
    return new ClientCallState();
import io.opentelemetry.api.common.AttributeKey;
      put(to, "csm.remote_workload_project_id",     remote.get(EXCHANGE_PROJECT_ID));
      }
          @Override
  }
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
      private Struct receivedExchange;
    }
      }
          receivedExchange = Struct.getDefaultInstance();

import io.grpc.opentelemetry.InternalOpenTelemetryPlugin;
  private static final String EXCHANGE_CLUSTER_NAME = "cluster_name";
      AttributeKey.stringKey("cloud.region");
import java.util.function.Consumer;
      }
 */
      AttributeKey.stringKey("cloud.platform");
      }

      }
  }
      put(struct, EXCHANGE_LOCATION,       location);
    }
          (Map<String, Struct> clusterMetadata) -> {

    localAttributes = Attributes.builder()
  private static final String TYPE_GCE = "gcp_compute_engine";
      this.delegate = Preconditions.checkNotNull(delegate, "delegate");
          public void close(Status status, Metadata trailers) {
    if (value.getKindCase() != Value.KindCase.STRING_VALUE) {
 *

        location = platformAttributes.get(CLOUD_REGION);
  }
        }, headers);
      private void setExchange(Metadata metadata) {
  @Override
  interface Lookup {
    builder.putAll(envAttributes);
    // from System.getenv().
    localMetadata = BaseEncoding.base64().encode(struct.build().toByteArray());
      if (exchange == null) {
    public BinaryToAsciiMarshaller(Metadata.BinaryMarshaller<T> delegate) {
      String location = platformAttributes.get(CLOUD_AVAILABILITY_ZONE);
      put(to, "csm.remote_workload_location",       remote.get(EXCHANGE_LOCATION));
  public void configureServerBuilder(ServerBuilder<?> serverBuilder) {
      }
import io.opentelemetry.sdk.autoconfigure.ResourceConfiguration;
    String canonicalService = env.get("CSM_CANONICAL_SERVICE_NAME");
  private static final String EXCHANGE_CANONICAL_SERVICE = "canonical_service";
    public CallOptions filterCallOptions(CallOptions options) {
          exchange = Struct.getDefaultInstance();
