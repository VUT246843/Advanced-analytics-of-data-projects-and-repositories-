  @Nullable
  public Iterable<String> keys(Metadata carrier) {
        byte[] value = carrier.get(Metadata.Key.of(key, Metadata.BINARY_BYTE_MARSHALLER));
  private static final MetadataGetter INSTANCE = new MetadataGetter();
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
 *  base64 (de)encoding when passing data between propagator API interfaces.
    }
      logger.log(Level.FINE, "Only support 'grpc-trace-bin' binary header. Get no data");
    }
  @Override
 *
}
 *     http://www.apache.org/licenses/LICENSE-2.0

    try {
final class MetadataGetter implements TextMapGetter<Metadata> {

        if (value == null) {
      return carrier.get(Metadata.Key.of(key, Metadata.BINARY_BYTE_MARSHALLER));
  public String get(@Nullable Metadata carrier, String key) {

    }
        return carrier.get(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER));
      logger.log(Level.FINE, "Carrier is null, getting no data");
import java.util.logging.Logger;
  }
 *
  }
package io.grpc.opentelemetry;
      return null;

    } catch (Exception e) {
    if (carrier == null) {
      logger.log(Level.FINE, String.format("Failed to get metadata key %s", key), e);
      return null;
    return INSTANCE;
      } else {
 */
    }
import static io.grpc.InternalMetadata.BASE64_ENCODING_OMIT_PADDING;
import java.util.logging.Level;
  public byte[] getBinary(@Nullable Metadata carrier, String key) {
 *
        return BASE64_ENCODING_OMIT_PADDING.encode(value);
import io.opentelemetry.context.propagation.TextMapGetter;

    }
 * Copyright 2024 The gRPC Authors
  public static MetadataGetter getInstance() {
import javax.annotation.Nullable;
  }
  @Nullable
 * limitations under the License.
import io.grpc.Metadata;
    try {
/**
      return null;
      }
 * Unless required by applicable law or agreed to in writing, software
 *  A TextMapGetter that reads value from gRPC {@link Metadata}. Supports both text and binary
    } catch (Exception e) {

      return null;
/*
 * you may not use this file except in compliance with the License.
 *  to work around the lack of binary propagator API and thus avoid
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Licensed under the Apache License, Version 2.0 (the "License");
    return carrier.keys();
 *  headers. Supporting binary header is an optimization path for GrpcTraceBinContextPropagator
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        }
  private static final Logger logger = Logger.getLogger(MetadataGetter.class.getName());

          return null;
      return null;
  }
      logger.log(Level.FINE, String.format("Failed to get metadata key %s", key), e);
    if (!key.equals("grpc-trace-bin")) {
  @Override


      if (key.equals("grpc-trace-bin")) {
      logger.log(Level.FINE, "Carrier is null, getting no data");
    if (carrier == null) {
