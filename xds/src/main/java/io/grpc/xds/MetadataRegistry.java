/*

import io.grpc.xds.client.XdsResourceType.ResourceInvalidException;
  }
  private static final MetadataRegistry INSTANCE = new MetadataRegistry();
 * distributed under the License is distributed on an "AS IS" BASIS,
    registerParser(new AddressMetadataParser());
    ImmutableMap<String, Object> intermediateParsedMetadata = parsedMetadata.build();
  /**
 * You may obtain a copy of the License at
  static MetadataRegistry getInstance() {
 * Licensed under the Apache License, Version 2.0 (the "License");

 *
import com.google.protobuf.Any;
      if (parser != null) {
 * allowing for the parsing of different metadata types.
  private MetadataRegistry() {
  }
    registerParser(new AudienceMetadataParser());
  void removeParser(MetadataValueParser parser) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        Struct structValue = entry.getValue();
      }
import io.envoyproxy.envoy.config.core.v3.Metadata;

     * @return the parsed metadata value.

  }
  MetadataValueParser findParser(String typeUrl) {
import java.util.Map;
    return INSTANCE;
  }
     * @param any the {@link Any} object to parse.
import io.grpc.xds.GcpAuthenticationFilter.AudienceMetadataParser;
import com.google.protobuf.Struct;
  }
                  key, value.getTypeUrl(), e.getMessage()), e);
      Any value = entry.getValue();
    for (Map.Entry<String, Any> entry : metadata.getTypedFilterMetadataMap().entrySet()) {
   * @param metadata the {@link Metadata} containing the fields to parse.
      if (!intermediateParsedMetadata.containsKey(key)) {
   *   Envoy metadata documentation </a> for details.
    /**
        } catch (ResourceInvalidException e) {
     * @throws ResourceInvalidException if the parsing fails.

   * Parses cluster metadata into a structured map.
     */
    // Process filter_metadata for remaining keys
    // building once to reuse in the next loop

     * Parses the given {@link Any} object into a specific metadata value.
    Object parse(Any any) throws ResourceInvalidException;
  }
    String getTypeUrl();
}
   *
          parsedMetadata.put(key, parsedValue);
          throw new ResourceInvalidException(
          Object parsedValue = parser.parse(value);
import java.util.HashMap;
    // Process typed_filter_metadata
 * See the License for the specific language governing permissions and
    }
 *
import io.grpc.xds.XdsEndpointResource.AddressMetadataParser;
  public ImmutableMap<String, Object> parseMetadata(Metadata metadata)
 * Unless required by applicable law or agreed to in writing, software
 * Registry for parsing cluster metadata values.
 */
  void registerParser(MetadataValueParser parser) {
        parsedMetadata.put(key, jsonValue);
 *

      }
import io.grpc.xds.internal.ProtobufJsonConverter;
        Object jsonValue = ProtobufJsonConverter.convertToJson(structValue);
   * @throws ResourceInvalidException if parsing {@code typed_filter_metadata} fails.
    supportedParsers.remove(parser.getTypeUrl());
    ImmutableMap.Builder<String, Object> parsedMetadata = ImmutableMap.builder();

package io.grpc.xds;
      String key = entry.getKey();
 * Copyright 2024 The gRPC Authors
   *

  @VisibleForTesting
 */
import com.google.common.annotations.VisibleForTesting;
  private final Map<String, MetadataValueParser> supportedParsers = new HashMap<>();
      MetadataValueParser parser = findParser(value.getTypeUrl());
    return parsedMetadata.build();

        try {

   * <a href="https://github.com/envoyproxy/envoy/blob/main/api/envoy/config/core/v3/base.proto#L217-L259">
      String key = entry.getKey();
 * limitations under the License.
import com.google.common.collect.ImmutableMap;
final class MetadataRegistry {

/**

   * <p>Values in {@code typed_filter_metadata} take precedence over
 *
      throws ResourceInvalidException {
 *     http://www.apache.org/licenses/LICENSE-2.0
              String.format("Failed to parse metadata key: %s, type: %s. Error: %s",
 * <p>This class maintains a mapping of type URLs to {@link MetadataValueParser} instances,
   * {@code filter_metadata} when keys overlap, following Envoy API behavior. See
   */

 * you may not use this file except in compliance with the License.
    for (Map.Entry<String, Struct> entry : metadata.getFilterMetadataMap().entrySet()) {
    return supportedParsers.get(typeUrl);
  interface MetadataValueParser {
   * @return an immutable map of parsed metadata.
    supportedParsers.put(parser.getTypeUrl(), parser);
    }
  }

        }
     *

