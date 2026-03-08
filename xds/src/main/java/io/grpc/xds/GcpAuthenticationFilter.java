  }
                      filterInstanceName, clusterName)));
      try {


 *
        return ConfigOrError.fromError("Invalid proto: " + e);
    filterInstanceName = checkNotNull(name, "name");
    @Override
        XdsConfig xdsConfig = callOptions.getOption(XDS_CONFIG_CALL_OPTION_KEY);
    public boolean isClientFilter() {
        }
      return new GcpAuthenticationFilter(name, cacheSize);
    public void request(int numMessages) {}
            return ConfigOrError.fromError(
import java.util.concurrent.ScheduledExecutorService;
 * A {@link Filter} that injects a {@link CallCredentials} to handle
import io.envoyproxy.envoy.extensions.filters.http.gcp_authn.v3.Audience;
        Object audienceObj =
import io.grpc.xds.MetadataRegistry.MetadataValueParser;
              Status.UNAVAILABLE.withDescription(
  @Override
      return new AudienceWrapper(url);
import java.util.Map;

  static final class Provider implements Filter.Provider {
        throw new ResourceInvalidException("Invalid Resource in address proto", ex);
      return true;


        audience = any.unpack(Audience.class);
        Message rawProtoMessage) {
    }
      // Validate cache_config
  }

        return MoreCallCredentials.from(creds);
    private int maxSize;
          return size() > LruCache.this.maxSize;
      this.maxSize = maxSize;
      if (gcpAuthnProto.hasCacheConfig()) {
    public String[] typeUrls() {
        // LruCache's size is an int and briefly exceeds its maximum size before evicting entries
        StatusOr<XdsClusterConfig> xdsCluster =
  }
                "cache_config.cache_size must be greater than zero");
                      filterInstanceName, clusterName)));
 * Copyright 2021 The gRPC Authors
    }
        IdTokenCredentials creds = IdTokenCredentials.newBuilder()
import io.grpc.Status;
        }

import io.grpc.xds.client.XdsResourceType.ResourceInvalidException;
  GcpAuthenticationFilter(String name, int cacheSize) {
 *

import com.google.protobuf.Any;
import io.grpc.xds.XdsConfig.XdsClusterConfig;
            "Audience URL is empty. Metadata value must contain a valid URL.");
    @Override

                  String.format(

      @Override
        gcpAuthnProto = anyMessage.unpack(GcpAuthnFilterConfig.class);
    @Override
  private static final class LruCache<K, V> {
        }
        }

      newCache.putAll(cache);
import io.grpc.auth.MoreCallCredentials;
    @Override
      }
      }
                      "GCP Authn for %s does not contain cluster resource", filterInstanceName)));
    }
      GcpAuthenticationConfig config = new GcpAuthenticationConfig((int) cacheSize);
import static io.grpc.xds.XdsNameResolver.XDS_CONFIG_CALL_OPTION_KEY;
        this.audience = checkNotNull(audience);
        }
import java.util.LinkedHashMap;
    public AudienceWrapper parse(Any any) throws ResourceInvalidException {
  @VisibleForTesting
      long cacheSize = 10;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          return new FailingClientCall<>(xdsCluster.getStatus());
  static final class GcpAuthenticationConfig implements FilterConfig {
import io.grpc.MethodDescriptor;
      }
    }
import io.envoyproxy.envoy.extensions.filters.http.gcp_authn.v3.GcpAuthnFilterConfig;
 * See the License for the specific language governing permissions and
        if (cacheConfig.hasCacheSize()) {
import static com.google.common.base.Preconditions.checkNotNull;

                      clusterName, filterInstanceName, audienceObj.getClass())));

    LruCache(int maxSize) {
    public ConfigOrError<GcpAuthenticationConfig> parseFilterConfig(Message rawProtoMessage) {
      return new String[]{TYPE_URL};
        return;
        } else {
      });
    private final int cacheSize = 10;
      return cache.getOrInsert(audience, key -> {
    public FailingClientCall(Status error) {
import io.grpc.CallOptions;
              new CompositeCallCredentials(existingCallCredentials, newCallCredentials));
        CallCredentials existingCallCredentials = callOptions.getCredentials();
    }
package io.grpc.xds;
    }
      Any anyMessage = (Any) rawProtoMessage;
          return next.newCall(method, callOptions);
      "type.googleapis.com/envoy.extensions.filters.http.gcp_authn.v3.GcpAuthnFilterConfig";
            getCallCredentials(callCredentialsCache, audience.audience, credentials);
  static class AudienceMetadataParser implements MetadataValueParser {

    this.callCredentialsCache = new LruCache<>(cacheSize);
import com.google.auth.oauth2.IdTokenCredentials;
        TokenCacheConfig cacheConfig = gcpAuthnProto.getCacheConfig();
          return new FailingClientCall<>(
      if (!(rawProtoMessage instanceof Any)) {
    private void resizeCache(int newSize) {
    final Status error;
    @Override
import io.grpc.CallCredentials;
    @Override


      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(


        if (!clusterName.startsWith("cluster:")) {

import javax.annotation.Nullable;


          callOptions = callOptions.withCallCredentials(
      };
      return GcpAuthenticationFilter.TYPE_URL;
/**
          cacheSize = cacheConfig.getCacheSize().getValue();
 * you may not use this file except in compliance with the License.
      return ConfigOrError.fromConfig(config);


        CallCredentials newCallCredentials =

            .setIdTokenProvider(credentials)
        if (clusterName == null) {
  final String filterInstanceName;
        if (!xdsCluster.hasValue()) {

  static final class FailingClientCall<ReqT, RespT> extends ClientCall<ReqT, RespT> {
  }
    private Map<K, V> cache;

import io.grpc.StatusOr;
import io.grpc.xds.GcpAuthenticationFilter.AudienceMetadataParser.AudienceWrapper;
      listener.onClose(error, new Metadata());
        }

 * You may obtain a copy of the License at

                      "GCP Authn for %s with %s - xds cluster config does not contain xds cluster",
      Map<K, V> newCache = createEvictingMap(newSize);
    }
  private final LruCache<String, CallCredentials> callCredentialsCache;
import com.google.common.primitives.UnsignedLongs;
              Status.UNAVAILABLE.withDescription(
    public String typeUrl() {
      @Nullable FilterConfig overrideConfig, ScheduledExecutorService scheduler) {

          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {

 */
    @Override
 * authentication for xDS credentials.
        }
      try {
    }
  }
      return parseFilterConfig(rawProtoMessage);
        if (xdsCluster == null) {
    }
 *     http://www.apache.org/licenses/LICENSE-2.0

      String audience, ComputeEngineCredentials credentials) {
 */
    }
      } catch (InvalidProtocolBufferException e) {
    }
    V getOrInsert(K key, Function<K, V> create) {
  @Nullable

  /** An implementation of {@link ClientCall} that fails when started. */
      }
      return cacheSize;
      final String audience;
    public void sendMessage(ReqT message) {}
        if (xdsConfig == null) {
    @VisibleForTesting
  }
    synchronized (callCredentialsCache) {
    private final int cacheSize;
    public void start(ClientCall.Listener<RespT> listener, Metadata headers) {

    synchronized (cache) {
import java.util.function.Function;
    public String getTypeUrl() {
 * limitations under the License.
          }
import io.grpc.CompositeCallCredentials;
        cacheSize = UnsignedLongs.min(cacheSize, Integer.MAX_VALUE - 1);
          return new FailingClientCall<>(
final class GcpAuthenticationFilter implements Filter {

import io.grpc.ClientCall;

    }
    }
                  String.format("GCP Authn found wrong type in %s metadata: %s=%s",
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
      GcpAuthnFilterConfig gcpAuthnProto;
              Status.UNAVAILABLE.withDescription(
  public ClientInterceptor buildClientInterceptor(FilterConfig config,
      }
      maxSize = newSize;
      this.cacheSize = cacheSize;
      this.error = error;
    };
            xdsConfig.getClusters().get(clusterName.substring("cluster:".length()));
      } catch (InvalidProtocolBufferException ex) {

    @Override
    }

    @Override
    public GcpAuthenticationConfig(int cacheSize) {
        if (audienceObj == null) {
      String url = audience.getUrl();
          return new FailingClientCall<>(
    public void cancel(String message, Throwable cause) {}
    public ConfigOrError<GcpAuthenticationConfig> parseFilterConfigOverride(
    @Override
      Audience audience;
    }

                  String.format(
      return new LinkedHashMap<K, V>(size, 0.75f, true) {
                      "GCP Authn for %s with %s does not contain xds configuration",
 * Unless required by applicable law or agreed to in writing, software
import com.google.protobuf.InvalidProtocolBufferException;
        if (!(audienceObj instanceof AudienceWrapper)) {
import io.grpc.ClientInterceptor;
    public int getCacheSize() {
            .setTargetAudience(audience)
    @Override
 *
        throw new ResourceInvalidException(
import io.grpc.Metadata;
        String clusterName = callOptions.getOption(CLUSTER_SELECTION_KEY);
          if (cacheSize == 0) {
    static final class AudienceWrapper {
import static io.grpc.xds.XdsNameResolver.CLUSTER_SELECTION_KEY;

      callCredentialsCache.resizeCache(((GcpAuthenticationConfig) config).getCacheSize());
    }
import com.google.auth.oauth2.ComputeEngineCredentials;


      this.cache = createEvictingMap(maxSize);
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
}
        if (existingCallCredentials != null) {

    }
    @Override
import com.google.common.annotations.VisibleForTesting;
    @Override
    }
  private CallCredentials getCallCredentials(LruCache<String, CallCredentials> cache,
        }
          return new FailingClientCall<>(
        }
    ComputeEngineCredentials credentials = ComputeEngineCredentials.create();
import io.envoyproxy.envoy.extensions.filters.http.gcp_authn.v3.TokenCacheConfig;
      return "type.googleapis.com/envoy.extensions.filters.http.gcp_authn.v3.Audience";
      }
/*
        AudienceWrapper audience = (AudienceWrapper) audienceObj;
      }
        @Override
              Status.UNAVAILABLE.withDescription(
          callOptions = callOptions.withCallCredentials(newCallCredentials);
import com.google.protobuf.Message;

        return ConfigOrError.fromError("Invalid config type: " + rawProtoMessage.getClass());
 * Licensed under the Apache License, Version 2.0 (the "License");
            xdsCluster.getValue().getClusterResource().parsedMetadata().get(filterInstanceName);
                  String.format(
  static final String TYPE_URL =

    return new ClientInterceptor() {
      }
    private Map<K, V> createEvictingMap(int size) {
  }

            .build();
    public void halfClose() {}
        return next.newCall(method, callOptions);
          return next.newCall(method, callOptions);
      cache = newCache;
      AudienceWrapper(String audience) {

      if (url.isEmpty()) {
        maxSize = newSize;
        }
  }
      return cache.computeIfAbsent(key, create);
      if (newSize >= maxSize) {
import io.grpc.Channel;
    public GcpAuthenticationFilter newInstance(String name) {
