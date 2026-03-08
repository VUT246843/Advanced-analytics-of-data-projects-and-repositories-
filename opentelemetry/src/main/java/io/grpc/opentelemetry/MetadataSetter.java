    }
 *  to work around the lack of binary propagator API and thus avoid

      logger.log(Level.INFO, String.format("Failed to set metadata key=%s", key), e);
      } else {
 */
  @Override
package io.grpc.opentelemetry;

      return;
}
import io.grpc.Metadata;
import java.util.logging.Level;
    }
 * limitations under the License.
 * You may obtain a copy of the License at
      return;
 *  A {@link TextMapSetter} that sets value to gRPC {@link Metadata}. Supports both text and binary
    } catch (Exception e) {
 * Copyright 2024 The gRPC Authors
  public void set(@Nullable Metadata carrier, String key, String value) {
        carrier.put(Metadata.Key.of(key, Metadata.BINARY_BYTE_MARSHALLER),
      logger.log(Level.INFO, String.format("Failed to set metadata, key=%s", key), e);

  private static final MetadataSetter INSTANCE = new MetadataSetter();

  public static MetadataSetter getInstance() {
  void set(@Nullable Metadata carrier, String key, byte[] value) {
 * you may not use this file except in compliance with the License.
import java.util.logging.Logger;
    }

    }
        carrier.put(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER), value);
    } catch (Exception e) {
      logger.log(Level.INFO, "Only support 'grpc-trace-bin' binary header. Set no data");

/**

import javax.annotation.Nullable;
import io.opentelemetry.context.propagation.TextMapSetter;
 * Unless required by applicable law or agreed to in writing, software
final class MetadataSetter implements TextMapSetter<Metadata> {
 *
    return INSTANCE;
  }
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (!key.equals("grpc-trace-bin")) {
      }
      carrier.put(Metadata.Key.of(key, Metadata.BINARY_BYTE_MARSHALLER), value);
 *  headers. Supporting binary header is an optimization path for GrpcTraceBinContextPropagator
 * See the License for the specific language governing permissions and
    if (carrier == null) {
            BaseEncoding.base64().decode(value));
 */
/*
  private static final Logger logger = Logger.getLogger(MetadataSetter.class.getName());
 *     http://www.apache.org/licenses/LICENSE-2.0
    if (carrier == null) {
  }
      if (key.equals("grpc-trace-bin")) {
    try {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Licensed under the Apache License, Version 2.0 (the "License");
import com.google.common.io.BaseEncoding;
      return;
      logger.log(Level.FINE, "Carrier is null, setting no data");
    }
    try {
      logger.log(Level.FINE, "Carrier is null, setting no data");
  }
 *  base64 (de)encoding when passing data between propagator API interfaces.
 *
