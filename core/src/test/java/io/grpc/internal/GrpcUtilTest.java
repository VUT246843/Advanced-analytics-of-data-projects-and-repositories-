    // Try edge cases manually, to make the test obviously correct for important cases.
    assertEquals(100000000000L, (long) marshaller.parseAsciiString("100000m"));
    assertEquals(99999999L, (long) marshaller.parseAsciiString("99999999n"));
  }
        Status.INTERNAL,

 * Unless required by applicable law or agreed to in writing, software
        GrpcUtil.AuthorityEscaper.encodeAuthority("abcdefghijklmnopqrstuvwxyz0123456789"));
    String actual = GrpcUtil.checkAuthority("valid");

    for (Status status : inappropriateStatus) {
  }
      Status usedStatus = statusCaptor.getValue();
        Status.ABORTED.withDescription("nope").withCause(new RuntimeException()),
import static org.mockito.Mockito.verify;
    assertEquals(
    ClientStreamListener listener = mock(ClientStreamListener.class);
    // micros
 */
        TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT,
        Status.FAILED_PRECONDITION.withDescription("naah").withCause(new RuntimeException()),
/*
import static org.junit.Assert.assertNotNull;
  @Test
      PickResult pickResult = PickResult.withError(status);
      verify(listener).closed(statusCaptor.capture(), eq(RpcProgress.PROCESSED),
  public void http2ErrorStatusForCode() {
    // millis
          tracers);
      stream.start(listener);
  }
    assertNotNull(transport);

    // seconds


      new ClientStreamTracer() {}


    assertEquals("1n", marshaller.toAsciiString(1L));
    assertEquals(Status.Code.INTERNAL, GrpcUtil.httpStatusToGrpcStatus(400).getCode());


  private ArgumentCaptor<Status> statusCaptor;
  @Test
    for (Status status : inappropriateStatus) {
        "-._~!$&'()*+,;=@:[]", GrpcUtil.AuthorityEscaper.encodeAuthority("-._~!$&'()*+,;=@:[]"));
  public void contentTypeShouldNotBeValid() {
    assertNotNull(transport);
import static org.mockito.Mockito.mock;
import org.mockito.junit.MockitoJUnit;

import org.junit.runners.JUnit4;
  }

  @Test
    assertSame(Http2Error.HTTP_1_1_REQUIRED.status(), Http2Error.statusForCode(0xD));
    assertEquals("valid", actual);
  @Test
    assertEquals(99999960000000000L, (long) marshaller.parseAsciiString("1666666M"));
  public void httpStatusToGrpcStatus_messageContainsHttpStatus() {


    ClientStreamListener listener = mock(ClientStreamListener.class);
    assertEquals(
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.Status;
  @Test

    ClientStream stream = transport.newStream(

import io.grpc.internal.GrpcUtil.Http2Error;
    assertEquals(99999999000000000L, (long) marshaller.parseAsciiString("99999999S"));
  }
  @Test
  @Test

        Status.UNIMPLEMENTED,
  public void getTransportFromPickResult_dropPickResult_waitForReady() {
        Status.UNAUTHENTICATED);
    PickResult pickResult = PickResult.withDrop(status);
  }
    assertTrue(GrpcUtil.isGrpcContentType(GrpcUtil.CONTENT_TYPE_GRPC));
import com.google.common.collect.Lists;
        Status.DATA_LOSS.withDescription("lost").withCause(new RuntimeException()));
  @Test
        TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT,
    assertEquals(99999999000000L, (long) marshaller.parseAsciiString("99999999m"));
        () -> GrpcUtil.checkAuthority("[ : : 1]"));
        () -> GrpcUtil.checkAuthority("foo@valid"));
    assertEquals("99999999S", marshaller.toAsciiString(99999999999999999L));
    assertEquals(5999997600000000000L, (long) marshaller.parseAsciiString("1666666H"));
    assertEquals(Status.Code.PERMISSION_DENIED, GrpcUtil.httpStatusToGrpcStatus(403).getCode());
  public void httpStatusToGrpcStatus_checkAgainstSpec() {
  @Test
  }
    assertNull(transport);
 *

      assertThat(usedStatus.getCode()).isEqualTo(Code.INTERNAL);
  }
      assertSame(error, Http2Error.forCode(error.code()));
    assertEquals("100000S", marshaller.toAsciiString(100000000000000L));

import org.mockito.Captor;

    assertEquals("valid:1234", actual);
    assertEquals(100000000L, (long) marshaller.parseAsciiString("100000u"));
import static com.google.common.truth.Truth.assertThat;
  public void contentTypeShouldBeValid() {
import static org.junit.Assert.assertNull;

      ClientStream stream = transport.newStream(

        Status.CANCELLED,
import static org.junit.Assert.assertSame;
        tracers);
  }
    assertEquals(Status.Code.UNKNOWN, GrpcUtil.httpStatusToGrpcStatus(500).getCode());
  @Test
    assertEquals(
  }

import io.grpc.testing.TestMethodDescriptors;
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
      assertThat(usedStatus.getCause()).isInstanceOf(RuntimeException.class);
    Status status = Status.UNAVAILABLE;
  @Test

    assertNull(Http2Error.forCode(-1));
    Status status = Status.UNAVAILABLE;
  @Test
package io.grpc.internal;

import org.mockito.ArgumentCaptor;
  public void grpcUserAgent() {
  @Test
    Status status = Status.UNAVAILABLE;
    assertNull(Http2Error.forCode(0xD + 1));
  }
    PickResult pickResult = PickResult.withError(status);
  public void urlAuthorityEscape_allLettersAndNumbers() {
  };
        .startsWith("libfoo/1.0 grpc-java-okhttp"));
      ClientStream stream = transport.newStream(
    ClientStream stream = transport.newStream(
  }
import static org.mockito.ArgumentMatchers.any;
    assertEquals(
  /* Status codes a control plane can return are not replaced. */
    // If transport is doing it's job, 1xx should never happen. But it may not do its job.
    assertEquals("100000m", marshaller.toAsciiString(100000000000L));
import io.grpc.LoadBalancer.PickResult;
        "ö®", GrpcUtil.AuthorityEscaper.encodeAuthority("ö®"));
    assertEquals("99999999u", marshaller.toAsciiString(99999999999L));
  }
        Status.UNAVAILABLE,
  public void urlAuthorityEscape_ipv6Address() {
 * Copyright 2014 The gRPC Authors
  public void urlAuthorityEscape_allowedCharsAreNotEncoded() {
          any(Metadata.class));
    assertThat(e).hasMessageThat().isEqualTo("Invalid authority: [ : : 1]");
    for (Http2Error error : Http2Error.values()) {
    }

  public void http2ErrorForCode() {
    // These are NOT appropriate for a control plane to return.
    assertEquals(9223369200000000000L, (long) marshaller.parseAsciiString("2562047H"));
    assertEquals("99999999n", marshaller.toAsciiString(99999999L));



    stream.start(listener);
      verify(listener).closed(eq(status), eq(RpcProgress.PROCESSED), any(Metadata.class));
        Status.UNKNOWN,
        Status.INVALID_ARGUMENT.withDescription("bad one").withCause(new RuntimeException()),
import io.grpc.CallOptions;
 * See the License for the specific language governing permissions and

  }
    assertTrue(GrpcUtil.getGrpcUserAgent("okhttp", "libfoo/1.0")
 *

import static org.junit.Assert.assertEquals;
  @Captor
    ArrayList<Status> inappropriateStatus = Lists.newArrayList(


}

  public void checkAuthority_failsOnNull() {
  public void getTransportFromPickResult_errorPickResult_appropriateControlPlaneStatus() {
  @Test
    assertSame(Http2Error.NO_ERROR.status(), Http2Error.statusForCode(0));
  @Test
    assertSame(Status.Code.CANCELLED, Http2Error.CANCEL.status().getCode());
        TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT,


 * you may not use this file except in compliance with the License.
  }
    // Nothing special about this particular error, except that it is slightly distinctive.
  @Test

    assertNotNull(transport);
  }
    assertEquals("100000u", marshaller.toAsciiString(100000000L));
    ClientStreamListener listener = mock(ClientStreamListener.class);

  public void timeoutTest() {
  @Test
    ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult, true);

    ClientStream stream = transport.newStream(
      ClientStreamListener listener = mock(ClientStreamListener.class);

  /* Status codes that a control plane should not be returned get replaced by INTERNAL. */
    verify(listener).closed(eq(status), eq(RpcProgress.PROCESSED), any(Metadata.class));
  public void httpStatusToGrpcStatus_neverOk() {
  }

  }
import io.grpc.Status.Code;

    // nanos
  public void checkAuthority_failsOnInvalidAuthority() {

  @Test
    GrpcUtil.TimeoutMarshaller marshaller =
    assertEquals(Status.Code.INTERNAL, GrpcUtil.httpStatusToGrpcStatus(101).getCode());
    assertEquals("[::1]", GrpcUtil.AuthorityEscaper.encodeAuthority("[::1]"));
        "project%2F123%2Fnetwork%2Fabc%2Fservice",
  @Test
import static org.junit.Assert.assertTrue;
    assertEquals("user@host", GrpcUtil.AuthorityEscaper.encodeAuthority("user@host"));
        Status.ALREADY_EXISTS.withDescription("not again").withCause(new RuntimeException()),
import org.mockito.junit.MockitoRule;

    }
    String actual = GrpcUtil.checkAuthority("valid:1234");
          TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT,
          tracers);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      PickResult pickResult = PickResult.withError(status);

  }
    assertTrue(GrpcUtil.isGrpcContentType(GrpcUtil.CONTENT_TYPE_GRPC + "+blaa"));
        "abcdefghijklmnopqrstuvwxyz0123456789",
  }
        Status.RESOURCE_EXHAUSTED,
    Status status = Status.UNAVAILABLE;
    assertEquals(99999999000L, (long) marshaller.parseAsciiString("99999999u"));
        Status.DEADLINE_EXCEEDED,
  public void urlAuthorityEscape_slashesAreEncoded() {
    assertThat(e).hasMessageThat()

      ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult, false);

    assertEquals(Status.Code.UNAUTHENTICATED, GrpcUtil.httpStatusToGrpcStatus(401).getCode());
  }
  @Test
    ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult, true);
    }
  @Test
import java.util.ArrayList;
      assertFalse(GrpcUtil.httpStatusToGrpcStatus(i).isOk());
import org.junit.Rule;
    assertFalse(GrpcUtil.isGrpcContentType("application/bad"));

  @Test
    assertEquals("99999999m", marshaller.toAsciiString(99999999999999L));
    }




        GrpcUtil.AuthorityEscaper.encodeAuthority("project/123/network/abc/service"));
    assertEquals(Status.Code.UNAVAILABLE, GrpcUtil.httpStatusToGrpcStatus(429).getCode());
        Status.PERMISSION_DENIED,
  }
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
  public void getTransportFromPickResult_errorPickResult_waitForReady() {
    PickResult pickResult = PickResult.withError(status);
 * limitations under the License.
  public void checkAuthority_succeedsOnHost() {
    assertEquals(Status.Code.UNAVAILABLE, GrpcUtil.httpStatusToGrpcStatus(503).getCode());
 * You may obtain a copy of the License at
  public void urlAuthorityEscape_unicodeAreNotEncoded() {
import io.grpc.internal.ClientStreamListener.RpcProgress;
  }
      ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult, false);
    // Some other code
  public void urlAuthorityEscape_userInAuthority() {

import static org.mockito.ArgumentMatchers.eq;


    assertEquals("[::1]", actual);
    assertSame(Http2Error.NO_ERROR, Http2Error.forCode(0));

import io.grpc.ClientStreamTracer;
    assertTrue(GrpcUtil.getGrpcUserAgent("netty", null).startsWith("grpc-java-netty/"));
  public void http2ErrorStatus() {
    String actual = GrpcUtil.checkAuthority("[::1]");
  @Test


    verify(listener).closed(eq(status), eq(RpcProgress.DROPPED), any(Metadata.class));
  }
    assertEquals("1666666H", marshaller.toAsciiString(6000000000000000000L));
import org.junit.Test;
  public void http2ErrorRoundTrip() {

@RunWith(JUnit4.class)
        Status.NOT_FOUND.withDescription("not here").withCause(new RuntimeException()),
        tracers);
  @Test

  public void checkAuthority_succeedsOnHostAndPort() {

    ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult, false);
    // hours

    verify(listener).closed(eq(status), eq(RpcProgress.DROPPED), any(Metadata.class));

  @Test
  private static final ClientStreamTracer[] tracers = new ClientStreamTracer[] {

          TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT,
        tracers);
            new GrpcUtil.TimeoutMarshaller();
    assertEquals("2562047H", marshaller.toAsciiString(Long.MAX_VALUE));
    assertTrue(GrpcUtil.httpStatusToGrpcStatus(500).getDescription().contains("500"));
 *     http://www.apache.org/licenses/LICENSE-2.0

      assertThat(usedStatus.getDescription()).contains("Inappropriate status");
    assertEquals(Long.MAX_VALUE, (long) marshaller.parseAsciiString("2562048H"));
  }
    assertEquals(Status.Code.UNIMPLEMENTED, GrpcUtil.httpStatusToGrpcStatus(404).getCode());
    stream.start(listener);
    assertSame(Status.Code.INTERNAL, Http2Error.statusForCode(0xD + 1).getCode());
  @Test
    assertEquals(100000000000000L, (long) marshaller.parseAsciiString("100000S"));
    assertSame(Status.Code.INTERNAL, Http2Error.statusForCode(-1).getCode());
import static org.junit.Assert.assertFalse;
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();

    assertEquals(1L, (long) marshaller.parseAsciiString("1n"));
    stream.start(listener);
    // minutes


  }
      ClientStreamListener listener = mock(ClientStreamListener.class);
        .isEqualTo("Userinfo must not be present on authority: 'foo@valid'");
    assertEquals(5999999940000000000L, (long) marshaller.parseAsciiString("99999999M"));
    ClientTransport transport = GrpcUtil.getTransportFromPickResult(pickResult, false);
    assertTrue(GrpcUtil.isGrpcContentType(GrpcUtil.CONTENT_TYPE_GRPC + ";blaa"));

  public void getTransportFromPickResult_errorPickResult_failFast() {
    for (int i = -1; i < 800; i++) {
    assertEquals(Status.Code.UNAVAILABLE, GrpcUtil.httpStatusToGrpcStatus(504).getCode());

    ArrayList<Status> inappropriateStatus = Lists.newArrayList(
  public void getTransportFromPickResult_errorPickResult_noInappropriateControlPlaneStatus() {
    // These ARE appropriate for a control plane to return.
import static org.junit.Assert.assertThrows;
  @Test
      stream.start(listener);
public class GrpcUtilTest {

/** Unit tests for {@link GrpcUtil}. */
    PickResult pickResult = PickResult.withDrop(status);
import org.junit.runner.RunWith;
 *
    assertThrows(NullPointerException.class, () -> GrpcUtil.checkAuthority(null));
  @Test
    assertEquals(Status.Code.INTERNAL, GrpcUtil.httpStatusToGrpcStatus(100).getCode());
import io.grpc.Metadata;

    assertSame(Http2Error.HTTP_1_1_REQUIRED, Http2Error.forCode(0xD));
  }
  }
  public void getTransportFromPickResult_dropPickResult_failFast() {
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    assertEquals("1666666M", marshaller.toAsciiString(100000000000000000L));
  public void checkAuthority_userInfoNotAllowed() {
        Status.OUT_OF_RANGE.withDescription("outta range").withCause(new RuntimeException()),
    assertEquals("99999999M", marshaller.toAsciiString(5999999999999999999L));
  public void checkAuthority_succeedsOnIpV6() {
    assertEquals(Status.Code.UNAVAILABLE, GrpcUtil.httpStatusToGrpcStatus(502).getCode());
  @Test
