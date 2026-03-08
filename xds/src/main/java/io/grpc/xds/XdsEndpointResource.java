    return Locality.create(proto.getRegion(), proto.getZone(), proto.getSubZone());
import io.grpc.xds.Endpoints.LocalityLbEndpoints;
      default:
        throw new ResourceInvalidException("Failed to parse Endpoint metadata: "
import java.net.InetAddress;

import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
      case TEN_THOUSAND:
          MoreObjects
  static final String ADS_TYPE_URL_EDS =

import com.google.common.annotations.VisibleForTesting;
import java.util.List;
  private static InetSocketAddress getInetSocketAddress(Address address)
        break;
  @Override

      throw new ResourceInvalidException("ClusterLoadAssignment has sparse priorities");
    return processClusterLoadAssignment((ClusterLoadAssignment) unpackedMessage);
  private static boolean isEnabledXdsDualStack() {
    switch (type) {
        return StructOrError.fromError("LbEndpoint with no endpoint/address");
      } catch (InvalidProtocolBufferException ex) {
    if (numerator > 1_000_000 || numerator < 0) {
    }
    public int hashCode() {

}
      // handed over to watching parties. It is watching parties' responsibility to
          addresses.add(getInetSocketAddress(additionalAddress.getAddress()));
import io.envoyproxy.envoy.type.v3.FractionalPercent;
  }
      }
      throw new ResourceInvalidException("Failed to parse Locality Endpoint metadata: "
      io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment.Policy.DropOverload proto) {
    for (io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints localityLbEndpointsProto
      return null;
              .add("clusterName", clusterName)
import java.util.Collections;
    }
        throw createException(String.format("Port value %d out of range 1-65535.", port));
      case MILLION:
      maxPriority = Math.max(maxPriority, priority);
        }
      return new ResourceInvalidException(
  @Override

      boolean isHealthy = (endpoint.getHealthStatus() == HealthStatus.HEALTHY)
 * Copyright 2022 The gRPC Authors

      if (structOrError == null) {
        : assignment.getPolicy().getDropOverloadsList()) {
      try {
    io.envoyproxy.envoy.config.core.v3.SocketAddress socketAddress = address.getSocketAddress();
    return new EdsUpdate(assignment.getClusterName(), localityLbEndpointsMap, dropOverloads);
    }
          + e.getMessage(), e);
      }
import io.envoyproxy.envoy.config.core.v3.Address;
    }
              .add("dropPolicies", dropPolicies)
  }
      addresses.add(getInetSocketAddress(endpoint.getEndpoint().getAddress()));

 * You may obtain a copy of the License at
    return instance;
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
  }
    }
    public String toString() {
          endpoint.getEndpoint().getHostname(),
              .toString();
      endpoints.add(Endpoints.LbEndpoint.create(
      if (o == null || getClass() != o.getClass()) {
        continue;
        throw createException("Address field is empty or invalid.");

        throw new ResourceInvalidException("Invalid Resource in address proto", ex);
        numerator *= 10_000;
import java.util.ArrayList;
import io.grpc.xds.client.XdsClient.ResourceUpdate;

  @Nullable
      }
import io.grpc.xds.client.Locality;
      // Note endpoints with health status other than HEALTHY and UNKNOWN are still
            : endpoint.getEndpoint().getAdditionalAddressesList()) {
  private static EdsUpdate processClusterLoadAssignment(ClusterLoadAssignment assignment)
          && Objects.equals(localityLbEndpointsMap, that.localityLbEndpointsMap)

    final String clusterName;
      localityLbEndpointsMap.put(locality, localityLbEndpoints);
      return Objects.hash(clusterName, localityLbEndpointsMap, dropPolicies);
      dropOverloads.add(parseDropOverload(dropOverloadProto));
    final List<DropOverload> dropPolicies;
import com.google.common.base.MoreObjects;


import io.envoyproxy.envoy.config.core.v3.HealthStatus;
 * Licensed under the Apache License, Version 2.0 (the "License");
        numerator *= 100;
          "Failed to parse envoy.config.core.v3.Address: " + message);

      }
      LocalityLbEndpoints localityLbEndpoints = structOrError.getStruct();
              List<DropOverload> dropPolicies) {
        throw createException("Invalid IP address or port: " + ip + ":" + port);
      return "type.googleapis.com/envoy.config.core.v3.Address";
import io.grpc.internal.GrpcUtil;

    int maxPriority = -1;
    private void validateAddress(SocketAddress socketAddress) throws ResourceInvalidException {
      }
import io.grpc.EquivalentAddressGroup;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
    int numerator = percent.getNumerator();

  static StructOrError<LocalityLbEndpoints> parseLocalityLbEndpoints(
    }
  protected EdsUpdate doParse(Args args, Message unpackedMessage) throws ResourceInvalidException {
    try {
  public static class AddressMetadataParser implements MetadataValueParser {

      if (!priorities.containsKey(priority)) {
    return false;
  }
import io.grpc.xds.client.XdsResourceType;
      String ip = socketAddress.getAddress();
    Map<Locality, LocalityLbEndpoints> localityLbEndpointsMap = new LinkedHashMap<>();
      }
    }
    final Map<Locality, LocalityLbEndpoints> localityLbEndpointsMap;
        socketAddress = any.unpack(Address.class).getSocketAddress();
        priorities.put(priority, new HashSet<>());
      } catch (ResourceInvalidException e) {
/*

      return StructOrError.fromError("negative priority");
  }
        : assignment.getEndpointsList()) {
        break;
      }
    }
    return ClusterLoadAssignment.class;
  @Override
              .add("localityLbEndpointsMap", localityLbEndpointsMap)
  private static final XdsEndpointResource instance = new XdsEndpointResource();
import com.google.common.collect.ImmutableMap;
import io.grpc.xds.Endpoints.DropOverload;
      int port = socketAddress.getPortValue();
  }
  }
 *
    }
  private static Locality parseLocality(io.envoyproxy.envoy.config.core.v3.Locality proto) {
          parseLocalityLbEndpoints(localityLbEndpointsProto);
  }
 *
  }
    }
 * Unless required by applicable law or agreed to in writing, software
import com.google.protobuf.Message;
    return true;
        endpoints, proto.getLoadBalancingWeight().getValue(),
import com.google.common.net.InetAddresses;
import java.net.InetSocketAddress;
      EdsUpdate that = (EdsUpdate) o;
    List<Endpoints.DropOverload> dropOverloads = new ArrayList<>();
  @Override
    if (!(unpackedMessage instanceof ClusterLoadAssignment)) {
  @Override
      // Inside of it: the address field must be set.
import java.util.HashMap;
      "type.googleapis.com/envoy.config.endpoint.v3.ClusterLoadAssignment";
        return false;
    @Override
    } catch (IllegalArgumentException ex) {
      }
        throw new ResourceInvalidException("ClusterLoadAssignment has duplicate locality:"
    }
import com.google.protobuf.Any;
 * See the License for the specific language governing permissions and
  @VisibleForTesting

    EdsUpdate(String clusterName, Map<Locality, LocalityLbEndpoints> localityLbEndpoints,


      "GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS";
 *
      try {
    if (proto.getPriority() < 0) {
      return null;
        endpointMetadata = registry.parseMetadata(endpoint.getMetadata());
      if (structOrError.getErrorDetail() != null) {
      } catch (IllegalArgumentException e) {
          new ArrayList<>(checkNotNull(dropPolicies, "dropPolicies")));
package io.grpc.xds;

        proto.getPriority(), localityMetadata));



  protected boolean isFullStateOfTheWorld() {
      return
      ImmutableMap<String, Object> endpointMetadata;
              .toStringHelper(this)
    private ResourceInvalidException createException(String message) {
    return new InetSocketAddress(parsedAddress, socketAddress.getPortValue());
          new LinkedHashMap<>(checkNotNull(localityLbEndpoints, "localityLbEndpoints")));
    public boolean equals(Object o) {
      if (!endpoint.hasEndpoint() || !endpoint.getEndpoint().hasAddress()) {
      StructOrError<LocalityLbEndpoints> structOrError =
    for (io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint endpoint : proto.getLbEndpointsList()) {
    }
        break;
  @Override

    Map<Integer, Set<Locality>> priorities = new HashMap<>();
  public String typeUrl() {
  public boolean shouldRetrieveResourceKeysForArgs() {
        return new InetSocketAddress(InetAddresses.forString(ip), port);
    return DropOverload.create(proto.getCategory(), getRatePerMillion(proto.getDropPercentage()));
  }
    ImmutableMap<String, Object> localityMetadata;
      throws ResourceInvalidException {
  }
      // The endpoint field of each lb_endpoints must be set.
      case UNRECOGNIZED:
      long port = Integer.toUnsignedLong(socketAddress.getPortValue());
    }
    return ((ClusterLoadAssignment) unpackedResource).getClusterName();
      numerator = 1_000_000;
      if (socketAddress.getAddress().isEmpty()) {
      localityMetadata = registry.parseMetadata(proto.getMetadata());
      throws ResourceInvalidException {
  @Nullable
  }
      this.localityLbEndpointsMap = Collections.unmodifiableMap(
import java.util.LinkedHashMap;

 * you may not use this file except in compliance with the License.
import com.google.protobuf.InvalidProtocolBufferException;
      io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints proto)
  static final class EdsUpdate implements ResourceUpdate {
import java.util.HashSet;
  protected Class<ClusterLoadAssignment> unpackedClassName() {
      }
    if (!(unpackedResource instanceof ClusterLoadAssignment)) {
        throw new ResourceInvalidException(structOrError.getErrorDetail());

    }
      if (!priorities.get(priority).add(locality)) {
          && Objects.equals(dropPolicies, that.dropPolicies);

    @Override

    } catch (ResourceInvalidException e) {
    return StructOrError.fromStruct(Endpoints.LocalityLbEndpoints.create(
        return true;
  private static int getRatePerMillion(FractionalPercent percent) {
        throw new IllegalArgumentException("Unknown denominator type of " + percent);
      parsedAddress = InetAddresses.forString(socketAddress.getAddress());
    if (priorities.size() != maxPriority + 1) {
      this.dropPolicies = Collections.unmodifiableList(
      throws ResourceInvalidException {

 * limitations under the License.
import io.grpc.xds.XdsEndpointResource.EdsUpdate;

    }
          endpointMetadata));
    public String getTypeUrl() {
    List<Endpoints.LbEndpoint> endpoints = new ArrayList<>(proto.getLbEndpointsCount());
      return Objects.equals(clusterName, that.clusterName)
import static com.google.common.base.Preconditions.checkNotNull;
    @Override
      this.clusterName = checkNotNull(clusterName, "clusterName");
import java.util.Map;
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
    }
      if (isEnabledXdsDualStack()) {
      try {
    @Override
    for (ClusterLoadAssignment.Policy.DropOverload dropOverloadProto
 */
import java.util.Set;
  public String typeName() {
      // filter out unhealthy endpoints. See EnvoyProtoData.LbEndpoint#isHealthy().

          new EquivalentAddressGroup(addresses),
    if (!proto.hasLoadBalancingWeight() || proto.getLoadBalancingWeight().getValue() < 1) {
    try {
    InetAddress parsedAddress;
    return numerator;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
import javax.annotation.Nullable;

    // Filter out localities without or with 0 weight.
      throw new ResourceInvalidException("Invalid message type: " + unpackedMessage.getClass());
import io.grpc.xds.MetadataRegistry.MetadataValueParser;
      List<java.net.SocketAddress> addresses = new ArrayList<>();
          endpoint.getLoadBalancingWeight().getValue(), isHealthy,
      validateAddress(socketAddress);
      }
      if (port > 65535) {
class XdsEndpointResource extends XdsResourceType<EdsUpdate> {
      }
  }
              || (endpoint.getHealthStatus() == HealthStatus.UNKNOWN);
    MetadataRegistry registry = MetadataRegistry.getInstance();
    }
    return "EDS";
  protected String extractResourceName(Message unpackedResource) {
      int priority = localityLbEndpoints.priority();
        for (Endpoint.AdditionalAddress additionalAddress
  }
  static XdsEndpointResource getInstance() {

    }
    }
    return ADS_TYPE_URL_EDS;
      case HUNDRED:
import java.util.Objects;

            + locality + " for priority:" + priority);

  }

    public java.net.SocketAddress parse(Any any) throws ResourceInvalidException {
    FractionalPercent.DenominatorType type = percent.getDenominator();
  public static final String GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS =
  }
            + e.getMessage(), e);

    }

      throw new ResourceInvalidException("Address is not an IP", ex);
      }
    @Override
    return GrpcUtil.getFlag(GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS, false);
  private static DropOverload parseDropOverload(
      }
      SocketAddress socketAddress;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      Locality locality =  parseLocality(localityLbEndpointsProto.getLocality());
      if (this == o) {
