import java.util.stream.Collectors;

 * you may not use this file except in compliance with the License.
      case NUMBER_VALUE:

        return null;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Converter for Protobuf {@link Struct} to JSON-like {@link Map}.
 * Copyright 2024 The gRPC Authors
 * limitations under the License.
        return value.getStringValue();
        return value.getBoolValue();
  private ProtobufJsonConverter() {}
import io.grpc.Internal;
            .collect(Collectors.toList());
    switch (value.getKindCase()) {
      case STRUCT_VALUE:
 */
/**
  private static Object convertValue(Value value) {
        return convertToJson(value.getStructValue());
 * Unless required by applicable law or agreed to in writing, software
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Map<String, Object> result = new HashMap<>();
 * You may obtain a copy of the License at
    }
/*

        throw new IllegalArgumentException("Unknown Value type: " + value.getKindCase());

      case NULL_VALUE:
        return value.getNumberValue();
import com.google.protobuf.Struct;
  public static Map<String, Object> convertToJson(Struct struct) {
package io.grpc.xds.internal;
@Internal
            .map(ProtobufJsonConverter::convertValue)
import java.util.Map;
 *
import com.google.protobuf.Value;
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
 */
      default:
      case LIST_VALUE:
 *
      case STRING_VALUE:
import java.util.HashMap;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * See the License for the specific language governing permissions and
    }
    for (Map.Entry<String, Value> entry : struct.getFieldsMap().entrySet()) {
public final class ProtobufJsonConverter {
    return result;
      case BOOL_VALUE:
 *
      result.put(entry.getKey(), convertValue(entry.getValue()));
        return value.getListValue().getValuesList().stream()
}
