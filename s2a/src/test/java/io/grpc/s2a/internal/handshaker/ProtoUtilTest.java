
        .isEqualTo(ImmutableSet.of("TLSv1.3"));
            () -> ProtoUtil.convertTlsProtocolVersion(TLSVersion.TLS_VERSION_UNSPECIFIED));
        .that(
            IllegalArgumentException.class,
                TLSVersion.TLS_VERSION_1_2, TLSVersion.TLS_VERSION_1_2))
 * limitations under the License.
  @Test
                    TLSVersion.TLS_VERSION_UNSPECIFIED, TLSVersion.TLS_VERSION_1_3))
    expect
        .that(

/*
        .that(ProtoUtil.convertTlsProtocolVersion(TLSVersion.TLS_VERSION_1_1))
public final class ProtoUtilTest {
        assertThrows(
@RunWith(JUnit4.class)
  }
  public void convertTlsProtocolVersion_success() {
    expect
 * you may not use this file except in compliance with the License.
import org.junit.Test;
 */
 * Copyright 2024 The gRPC Authors
import org.junit.Rule;

 *
        .that(
        .isEqualTo(ImmutableSet.of("TLSv1.2"));

import static org.junit.Assert.assertThrows;
  @Test
    expect.that(ProtoUtil.convertTlsProtocolVersion(TLSVersion.TLS_VERSION_1_0)).isEqualTo("TLSv1");
    expect
  }

 * Licensed under the Apache License, Version 2.0 (the "License");
            ProtoUtil.buildTlsProtocolVersionSet(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .isEmpty();
        .that(
    expect
 *
import com.google.s2a.proto.v2.TLSVersion;
    expect
import com.google.common.truth.Expect;
        .isEqualTo("TLSv1.1");
package io.grpc.s2a.internal.handshaker;
  }
  @Rule public final Expect expect = Expect.create();
            ProtoUtil.buildTlsProtocolVersionSet(
        .that(ProtoUtil.convertTlsProtocolVersion(TLSVersion.TLS_VERSION_1_3))
} *
        .isEqualTo("TLSv1.3");
            ProtoUtil.buildTlsProtocolVersionSet(
  @Test

import org.junit.runners.JUnit4;
            ProtoUtil.buildTlsProtocolVersionSet(
        .isEqualTo(ImmutableSet.of("TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3"));
        .that(
    expect
  public void convertTlsProtocolVersion_withUnknownTlsVersion_fails() {
  @Test
 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
        .isEqualTo(ImmutableSet.of("TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3"));
/** Unit tests for {@link ProtoUtil}. */
  public void buildTlsProtocolVersionSet_success() {
 * You may obtain a copy of the License at
import org.junit.runner.RunWith;


                TLSVersion.TLS_VERSION_1_0, TLSVersion.TLS_VERSION_1_3))
    IllegalArgumentException expected =
    expect
        .isEqualTo("TLSv1.2");
            ProtoUtil.buildTlsProtocolVersionSet(
    expect
        .that(ProtoUtil.convertTlsProtocolVersion(TLSVersion.TLS_VERSION_1_2))
  public void buildTlsProtocolVersionSet_failure() {
    expect.that(expected).hasMessageThat().isEqualTo("TLS version 0 is not supported.");
import com.google.common.collect.ImmutableSet;
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
                TLSVersion.TLS_VERSION_1_3, TLSVersion.TLS_VERSION_1_2))
                TLSVersion.TLS_VERSION_1_3, TLSVersion.TLS_VERSION_1_3))
