      @CanIgnoreReturnValue

      for (Object obj : list) {

      @Nullable
import com.google.protobuf.ListValue;
      this.userAgentName = checkNotNull(userAgentName, "userAgentName");
   * See corresponding Envoy proto message {@link io.envoyproxy.envoy.config.core.v3.Node}.
    } else if (rawObject instanceof Boolean) {
      return Objects
      return listeningAddresses;
      this.id = checkNotNull(id, "id");
  // Prevent instantiation.
 * you may not use this file except in compliance with the License.
      @CanIgnoreReturnValue
      valueBuilder.setStringValue((String) rawObject);
    private final String id;
        return this;
        @Nullable String userAgentVersion, List<String> clientFeatures) {
    public int hashCode() {
        listBuilder.addValues(convertToValue(obj));
    }
      Builder builder = new Builder();
 * method is defined to convert an instance to Envoy proto message.
  }
      valueBuilder.setListValue(listBuilder);
          && Objects.equals(clientFeatures, node.clientFeatures);
  public static final class Node {
      return Objects.hash(address, port);
      Address address1 = (Address) o;
      return port == address1.port && Objects.equals(address, address1.address);
    public io.envoyproxy.envoy.config.core.v3.Node toEnvoyProtoNode() {

    if (rawObject == null) {
          .add("buildVersion", buildVersion)
public final class EnvoyProtoData {
/**
          io.envoyproxy.envoy.config.core.v3.Node.newBuilder();
    @SuppressWarnings("deprecation")

    }
        return new Node(
      if (this == o) {
        }
      builder.userAgentName = userAgentName;

    public static final class Builder {
          .add("listeningAddresses", listeningAddresses)
  }
  private static Value convertToValue(Object rawObject) {
          .add("id", id)
    public String toString() {
      builder.setId(id);
        return this;

            userAgentVersion, clientFeatures);
import com.google.errorprone.annotations.CanIgnoreReturnValue;
      }
      private final List<Address> listeningAddresses = new ArrayList<>();
    }
      this.buildVersion = checkNotNull(buildVersion, "buildVersion");
  static final class Address {
 * <p>Data conversion should follow the invariant: converted data is guaranteed to be valid for
      private Map<String, ?> metadata;
 */
      @CanIgnoreReturnValue
    @Override
      public Builder setUserAgentName(String userAgentName) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      public Builder setId(String id) {
   * <p>The given {@code rawObject} must be a valid JSON value in Java representation, which is
    public boolean equals(Object o) {
   *
      }
      return locality;
                .setSubZone(locality.subZone()));
      builder.setUserAgentName(userAgentName);
            id, cluster, metadata, locality, listeningAddresses, buildVersion, userAgentName,
 */
 * should be instantiated.
      }
                .setRegion(locality.region())
import java.util.ArrayList;
      }
      this.userAgentVersion = userAgentVersion;
   */

    @Nullable
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
    public static Builder newBuilder() {
      if (locality != null) {

          structBuilder.putFields(entry.getKey(), convertToValue(entry.getValue()));
      private String userAgentVersion;
        builder.setUserAgentVersion(userAgentVersion);

 *
    public Builder toBuilder() {
import com.google.protobuf.Struct;
        this.userAgentVersion = checkNotNull(userAgentVersion, "userAgentVersion");
    return valueBuilder.build();
    }
        Struct.Builder structBuilder = Struct.newBuilder();

          .toString();
    io.envoyproxy.envoy.config.core.v3.Address toEnvoyProtoAddress() {
    private final Map<String, ?> metadata;
      }
          .toString();
 * Copyright 2019 The gRPC Authors
 *
      return id;
    public String getId() {
import java.util.Objects;
          .add("metadata", metadata)
      List<?> list = (List<?>) rawObject;
    private final String address;
      return builder;
          && Objects.equals(userAgentName, node.userAgentName)
        return this;
    @Override
    @Override
        return this;

      public Builder setBuildVersion(String buildVersion) {
      builder.clientFeatures.addAll(clientFeatures);
      @CanIgnoreReturnValue
          checkNotNull(listeningAddresses, "listeningAddresses"));
      this.metadata = metadata;
import com.google.common.base.MoreObjects;
    }
      }
        return true;
      this.address = checkNotNull(address, "address");
    @Nullable
    @Override
      }
      }
      return new Builder();
      Node node = (Node) o;
    private final String buildVersion;
      }
      return builder.build();
                .setZone(locality.zone())
      Builder addListeningAddresses(Address address) {
      builder.cluster = cluster;
 * Defines gRPC data types for Envoy protobuf messages used in xDS protocol. Each data type has

    @Nullable
        this.cluster = checkNotNull(cluster, "cluster");
        builder.addListeningAddresses(address.toEnvoyProtoAddress());


      private Locality locality;
 *
      if (o == null || getClass() != o.getClass()) {

          .hash(id, cluster, metadata, locality, listeningAddresses, buildVersion, userAgentName,

      return
        return true;
    private final List<String> clientFeatures;
      }
      public Node build() {
    private final int port;
      private String id = "";
        this.id = checkNotNull(id, "id");
      }
    String getCluster() {
          && Objects.equals(locality, node.locality)

        this.locality = checkNotNull(locality, "locality");
      }
      }
      builder.setCluster(cluster);
    @VisibleForTesting
import com.google.protobuf.Value;
    } else if (rawObject instanceof List) {
    @Nullable
import com.google.common.annotations.VisibleForTesting;
            io.envoyproxy.envoy.config.core.v3.Locality.newBuilder()
    private final Locality locality;
  /**
      this.clientFeatures = Collections.unmodifiableList(
      this.locality = locality;
      public Builder setLocality(Locality locality) {

  }
    }
    }
      builder.locality = locality;
          .add("clientFeatures", clientFeatures)
    private final String userAgentVersion;

        return this;
   * See corresponding Envoy proto message {@link io.envoyproxy.envoy.config.core.v3.Address}.

      }
        this.clientFeatures.add(checkNotNull(clientFeature, "clientFeature"));
    }
        this.buildVersion = checkNotNull(buildVersion, "buildVersion");
      private String buildVersion = "";

      public Builder addClientFeatures(String clientFeature) {
        for (Map.Entry<String, ?> entry : metadata.entrySet()) {
import java.util.Map;
      if (userAgentVersion != null) {
    Map<String, ?> getMetadata() {
      }
          && Objects.equals(buildVersion, node.buildVersion)
      builder.userAgentVersion = userAgentVersion;
    }

      public Builder setUserAgentVersion(String userAgentVersion) {

 *
      valueBuilder.setNumberValue((Double) rawObject);
              io.envoyproxy.envoy.config.core.v3.SocketAddress.newBuilder().setAddress(address)

      builder.metadata = metadata;
    private final String userAgentName;
      builder.listeningAddresses.addAll(listeningAddresses);

    } else if (rawObject instanceof Double) {
          .add("locality", locality)

      private String cluster = "";

    @Override
      if (metadata != null) {
                  .setPortValue(port)).build();
    }
        return this;
      for (Map.Entry<String, ?> entry : map.entrySet()) {
    @Nullable
    List<Address> getListeningAddresses() {
          && Objects.equals(metadata, node.metadata)
              userAgentVersion, clientFeatures);
      return metadata;
}
    }
  private EnvoyProtoData() {
          .add("cluster", cluster)
      @Nullable
      Map<String, ?> map = (Map<String, ?>) rawObject;
      }
    public boolean equals(Object o) {
    }
      builder.buildVersion = buildVersion;
import com.google.protobuf.NullValue;
 * See the License for the specific language governing permissions and
      builder.id = id;
    }
      }
    }
        return this;
@Internal
      @VisibleForTesting
      return MoreObjects.toStringHelper(this)
      if (this == o) {
        List<Address> listeningAddresses, String buildVersion, String userAgentName,
    Locality getLocality() {
   * Boolean}, or {@code null}.
      Struct.Builder structBuilder = Struct.newBuilder();
    }
          .add("port", port)
      }
        this.userAgentName = checkNotNull(userAgentName, "userAgentName");
 *
    public int hashCode() {

      }
   * com.google.protobuf.Value} representation.
        this.metadata = checkNotNull(metadata, "metadata");
      @CanIgnoreReturnValue
    }
          .add("userAgentName", userAgentName)


   */
import javax.annotation.Nullable;
/*
      valueBuilder.setNullValue(NullValue.NULL_VALUE);
      @SuppressWarnings("unchecked")
        return this;
      @CanIgnoreReturnValue
      return MoreObjects.toStringHelper(this)
      public Builder setMetadata(Map<String, ?> metadata) {
          && Objects.equals(userAgentVersion, node.userAgentVersion)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    } else if (rawObject instanceof Map) {
    private final String cluster;
    public String toString() {
      @CanIgnoreReturnValue
 * the same name as Envoy's corresponding protobuf message, but only with fields used by gRPC.
   * either a {@code Map<String, ?>}, {@code List<?>}, {@code String}, {@code Double}, {@code
    Value.Builder valueBuilder = Value.newBuilder();
      public Builder setCluster(String cluster) {
      io.envoyproxy.envoy.config.core.v3.Node.Builder builder =
package io.grpc.xds.client;
 *     http://www.apache.org/licenses/LICENSE-2.0
      return cluster;
      this.cluster = checkNotNull(cluster, "cluster");
        return false;
      private final List<String> clientFeatures = new ArrayList<>();
        listeningAddresses.add(checkNotNull(address, "address"));
   * Converts Java representation of the given JSON value to protobuf's {@link
 *
      if (o == null || getClass() != o.getClass()) {
      ListValue.Builder listBuilder = ListValue.newBuilder();
    }
 * Unless required by applicable law or agreed to in writing, software
      this.listeningAddresses = Collections.unmodifiableList(
    private Node(
      @Nullable
        return false;
          && Objects.equals(cluster, node.cluster)
      for (Address address : listeningAddresses) {
          .add("address", address)
 * <p>Each data type should define a {@code fromEnvoyProtoXXX} static method to convert an Envoy
  }
import java.util.Collections;
 * <p>For data types that need to be sent as protobuf messages, a {@code toEnvoyProtoXXX} instance
      valueBuilder.setBoolValue((Boolean) rawObject);
   */
          .add("userAgentVersion", userAgentVersion)
          && Objects.equals(listeningAddresses, node.listeningAddresses)
      }
      }


      @CanIgnoreReturnValue

      // TODO(sanjaypujare): eliminate usage of listening_addresses field.
 * gRPC. If the protobuf message contains invalid data, the conversion should fail and no object

 * proto message to an instance of that data type.
        builder.setLocality(
    private final List<Address> listeningAddresses;
  /**
      builder.addAllClientFeatures(clientFeatures);

      return Objects.equals(id, node.id)
import io.grpc.Internal;
        builder.setMetadata(structBuilder);
 * You may obtain a copy of the License at
        structBuilder.putFields(entry.getKey(), convertToValue(entry.getValue()));
      this.port = port;
import java.util.List;
      private Builder() {
    Address(String address, int port) {
    } else if (rawObject instanceof String) {
      private String userAgentName = "";

import static com.google.common.base.Preconditions.checkNotNull;
    @Override
    }
        return this;
        String id, String cluster, @Nullable Map<String, ?> metadata, @Nullable Locality locality,

    }
 * limitations under the License.
      valueBuilder.setStructValue(structBuilder);
          checkNotNull(clientFeatures, "clientFeatures"));
          io.envoyproxy.envoy.config.core.v3.Address.newBuilder().setSocketAddress(

