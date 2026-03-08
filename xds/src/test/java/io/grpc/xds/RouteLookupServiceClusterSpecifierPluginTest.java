                .addNames(Name.newBuilder().setService("service1"))
 *
        .setLookupService("rls-cbt.googleapis.com")

                            "requiredMatch", true)))))
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .addGrpcKeybuilders(
                    "names",
                ImmutableList.of(ImmutableMap.of(
  }
            .buildOrThrow());
    assertThat(config.typeUrl())
 * Copyright 2021 The gRPC Authors
                .addNames(Name.newBuilder().setService("service2"))
    RouteLookupClusterSpecifier specifier =
        .isEqualTo("type.googleapis.com/grpc.lookup.v1.RouteLookupClusterSpecifier");
                .addHeaders(
        RouteLookupClusterSpecifier.newBuilder().setRouteLookupConfig(routeLookupConfig).build();
            .put("validTargets", ImmutableList.of("valid-target"))
        .build();

                .putConstantKeys("key2", "value2"))
 * Licensed under the Apache License, Version 2.0 (the "License");
                    NameMatcher.newBuilder().setKey("key1").addNames("v1").setRequiredMatch(true))
/*
import com.google.protobuf.util.Durations;
import io.grpc.lookup.v1.GrpcKeyBuilder;
                    "extraKeys",
import io.grpc.lookup.v1.GrpcKeyBuilder.Name;
            .put("lookupServiceTimeout", "1.234s")
public class RouteLookupServiceClusterSpecifierPluginTest {
    assertThat(config.config()).isEqualTo(
                    ExtraKeys.newBuilder()
    RlsPluginConfig config =
    RouteLookupClusterSpecifier specifier =
import org.junit.Test;
            .put("defaultTarget","default-target")
                .addHeaders(
                    ImmutableMap.of("key2", "value2"))))
 * You may obtain a copy of the License at
        .isEqualTo("type.googleapis.com/grpc.lookup.v1.RouteLookupClusterSpecifier");
            .put("maxAge", "56.789s")
                "grpcKeybuilders",
  @Test
        .setDefaultTarget("default-target")
 * See the License for the specific language governing permissions and
                    ImmutableList.of(
            .put("lookupServiceTimeout", "1.234s")
 *
import com.google.common.collect.ImmutableMap;
import io.grpc.lookup.v1.NameMatcher;
 * you may not use this file except in compliance with the License.
                            "requiredMatch", true)),
            .put(
        RouteLookupClusterSpecifier.newBuilder().setRouteLookupConfig(routeLookupConfig).build();
 * limitations under the License.
            .put("lookupService", "rls-cbt.googleapis.com")
                        ImmutableMap.of("service", "service1"),
import org.junit.runners.JUnit4;
import io.grpc.lookup.v1.RouteLookupClusterSpecifier;
    RouteLookupConfig routeLookupConfig = RouteLookupConfig.newBuilder()
            .put("cacheSizeBytes", "5000")
            GrpcKeyBuilder.newBuilder()
        .addGrpcKeybuilders(
        ImmutableMap.builder()
import com.google.common.collect.ImmutableList;
        .setStaleAge(Durations.fromMillis(1000))
        .setCacheSizeBytes(5000)
        .setLookupService("rls-cbt.googleapis.com")
                            "key", "key1", "names", ImmutableList.of("v1"),
                        ImmutableMap.of("service", "service1", "method", "method1"),
                        ImmutableMap.of("service", "service2")),
package io.grpc.xds;
        .setCacheSizeBytes(5000)
            .put("cacheSizeBytes", "5000")
  public void parseConfigWithOptionalFieldsUnspecified() {
                    "headers",
            .put("validTargets", ImmutableList.of("valid-target"))
                    ImmutableList.of(
 * distributed under the License is distributed on an "AS IS" BASIS,
                    "headers",
                        ImmutableMap.of(
        .addValidTargets("valid-target")
                    NameMatcher.newBuilder().setKey("key1").addNames("v1").setRequiredMatch(true)))
/** Tests for {@link RouteLookupServiceClusterSpecifierPlugin}. */
            .put("lookupService", "rls-cbt.googleapis.com")
  public void parseConfigWithAllFieldsGiven() {
    assertThat(config.typeUrl())
        ImmutableMap.builder()
                        ImmutableMap.of(
 * Unless required by applicable law or agreed to in writing, software
        .setMaxAge(Durations.fromMillis(56789))

                        .setHost("host1").setService("service1").setMethod("method1"))
                ImmutableList.of(ImmutableMap.of(
            .config;
                            "key", "key1", "names", ImmutableList.of("v1"),
  @Test
            .config;
  }
        RouteLookupServiceClusterSpecifierPlugin.INSTANCE.parsePlugin(Any.pack(specifier))

        RouteLookupServiceClusterSpecifierPlugin.INSTANCE.parsePlugin(Any.pack(specifier))
            .buildOrThrow());
import io.grpc.lookup.v1.GrpcKeyBuilder.ExtraKeys;

                .addNames(Name.newBuilder().setService("service2").setMethod("method2"))
                    ImmutableList.of(
 *     http://www.apache.org/licenses/LICENSE-2.0
import static com.google.common.truth.Truth.assertThat;
    assertThat(config.config()).isEqualTo(
                "grpcKeybuilders",
            .put("staleAge", "1s")
 *
        .setLookupServiceTimeout(Durations.fromMillis(1234))
                .addNames(Name.newBuilder().setService("service1").setMethod("method1"))
                    ImmutableList.of(
            GrpcKeyBuilder.newBuilder()
        .setLookupServiceTimeout(Durations.fromMillis(1234))
 */
import org.junit.runner.RunWith;
        .addValidTargets("valid-target")
    RlsPluginConfig config =
import io.grpc.lookup.v1.RouteLookupConfig;
import com.google.protobuf.Any;
}
                    "names",
import io.grpc.xds.RouteLookupServiceClusterSpecifierPlugin.RlsPluginConfig;
                        ImmutableMap.of("service", "service2", "method", "method2")),
        .build();
                    ImmutableMap.of("host", "host1", "service", "service1", "method", "method1"),
                    "constantKeys",
@RunWith(JUnit4.class)
    RouteLookupConfig routeLookupConfig = RouteLookupConfig.newBuilder()
                .setExtraKeys(
            .put(
