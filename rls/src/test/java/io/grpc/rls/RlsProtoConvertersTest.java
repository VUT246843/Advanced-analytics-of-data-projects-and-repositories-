        + "        }\n"
        + "    {\n"
        RlsProtoData.RouteLookupResponse.create(ImmutableList.of("target"), "some header data");
        + "        \"constKey1\": \"value1\"\n"
      fail("Exception expected");
        + "  \"staleAge\": \"240s\",\n"
        + "        },\n"
import io.grpc.rls.RlsProtoData.RouteLookupConfig;
            .lookupService("service1")
            .build();

    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
  public void convert_jsonRlsConfig_clampMaxAgeIfStaleAgeMissing() throws IOException {
      fail("Exception expected");
        + "  \"grpcKeybuilders\": [\n"
 * Unless required by applicable law or agreed to in writing, software
        + "          \"optional\": true\n"
 *
        + "  \"lookupService\": \"service1\",\n"
        + "  \"lookupServiceTimeout\": \"2s\",\n"
    String jsonStr = "{\n"
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
        + "    }\n"
        RouteLookupConfig.builder()
        + "      ]\n"
    } catch (IllegalArgumentException e) {
        + "}";
  @Test
        + "  \"validTargets\": [\"a valid target\"],"
      assertThat(e).hasMessageThat().contains("each keyBuilder must have at least one name");
        + "        {\n"
  }
        + "    }\n"
        + "          \"service\": \"service1\"\n"
        + "        }\n"
import io.grpc.lookup.v1.RouteLookupRequest;
 *
        + "          \"key\": \"id\","
    String jsonStr = "{\n"
    @SuppressWarnings("unchecked")
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        + "        {\n"
                    ExtraKeys.DEFAULT,
                    ImmutableMap.of("constKey1", "value1"))))
    } catch (IllegalArgumentException e) {
        + "      ],\n"
            .maxAgeInNanos(TimeUnit.MINUTES.toNanos(5))
    String jsonStr = "{\n"
    assertThat(proto.getTargetType()).isEqualTo("grpc");
                GrpcKeyBuilder.create(
    @SuppressWarnings("unchecked")
        + "    {\n"
        + "          \"optional\": true\n"
                        NameMatcher.create("user", ImmutableList.of("User", "Parent")),
        + "        }\n"
        + "      ]\n"
      assertThat(e).hasMessageThat().contains("must have at least one GrpcKeyBuilder");
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "  \"cacheSizeBytes\": \"1000\",\n"
 * See the License for the specific language governing permissions and
    RlsProtoData.RouteLookupResponse object =
  public void convert_toResponseProto() {
        + "          \"optional\": true\n"
        + "          \"method\": \"create\"\n"
        + "        {\n"
        + "  \"staleAge\": \"240s\",\n"
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);


        + "        }\n"
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
                GrpcKeyBuilder.create(
                    ImmutableList.of(

        + "  \"staleAge\": \"400s\",\n"
        + "        {\n"
        + "          \"key\": \"id\","
        + "          \"names\": [\"User\", \"Parent\"],\n"

        + "      \"headers\": [\n"
    } catch (IllegalArgumentException e) {
        + "  \"validTargets\": [\"a valid target\"],"
import com.google.common.collect.ImmutableMap;
        + "          \"method\": \"*\"\n"
  }
        + "      ],\n"
        + "    {\n"
  @Test

      converter.convert(parsedJson);
        + "        }\n"
        + "        {\n"
        + "        }\n"
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
  @Test
        + "      ],\n"

        + "  ],\n"
        + "  \"lookupServiceTimeout\": \"2s\",\n"
    Converter<RlsProtoData.RouteLookupRequest, RouteLookupRequest> converter =
        + "          \"service\": \"service1\",\n"
      fail("Exception expected");
        + "    {\n"
                    ImmutableList.of(
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
        + "  \"staleAge\": \"240s\",\n"
        + "  \"validTargets\": [\"a valid target\"],"
            .lookupService("service1")
            .grpcKeybuilders(ImmutableList.of(
        + "          \"service\": \"service1\",\n"
  }
        + "          \"names\": [\"User\", \"Parent\"],\n"
        + "        }\n"
            .grpcKeybuilders(ImmutableList.of(
  }
        + "      ],\n"
        + "          \"key\": \"user\","

        + "  \"maxAge\": \"300s\",\n"
                GrpcKeyBuilder.create(

        + "  \"cacheSizeBytes\": \"1000\",\n"
    String jsonStr = "{\n"
        + "    {\n"
    String jsonStr = "{\n"
            .staleAgeInNanos(TimeUnit.MINUTES.toNanos(5))
    @SuppressWarnings("unchecked")
  }
        + "  \"grpcKeybuilders\": [\n"
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
        + "        },\n"
        + "        \"host\": \"host-key\",\n"
    RouteLookupResponse proto = converter.convert(object);
import io.grpc.rls.RlsProtoConverters.RouteLookupConfigConverter;
                        NameMatcher.create("user", ImmutableList.of("User", "Parent")),
  @Test

            .staleAgeInNanos(TimeUnit.SECONDS.toNanos(240))
        + "          \"optional\": true\n"
        + "        {\n"
        + "  \"staleAge\": \"240s\",\n"

        + "      \"headers\": [\n"
import io.grpc.rls.RlsProtoData.ExtraKeys;
        + "        {\n"
        + "          \"key\": \"id\","
        + "        {\n"

    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);

 *
        + "          \"names\": [\"User\", \"Parent\"],\n"
                    ImmutableList.of(Name.create("service1", "create")),
        + "          \"optional\": true\n"
        + "        }\n"
public class RlsProtoConvertersTest {
import org.junit.runners.JUnit4;
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "  ],\n"
        + "          \"optional\": true\n"
        + "    }\n"
  public void convert_jsonRlsConfig_staleAgeCappedByMaxAge() throws IOException {
            .grpcKeybuilders(ImmutableList.of(
      converter.convert(parsedJson);
    RouteLookupConfig converted = converter.convert(parsedJson);
    assertThat(converted).isEqualTo(expectedConfig);
    } catch (IllegalArgumentException e) {
        + "        {\n"
  }
    RouteLookupRequest proto = converter.convert(requestObject);
package io.grpc.rls;
        new RouteLookupResponseConverter().reverse();
    assertThat(proto.getKeyMapMap()).containsExactly("key1", "val1");
                GrpcKeyBuilder.create(
import io.grpc.rls.RlsProtoConverters.RouteLookupResponseConverter;
      converter.convert(parsedJson);
                    ImmutableMap.<String, String>of())))
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        + "    {\n"
        + "        {\n"
        + "          \"key\": \"user\","
            .maxAgeInNanos(TimeUnit.SECONDS.toNanos(300))
import static org.junit.Assert.fail;
        + "    },\n"
        + "}";
        + "          \"names\": [\"User\", \"Parent\"],\n"
                    ImmutableList.of(Name.create("service1", "create")),
        + "      \"names\": [\n"
        + "          \"method\": \"create\"\n"
  public void convert_toRequestObject() {
        + "      ]\n"
                GrpcKeyBuilder.create(
        + "          \"names\": [\"X-Google-Id\"],\n"
        + "          \"names\": [\"X-Google-Id\"],\n"
                    ExtraKeys.DEFAULT,
        .build();

    assertThat(converted).isEqualTo(expectedConfig);
                        NameMatcher.create("user", ImmutableList.of("User", "Parent")),
            .lookupService("service1")
      converter.convert(parsedJson);
        + "          \"optional\": true\n"
        + "          \"names\": [\"X-Google-Id\"],\n"
                        NameMatcher.create("id", ImmutableList.of("X-Google-Id"))),
import io.grpc.rls.RlsProtoConverters.RouteLookupRequestConverter;
    @SuppressWarnings("unchecked")
  @Test
        + "    }\n"
        + "  \"grpcKeybuilders\": [\n"
                    ExtraKeys.DEFAULT,
        + "          \"names\": [\"X-Google-Id\"],\n"
        + "          \"optional\": true\n"
    @SuppressWarnings("unchecked")
  @Test
  @Test
        + "  \"lookupServiceTimeout\": \"2s\",\n"
    Converter<RouteLookupResponse, RlsProtoData.RouteLookupResponse> converter =

            .lookupServiceTimeoutInNanos(TimeUnit.SECONDS.toNanos(2))
        + "  \"grpcKeybuilders\": [\n"
    }
        + "          \"optional\": true\n"
  @Test
        + "    {\n"
    String jsonStr = "{\n"
        + "          \"optional\": true\n"
        + "      \"names\": [\n"
        + "      \"headers\": [\n"
        + "  \"cacheSizeBytes\": \"1000\",\n"
                    ImmutableList.of(
        + "  \"cacheSizeBytes\": \"1000\",\n"
            .lookupServiceTimeoutInNanos(TimeUnit.SECONDS.toNanos(2))
  }
        + "  \"validTargets\": [\"a valid target\"],"
        + "  \"maxAge\": \"300s\",\n"
        + "          \"method\": \"create\"\n"
        .build();
        + "      ]\n"
            .lookupService("service1")

 */

        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        + "        {\n"
  }

        + "          \"key\": \"service\","  // duplicate to extra_keys
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder.Name;
        + "        }\n"
        + "          \"names\": [\"X-Google-Id\"],\n"
                    ExtraKeys.DEFAULT,
        + "          \"optional\": true\n"
      assertThat(e).hasMessageThat().contains("service must not be empty or null");
        + "      \"names\": [\n"
 *     http://www.apache.org/licenses/LICENSE-2.0
        RouteLookupConfig.builder()
        + "}";
    }
        new RouteLookupResponseConverter();
        + "    }\n"
    @SuppressWarnings("unchecked")
        + "    {\n"

    assertThat(proto.getHeaderData()).isEqualTo("some header data");
        + "        {\n"
        + "      \"names\": [\n"
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "        {\n"
            .cacheSizeBytes(1000)
        + "      \"headers\": [\n"
                        NameMatcher.create("user", ImmutableList.of("User", "Parent")),
        + "      \"names\": [\n"
        + "    {\n"

                    ImmutableMap.<String, String>of())))
      fail("Exception expected");
        + "        }\n"

        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
            .lookupServiceTimeoutInNanos(TimeUnit.SECONDS.toNanos(2))
        + "}";
import org.junit.Test;
        + "      ],\n"
        + "        {\n"
            RlsProtoData.RouteLookupRequest.Reason.REASON_MISS);
        + "          \"method\": \"create\"\n"
      assertThat(e).hasMessageThat().contains("to specify staleAge, must have maxAge");
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        + "      \"headers\": [\n"
                    ImmutableMap.<String, String>of())))
    RouteLookupConfig expectedConfig =
        + "          \"method\": \"create\"\n"
        + "  \"staleAge\": \"240s\",\n"
  @Test
            .cacheSizeBytes(5 * 1024 * 1024)
        + "}";
                GrpcKeyBuilder.create(
        + "  ],\n"
        + "        },\n"
        + "  \"maxAge\": \"350s\",\n" // Exceeds 5m limit
    @SuppressWarnings("unchecked")
    assertThat(converted).isEqualTo(expectedConfig);
            .grpcKeybuilders(ImmutableList.of(
        + "        }\n"
        + "  \"maxAge\": \"350s\",\n"
    try {
 * distributed under the License is distributed on an "AS IS" BASIS,
            .build();
        + "          \"key\": \"user\","
    }
        + "      ],\n"
        + "          \"key\": \"user\","
        + "        {\n"
        + "  \"validTargets\": [\"a valid target\"],"
        + "        \"method\": \"method-key\"\n"
  }

            .defaultTarget("us_east_1.cloudbigtable.googleapis.com")
        + "}";
        + "        \"host\": \"host-key\",\n"
        + "}";
            .defaultTarget("us_east_1.cloudbigtable.googleapis.com")
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
        + "  ],\n"
        + "}";
  @Test
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
        + "          \"key\": \"id\","
        + "      ],\n"
  public void convert_jsonRlsConfig_emptyKeyBuilders()  throws IOException {
    assertThat(object.keyMap()).containsExactly("key1", "val1");
        + "        {\n"
  @Test

        + "  ],\n"
    RouteLookupConfig expectedConfig =

        .putKeyMap("key1", "val1")
                    ExtraKeys.create("host-key", "service-key", "method-key"),
        + "          \"names\": [\"X-Google-Id\"],\n"
        + "        \"service\": \"service-key\",\n"
        + "  \"cacheSizeBytes\": \"1000\",\n"
        + "      \"names\": [\n"
        + "          \"optional\": true\n"
        + "    {\n"
        + "        {\n"
        + "        }\n"
  public void convert_jsonRlsConfig_keysNotUnique() throws IOException {
        + "      }, \n"
        + "        },\n"
        + "          \"key\": \"user\","
        + "          \"key\": \"user\","
        .setHeaderData("some header data")
    try {
                    ImmutableMap.<String, String>of()),
            .maxAgeInNanos(TimeUnit.SECONDS.toNanos(350)) // Should not be clamped
        + "  \"lookupService\": \"service1\",\n"
 * you may not use this file except in compliance with the License.
        + "      ]\n"
            .build();
        + "        },\n"
    }
        + "        },\n"

            .defaultTarget("us_east_1.cloudbigtable.googleapis.com")
        + "          \"service\": \"service1\",\n"
        + "        {\n"
        + "    {\n"
        + "      \"names\": [\n"
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        + "}";
        + "          \"service\": \"service3\",\n"
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
        + "          \"method\": \"*\"\n"
        + "        }\n"
        + "        {\n"
        + "  \"validTargets\": [\"a valid target\"],"
            .staleAgeInNanos(TimeUnit.MINUTES.toNanos(5))
                    ImmutableList.of(
        + "  \"cacheSizeBytes\": \"1000\",\n"
  public void convert_jsonRlsConfig_keyBuilderWithoutName() throws IOException {
    @SuppressWarnings("unchecked")
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
        + "  \"lookupService\": \"service1\",\n"
    RouteLookupConfig expectedConfig =
        + "      ]\n"
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "          \"key\": \"id\","
      converter.convert(parsedJson);
            .defaultTarget("us_east_1.cloudbigtable.googleapis.com")
      converter.convert(parsedJson);
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
      assertThat(e).hasMessageThat()
import static com.google.common.truth.Truth.assertThat;
                    ImmutableMap.<String, String>of()),
        + "  \"validTargets\": [\"a valid target\"],"
        + "      ],\n"
        + "    }\n"
        + "          \"service\": \"service1\"\n"
 * Licensed under the Apache License, Version 2.0 (the "License");
        + "    },\n"
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);

        + "    }\n"

        + "      ]\n"

        + "          \"key\": \"password\","
    try {
        + "          \"names\": [\"User\", \"Parent\"],\n"
  }
  public void convert_jsonRlsConfig_nameWithoutService() throws IOException {
            .lookupServiceTimeoutInNanos(TimeUnit.SECONDS.toNanos(2))
        + "      \"names\": [\n"
    assertThat(converted).isEqualTo(expectedConfig);
  public void convert_jsonRlsConfig_defaultValues() throws IOException {
            .staleAgeInNanos(TimeUnit.SECONDS.toNanos(300)) // Should be clamped to max 300s
        + "        },\n"
        + "          \"service\": \"service1\",\n"
        + "  \"grpcKeybuilders\": [\n"
    assertThat(converted).isEqualTo(expectedConfig);
                    ImmutableList.of(Name.create("service1", "create")),
  public void convert_toRequestProto() {
                        NameMatcher.create("id", ImmutableList.of("X-Google-Id"))),
import com.google.common.base.Converter;
        + "          \"optional\": true\n"
        + "      \"names\": [\n"
  }
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        + "        },\n"
        + "          \"key\": \"user\","
        + "      ]\n"
        + "  \"cacheSizeBytes\": \"1000\",\n"
        + "  \"lookupService\": \"service1\",\n"
    RlsProtoData.RouteLookupRequest requestObject =
        + "          \"names\": [\"User\", \"Parent\"],\n"
  }
            .cacheSizeBytes(1000)
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder;
        + "  \"grpcKeybuilders\": [\n"
            // Should be clamped to 300s (5m) because staleAge is missing
            .maxAgeInNanos(TimeUnit.MINUTES.toNanos(5))
        + "  \"cacheSizeBytes\": \"1000\",\n"
/*
            .build();
        + "        },\n"
        + "  ],\n"
        + "          \"service\": \"service3\",\n"
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
        + "      }, \n"
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "  \"staleAge\": \"240s\",\n"
        .addTargets("target")
        + "        \"service\": \"service-key\",\n"
        + "      ],\n"
        + "          \"method\": \"*\"\n"
            .defaultTarget("us_east_1.cloudbigtable.googleapis.com")
                        NameMatcher.create("id", ImmutableList.of("X-Google-Id"))),
import java.io.IOException;
                        NameMatcher.create("user", ImmutableList.of("User", "Parent"))),
        + "        {\n"
    }
        + "        {\n"
    assertThat(proto.getTargetsList()).containsExactly("target");
    Converter<RouteLookupRequest, RlsProtoData.RouteLookupRequest> converter =
        + "      ]\n"
        + "          \"key\": \"id\","
        + "      \"headers\": [\n"
                        NameMatcher.create("id", ImmutableList.of("X-Google-Id"))),
        + "      \"constantKeys\": {\n"
  public void convert_jsonRlsConfig() throws IOException {
    String jsonStr = "{\n"
        + "          \"optional\": true\n"
        + "        {\n"
        + "    }\n"
        + "  \"cacheSizeBytes\": \"1000\",\n"
        + "  \"validTargets\": [\"a valid target\"],"
        + "      ],\n"
        + "      ]\n"
    RouteLookupConfig converted = converter.convert(parsedJson);
    try {
        + "  \"grpcKeybuilders\": [\n"
        + "          \"key\": \"user\","

  @Test
        + "  \"lookupService\": \"service1\",\n"
            .cacheSizeBytes(1000)
    }
        + "        }\n"
  public void convert_jsonRlsConfig_namesNotUnique() throws IOException {
        + "        {\n"
            .grpcKeybuilders(ImmutableList.of(
  @Test
                    ImmutableList.<NameMatcher>of(),
        + "          \"names\": [\"User\", \"Parent\"],\n"
        + "      \"extraKeys\": {\n"
 * Copyright 2020 The gRPC Authors
        + "  \"lookupService\": \"service1\",\n"
  }
        + "          \"names\": [\"User\", \"Parent\"],\n"
        + "  \"lookupService\": \"service1\",\n"
            .lookupServiceTimeoutInNanos(TimeUnit.SECONDS.toNanos(10))
        + "          \"names\": [\"User\", \"Parent\"],\n"
        + "  ],\n"
        + "          \"names\": [\"X-Google-Id\"],\n"
 * limitations under the License.
        + "          \"names\": [\"User\", \"Parent\"],\n"
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "          \"names\": [\"User\", \"Parent\"],\n"
        + "        {\n"
        + "  ],\n"
        + "      }\n"
        + "          \"names\": [\"X-Google-Id\"],\n"
import java.util.Map;

        + "          \"key\": \"password\","


        + "          \"key\": \"user\","
import java.util.concurrent.TimeUnit;
    RouteLookupConfig expectedConfig =
                    ImmutableList.of(Name.create("service3", "*")),


        + "  \"cacheSizeBytes\": \"1000\",\n"
        + "}";
        + "        }\n"
        + "      \"headers\": [\n"
            .staleAgeInNanos(TimeUnit.SECONDS.toNanos(300))
        + "        }\n"
    } catch (IllegalArgumentException e) {
        + "        },\n"
                GrpcKeyBuilder.create(
        + "      ],\n"
        + "  \"lookupService\": \"service1\",\n"
        + "      \"extraKeys\": {\n"
        + "  \"validTargets\": [\"a valid target\"],"
    try {
        + "      \"headers\": [\n"
        + "      \"constantKeys\": {\n"
        RlsProtoData.RouteLookupRequest.create(ImmutableMap.of("key1", "val1"),
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        + "        }\n"
    } catch (IllegalArgumentException e) {
        + "          \"optional\": true\n"
        + "        {\n"
        + "        },\n"
        + "        }\n"
      fail("Exception expected");
        new RouteLookupRequestConverter().reverse();
        + "          \"optional\": true\n"
        + "      \"names\": [\n"
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "          \"method\": \"create\"\n"

        + "          \"names\": [\"X-Google-Id\"],\n"
    RouteLookupConfig expectedConfig =
        + "        {\n"
        + "  \"grpcKeybuilders\": [],\n"
    assertThat(object.targets()).containsExactly("target");
        + "        {\n"
        + "  \"lookupService\": \"service1\",\n"
        + "          \"optional\": true\n"
    Converter<RlsProtoData.RouteLookupResponse, RouteLookupResponse> converter =
        + "      ]\n"
          .contains("duplicate names in grpc_keybuilders: Name{service=service1, method=create}");
        + "      \"headers\": ["
        + "        {\n"
        + "          \"key\": \"id\","
  public void convert_toResponseObject() {
        + "        {\n"
        + "        }\n"
        + "          \"method\": \"create\"\n"
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
        + "      \"names\": [\n"
        + "  \"grpcKeybuilders\": [\n"
            .build();
        RouteLookupConfig.builder()
        + "        {\n"
                    ImmutableMap.<String, String>of())))
                    ExtraKeys.DEFAULT,
            .maxAgeInNanos(TimeUnit.SECONDS.toNanos(300))
    String jsonStr = "{\n"
        + "          \"names\": [\"User\", \"Parent\"],\n"
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        + "    {\n"
        + "  \"grpcKeybuilders\": [\n"
        + "}";
    assertThat(object.getHeaderData()).isEqualTo("some header data");

    RouteLookupRequest proto = RouteLookupRequest.newBuilder()
                    ImmutableList.of(Name.create("service1", null)),
            .lookupService("service1")
        + "  \"validTargets\": [\"a valid target\"],"
        + "      \"names\": [\n"
        RouteLookupConfig.builder()
        + "      \"headers\": [\n"
        + "        {\n"
  public void convert_jsonRlsConfig_doNotClampMaxAgeIfStaleAgeIsSet() throws IOException {
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
      assertThat(e).hasMessageThat().contains("keys in KeyBuilder must be unique");
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
                        NameMatcher.create("password", ImmutableList.of("Password"))),
    RlsProtoData.RouteLookupResponse object = converter.convert(proto);
        + "        }\n"
        + "  \"staleAge\": \"240s\",\n"
        + "          \"optional\": true\n"
                    ImmutableList.of(
    RouteLookupConfig converted = converter.convert(parsedJson);
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
        RouteLookupConfig.builder()
        + "      \"names\": [\n"
  public void convert_jsonRlsConfig_staleAgeGivenWithoutMaxAge() throws IOException {
        + "          \"names\": [\"Password\"],\n"
        + "    }\n"
        + "        }\n"
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
            .cacheSizeBytes(1000)
        + "        {\n"
        + "  ],\n"
import io.grpc.rls.RlsProtoData.NameMatcher;
@RunWith(JUnit4.class)
        + "        {\n"
        + "  \"lookupService\": \"service1\",\n"
        + "          \"service\": \"service1\",\n"
        + "          \"key\": \"user\","
        + "      ],\n"
    try {
        + "        }\n"
        + "          \"method\": \"create\"\n"
        + "  \"lookupService\": \"service1\",\n"
    RouteLookupConfigConverter converter = new RouteLookupConfigConverter();
    String jsonStr = "{\n"
        + "        {\n"
        + "  \"staleAge\": \"310s\",\n"
 * You may obtain a copy of the License at
        + "      \"headers\": [\n"

        + "    },\n"
        + "          \"service\": \"service1\",\n"
        + "          \"optional\": true\n"
        + "        }\n"
                    ExtraKeys.DEFAULT,
    assertThat(proto.getReason()).isEqualTo(RouteLookupRequest.Reason.REASON_MISS);
        + "          \"optional\": true\n"
                        NameMatcher.create("user", ImmutableList.of("User", "Parent")),
        + "          \"service\": \"service1\",\n"

        + "  \"maxAge\": \"300s\",\n"

                    ImmutableList.of(
    RlsProtoData.RouteLookupRequest object = converter.convert(proto);
        + "      \"headers\": ["
        + "      ]\n"
        + "        {\n"
  }
        + "          \"key\": \"id\","
        + "    {\n"
    String jsonStr = "{\n"
        + "      ],\n"
        + "          \"optional\": true\n"
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
  @Test
                    ImmutableList.of(Name.create("service1", "*")),
        + "      ],\n"
    @SuppressWarnings("unchecked")
        + "  \"grpcKeybuilders\": [\n"
        + "        {\n"
import io.grpc.internal.JsonParser;
        + "  \"defaultTarget\": \"us_east_1.cloudbigtable.googleapis.com\"\n"
        + "        \"constKey1\": \"value1\"\n"

        + "          \"service\": \"service1\",\n"

        + "        {\n"
  @Test
    Map<String, ?> parsedJson = (Map<String, ?>) JsonParser.parse(jsonStr);
        + "        }\n"
        + "          \"names\": [\"User\", \"Parent\"],\n"
  }
      fail("Exception expected");
        + "  \"validTargets\": [\"a valid target\"],"
        + "          \"key\": \"id\","
        + "    },\n"
        + "    }\n"
        new RouteLookupRequestConverter();
        + "        }\n"
        + "          \"key\": \"user\","
        + "        }\n"

        + "      \"headers\": [\n"
        + "          \"optional\": true\n"
        + "          \"optional\": true\n"
    @SuppressWarnings("unchecked")
        + "      }\n"
        + "          \"key\": \"user\","
        + "        \"method\": \"method-key\"\n"
        + "  \"maxAge\": \"300s\",\n"
        + "    {\n"
import com.google.common.collect.ImmutableList;
        + "  ],\n"
                    ImmutableList.of(Name.create("service1", "create")),
    RouteLookupConfig converted = converter.convert(parsedJson);
import io.grpc.lookup.v1.RouteLookupResponse;
import org.junit.runner.RunWith;
    RouteLookupConfig converted = converter.convert(parsedJson);

    @SuppressWarnings("unchecked")
}
    String jsonStr = "{\n"

        + "          \"names\": [\"Password\"],\n"
    RouteLookupResponse proto = RouteLookupResponse.newBuilder()
        + "          \"optional\": true\n"
