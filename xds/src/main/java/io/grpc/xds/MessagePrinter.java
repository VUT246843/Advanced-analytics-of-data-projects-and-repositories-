      TypeRegistry.Builder registry =
    private static JsonFormat.Printer newPrinter() {
import io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBACPerRoute;
 * Converts protobuf message to human readable String format. Useful for protobuf messages
package io.grpc.xds;
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpConnectionManager;


  }
import io.envoyproxy.envoy.extensions.clusters.aggregate.v3.ClusterConfig;
      } catch (Exception e) {
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
import io.envoyproxy.envoy.service.discovery.v3.Resource;
  private static class LazyHolder {
      try {
              .add(WrrLocality.getDescriptor())
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              // by top-level resource types.
import io.envoyproxy.envoy.config.listener.v3.Listener;
import com.google.protobuf.Descriptors.Descriptor;
}
              .add(Listener.getDescriptor())
 * containing {@link com.google.protobuf.Any} fields.
    String res;
      res = LazyHolder.printer.print(message);
              .add(UpstreamTlsContext.getDescriptor())
              .add(HTTPFault.getDescriptor())
import io.envoyproxy.envoy.extensions.load_balancing_policies.wrr_locality.v3.WrrLocality;
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
        registry.add(descriptor);
import io.envoyproxy.envoy.extensions.filters.http.router.v3.Router;
              .add(ClusterConfig.getDescriptor())
 */

 * You may obtain a copy of the License at

        // Ignore. In most cases RouteLookup is not required.
 */
      }

  public static final MessagePrinter INSTANCE = new MessagePrinter();
final class MessagePrinter implements MessagePrettyPrinter {
 *
            (Class<? extends Message>)
                Class.forName("io.grpc.lookup.v1.RouteLookupClusterSpecifier");
/**
            (Descriptor)
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext;

      return JsonFormat.printer().usingTypeRegistry(registry.build());
    }
  @Override
      res = message + " (failed to pretty-print: " + e + ")";
import com.google.protobuf.TypeRegistry;
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.HTTPFault;
    static final JsonFormat.Printer printer = newPrinter();
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.InvalidProtocolBufferException;
              .add(DownstreamTlsContext.getDescriptor())
 * you may not use this file except in compliance with the License.
 * Copyright 2020 The gRPC Authors
import io.grpc.xds.client.MessagePrettyPrinter;
        Class<? extends Message> routeLookupClusterSpecifierClass =
              .add(Router.getDescriptor())
/*
              .add(ClusterLoadAssignment.getDescriptor())
import io.envoyproxy.envoy.extensions.load_balancing_policies.round_robin.v3.RoundRobin;
 * Licensed under the Apache License, Version 2.0 (the "License");
import com.github.xds.type.v3.TypedStruct;
    try {
import com.google.protobuf.Message;
              .add(TypedStruct.getDescriptor())
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
import com.google.protobuf.util.JsonFormat;
  public String print(MessageOrBuilder message) {
              .add(Cluster.getDescriptor())
              .add(RouteConfiguration.getDescriptor())
    return res;
 *     http://www.apache.org/licenses/LICENSE-2.0

 *
  // The initialization-on-demand holder idiom.
  }
 * See the License for the specific language governing permissions and
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext;
 *
        @SuppressWarnings("unchecked")
 * Unless required by applicable law or agreed to in writing, software
import io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC;
              .add(RoundRobin.getDescriptor());
              .add(RBACPerRoute.getDescriptor())
 * limitations under the License.
          TypeRegistry.newBuilder()
              .add(HttpConnectionManager.getDescriptor())
              .add(Resource.getDescriptor())
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
        Descriptor descriptor =
    } catch (InvalidProtocolBufferException e) {
  private MessagePrinter() {}
              // UpstreamTlsContext and DownstreamTlsContext in v3 are not transitively imported
              .add(RBAC.getDescriptor())
                routeLookupClusterSpecifierClass.getDeclaredMethod("getDescriptor").invoke(null);
