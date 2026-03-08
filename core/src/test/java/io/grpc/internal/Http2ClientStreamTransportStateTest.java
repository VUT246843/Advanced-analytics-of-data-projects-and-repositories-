 * Copyright 2016 The gRPC Authors
    state.transportDataReceived(ReadableBuffers.wrap(testString.getBytes(US_ASCII)), true);
  @Captor private ArgumentCaptor<Status> statusCaptor;
    String testString = "This is a test";
        return null;
      r.run();

    assertTrue(statusCaptor.getValue().getDescription().contains(testString));
    state.setListener(mockListener);
    BaseTransportState state = new BaseTransportState(transportTracer);
import io.grpc.CallOptions;
    Metadata trailers = new Metadata();
      super.setOnReadyThreshold(numBytes);
    @Override
    Metadata trailers = new Metadata();
 * You may obtain a copy of the License at
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    Metadata headers = new Metadata();
    state.transportHeadersReceived(headers);
    state.transportHeadersReceived(headersAgain);
  @Test
  public void transportHeadersReceived_handles_1xx() {
    infoHeaders2.put(testStatusMashaller, "101");
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(headers));
@RunWith(JUnit4.class)
import org.mockito.invocation.InvocationOnMock;
    state.setListener(mockListener);
  }
    }

    public BaseTransportState(TransportTracer transportTracer, CallOptions options) {
    assertTrue(statusCaptor.getValue().getDescription().contains(testString));
  public void transportTrailersReceived_afterHeaders() {

import org.mockito.junit.MockitoJUnit;
import io.grpc.Metadata;
    verify(mockListener).headersRead(headers);
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
  @Test

import io.grpc.Status.Code;
  }
  @Test
    verify(mockListener).closed(Status.OK, PROCESSED, trailers);

    verify(mockListener).headersRead(headers);
    Metadata headers = new Metadata();
    verify(mockListener, never()).headersRead(any(Metadata.class));
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    trailers.put(testStatusMashaller, "401");

    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER), "text/html");
    headers.put(testStatusMashaller, "200");
    public void deframeFailed(Throwable cause) {}
    state.transportTrailersReceived(trailers);
    state.transportHeadersReceived(infoHeaders2);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    verify(mockListener, never()).headersRead(any(Metadata.class));
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
    state.transportTrailersReceived(trailers);
  public void transportDataReceived_noHeaderReceived() {
    public void runOnTransportThread(Runnable r) {
    BaseTransportState state = new BaseTransportState(transportTracer);
    state.setListener(mockListener);
    trailers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    state.setListener(mockListener);
  @Test
import static org.mockito.Mockito.never;
    state.transportDataReceived(ReadableBuffers.empty(), true);
    verify(mockListener, never()).headersRead(any(Metadata.class));


  @Rule
import org.mockito.Captor;
    assertEquals(Code.INTERNAL, statusCaptor.getValue().getCode());
    Metadata infoHeaders2 = new Metadata();
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(trailers));
  public void transportHeadersReceived_notifiesListener() {
    state.transportHeadersReceived(headers);
    void setOnReadyThreshold(int numBytes) {
import org.mockito.ArgumentMatchers;

    BaseTransportState state = new BaseTransportState(transportTracer);
  @Test
    state.transportTrailersReceived(trailers);
  }

    state.transportTrailersReceived(trailers);
  @Test
        "application/grpc");

  }
    state.setListener(mockListener);

import static org.mockito.Mockito.verify;

  @Test
  private static class BaseTransportState extends Http2ClientStreamTransportState {

    Metadata headers = new Metadata();
        "application/grpc");
  public void transportHeadersReceived_wrongContentType_200() {
    BaseTransportState state = new BaseTransportState(transportTracer);
import org.junit.Rule;
import org.mockito.ArgumentCaptor;
    state.setListener(mockListener);
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER), "text/html");
    state.transportHeadersReceived(headers);
  public void transportTrailersReceived_missingStatusAndMissingHttpStatus() {
    headers.put(testStatusMashaller, "200");
    protected void http2ProcessingFailed(Status status, boolean stopDelivery, Metadata trailers) {
    private int onReadyThreshold;
    state.transportDataReceived(ReadableBuffers.empty(), true);

    assertEquals(Code.INTERNAL, statusCaptor.getValue().getCode());
    String testString = "This is a test";
    state.setListener(mockListener);
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER), "text/html");
    headers.put(testStatusMashaller, "200");
  public void transportTrailersReceived_missingStatusUsesHttpStatus() {
  public void transportStateWithOnReadyThreshold() {
    assertEquals(Code.UNAUTHENTICATED, statusCaptor.getValue().getCode());
    state.transportHeadersReceived(headers);

    state.transportDataReceived(ReadableBuffers.empty(), true);

    state.transportTrailersReceived(trailers);
        "application/grpc");
  }
public class Http2ClientStreamTransportStateTest {
    BaseTransportState state = new BaseTransportState(transportTracer);
import io.grpc.InternalMetadata;
            (StreamListener.MessageProducer) invocation.getArguments()[0];
}
    headers.put(testStatusMashaller, "200");
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
  @Test
    trailers.put(testStatusMashaller, "401");
    state.setListener(mockListener);
  }
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(headers));

    assertTrue(statusCaptor.getValue().getDescription().contains("twice"));
  public void transportTrailersReceived_observesStatus() {
    state.setListener(mockListener);
    }
    trailers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    trailers.put(Metadata.Key.of("grpc-status", Metadata.ASCII_STRING_MARSHALLER), "0");

    trailers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    state.setListener(mockListener);
    state.setListener(mockListener);
        "application/grpc");
    BaseTransportState state = new BaseTransportState(transportTracer);
    Metadata infoHeaders = new Metadata();

        "application/grpc");
    Metadata headers = new Metadata();
    assertTrue(statusCaptor.getValue().getDescription().contains("200"));
  public void transportHeadersReceived_twice() {
import org.mockito.stubbing.Answer;
  @Test
  public void transportHeadersReceived_wrongContentType_401() {
  @Test


        StreamListener.MessageProducer producer =

    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    verify(mockListener, never()).headersRead(any(Metadata.class));

  @Test
    trailers.put(testStatusMashaller, "200");
        "application/grpc");
    headers.put(testStatusMashaller, "200");
  private TransportTracer transportTracer;
        "application/grpc");
 * Unless required by applicable law or agreed to in writing, software
    }
/*
  }

 *
    verify(mockListener).headersRead(headers);
    verify(mockListener, never()).headersRead(any(Metadata.class));
    assertEquals(Code.INTERNAL, statusCaptor.getValue().getCode());
    assertEquals(Integer.MAX_VALUE, state.onReadyThreshold);
  }

/** Unit tests for {@link Http2ClientStreamTransportState}. */
  public void transportDataReceived_debugData() {
    state.transportHeadersReceived(headers);
      }
    verify(mockListener, never()).headersRead(any(Metadata.class));
    state.setListener(mockListener);
    state.transportTrailersReceived(trailers);
  public void transportHeadersReceived_doesntRequire200() {
    state.transportTrailersReceived(trailers);
    BaseTransportState state = new BaseTransportState(transportTracer);
    BaseTransportState state = new BaseTransportState(transportTracer);
        "application/grpc");
    assertEquals(Code.INTERNAL, statusCaptor.getValue().getCode());
    state.setListener(mockListener);

import org.junit.Test;
    verify(mockListener, never()).closed(any(Status.class), same(PROCESSED), any(Metadata.class));
    Metadata headers = new Metadata();
import static org.mockito.ArgumentMatchers.same;
    state.transportHeadersReceived(headers);
import org.junit.runners.JUnit4;
        "application/grpc");
    BaseTransportState state = new BaseTransportState(transportTracer);
    assertEquals(Code.UNKNOWN, statusCaptor.getValue().getCode());
    doAnswer(new Answer<Void>() {
    Metadata headers = new Metadata();
import org.junit.Before;

    BaseTransportState state = new BaseTransportState(transportTracer,
    headers.put(testStatusMashaller, "500");
  @Test
        "application/grpc");
    state.transportDataReceived(ReadableBuffers.empty(), true);
import static java.nio.charset.StandardCharsets.US_ASCII;
    BaseTransportState state = new BaseTransportState(transportTracer);
  }
  public void transportTrailersReceived_missingStatusAfterHeadersIgnoresHttpStatus() {
import org.junit.runner.RunWith;
    BaseTransportState state = new BaseTransportState(transportTracer);
import static org.junit.Assert.assertTrue;
    trailers.put(Metadata.Key.of("grpc-status", Metadata.ASCII_STRING_MARSHALLER), "0");
    trailers.put(Metadata.Key.of("grpc-status", Metadata.ASCII_STRING_MARSHALLER), "0");
  @Test
    Metadata headersAgain = new Metadata();
    headers.put(testStatusMashaller, "200");
    Metadata trailers = new Metadata();
    state.transportHeadersReceived(headers);
    verify(mockListener).headersRead(headers);
 *     http://www.apache.org/licenses/LICENSE-2.0
    state.setListener(mockListener);
  public void setUp() {
    BaseTransportState state = new BaseTransportState(transportTracer);
      transportReportStatus(status, stopDelivery, trailers);
  private final Metadata.Key<String> testStatusMashaller =
  }
      InternalMetadata.keyOf(":status", Metadata.ASCII_STRING_MARSHALLER);
    Metadata headers = new Metadata();
    state.transportHeadersReceived(headersAgain);

    BaseTransportState state = new BaseTransportState(transportTracer);
    @Override
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), any(Metadata.class));
  @Test
    }
        CallOptions.DEFAULT.withOnReadyThreshold(Integer.MAX_VALUE));
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(trailers));
    headersAgain.put(Metadata.Key.of("key", Metadata.ASCII_STRING_MARSHALLER), testString);
import static org.junit.Assert.assertEquals;
    }
    assertEquals(Code.INTERNAL, statusCaptor.getValue().getCode());
  public void transportHeadersReceived_unknownAndTwiceLogsSecondHeaders() {
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    trailers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
 *

import static org.mockito.Mockito.doAnswer;
  @Test
    state.transportHeadersReceived(infoHeaders);
package io.grpc.internal;
        while (producer.next() != null) {}
    @Override
    headers.put(testStatusMashaller, "200");
  }
    verify(mockListener, never()).closed(any(Status.class), same(PROCESSED), any(Metadata.class));


    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),


  }
 * Licensed under the Apache License, Version 2.0 (the "License");

    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(headers));
    Metadata headers = new Metadata();
    public BaseTransportState(TransportTracer transportTracer) {
    assertTrue(statusCaptor.getValue().getDescription().contains("text/html"));
import org.mockito.junit.MockitoRule;
    verify(mockListener, never()).headersRead(any(Metadata.class));
import static org.mockito.ArgumentMatchers.any;
    state.transportDataReceived(ReadableBuffers.wrap(testString.getBytes(US_ASCII)), true);
    trailers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
    transportTracer = new TransportTracer();
    assertEquals(Code.UNAUTHENTICATED, statusCaptor.getValue().getCode());
      public Void answer(InvocationOnMock invocation) throws Throwable {


    state.setListener(mockListener);
    Metadata headersAgain = new Metadata();
    state.transportHeadersReceived(headers);
    verify(mockListener, never()).closed(any(Status.class), same(PROCESSED), any(Metadata.class));
    state.transportHeadersReceived(headers);
      this(transportTracer, CallOptions.DEFAULT);

import io.grpc.Status;
    Metadata trailers = new Metadata();


    BaseTransportState state = new BaseTransportState(transportTracer);
    infoHeaders.put(testStatusMashaller, "100");
    assertTrue(statusCaptor.getValue().getDescription().contains("401"));
  }
    @Override
 *
    BaseTransportState state = new BaseTransportState(transportTracer);
        "application/grpc");
    Metadata trailers = new Metadata();
 * you may not use this file except in compliance with the License.
    verify(mockListener).headersRead(headers);


    @Override
    state.transportHeadersReceived(headers);
  }
    trailers.put(testStatusMashaller, "200");
  @Test
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(headersAgain));

  @Test
    state.transportDataReceived(ReadableBuffers.empty(), true);
  }
 * limitations under the License.
  }
      onReadyThreshold = numBytes;
    state.transportHeadersReceived(headers);
 */
    verify(mockListener, never()).headersRead(any(Metadata.class));
  }

  public void transportHeadersReceived_noHttpStatus() {
        "application/grpc");
    headers.put(testStatusMashaller, "200");
    trailers.put(Metadata.Key.of("grpc-status", Metadata.ASCII_STRING_MARSHALLER), "1");
    headers.put(testStatusMashaller, "401");
import org.mockito.Mock;
    String testString = "This is a test";


    Metadata headers = new Metadata();
    assertTrue(statusCaptor.getValue().getDescription().contains("401"));
      @Override
  }
    Metadata headers = new Metadata();
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertEquals(Code.UNKNOWN, statusCaptor.getValue().getCode());
    Metadata trailers = new Metadata();
  @Test
  @Mock private ClientStreamListener mockListener;
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(trailers));
    verify(mockListener, never()).headersRead(any(Metadata.class));
    assertEquals(Code.UNKNOWN, statusCaptor.getValue().getCode());
  }

    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(trailers));

    verify(mockListener).headersRead(headers);

    verify(mockListener).closed(Status.OK, PROCESSED, trailers);
    verify(mockListener).closed(Status.CANCELLED, PROCESSED, trailers);
    public void bytesRead(int processedBytes) {}
    Metadata trailers = new Metadata();
    BaseTransportState state = new BaseTransportState(transportTracer);
    BaseTransportState state = new BaseTransportState(transportTracer);
  public void transportTrailersReceived_notifiesListener() {
 * See the License for the specific language governing permissions and
  public void transportTrailersReceived_missingHttpStatus() {
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(headers));

  @Before
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER),
  public final MockitoRule mocks = MockitoJUnit.rule();

    }).when(mockListener).messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());
      super(DEFAULT_MAX_MESSAGE_SIZE, StatsTraceContext.NOOP, transportTracer, options);


    Metadata headers = new Metadata();
    verify(mockListener).closed(statusCaptor.capture(), same(PROCESSED), same(headers));
    state.setListener(mockListener);

    state.setListener(mockListener);
    headers.put(Metadata.Key.of("content-type", Metadata.ASCII_STRING_MARSHALLER), "text/html");
  }
