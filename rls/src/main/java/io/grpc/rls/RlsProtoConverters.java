        for (Name name : keyBuilder.names()) {
      staleAge = Math.min(staleAge, maxAge);
import static java.util.concurrent.TimeUnit.MINUTES;
        throw new IllegalArgumentException(
    public static ImmutableList<GrpcKeyBuilder> covertAll(List<Map<String, ?>> keyBuilders) {
/**

    }
          GrpcKeyBuilderConverter.covertAll(
      return value;
      }
  static final class RouteLookupConfigConverter
   */
      extends Converter<Map<String, ?>, RouteLookupConfig> {
      }
  private static final long DEFAULT_LOOKUP_SERVICE_TIMEOUT = SECONDS.toNanos(10);
    static GrpcKeyBuilder convert(Map<String, ?> keyBuilder) {
      // Validate lookup_service
        maxAge = MAX_AGE_NANOS;
   * RlsProtoData.RouteLookupRequest}.
      // Ignore staleAge if greater than maxAge.
    checkArgument(key != null, "unset " + keyType + "  key");
      List<Map<String, ?>> rawNames = JsonUtil.checkObjectList(rawRawNames);
        keyBuilderList.add(convert(keyBuilder));
  }
        extraKeys = ExtraKeys.create(
      }
      Set<Name> names = new HashSet<>();
    protected RlsProtoData.RouteLookupRequest doForward(RouteLookupRequest routeLookupRequest) {
    private static <T> T orDefault(@Nullable T value, T defaultValue) {
      keys.add(nameMatcher.key());
          .staleAgeInNanos(staleAge)

          RouteLookupRequest.newBuilder()

          .lookupServiceTimeoutInNanos(timeout)
          .build();
      if (value == null) {
import io.grpc.rls.RlsProtoData.RouteLookupConfig;
 * messages to internal representation in {@link RlsProtoData}.
        checkArgument(staleAge == null, "to specify staleAge, must have maxAge");

      }
import java.util.ArrayList;
          JsonUtil.getStringAsDuration(json, "lookupServiceTimeout"),
import static java.util.concurrent.TimeUnit.SECONDS;
    protected RouteLookupResponse doBackward(RlsProtoData.RouteLookupResponse routeLookupResponse) {
        for (String key : keyBuilder.constantKeys().keySet()) {
import com.google.common.base.Converter;
    }
              checkNotNull(JsonUtil.getListOfObjects(json, "grpcKeybuilders"), "grpcKeybuilders"));

      extends Converter<RouteLookupRequest, RlsProtoData.RouteLookupRequest> {
 *
 * Unless required by applicable law or agreed to in writing, software

      checkArgument(timeout > 0, "lookupServiceTimeout should be positive");
      for (Map<String, ?> rawHeader : rawHeaders) {
        return checkNotNull(defaultValue, "defaultValue");
      }
      return
  }
 * See the License for the specific language governing permissions and
    }
  private static final long MAX_CACHE_SIZE = 5 * 1024 * 1024; // 5MiB
      if (staleAge == null && maxAge > MAX_AGE_NANOS) {
package io.grpc.rls;
import io.grpc.lookup.v1.RouteLookupRequest;
  }
    protected RouteLookupRequest doBackward(RlsProtoData.RouteLookupRequest routeLookupRequest) {
  /**
          "each keyBuilder must have at least one name");
 * RlsProtoConverters is a collection of {@link Converter} between RouteLookupService proto / json
    checkArgument(!key.isEmpty(), "Empty string for " + keyType + " key");
      for (Map<String, ?> rawName : rawNames) {
      return RouteLookupConfig.builder()
          DEFAULT_LOOKUP_SERVICE_TIMEOUT);
import java.util.HashSet;
      if (maxAge == null) {
              .build();
      if (constantKeys == null) {
          .grpcKeybuilders(grpcKeybuilders)
      extends Converter<RouteLookupResponse, RlsProtoData.RouteLookupResponse> {
        String extraKeyStr = keyToString(keyBuilder.extraKeys());
              ? new ArrayList<Map<String, ?>>() : JsonUtil.checkObjectList(rawRawHeaders);
          namesBuilder.build(), nameMatchers, extraKeys, ImmutableMap.copyOf(constantKeys));
        Set<String> keys = new HashSet<>();
            "duplicate extra key in grpc_keybuilders: " + extraKeyStr);
      return String.format("host: %s, service: %s, method: %s",
      String defaultTarget = Strings.emptyToNull(JsonUtil.getString(json, "defaultTarget"));

    @Override

 * you may not use this file except in compliance with the License.
        String serviceName = JsonUtil.getString(rawName, "service");
          extraKeys.host(), extraKeys.service(), extraKeys.method());
        for (NameMatcher header : keyBuilder.headers()) {
      cacheSize = Math.min(cacheSize, MAX_CACHE_SIZE);
          (Map<String, String>) JsonUtil.getObject(keyBuilder,  "extraKeys");
      List<Map<String, ?>> rawHeaders =

   * RouteLookupResponseConverter converts between {@link RouteLookupResponse} and {@link
          .lookupService(lookupService)
final class RlsProtoConverters {

      checkArgument(!grpcKeybuilders.isEmpty(), "must have at least one GrpcKeyBuilder");
              .setReason(RouteLookupRequest.Reason.valueOf(routeLookupRequest.reason().name()))
        }
    @Override
      try {
    @Override
    }


          checkKeys(keys, header.key(), "header");
      ImmutableList.Builder<NameMatcher> nameMatchersBuilder = ImmutableList.builder();
      throw new IllegalArgumentException("keys in KeyBuilder must be unique");
            ImmutableList.copyOf((List<String>) rawHeader.get("names")));
              .setTargetType("grpc")
 *     http://www.apache.org/licenses/LICENSE-2.0
      for (Map<String, ?> keyBuilder : keyBuilders) {
   */
      ImmutableList<NameMatcher> nameMatchers = nameMatchersBuilder.build();
 *
            requiredMatch == null || !requiredMatch,
      );

import java.util.Set;
        staleAge = MAX_AGE_NANOS;
import com.google.common.base.Strings;
      Map<String, String> rawExtraKeys =
    if (keys.size() != nameMatchers.size() + constantKeys.size() + EXTRA_KEY_NAMES.size()) {
      ImmutableList<GrpcKeyBuilder> grpcKeybuilders =
    keys.addAll(EXTRA_KEY_NAMES);

      }
    }
/*
import com.google.common.collect.ImmutableList;
   */
    protected Map<String, Object> doBackward(RouteLookupConfig routeLookupConfig) {
  private RlsProtoConverters() {}
          .build();
      // Clamp staleAge to <= 5
}
import java.util.List;
          .defaultTarget(defaultTarget)
      List<?> rawRawHeaders = JsonUtil.getList(keyBuilder, "headers");
      // Validate grpc_keybuilders
import io.grpc.rls.RlsProtoData.ExtraKeys;
          .cacheSizeBytes(cacheSize)
  private static final long MAX_AGE_NANOS = MINUTES.toNanos(5);
          .setHeaderData(routeLookupResponse.getHeaderData())
    }
      checkArgument(cacheSize > 0, "cacheSize must be positive");
              .putAllKeyMap(routeLookupRequest.keyMap())
    }
      }
  private static void checkUniqueKey(List<NameMatcher> nameMatchers, Set<String> constantKeys) {
    }
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
import javax.annotation.Nullable;
 */
    @Override
   * RlsProtoData.RouteLookupResponse}.
 * Copyright 2020 The gRPC Authors
          RlsProtoData.RouteLookupRequest.Reason.valueOf(routeLookupRequest.getReason().name())
      checkArgument(
      return GrpcKeyBuilder.create(
      ImmutableList.of("host", "service", "method");
      checkUniqueKey(nameMatchers, constantKeys.keySet());
              routeLookupResponse.getHeaderData());
      // If staleAge is not set, clamp maxAge to <= 5.
 * limitations under the License.
  private static final class GrpcKeyBuilderConverter {
 * distributed under the License is distributed on an "AS IS" BASIS,
    checkArgument(keys.add(key), "duplicate " + keyType + " key in grpc_keybuilders: " + key);
import io.grpc.rls.RlsProtoData.NameMatcher;

      checkArgument(!Strings.isNullOrEmpty(lookupService), "lookupService must not be empty");
      long timeout = orDefault(
  private static final ImmutableList<String> EXTRA_KEY_NAMES =
  static final class RouteLookupResponseConverter
        constantKeys = ImmutableMap.of();
      for (GrpcKeyBuilder keyBuilder : grpcKeybuilders) {
import static com.google.common.base.Preconditions.checkArgument;
import java.net.URI;
      List<?> rawRawNames = JsonUtil.getList(keyBuilder, "names");
      ImmutableList.Builder<GrpcKeyBuilder> keyBuilderList = ImmutableList.builder();
      ExtraKeys extraKeys = ExtraKeys.DEFAULT;
import java.util.Map;
  }
    for (NameMatcher nameMatcher :  nameMatchers) {
          RlsProtoData.RouteLookupResponse.create(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
      return keyBuilderList.build();
import com.google.common.collect.ImmutableMap;
        nameMatchersBuilder.add(matcher);
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder;
    Set<String> keys = new HashSet<>(constantKeys);
      } catch (URISyntaxException e) {
    }
      if (staleAge == null || staleAge > MAX_AGE_NANOS) {
    protected RouteLookupConfig doForward(Map<String, ?> json) {
    }
        checkArgument(
      ImmutableList.Builder<Name> namesBuilder = ImmutableList.builder();
    private static String keyToString(ExtraKeys extraKeys) {
    @Override
          rawRawHeaders == null
import io.grpc.lookup.v1.RouteLookupResponse;
          (Map<String, String>) JsonUtil.getObject(keyBuilder,  "constantKeys");
      }

      return RlsProtoData.RouteLookupRequest.create(


        checkArgument(!Strings.isNullOrEmpty(serviceName), "service must not be empty or null");
      Long staleAge = JsonUtil.getStringAsDuration(json, "staleAge");
 *
          checkKeys(keys, key, "constant");
      Long maxAge = JsonUtil.getStringAsDuration(json, "maxAge");
            rawExtraKeys.get("host"), rawExtraKeys.get("service"), rawExtraKeys.get("method"));
      }
        }
      if (rawExtraKeys != null) {
      String lookupService = JsonUtil.getString(json, "lookupService");
 * You may obtain a copy of the License at
        Boolean requiredMatch = JsonUtil.getBoolean(rawHeader, "requiredMatch");
    @Override
      return RouteLookupResponse.newBuilder()
      long cacheSize = orDefault(JsonUtil.getNumberAsLong(json, "cacheSizeBytes"), MAX_CACHE_SIZE);
            "The lookupService field is not valid URI: " + lookupService, e);
          rawRawNames != null && !rawRawNames.isEmpty(),
      return
    @SuppressWarnings("unchecked")
import io.grpc.internal.JsonUtil;
        maxAge = MAX_AGE_NANOS;
   * RouteLookupConfigConverter converts between json map to {@link RouteLookupConfig}.
    }
      }
            "requiredMatch shouldn't be specified for gRPC");
    protected RlsProtoData.RouteLookupResponse doForward(RouteLookupResponse routeLookupResponse) {
  private static void checkKeys(Set<String> keys, String key, String keyType) {


  static final class RouteLookupRequestConverter
  /**


  }
        URI unused = new URI(lookupService);

  /**
        NameMatcher matcher = NameMatcher.create(
          .addAllTargets(routeLookupResponse.targets())
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder.Name;

import java.net.URISyntaxException;
        }
              ImmutableList.copyOf(routeLookupResponse.getTargetsList()),
import static com.google.common.base.Preconditions.checkNotNull;
        namesBuilder.add(Name.create(serviceName, JsonUtil.getString(rawName, "method")));
          .maxAgeInNanos(maxAge)
  }
      throw new UnsupportedOperationException();
      Map<String, String> constantKeys =
      }
          checkArgument(names.add(name), "duplicate names in grpc_keybuilders: " + name);
          ImmutableMap.copyOf(routeLookupRequest.getKeyMapMap()),
        checkArgument(keys.add(extraKeyStr),
            JsonUtil.getString(rawHeader, "key"),
   * RouteLookupRequestConverter converts between {@link RouteLookupRequest} and {@link
