    metadata.put(Metadata.Key.of("X-Google-Id", Metadata.ASCII_STRING_MARSHALLER), "123");
    Metadata metadata = new Metadata();
        "user", "test",
                  ImmutableMap.of("const-key-2", "const-value-2")),
import org.junit.runners.JUnit4;
    metadata.put(Metadata.Key.of("User", Metadata.ASCII_STRING_MARSHALLER), "test");
                  ImmutableMap.of("const-key-1", "const-value-1")),
 * Licensed under the Apache License, Version 2.0 (the "License");

import java.util.concurrent.TimeUnit;
    assertThat(routeLookupRequestKey.keyMap()).containsExactly(
                      NameMatcher.create("id", ImmutableList.of("X-Google-Id"))),
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
import com.google.common.collect.ImmutableMap;
 * See the License for the specific language governing permissions and
    assertThat(routeLookupRequestKey.keyMap()).containsExactly(
  @Test
    assertThat(routeLookupRequestKey.keyMap()).containsExactly(
  public void create_pathMatches() {
              GrpcKeyBuilder.create(

        "const-key-1", "const-value-1");
        factory.create("com.google.service1", "Create", metadata);
                  ExtraKeys.create(null, null, null),
    metadata.put(Metadata.Key.of("foo", Metadata.ASCII_STRING_MARSHALLER), "bar");
  }
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.collect.ImmutableList;
        factory.create("abc.def.service999", "Update", metadata);
                  ExtraKeys.create(null, "service-3", "method-3"),
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
        "const-key-2", "const-value-2");
  @Test
    metadata.put(Metadata.Key.of("User", Metadata.ASCII_STRING_MARSHALLER), "test");
    assertThat(routeLookupRequestKey.keyMap()).isEmpty();
 * distributed under the License is distributed on an "AS IS" BASIS,
        "service-2", "com.google.service1",
      RLS_CONFIG, "bigtable.googleapis.com");
    Metadata metadata = new Metadata();
                  ImmutableList.of(
    metadata.put(Metadata.Key.of("X-Google-Id", Metadata.ASCII_STRING_MARSHALLER), "123");
/*
 * You may obtain a copy of the License at
                      NameMatcher.create("password", ImmutableList.of("Password"))),
 *
    metadata.put(Metadata.Key.of("foo", Metadata.ASCII_STRING_MARSHALLER), "bar");
}
  public void create_noMethodInRlsConfig() {
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =

    metadata.put(Metadata.Key.of("Password", Metadata.ASCII_STRING_MARSHALLER), "hunter2");
        factory.create("com.google.service1" , "Update", metadata);
                  ExtraKeys.create(null, "service-2", null),
 */
                  ImmutableList.of(Name.create("com.google.service1", "*")),
import static com.google.common.truth.Truth.assertThat;
 * you may not use this file except in compliance with the License.

    metadata.put(Metadata.Key.of("User", Metadata.ASCII_STRING_MARSHALLER), "test");
                  ImmutableMap.of("const-key-4", "const-value-4"))))
  }

  public void create_unknownPath() {
  private static final RouteLookupConfig RLS_CONFIG =
import io.grpc.rls.RlsProtoData.NameMatcher;
 * Copyright 2020 The gRPC Authors
        factory.create("com.google.service1", "Update", metadata);

  public void create_pathFallbackMatches_optionalHeaderMissing() {
                  ImmutableList.of(Name.create("com.google.service1", "Create")),
          .cacheSizeBytes(1000)
import io.grpc.Metadata;
          .staleAgeInNanos(TimeUnit.SECONDS.toNanos(240))
          .build();
          .maxAgeInNanos(TimeUnit.SECONDS.toNanos(300))

    metadata.put(Metadata.Key.of("foo", Metadata.ASCII_STRING_MARSHALLER), "bar");
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
                  ImmutableList.of(

          .grpcKeybuilders(ImmutableList.of(
        "server-1", "bigtable.googleapis.com",
package io.grpc.rls;
        "const-key-2", "const-value-2");
import io.grpc.rls.RlsProtoData.RouteLookupConfig;
 *     http://www.apache.org/licenses/LICENSE-2.0
        "password", "hunter2",
              GrpcKeyBuilder.create(
@RunWith(JUnit4.class)

import org.junit.Test;
        "service-2", "com.google.service1",
                      NameMatcher.create("user", ImmutableList.of("User", "Parent"))),

        "user", "test",
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
    metadata.put(Metadata.Key.of("foo", Metadata.ASCII_STRING_MARSHALLER), "bar");
          .lookupServiceTimeoutInNanos(TimeUnit.SECONDS.toNanos(2))
import io.grpc.rls.RlsProtoData.ExtraKeys;
    assertThat(routeLookupRequestKey.keyMap()).containsExactly(
    Metadata metadata = new Metadata();
    metadata.put(Metadata.Key.of("X-Google-Id", Metadata.ASCII_STRING_MARSHALLER), "123");
import org.junit.runner.RunWith;
      RouteLookupConfig.builder()

                  ImmutableMap.<String, String>of()),
    Metadata metadata = new Metadata();

              GrpcKeyBuilder.create(
        factory.create("com.google.service3", "Update", metadata);
          .lookupService("bigtable-rls.googleapis.com")
                  ImmutableList.of(Name.create("com.google.service2", "*")),
public class RlsRequestFactoryTest {
        "user", "test",

import io.grpc.rls.RlsProtoData.GrpcKeyBuilder.Name;

                      NameMatcher.create("user", ImmutableList.of("User", "Parent")),

    metadata.put(Metadata.Key.of("User", Metadata.ASCII_STRING_MARSHALLER), "test");
  public void create_pathFallbackMatches() {
                      NameMatcher.create("user", ImmutableList.of("User", "Parent")),
  }
 *
  }

 *
          .defaultTarget("us_east_1.cloudbigtable.googleapis.com")

        "user", "test", "const-key-4", "const-value-4");
  @Test
  @Test
                  ExtraKeys.create("server-1", null, null),
  }

        "id", "123",
                  ImmutableList.of(
 * limitations under the License.
    Metadata metadata = new Metadata();
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder;
              GrpcKeyBuilder.create(
    metadata.put(Metadata.Key.of("Parent", Metadata.ASCII_STRING_MARSHALLER), "test");
                  ImmutableList.of(
    metadata.put(Metadata.Key.of("X-Google-Id", Metadata.ASCII_STRING_MARSHALLER), "123");
                  ImmutableList.of(Name.create("com.google.service3", "*")),
    metadata.put(Metadata.Key.of("foo", Metadata.ASCII_STRING_MARSHALLER), "bar");
                      NameMatcher.create("password", ImmutableList.of("Password"))),

  private final RlsRequestFactory factory = new RlsRequestFactory(
