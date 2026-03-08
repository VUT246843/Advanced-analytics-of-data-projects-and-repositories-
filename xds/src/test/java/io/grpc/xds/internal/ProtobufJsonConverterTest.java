  }
            .setStructValue(Struct.newBuilder()
@RunWith(JUnit4.class)

        .putFields("numberKey", Value.newBuilder().setNumberValue(123.45).build())
import java.util.Map;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test(expected = IllegalArgumentException.class)
    Map<String, Object> result = ProtobufJsonConverter.convertToJson(emptyStruct);
 * Unless required by applicable law or agreed to in writing, software
 */
    Struct struct = Struct.newBuilder()
    goldenResult.put("numberKey", 123.45);
        .build();
    ProtobufJsonConverter.convertToJson(

            .build())
            .build())
                .build())
import java.util.Arrays;
        .putFields("listKey", Value.newBuilder()
        .putFields("boolKey", Value.newBuilder().setBoolValue(true).build())
  }
                .build())
    goldenResult.put("boolKey", true);
    goldenResult.put("stringKey", "stringValue");
                .addValues(Value.newBuilder().setNumberValue(1).build())
 *
 *
    Value unknownValue = Value.newBuilder().build(); // Default instance with no kind case set.
package io.grpc.xds.internal;
import com.google.protobuf.Value;
import com.google.protobuf.ListValue;
}
    goldenResult.put("structKey", ImmutableMap.of("nestedKey", "nestedValue"));
 * limitations under the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.junit.Assert.assertEquals;
    Map<String, Object> goldenResult = new HashMap<>();
                .addValues(Value.newBuilder().setBoolValue(false).build())
 * See the License for the specific language governing permissions and


/*
        .putFields("nullKey", Value.newBuilder().setNullValueValue(0).build())
import static com.google.common.truth.Truth.assertThat;
import java.util.HashMap;
                .addValues(Value.newBuilder().setStringValue("two").build())
    Struct emptyStruct = Struct.newBuilder().build();
    assertEquals(goldenResult, result);
        Struct.newBuilder().putFields("unknownKey", unknownValue).build());
 *
            .setListValue(ListValue.newBuilder()
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    Map<String, Object> result = ProtobufJsonConverter.convertToJson(struct);
  public void testUnknownValueType() {

        .putFields("stringKey", Value.newBuilder().setStringValue("stringValue").build())
import com.google.common.collect.ImmutableMap;
  @Test
public class ProtobufJsonConverterTest {
                .putFields("nestedKey", Value.newBuilder().setStringValue("nestedValue").build())
 * You may obtain a copy of the License at
import com.google.protobuf.Struct;
  public void testStructWithValues() {
import org.junit.runner.RunWith;
 * you may not use this file except in compliance with the License.
  }
    goldenResult.put("listKey", Arrays.asList(1.0, "two", false));
        .putFields("structKey", Value.newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(result).isEmpty();


import org.junit.runners.JUnit4;


 * Copyright 2024 The gRPC Authors
  public void testEmptyStruct() {
import org.junit.Test;
    goldenResult.put("nullKey", null);

