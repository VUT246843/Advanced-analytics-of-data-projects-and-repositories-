    @Nullable abstract String method();
}


      return new AutoValue_RlsProtoData_RouteLookupResponse(targets, getHeaderData);


 *
  abstract static class GrpcKeyBuilder {
  }



import com.google.auto.value.AutoValue;


     * structure overhead is not accounted for, so actual memory consumed will be somewhat greater

    static GrpcKeyBuilder create(
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.annotation.concurrent.Immutable;
     * than this value.  If this field is omitted or set to zero, a client default will be used.
     * strategy SYNC_LOOKUP_DEFAULT_TARGET_ON_ERROR is set), it will be used if RLS returns an

    abstract static class Builder {




  abstract static class ExtraKeys {
     * its work product to the eventual target.
/** RlsProtoData is a collection of internal representation of RouteLookupService proto messages. */
  @AutoValue
 * You may obtain a copy of the License at

     * Name represents a method for a given service. To match, one of the given Name fields must
    @AutoValue
    @Immutable
      abstract Builder maxAgeInNanos(long maxAgeInNanos);
     * fields are specified as fixed strings. The service name is required and includes the proto
import javax.annotation.Nullable;
  @AutoValue
      return new AutoValue_RlsProtoData_NameMatcher(key, names);
    abstract ImmutableList<Name> names();
     * Returns a rough indicator of amount of memory to use for the client cache. Some of the data
  @AutoValue
    /** Returns a map of key values extracted via key builders for the gRPC or HTTP request. */
    @Nullable abstract String host();
  @AutoValue
     * service; it should likely reply with a global default route and raise an alert.

    abstract ExtraKeys extraKeys();
    static RouteLookupRequestKey create(ImmutableMap<String, String> keyMap) {
     * required and includes the proto package name. The method name may be omitted, in which case
  @Immutable
      abstract RouteLookupConfig build();

      abstract Builder cacheSizeBytes(long cacheSizeBytes);
     * The value may be capped to a lower amount based on client configuration.
        ImmutableList<Name> names,
    enum Reason {
     */
    @Nullable
    abstract Reason reason();

      return new AutoValue_RlsProtoData_RouteLookupRequest(reason, keyMap);

     */
 * limitations under the License.
    abstract ImmutableList<String> targets();
     * the target, such as "lookup.datastore.googleapis.com".
  abstract static class RouteLookupRequest {
 * you may not use this file except in compliance with the License.
  @Immutable

  @Immutable
        ExtraKeys extraKeys, ImmutableMap<String, String> constantKeys) {
 * See the License for the specific language governing permissions and

     * Returns the name of the lookup service as a gRPC URI. Typically, this will be a subdomain of
  private RlsProtoData() {}

  @Immutable
  /** A config object for gRPC RouteLookupService. */
   * The name must match one of the names listed in the "name" field. If the "required_match" field
    abstract String key();
     * package name. The method name may be omitted, in which case any method on the given service
     */
    /**
  }

     */
      return new AutoValue_RlsProtoData_ExtraKeys(host, service, method);
    abstract String lookupService();

    }
import com.google.common.collect.ImmutableMap;
    }

  }
    @Nullable abstract String service();
    /** Names should match those in {@link io.grpc.lookup.v1.RouteLookupRequest.Reason}. */
    /**
    abstract long staleAgeInNanos();
      /** Data in local cache is stale. */
      abstract Builder lookupService(String lookupService);
final class RlsProtoData {
    static RouteLookupResponse create(ImmutableList<String> targets, String getHeaderData) {

    /**
  /** A key object for the Rls route lookup data cache. */
        ImmutableList<NameMatcher> headers,
  /** GrpcKeyBuilder is a configuration to construct headers consumed by route lookup service. */
 * Copyright 2020 The gRPC Authors

 * Licensed under the Apache License, Version 2.0 (the "License");
    /**
 * Unless required by applicable law or agreed to in writing, software
    }
     * Returns the default target to use if needed.  If nonempty (implies request processing
        return new AutoValue_RlsProtoData_GrpcKeyBuilder_Name(service, method);
  abstract static class RouteLookupRequestKey {
    static ExtraKeys create(
    static final ExtraKeys DEFAULT = create(null, null, null);
    abstract long maxAgeInNanos();
  }
    /** Returns a map of key values extracted via key builders for the gRPC or HTTP request. */

    abstract ImmutableList<GrpcKeyBuilder> grpcKeybuilders();
  }
  }
      }
      return new AutoValue_RlsProtoData_RouteLookupConfig.Builder();
  /** A response from route lookup service. */

     * routing, using syntax requested by the request target_type. The targets will be tried in
        @Nullable String host, @Nullable String service, @Nullable String method) {
  abstract static class RouteLookupConfig {
    static RouteLookupRequest create(ImmutableMap<String, String> keyMap, Reason reason) {
  }
    /**

    abstract ImmutableList<NameMatcher> headers();
     */
    }
     * any method on the given service is matched.
    /** Returns the timeout value for lookup service requests. */

     * {@literal e.g.} "us_east_1.cloudbigtable.googleapis.com".
     * keyed by name. If no GrpcKeyBuilder matches, an empty key_map will be sent to the lookup
    }

     */
      abstract Builder staleAgeInNanos(long staleAgeInNanos);
     */



    /** Returns the maximum age the result will be cached. */
    static NameMatcher create(String key, ImmutableList<String> names) {
 *
      REASON_UNKNOWN,
    /**
  /**

package io.grpc.rls;
     */


  /** A request object sent to route lookup service. */

    /**
    }
      static Name create(String service, @Nullable String method) {
    abstract String getHeaderData();

     */
      abstract String service();
     * Returns unordered specifications for constructing keys for gRPC requests. All GrpcKeyBuilders


    abstract ImmutableMap<String, String> constantKeys();
      REASON_STALE;
    abstract static class Name {
    }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * is an error to specify "required_match" on the NameMatcher protos, and we ignore it if set.
  @Immutable
      abstract String method();
    /**
      /** Unused. */
     * is matched.
/*
   */
    /** Returns ordered list of names; the first non-empty value will be used. */
  @AutoValue

  abstract static class RouteLookupResponse {
     * error.  Note that requests can be routed only to a subdomain of the original target,


    abstract ImmutableList<String> names();

     * Returns optional header data to pass along to AFE in the X-Google-RLS-Data header. Cached
  @AutoValue
    abstract long lookupServiceTimeoutInNanos();
    abstract String defaultTarget();
     * order until a healthy one is found.
    abstract long cacheSizeBytes();
      @Nullable
     * Returns list of targets. Prioritized list (best one first) of addressable entities to use for
      abstract Builder lookupServiceTimeoutInNanos(long lookupServiceTimeoutInNanos);
    }
    static Builder builder() {

    /** The name that will be used in the RLS key_map to refer to this value. */


     * entry is in staled status, it will
  @Immutable
 */
import com.google.common.collect.ImmutableList;
    /** Reason for making this request. */
      return new AutoValue_RlsProtoData_RouteLookupRequestKey(keyMap);
      REASON_MISS,
     * match; the service and method fields are specified as fixed strings. The service name is
     */
 *
    @AutoValue.Builder
      return new AutoValue_RlsProtoData_GrpcKeyBuilder(names, headers, extraKeys, constantKeys);
  @AutoValue
    }
      abstract Builder defaultTarget(@Nullable String defaultTarget);
    }
   * NameMatcher extract a key based on a given name (e.g. header name or query parameter name).
 * distributed under the License is distributed on an "AS IS" BASIS,


     * on this list must have unique "name" fields so that the client is free to prebuild a hash map
     * Returns a list of NameMatchers for header. Extract keys from all listed headers. For gRPC, it
      abstract Builder grpcKeybuilders(ImmutableList<GrpcKeyBuilder> grpcKeybuilders);
  @Immutable
     * Returns the time when an entry will be in a staled status. When cache is accessed whgen the
    /**
   * is true, one of the specified names must be present for the keybuilder to match.
      /** No data available in local cache. */
    /**
  abstract static class NameMatcher {
     * with "target" and sent with all requests that match the request key. Allows the RLS to pass
    abstract ImmutableMap<String, String> keyMap();
    abstract ImmutableMap<String, String> keyMap();
     * Returns names. To match, one of the given Name fields must match; the service and method
