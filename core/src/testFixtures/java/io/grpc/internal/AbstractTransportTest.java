    ServerStream serverStream = serverStreamCreation.stream;
        methodDescriptor, new Metadata(), callOptions, tracers);
      assumeTrue(false);
  }
    server.start(serverListener);
  @Before
    // property.
      sb.append('a');
    startTransport(client, mockClientTransportListener);
    assertThat(clientStreamTracer1.nextOutboundEvent())
    // Request the rest
    // new stream.
    serverTransport = serverTransportListener.transport;
    }
    tooLargeMetadata.put(
      serverStream.writeMessage(methodDescriptor.streamResponse(largeMessage));
  }

    serverTransport = serverTransportListener.transport;
import java.util.concurrent.TimeoutException;
  }
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(true);
    assertNotNull("security level should be set in client attributes",
    Status shutdownReason = Status.UNAVAILABLE.withDescription("shutdown called");
 *
    ClientTransport.PingCallback mockPingCallback = mock(ClientTransport.PingCallback.class);
      assertEquals(0, serverBefore.streamsStarted);

    serverStream.flush();
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
        methodDescriptor, new Metadata(), callOptions, tracers);
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertNotNull(clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    SocketAddress addr = server.getListenSocketAddress();
    } catch (TimeoutException ex) {
  }
      message = messageQueue.poll(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertEquals(status.getDescription(), clientStreamStatus.getDescription());

    server.shutdown();
    verify(listener, timeout(TIMEOUT_MS)).filterTransport(any());
    for (int i = 0; i < count; i++) {
    TransportStats clientAfter = getTransportStats(client);
    stream1.start(clientStreamListener1);
    clientStream.writeMessage(methodDescriptor.streamRequest(largeMessage));
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
import io.grpc.Metadata;
    assertNotNull(clientStreamTrailers);
  @Test
  protected static final int TIMEOUT_MS = 5000;

    assertNull("no additional message expected", messageQueue.poll());
    InputStream message;
  protected static final String GRPC_EXPERIMENTAL_SUPPORT_TRACING_MESSAGE_SIZES =
    assertNotNull(serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    assertEquals(status.getDescription(), clientStreamStatus.getDescription());
    client = newClientTransport(server);
        methodDescriptor, new Metadata(), callOptions, tracers);

    // Try to "flush" out any listener notifications on client and server. This also ensures that
    clientStream.start(clientStreamListener);
  public void setUp() {
        any(DisconnectError.class));

    clientStream.request(3);
        methodDescriptor, new Metadata(), callOptions,
    StreamCreation serverStreamCreation
  @Test
    TransportStats serverAfter = getTransportStats(serverTransportListener.transport);
    clientStream.start(clientStreamListener);
import static org.mockito.ArgumentMatchers.same;

    }
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportShutdown(any(Status.class),
    @Override

    server.start(serverListener);
  public void clientStartAndStopOnceConnected() throws Exception {
    MockServerTransportListener serverTransportListener
    assertEquals(0, clientBefore.streamsSucceeded);
    }
    clientStream.flush();
    StringBuilder sbExpected = new StringBuilder();
      client.ping(mockPingCallback, MoreExecutors.directExecutor());


      TransportStats serverAfter = getTransportStats(serverTransportListener.transport);
        serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertEquals(1, serverAfter.messagesReceived);
   * Use a small flow control to help detect flow control bugs. Don't use 64KiB to test
    if (runnable != null) {
    MockServerTransportListener serverTransportListener
    server.start(serverListener);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    TransportStats clientBefore = getTransportStats(client);
  @Test

  public void tearDown() throws InterruptedException {
    clientStream.writeMessage(methodDescriptor.streamRequest(largeMessage));
    assertEquals(expectedStatus.getCode(), clientStreamStatus.getCode());
        serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    final SettableFuture<Boolean> closedCalled = SettableFuture.create();
            = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    StreamCreation serverStreamCreation =
    MockServerTransportListener serverTransportListener
    assertEquals(fakeCurrentTimeNanos(), serverAfter.lastMessageSentTimeNanos);
    clientReceived += verifyMessageCountAndClose(clientStreamListener.messageQueue, 1);
  protected static boolean isEnabledSupportTracingMessageSizes() {

        fail("Too many messages sent before isReady() returned false");
        connectionClient.getAttributes().get(GrpcAttributes.ATTR_SECURITY_LEVEL));
    assertTrue(serverSocketStats.socketOptions.others.containsKey("SO_SNDBUF"));
    assertEquals("Hello!", methodDescriptor.parseRequest(message));
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    server.start(serverListener);
    Status status = statusCaptor.getValue();
    stream1.start(clientStreamListener1);

          return fakeCurrentTimeNanos();
    serverStream.flush();
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    assertTrue(serverTransportListener.waitForTermination(TIMEOUT_MS, TimeUnit.MILLISECONDS));
   * tests in an indeterminate state.
    startTransport(client, mockClientTransportListener);
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
    MockServerTransportListener serverTransportListener
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(true);
    assertNull(clientStreamTracer1.getInboundTrailers());
  //   multiple requests/responses (verifying contents received)
    verify(mockClientTransportListener).transportInUse(true);
    ClientStream clientStream = client.newStream(
  }
  }
    server.start(serverListener);
    Status clientStreamStatus2 =
    StreamCreation server

      throws InterruptedException {
    verify(mockClientTransportListener, never()).transportInUse(false);
    ClientStream clientStream = client.newStream(


        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    serverStream.cancel(status);
    server.start(serverListener);
    // Stream prevents termination
    clientStream.start(clientStreamListener);
    MockServerTransportListener serverTransportListener
    ClientStream clientStream = client.newStream(
  public void clientStartStop() throws Exception {
      success = true;
        // This simulates the blocking calls which can trigger clientStream.cancel().
      ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    server.start(serverListener);
        verifyMessageCountAndClose(clientStreamListener.messageQueue, serverSent - clientReceived);
    try {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.mockito.Mockito.when;
    clientStream.request(1);
    if (!haveTransportTracer()) {
import io.grpc.Attributes;
        methodDescriptor, new Metadata(), callOptions, tracers);
    inOrder.verify(mockClientTransportListener).transportTerminated();
    verify(serverStreamTracerFactory).newServerStreamTracer(anyString(), any(Metadata.class));

      client.shutdownNow(Status.UNKNOWN.withDescription("teardown"));
    }
      delegatesTo(new ServerStreamTracer.Factory() {
        any(DisconnectError.class));
    if (!haveTransportTracer()) {
    ServerStream serverStream = serverStreamCreation.stream;
        methodDescriptor, new Metadata(), callOptions, tracers);
  private final class TestHeaderClientStreamTracer extends TestClientStreamTracer {
    SocketAddress addr = server.getListenSocketAddress();
      server.start(serverListener = new MockServerListener());
    if (!clientStreamStatus.isOk() && clientStreamStatus.getCode() != expectedStatus.getCode()) {
        closedCalled.set(true);
        any(DisconnectError.class));
    verify(mockClientStreamListener2, timeout(TIMEOUT_MS)).headersRead(any(Metadata.class));
  }
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    serverTransport = serverTransportListener.transport;
      future.get(timeout, unit);
      assertEquals(fakeCurrentTimeNanos(), clientFirstTimestampNanos);
        any(DisconnectError.class));
        }));
    clientStream.start(clientStreamListener);
    Status status = Status.OK.withDescription("... quite a lengthy discussion");
  }
    TransportStats serverAfter = getTransportStats(serverTransportListener.transport);
    } finally {
    startTransport(client, mockClientTransportListener);
    clientStream.start(clientStreamListener);

        .get(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS)).isSameInstanceAs(EAG_ATTRS);
    Status status = Status.CANCELLED.withDescription("Nevermind").withCause(new Exception());


    assertEquals(0, clientBefore.streamsSucceeded);
    clientStream.start(clientStreamListener);


        methodDescriptor, new Metadata(), callOptions, tracers);

  private final TestClientStreamTracer clientStreamTracer2 = new TestHeaderClientStreamTracer();
  public void clientChecksInboundMetadataSize_header() throws Exception {
    ClientStream stream2 = client.newStream(

    assertNotNull(clientStreamTrailers);
import static org.junit.Assert.fail;
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    serverTransport = serverTransportListener.transport;
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    serverTransport = serverTransportListener.transport;
    assertSame(clientStreamTrailers, clientStreamTracer1.getInboundTrailers());
      Attributes.newBuilder().set(EAG_ATTR_KEY, "value").build();
      assertThat(serverStreamTracer1.getInboundUncompressedSize()).isGreaterThan(0L);
      return value.getBytes(UTF_8);
    // very basic sanity check that socket options are populated
  };
    ClientStream clientStream = client.newStream(

    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    assertFalse(serverTransportListener.isTerminated());
    assertNotNull(serverStream.getAttributes().get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR));
        Lists.newArrayList(serverStreamCreation.headers.getAll(binaryKey)));
    clientStream.flush();
    if (client != null) {
    ClientStream clientStream =
    clientStream.start(clientStreamListener);
        methodDescriptor, clientHeaders, callOptions, tracers);
    assertEquals(status, clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    serverStream.writeMessage(methodDescriptor.streamResponse("response"));
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
      client.ping(mockPingCallback, MoreExecutors.directExecutor());
    assertTrue(serverStreamTracer1.await(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    // start second stream
    assertTrue(serverStreamListener.awaitHalfClosed(TIMEOUT_MS, TimeUnit.MILLISECONDS));
      // Transport doesn't support ping, so this neither passes nor fails.
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(false);
    assertEquals(0, serverAfter.streamsSucceeded);
    public InputStream stream(String value) {
    assertSame(clientStreamStatus, clientStreamTracer1.getStatus());
    client = null;
  /**
    stream.cancel(Status.CANCELLED);


    assertEquals(
    Status status = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertEquals(
    clientStream.writeMessage(methodDescriptor.streamRequest("Hello!"));
    assertNotNull(server.listener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));

  protected long fakeCurrentTimeNanos() {
        // already. If this is normal, please configure the transport to buffer less.
      StreamCreation serverStreamCreation = serverTransportListener

  protected ManagedClientTransport client;

  public void earlyServerClose_noServerHeaders() throws Exception {

  public void serverChecksInboundMetadataSize() throws Exception {
import io.grpc.Grpc;
          serverAfter.lastRemoteStreamCreatedTimeNanos - serverFirstTimestampNanos);
    ClientStreamListenerBase clientStreamListener2 = new ClientStreamListenerBase();
    // Cause should not be transmitted between client and server by default
    server.start(serverListener);

    inOrder.verify(mockClientTransportListener).transportTerminated();

    }

        serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    verify(mockPingCallback, timeout(TIMEOUT_MS)).onSuccess(ArgumentMatchers.anyLong());

    }
    serverTransport = serverTransportListener.transport;
      assertThat(serverStreamTracer1.getOutboundUncompressedSize()).isGreaterThan(0L);
    assertTrue(clientStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));


    serverStreamCreation2.stream.close(Status.OK, new Metadata());
  /**
    InputStream message = serverStreamListener.messageQueue.poll(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(true);
import static java.nio.charset.StandardCharsets.UTF_8;
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  }
  //   onReady called when buffer drained (on server and client)
    for (int i = 0; i < size; i++) {
    serverStream.close(status, new Metadata());
  public void interactionsAfterClientStreamCancelAreNoops() throws Exception {
    serverStream.close(Status.OK, new Metadata());
}

      "tracer-key", Metadata.ASCII_STRING_MARSHALLER);
  //     (and maybe exceptions handled)
      return;
    assertTrue(serverStream.isReady());
          methodDescriptor, new Metadata(), callOptions, tracers);
  protected abstract InternalServer newServer(
        methodDescriptor, new Metadata(),
      assertEquals(fakeCurrentTimeNanos(), serverAfter.lastRemoteStreamCreatedTimeNanos);
  protected final TransportTracer.Factory fakeClockTransportTracer = new TransportTracer.Factory(
      TransportStats serverAfter = getTransportStats(serverTransportListener.transport);
   * Returns the current time, for tests that rely on the clock.

 */
    assertTrue(clientStreamTracer1.getOutboundHeaders());
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
   */
    doPingPong(serverListener);
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        methodDescriptor, new Metadata(), callOptions, tracers);
    MockServerTransportListener serverTransportListener
    assertNotNull(serverStream.getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR));
    InOrder inOrder = inOrder(mockClientTransportListener);
    assertAsciiMetadataValuesEqual(serverHeadersCopy.getAll(asciiKey), headers.getAll(asciiKey));
  private static void checkClientStatus(Status expectedStatus, Status clientStreamStatus) {
        super.closed(status, rpcProgress, trailers);
    startTransport(client, mockClientTransportListener);
      clientStream.writeMessage(methodDescriptor.streamRequest(largeMessage));
    ClientStream clientStream = client.newStream(

      assertEquals(expected, actual);
import io.grpc.MethodDescriptor;
    assertSame(status, serverStreamTracer1.getStatus());
      runnable.run();

    stream1.start(clientStreamListener1);
  @Test
    client.shutdown(shutdownReason);
    trailers.put(asciiKey, "trailers");
    if (actual == null || !expected.getCode().equals(actual.getCode())) {

  protected ServerTransport serverTransport;
    verify(mockClientTransportListener, never()).transportInUse(anyBoolean());
  @Test
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    // Request four more

    verifyMessageCountAndClose(serverStreamListener.messageQueue, 1);

        noopTracers);
      assertEquals(1, clientAfter.streamsStarted);
        Lists.newArrayList(clientStreamTrailers.getAll(binaryKey)));
  }
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(false);
    clientStream.start(clientStreamListener);

    clientStream.start(clientStreamListener);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
  }
    // This attribute is available right after transport is started
    ClientStream clientStream = client.newStream(

    assertTrue(serverStreamListener.awaitHalfClosed(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  }
 * limitations under the License.
      assumeTrue(false);


      assertEquals(0, serverBefore.lastRemoteStreamCreatedTimeNanos);
      success = false;
    assertEquals(status.getDescription(), clientStreamStatus.getDescription());
    long clientFirstTimestampNanos;
                  @Override
    assertThat(clientStreamTracer1.nextOutboundEvent()).isEqualTo("outboundMessage(0)");
  @Test
  private static String newString(int size) {

    client.shutdown(shutdownReason);
    MockServerTransportListener serverTransportListener =
        methodDescriptor, new Metadata(), callOptions, noopTracers);
  public void socketStats() throws Exception {
      });
import static org.mockito.AdditionalAnswers.delegatesTo;
    assertNull("no additional message expected", serverStreamListener.messageQueue.poll());
  private ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
  @Test
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
    ManagedClientTransport.Listener listener = mock(ManagedClientTransport.Listener.class);
    clientStream.request(1);
    ServerStream serverStream = serverStreamCreation.stream;
    assertNotNull(serverStreamCreation.listener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
        methodDescriptor, new Metadata(), callOptions, tracers);
    } catch (UnsupportedOperationException ex) {
    clientStream.start(clientStreamListener);
    try {
    if (isEnabledSupportTracingMessageSizes()) {
    clientStream.start(new ClientStreamListener() {
    Metadata tooLargeMetadata = new Metadata();
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
        any(DisconnectError.class));
    assertEquals(0, clientBefore.lastMessageSentTimeNanos);
    if (!haveTransportTracer()) {


    assertFalse(clientStreamListener.isClosed());
    serverTransport.shutdown();
          .setResponseMarshaller(StringMarshaller.INSTANCE)
    assertTrue(serverListener.waitForShutdown(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    }

    assertTrue(serverTransportListener.waitForTermination(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    client.shutdown(Status.UNAVAILABLE);

  //   test no start reentrancy (esp. during failure) (transport and call)
    Metadata clientStreamTrailers =
    client = newClientTransport(server);
    doPingPong(serverListener);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
 * Unless required by applicable law or agreed to in writing, software
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(true);
  public void newStream_duringShutdown() throws Exception {

          assertFalse("too many messages received", messageReceived);
  }
      assertEquals(1, serverBefore.streamsStarted);
    assertEquals(status, clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
        clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    MockServerTransportListener serverTransportListener
  public void earlyServerClose_withServerHeaders() throws Exception {
      TransportStats clientBefore = getTransportStats(client);
    public String parse(InputStream stream) {
    for (; serverSent < 5; serverSent++) {
        while ((message = producer.next()) != null) {
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    InOrder inOrder = inOrder(mockClientTransportListener);
    startTransport(client, mockClientTransportListener);
    assertStatusEquals(shutdownStatus, serverStreamTracer1.getStatus());
  @Test
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        methodDescriptor, tooLargeMetadata, callOptions, tracers);
    assertEquals(serverSent + 6, clientReceived);
    Status status = strippedStatus.withCause(new Exception());
    assertNotNull(clientSocketStats.socketOptions.lingerSeconds);
    startTransport(client, mockClientTransportListener);
    serverHeaders.put(asciiKey, "server");
    assertEquals(methodDescriptor.getFullMethodName(), serverStreamCreation.method);
  protected abstract String testAuthority(InternalServer server);
      } catch (IOException ex) {
    assertEquals(status.getCode(), clientStreamStatus.getCode());
    TransportStats serverAfter = getTransportStats(serverTransportListener.transport);
    serverTransport = serverTransportListener.transport;

    StreamCreation serverStreamCreation
  @Test
      message.close();
    StreamCreation serverStreamCreation
              return tracer;
    serverStream.writeHeaders(new Metadata(), true);
    }
      try {
    return count;
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    clientStream.start(clientStreamListener);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    return sb.toString();
    serverStream.flush();
    server.start(serverListener);
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(false);
    assertThat(((ConnectionClientTransport) client).getAttributes()
  }

    if (isEnabledSupportTracingMessageSizes()) {
    TransportStats clientAfter = getTransportStats(client);
    ClientStreamListenerBase clientStreamListener1 = new ClientStreamListenerBase();
    ClientStream clientStream =
        throw new RuntimeException(ex);
    ManagedClientTransport client = newClientTransport(server);
import io.grpc.internal.MockServerTransportListener.StreamCreation;
    client = newClientTransport(server);
        eq(methodDescriptor.getFullMethodName()), any(Metadata.class));
    assertTrue(clientStreamTracer1.await(TIMEOUT_MS, TimeUnit.MILLISECONDS));

    assertTrue(clientStream.isReady());
    clientStream.request(1);
    MockServerTransportListener serverTransportListener =
      assertEquals(1, clientBefore.streamsStarted);
   */

    serverStreamCreation.stream.writeHeaders(tooLargeMetadata, true);

    stream.cancel(Status.CANCELLED);

import java.net.InetSocketAddress;
      assertEquals(1, serverAfter.streamsStarted);
    // A new server should be able to start listening, since the current server has given up
    assertEquals(
    for (int i = 0; i < 5; i++) {
  /** This assumes the server limits metadata size to GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE. */
    }

        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    clientStream.request(1);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    }
            transport ->
          .takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    }
 *

    assertSame(clientStreamTrailers, clientStreamTracer1.getInboundTrailers());
    stream = client.newStream(
    }
  protected static void startTransport(
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);

    Metadata.Key<String> tellTaleKey
    assertNull(clientStreamTracer1.getInboundTrailers());
      return;
    assertNull(clientStreamTracer1.nextInboundEvent());
        methodDescriptor, new Metadata(), callOptions, tracers);
  public void flowControlDoesNotDeadlockLargeMessage() throws Exception {
    // CALL_OPTIONS_RPC_OWNED_BY_BALANCER in CallOptions.  It won't be counted for in-use signal.
    // dealing with afterTermination is harder than duringShutdown.
      @Override
    clientStream.start(clientStreamListener);
 *     http://www.apache.org/licenses/LICENSE-2.0
    if (!codeOptions.contains(status.getCode())) {
    ClientStream stream2 = client.newStream(
    assertTrue(clientStreamTracer1.getInboundHeaders());
    serverStream.request(3);
      public void onReady() {
    assertNull("no additional message expected", clientStreamListener.messageQueue.poll());
    clientReceived +=
        new ClientStreamTracer[] { new ClientStreamTracer() {} });
        methodDescriptor, new Metadata(), callOptions, tracers);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    tooLargeMetadata.put(
    assertEquals("additional attribute value",
    assertEquals(fakeCurrentTimeNanos(), clientAfter.lastMessageSentTimeNanos);
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);

    Status status = strippedStatus.withCause(new Exception());

    assertNotNull("message expected", message);

    assertEquals(0, serverBefore.lastMessageReceivedTimeNanos);

  //   multiple streams on same transport

        .matches("outboundMessageSent\\(0, -?[0-9]+, -?[0-9]+\\)");
    ClientStream clientStream = client.newStream(
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    }
    client.shutdown(Status.UNAVAILABLE);
    if (serverTransport != null) {
    client.shutdown(Status.UNAVAILABLE);
  }
    int serverSent;
  protected ManagedClientTransport.Listener mockClientTransportListener
    ServerStream serverStream = serverStreamCreation.stream;
    assertNotNull(clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
          .takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    checkClientStatus(status, clientStreamStatus);
    }
  public void zeroMessageStream() throws Exception {
 * See the License for the specific language governing permissions and

    assertTrue(clientSocketStats.socketOptions.others.containsKey("SO_SNDBUF"));
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    client = newClientTransport(server);
        InputStream message;
    assertEquals(status.getCode(), clientStreamStatus.getCode());
  }
    server.start(serverListener);
    client = newClientTransport(server);
    assertThat(clientStreamTracer1.nextInboundEvent()).isEqualTo("inboundMessage(0)");
    doPingPong(serverListener);
  public static final int TEST_FLOW_CONTROL_WINDOW = 65 * 1024;
    TransportStats clientBefore = getTransportStats(client);
    clientStream.start(clientStreamListener);
      public void log(ChannelLogLevel level, String messageFormat, Object... args) {}
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;

   * on faster machines and more reliable on slower machines.
    server.start(serverListener);

    ServerStream serverStream = serverStreamCreation.stream;
    for (String str : actural) {
  }
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportReady();

    clientStream.halfClose();
    assertEquals(1, clientAfter.streamsSucceeded);
  }
    return socket.getStats().get().data;
    assertTrue(clientStreamTracer1.getInboundHeaders());
import com.google.common.util.concurrent.MoreExecutors;
    clientStream.start(clientListener);
      int port, List<ServerStreamTracer.Factory> streamTracerFactories);
  private static class StringBinaryMarshaller implements Metadata.BinaryMarshaller<String> {
    TransportStats clientBefore = getTransportStats(client);
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    server.stream.writeHeaders(new Metadata(), true);
    assertEquals(0, serverAfter.streamsFailed);
import static org.junit.Assert.assertFalse;
   * Moves the clock forward, for tests that require moving the clock forward. It is the transport
    MockServerTransportListener serverTransportListener

    assertEquals(Lists.newArrayList(clientHeadersCopy.getAll(binaryKey)),
    final ClientStream clientStream =
    assertNotNull(clientStreamTrailers);
    startTransport(client, mockClientTransportListener);
import static org.junit.Assert.assertThrows;
    doPingPong(serverListener);
    stream2.start(clientStreamListener2);
        .withCause(new Exception());
    assertEquals(methodDescriptor.getFullMethodName(), serverStreamCreation.method);
  //   multiple client transports to same server
    assertNotNull(serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));

    assertNotNull(serverStreamTracer1.getStatus());
    client = newClientTransport(server);
  }
    SocketAddress serverAddress = clientStream.getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
    assertNull(serverStreamTracer1.nextOutboundEvent());
        serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    client = newClientTransport(server);
    serverTransport = null;
        Lists.newArrayList(clientStreamTrailers.getAll(binaryKey)));
    clientStream.cancel(status);

    }
    Status shutdownReason = Status.UNAVAILABLE.withDescription("shutdown called");
    } catch (Exception ex) {
    client = newClientTransport(server);
    ClientStreamListener mockClientStreamListener2 = mock(ClientStreamListener.class);
  protected final ServerStreamTracer.Factory serverStreamTracerFactory = mock(
    MockServerTransportListener serverTransportListener
    // Make sure new streams still work properly
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();
    int serverReceived = verifyMessageCountAndClose(serverStreamListener.messageQueue, 1);
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
   * returned instance should be new and yet be accessible by new client transports.
    assertSame(clientStreamStatus2, clientStreamTracer2.getStatus());
    assertEquals(methodDescriptor.getFullMethodName(), serverStreamCreation.method);


    serverListener =
      }


        || !Objects.equal(expected.getDescription(), actual.getDescription())
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    serverStream.writeMessage(methodDescriptor.streamResponse(largeMessage));
    serverReceived += verifyMessageCountAndClose(serverStreamListener.messageQueue, 3);
          .build();
    // There is a race between client cancelling and server closing.  The final status seen by the
    Metadata tooLargeMetadata = new Metadata();

    client = newClientTransport(server);
    server.start(serverListener);
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
        shutdownReason, clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    Status serverStatus = serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertEquals(0, serverBefore.streamsSucceeded);
      TransportStats clientAfter = getTransportStats(client);

    server.start(serverListener);
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    try {
    assertSame(clientStreamTrailers, clientStreamTracer1.getInboundTrailers());
                new MockServerTransportListener(transport) {
    startTransport(client, mockClientTransportListener);
    server.start(serverListener);
  private static void assertCodeEquals(Status expected, Status actual) {
    Status strippedStatus = Status.INTERNAL.withDescription("I'm not listening");
 * distributed under the License is distributed on an "AS IS" BASIS,
    // in-use == false.

  }
      assertEquals(2, clientAfter.streamsStarted);
    serverStream.writeMessage(methodDescriptor.streamResponse("Hi. Who are you?"));

  @Test
        methodDescriptor, new Metadata(), callOptions, noopTracers);
    StreamCreation serverStreamCreation
    ClientStream clientStream = client.newStream(
        // It seems like flow control isn't working. _Surely_ flow control would have pushed-back
      assertThat(clientStreamTracer1.getOutboundWireSize()).isGreaterThan(0L);
    serverStreamCreation.stream.flush();
    final int maxToSend = 10 * 1024;
      public void log(ChannelLogLevel level, String message) {}
    message.close();
      public void closed(
  public void transportInUse_balancerRpcsNotCounted() throws Exception {
    server.shutdown();
    clientHeadersCopy.merge(clientHeaders);
    trailers.put(asciiKey, "dupvalue");
   * When non-null, will be shut down during tearDown(). However, it _must_ have been started with
  public void serverAlreadyListening() throws Exception {
  }
    // Netty channel.
  @Test
    stream.flush();
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    serverStream.close(Status.OK, new Metadata());
    client = newClientTransport(server);

import static org.junit.Assert.assertSame;
@RunWith(JUnit4.class)
    serverStream.close(status, new Metadata());
    startTransport(client, mockClientTransportListener);
    StreamCreation serverStreamCreation
    assertEquals(0, clientBefore.messagesReceived);
      serverStream.flush();
        methodDescriptor, new Metadata(), callOptions, tracers);

  @Test
    // As soon as stream2 is closed, even though stream1 is still open, the transport will report
    StreamCreation serverStreamCreation
    assertEquals(
    // start first stream
    assertEquals(status.getDescription(), clientStreamStatus.getDescription());
    assertTrue(clientStream.isReady());
import io.grpc.ServerStreamTracer;
    }
    MockServerTransportListener serverTransportListener
      assertEquals(
    {
                });
  // Not all transports support the tracer yet
    String largeMessage = newString(1024);
    @Override
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
   * Returns true if env var is set.
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    assertThat(((TestHeaderClientStreamTracer) clientStreamTracer1).transportAttrs)
      sbActual.append(str).append(",");
    client.shutdown(Status.UNAVAILABLE);
    startTransport(client, mockClientTransportListener);
    StreamCreation serverStreamCreation
    List<Status.Code> codeOptions = Arrays.asList(
  private static void assertStatusEquals(Status expected, Status actual) {
        methodDescriptor, new Metadata(), callOptions, tracers);

    assertNotEquals(Status.Code.OK, serverStatus.getCode());
    assertThat(serverStreamTracer1.nextInboundEvent()).isEqualTo("inboundMessage(0)");
   */
    serverReceived += verifyMessageCountAndClose(serverStreamListener.messageQueue, 1);

    MockServerTransportListener serverTransportListener
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();
    serverStream.request(1);
    assertNotNull(clientStreamListener.awaitHeaders(TIMEOUT_MS, TimeUnit.MILLISECONDS));
      port = ((InetSocketAddress) addr).getPort();
    assertNull(metadata.get(tellTaleKey));

    serverTransport = serverTransportListener.transport;
import io.grpc.InternalInstrumented;
    serverStream.close(Status.OK, new Metadata());
import com.google.common.util.concurrent.SettableFuture;
    serverStreamCreation.stream.writeHeaders(new Metadata(), true);
    verify(mockClientTransportListener).transportInUse(true);
    public String parseBytes(byte[] serialized) {
    assertSame(serverStatus, serverStreamTracer1.getStatus());
    assertEquals(methodDescriptor.getFullMethodName(), serverStreamCreation.method);
    MockServerTransportListener serverTransportListener
        new byte[GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE]);
    ClientStream clientStream = client.newStream(
    MockServerTransportListener serverTransportListener
  }
    server.start(serverListener);
  }
   */
    serverTransport = serverTransportListener.transport;

public abstract class AbstractTransportTest {
  }
  /**

    }
    verify(mockClientTransportListener).transportInUse(false);
  @Test
    SocketAddress clientAddress = serverStream.getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
          clientAfter.lastLocalStreamCreatedTimeNanos - clientFirstTimestampNanos);
  protected MethodDescriptor<String, String> methodDescriptor =

        // already. If this is normal, please configure the transport to buffer less.
    ServerStream serverStream = serverStreamCreation.stream;
    verify(mockClientTransportListener, never()).transportTerminated();
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportShutdown(any(Status.class),
    assertTrue(serverStream.isReady());
   * be present, and the cause should be stripped away.
    if (server != null) {
    serverStream.request(1);
    assertTrue(serverTransportListener.waitForTermination(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  protected final Attributes eagAttrs() {
  @Test
    // Make sure earlier stream works.
      public void messagesAvailable(MessageProducer producer) {
   * {@code serverListener}, otherwise tearDown() can't wait for shutdown which can put following
    startTransport(client, mockClientTransportListener);
    assertFalse(serverStreamListener.isHalfClosed());
  }

    serverStreamCreation.stream.close(Status.OK, tooLargeMetadata);
    clientStream.request(serverSent);
  private static final Attributes EAG_ATTRS =
    assertNull(clientStreamTracer1.getInboundTrailers());
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertTrue(serverListener.waitForShutdown(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    Status status = Status.OK.withDescription("... quite a lengthy discussion");
      sbExpected.append(str).append(",");
            = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    StringBuilder sbActual = new StringBuilder();
    serverStream.close(status, new Metadata());
    Metadata clientStreamTrailers =
    client = newClientTransport(server);

    client = newClientTransport(server);
    serverStream.request(1);
    // server is non-deterministic.
    ServerStream serverStream = serverStreamCreation.stream;
      assertThat(clientStreamTracer1.getInboundUncompressedSize()).isGreaterThan(0L);
    assertThat(serverStreamTracer1.nextOutboundEvent()).isEqualTo("outboundMessage(0)");
import io.grpc.Status;
        methodDescriptor, new Metadata(), callOptions, noopTracers);
  }
        .get(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS)).isSameInstanceAs(EAG_ATTRS);
    MockServerTransportListener serverTransportListener =
        methodDescriptor, new Metadata(), callOptions, tracers);

      serverStream.flush();
    new ClientStreamTracer() {}
    clientStream.cancel(Status.UNKNOWN);
  //   halfClose to trigger flush (client and server)
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
  }
    assertNotNull(clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
import static org.mockito.ArgumentMatchers.eq;
  @After
    clientStream.start(clientStreamListener);
    long serverFirstTimestampNanos;
    // If this times out, the server probably isn't noticing the metadata size
  protected MockServerListener serverListener = new MockServerListener();
    ServerStream serverStream = serverStreamCreation.stream;
      = mock(ManagedClientTransport.Listener.class);
    }
    TransportStats serverBefore = getTransportStats(serverTransportListener.transport);

    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
import com.google.common.base.Objects;

    serverTransport = serverTransportListener.transport;

    StreamCreation serverStreamCreation
    ClientStream clientStream =
      new TimeProvider() {
  @Test
    stream.flush();
              new ArrayDeque<>(Arrays.asList(serverStreamTracer1, serverStreamTracer2));
        Metadata.Key.of("foo-bin", Metadata.BINARY_BYTE_MARSHALLER),
    // Verify that flow control will push back on server.
      assertThat(serverStreamTracer1.getOutboundUncompressedSize()).isGreaterThan(0L);
    assertNull(clientStreamTracer1.getInboundTrailers());
  public void ping() throws Exception {
    Status status = Status.OK.withDescription("Nice talking to you");
    ClientTransport.PingCallback mockPingCallback = mock(ClientTransport.PingCallback.class);
    assertThat(clientStreamTracer1.nextInboundEvent())
    public static final StringMarshaller INSTANCE = new StringMarshaller();
    server.start(serverListener);
    }
    client = newClientTransport(server);

    ClientStream clientStream =

    inOrder.verify(mockClientTransportListener).transportTerminated();
    // Verify that the callback has been called only once for true and false respectively
      assertThat(clientStreamTracer1.getOutboundUncompressedSize()).isGreaterThan(0L);
    client = newClientTransport(server);

    Status status = Status.DEADLINE_EXCEEDED.withDescription("It was bound to happen")
    assertSame(clientStreamTrailers, clientStreamTracer1.getInboundTrailers());
    server.start(serverListener);


    }
  @Test
    ClientStream clientStream = client.newStream(
    assertTrue(serverSent > 0);
        clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    serverListener = new MockServerListener();
    clientStream.cancel(status);
    serverStream.request(1);
    serverTransport.shutdownNow(shutdownStatus);
  @Test

    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));

        clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS);
                  }
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    client = newClientTransport(server);
import java.util.Arrays;
  }
    clientHeaders.put(asciiKey, "dupvalue");
        client.newStream(
    }

  @Test
    client = newClientTransport(server);
    serverStreamCreation.stream.writeMessage(methodDescriptor.streamResponse("response"));
        Metadata.Key.of("foo-bin", Metadata.BINARY_BYTE_MARSHALLER),
    ServerStream serverStream = serverStreamCreation.stream;
    TransportStats serverBefore = getTransportStats(serverTransportListener.transport);
    // Cause should not be transmitted between server and client

        = serverTransportListener.takeStreamOrFail(20 * TIMEOUT_MS, TimeUnit.MILLISECONDS);
  public void checkClientAttributes() throws Exception {
    Metadata trailers = new Metadata();
import java.io.ByteArrayInputStream;
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;


    assertEquals(1, serverAfter.streamsFailed);
  public void serverCancel() throws Exception {
  //   server transport shutdown triggers client shutdown (via GOAWAY)
      ServerStream serverStream = serverStreamCreation.stream;

      Attributes.Key.create("additional-attr");
      assertEquals(0, clientBefore.streamsStarted);

    StreamCreation serverStreamCreation2
import java.util.concurrent.Future;
    }
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    client = newClientTransport(server);
    client = newClientTransport(server);
import org.junit.runner.RunWith;
    } catch (UnsupportedOperationException ex) {
      fail("Status code was not expected: " + status);
    if (!haveTransportTracer()) {
    // boilerplate
    server.stream.close(Status.INTERNAL, new Metadata());
    StreamCreation serverStreamCreation
  }
    serverTransport = serverTransportListener.transport;
  public void transportTracer_streamStarted() throws Exception {
    assertTrue(serverStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    startTransport(client, mockClientTransportListener);
    verify(mockPingCallback, timeout(TIMEOUT_MS)).onSuccess(ArgumentMatchers.anyLong());
  }
    }
      }
    serverStreamCreation2.stream.close(Status.OK, new Metadata());

    StreamCreation serverStreamCreation1
      }
  public void ping_afterTermination() throws Exception {
    serverStream.request(1);
    clientStream.start(clientStreamListener);
    clientStream.start(clientStreamListener);
    doPingPong(serverListener);
    client = newClientTransport(server);
    verifyMessageCountAndClose(clientStreamListener.messageQueue, 1);

import java.io.InputStream;
    StreamCreation serverStreamCreation =
  @Test
    // after having sent a RST_STREAM to the server. Previously, this would have broken the
      @Override
    server.start(serverListener);
    stream1.halfClose();
      assertEquals(fakeCurrentTimeNanos(), clientAfter.lastLocalStreamCreatedTimeNanos);
        // It seems like flow control isn't working. _Surely_ flow control would have pushed-back
   * Returns the authority string used by a client to connect to {@code server}.
   */

    clientStream.cancel(Status.CANCELLED);
  /**
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertEquals(fakeCurrentTimeNanos(), clientAfter.lastMessageReceivedTimeNanos);
  }
    stream2.start(clientStreamListener2);
    client = newClientTransport(server);
  public void shutdownNowKillsServerStream() throws Exception {
    ClientStream clientStream = client.newStream(
  @Test


    assertEquals(tracerKeyValue, serverStreamCreation.headers.get(tracerHeaderKey));
    Metadata clientStreamTrailers =
    serverHeaders.put(asciiKey, "dupvalue");
    if (isEnabledSupportTracingMessageSizes()) {

    trailers.put(binaryKey, "äbinarytrailers");
    clientReceived += verifyMessageCountAndClose(clientStreamListener.messageQueue, 1);

  /** This assumes the client limits metadata size to GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE. */

    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    clientStream.request(1);
    assertEquals(testAuthority(server), serverStream.getAuthority());
    server.start(serverListener);
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
      }
    StreamCreation serverStreamCreation =
    assertEquals(1, serverAfter.streamsSucceeded);
        methodDescriptor, new Metadata(), callOptions, tracers);
      clientFirstTimestampNanos = clientAfter.lastLocalStreamCreatedTimeNanos;
    clientStream.request(1);
    };

    verify(mockClientTransportListener).transportInUse(true);
    TransportStats serverAfter = getTransportStats(serverTransportListener.transport);
    server.start(serverListener);
    Status status = strippedStatus.withCause(new Exception());

    server.stream.writeMessage(methodDescriptor.streamResponse("response"));
  }
    // do not validate stats until close() has been called on client
  }
   * assertion fails.
    serverReceived +=
    serverTransport = serverTransportListener.transport;
    assertEquals(0, clientBefore.lastMessageReceivedTimeNanos);
    List<Status.Code> codeOptions = Arrays.asList(
   */
    // setup


    assertTrue(clientStream.isReady());
    assertEquals(0, serverBefore.streamsFailed);
    assertEquals(1, clientAfter.messagesReceived);
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));


    assertEquals(Lists.newArrayList(clientHeadersCopy.getAll(asciiKey)),
  //   flow control provides precisely number of messages requested (client and server)

    Metadata clientHeaders = new Metadata();
      fail("Status code was not expected: " + status);
import static org.junit.Assert.assertNull;
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();
      @Override
          Status status, RpcProgress rpcProgress, Metadata trailers) {
          public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {
        clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    serverStreamCreation
  }
            TestServerStreamTracer tracer = tracers.poll();
    serverStream.writeHeaders(new Metadata(), true);
        .matches("inboundMessageRead\\(0, -?[0-9]+, -?[0-9]+\\)");
    assertCodeEquals(Status.CANCELLED, clientStreamStatus);
import io.grpc.ChannelLogger;

    client = newClientTransport(server);
    public static final StringBinaryMarshaller INSTANCE = new StringBinaryMarshaller();
    @Override

      clientStreamTracer1, clientStreamTracer2
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    ClientTransport.PingCallback mockPingCallback = mock(ClientTransport.PingCallback.class);
  @Test
    clientStream.flush();
    stream2.cancel(Status.CANCELLED);
    assertEquals(fakeCurrentTimeNanos(), serverAfter.lastMessageReceivedTimeNanos);

      metadata.put(tracerHeaderKey, tracerKeyValue);
    clientStream.request(1);
    ClientStream clientStream = client.newStream(
    server.stream.request(1);
    assertEquals(0, serverBefore.streamsSucceeded);
    client = null;
    assertFalse(serverStatus.isOk());
      ClientStream clientStream = client.newStream(
    assertStatusEquals(clientStreamStatus, clientStreamTracer1.getStatus());
    ClientStream stream1 = client.newStream(
    serverReceived += verifyMessageCountAndClose(serverStreamListener.messageQueue, 1);
    inOrder.verify(mockClientTransportListener).transportShutdown(statusCaptor.capture(),
    inOrder.verify(mockClientTransportListener).transportShutdown(same(shutdownReason),
    assertSame(status, serverStreamTracer1.getStatus());
    return false;

    checkClientStatus(status, clientStreamStatus);
  public void transportTracer_server_streamEnded_nonOk() throws Exception {
    int port = -1;
    clientStream.writeMessage(methodDescriptor.streamRequest("MESSAGE"));

        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    }
    assertNull(clientStreamTracer1.getInboundTrailers());
        methodDescriptor, new Metadata(), callOptions, tracers);

        serverStream.getAttributes().get(ADDITIONAL_TRANSPORT_ATTR_KEY));
    server.start(serverListener);
  }
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(false);
  @Test
    assertTrue(clientStreamTracer1.getOutboundHeaders());
    Metadata clientHeaders = new Metadata();
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(true);
  public void basicStream() throws Exception {
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    public void streamCreated(Attributes transportAttrs, Metadata metadata) {
   * Returns a new transport that when started will be able to connect to {@code server}.

    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;

    startTransport(client, mockClientTransportListener);
    ClientStreamListenerBase clientStreamListener2 = new ClientStreamListenerBase();
   * Verifies that the client status is as expected. By default, the code and description should

import io.grpc.CallOptions;

      port = ((InetSocketAddress) addr).getPort();
                  public Attributes transportReady(Attributes attributes) {
    server.start(serverListener);
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();
   * time for actions _not_ to happen. Since it is based on doing an actual RPC with actual
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    List<Status.Code> codeOptions = Arrays.asList(
  //   queued message InputStreams are closed on stream cancel
    advanceClock(100, TimeUnit.MILLISECONDS);
   */
    clientReceived += verifyMessageCountAndClose(clientStreamListener.messageQueue, 4);
    StreamCreation serverStreamCreation
        methodDescriptor, new Metadata(), callOptions, noopTracers);
    runIfNotNull(client.start(mockClientTransportListener));
          assertEquals("foo", methodDescriptor.parseResponse(message));
    assertEquals(0, serverBefore.lastMessageSentTimeNanos);
  }

    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    client = newClientTransport(server);
    Metadata clientStreamTrailers =
    ClientStreamListenerBase clientStreamListener1 = new ClientStreamListenerBase();
    // Ensure that for a closed ServerStream, interactions are noops
  public void openStreamPreventsTermination() throws Exception {

    TransportStats clientAfter = getTransportStats(client);

    serverStreamCreation.stream.writeHeaders(new Metadata(), true);
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  }
  /**
import java.util.ArrayDeque;
    Metadata serverHeaders = new Metadata();
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(true);
  private final Metadata.Key<String> tracerHeaderKey = Metadata.Key.of(
    clientStream.start(clientStreamListener);
    assertNotNull(clientStreamListener.awaitHeaders(TIMEOUT_MS, TimeUnit.MILLISECONDS));
import java.net.SocketAddress;
import static org.mockito.Mockito.timeout;
  @Test
import java.util.List;
    assertEquals(0, clientBefore.streamsSucceeded);
    startTransport(client, mockClientTransportListener);
    assertAsciiMetadataValuesEqual(
    assertSame(clientStreamStatus, clientStreamTracer1.getStatus());
    assertEquals(0, clientBefore.messagesSent);
        client.newStream(
    assertNull(serverStreamTracer1.getServerCallInfo());
    TransportStats serverBefore = getTransportStats(serverTransportListener.transport);
    serverTransport = serverTransportListener.transport;
        methodDescriptor, new Metadata(), callOptions, noopTracers);
    assertSame(status, serverStreamTracer1.getStatus());
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  protected abstract ManagedClientTransport newClientTransport(InternalServer server);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
import java.util.concurrent.ExecutionException;
    server.start(serverListener);
    Status shutdownReason = Status.UNAVAILABLE.withDescription("shutdown called");
/** Standard unit tests for {@link ClientTransport}s and {@link ServerTransport}s. */
          methodDescriptor, new Metadata(), callOptions, noopTracers);
   * Returns a new server that when started will be able to be connected to from the client. Each
  }
        methodDescriptor, new Metadata(), callOptions, tracers);
    client = newClientTransport(server);
    clientHeaders.put(binaryKey, "äbinaryclient");
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;

    TransportStats serverBefore = getTransportStats(serverTransportListener.transport);
    client = newClientTransport(server);
      clientStream.flush();
    assertTrue(clientStreamTracer1.getInboundHeaders());
    verify(mockClientTransportListener, never()).transportInUse(anyBoolean());
        Status.Code.UNKNOWN, Status.Code.RESOURCE_EXHAUSTED, Status.Code.INTERNAL);
    assertCodeEquals(Status.UNAVAILABLE, statusCaptor.getValue());

        methodDescriptor, new Metadata(), callOptions, noopTracers);
                    return super.transportReady(attributes).toBuilder()
    Metadata clientStreamTrailers =

        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assumeTrue("apparently start is not impacted by interruption, so nothing to test", !success);
  public void transportTracer_client_streamEnded_nonOk() throws Exception {
    verify(mockClientTransportListener).transportInUse(false);
    assertEquals(1, clientAfter.streamsFailed);
    serverHeaders.put(binaryKey, "dup,value");
    doPingPong(serverListener);
      public void headersRead(Metadata headers) {
  public void transportTracer_server_send_msg() throws Exception {
    stream.start(clientStreamListener);
        client.newStream(
    Status strippedStatus = Status.INTERNAL.withDescription("I'm not listening");
          TimeUnit.MILLISECONDS.toNanos(elapsedMillis),
    server = null;
    client = newClientTransport(server);
    assertEquals(0, clientAfter.streamsSucceeded);
  public void serverNotListening() throws Exception {
    serverStream.writeMessage(methodDescriptor.streamResponse(largeMessage));
      ManagedClientTransport.Listener listener) {
import org.junit.runners.JUnit4;
    ServerStream serverStream = serverStreamCreation.stream;
      assertEquals(2, serverAfter.streamsStarted);
  public void transportTracer_server_streamEnded_ok() throws Exception {
import static org.junit.Assert.assertTrue;
      serverStream.close(Status.OK, new Metadata());
      clientStream.start(clientStreamListener);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    StringBuilder sb = new StringBuilder(size);
    serverStream.close(status, trailers);
    client = null;

  private void assertAsciiMetadataValuesEqual(Iterable<String> expected, Iterable<String> actural) {
    client = newClientTransport(server);
    closedCalled.get(5, TimeUnit.SECONDS);
        clientStreamListener2.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    clientStream.flush();
    server.start(serverListener);
        Lists.newArrayList(trailers.getAll(binaryKey)),
    // Block until closedCalled was set.

    server.start(serverListener);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    stream.start(mockClientStreamListener2);
    StreamCreation serverStreamCreation2
        Lists.newArrayList(serverStreamCreation.headers.getAll(asciiKey)));
      ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();

      @Override
  /**

import org.mockito.InOrder;

    ClientStreamListenerBase clientStreamListener2 = new ClientStreamListenerBase();
        new byte[GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE]);

    assertSame(status, serverStreamTracer1.getStatus());
    int port = -1;
    ServerStream serverStream = serverStreamCreation.stream;
    ClientStream clientStream = client.newStream(
        assertEquals("nevermind", status.getDescription());
  private final CallOptions callOptions = CallOptions.DEFAULT;
    stream1.halfClose();
    serverStream.writeHeaders(new Metadata(), true);
    client = newClientTransport(server);
    startTransport(client, mockClientTransportListener);
    startTransport(client, mockClientTransportListener);
  /**
    // Verify that the callback has been called only once for true and false respectively

    try {
    startTransport(client, mockClientTransportListener);
      assertEquals(fakeCurrentTimeNanos(), serverAfter.lastRemoteStreamCreatedTimeNanos);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();

        return new String(ByteStreams.toByteArray(stream), UTF_8);
      assertThat(clientStreamTracer1.getInboundWireSize()).isGreaterThan(0L);
    serverStreamCreation.stream.writeHeaders(new Metadata(), true);
    }

      // Transport doesn't support ping, so this neither passes nor fails.
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportShutdown(any(Status.class),
  /**
import static org.junit.Assert.assertNotNull;
   * SETTINGS/WINDOW_UPDATE exchange.
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertTrue(serverStreamTracer1.await(TIMEOUT_MS, TimeUnit.MILLISECONDS));
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    ClientStream stream1 = client.newStream(
    Status strippedStatus = Status.OK.withDescription("Hello. Goodbye.");
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();

    serverReceived += verifyMessageCountAndClose(serverStreamListener.messageQueue, 4);
    assertStatusEquals(serverStatus, serverStreamTracer1.getStatus());

    assertEquals(0, serverAfter.streamsSucceeded);
    verify(mockClientTransportListener, never()).transportInUse(anyBoolean());
    serverStream.writeHeaders(serverHeaders, true);
    assertTrue(serverStream.isReady());
    // second time should not throw, as the first time should not have bound to the port
      assertEquals(
    server.shutdown();

        .isSameInstanceAs(((ConnectionClientTransport) client).getAttributes());
    stream.start(clientStreamListener);
    assertFalse(clientStreamStatus.isOk());
    serverStreamCreation.stream.request(1);
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportReady();
    StreamCreation serverStreamCreation
        methodDescriptor, new Metadata(), callOptions, tracers);

    verifyMessageCountAndClose(serverStreamCreation.listener.messageQueue, 1);
    verify(mockClientTransportListener, never()).transportInUse(false);
        methodDescriptor, new Metadata(), callOptions, noopTracers);
    serverStream.close(status, new Metadata());
    StreamCreation serverStreamCreation
        client.newStream(methodDescriptor, new Metadata(), callOptions, tracers);
    ServerStream serverStream = serverStreamCreation.stream;
    stream.writeMessage(methodDescriptor.streamRequest("foo"));
    serverTransport = serverTransportListener.transport;
  /**
    StreamCreation serverStreamCreation
   * Only assert that the Status.Code matches, but provide the entire actual result in case the
import static org.mockito.ArgumentMatchers.any;
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
    serverStream.close(status, new Metadata());
  static boolean waitForFuture(Future<?> future, long timeout, TimeUnit unit)
    }
    for (String str : expected) {
    serverHeaders.put(binaryKey, "äbinaryserver");
  protected void advanceClock(long offset, TimeUnit unit) {
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(false);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
      // Transport doesn't support ping, so this neither passes nor fails.
    clientStream.cancel(Status.UNKNOWN);
    assertEquals(

    verify(mockClientTransportListener, never()).transportInUse(anyBoolean());
    assertSame(status, serverStreamTracer1.getStatus());
    assertTrue(clientStreamTracer1.getOutboundHeaders());
  }
package io.grpc.internal;

    startTransport(client, mockClientTransportListener);
    }
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        methodDescriptor, new Metadata(), callOptions, tracers);
  public void clientChecksInboundMetadataSize_trailer() throws Exception {
    trailers.put(binaryKey, "dup,value");
    StreamCreation serverStreamCreation
    startTransport(client, mockClientTransportListener);
  @SuppressWarnings("deprecation")
  @Test
  @Test

    clientStream.halfClose();

        serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    StreamCreation serverStreamCreation
    assertTrue(clientStreamTracer1.getOutboundHeaders());

    startTransport(client, mockClientTransportListener);
    TransportStats clientBefore = getTransportStats(client);
    assertThrows(IOException.class, () -> server2.start(new MockServerListener()));
    startTransport(client, mockClientTransportListener);
    serverHeaders.put(asciiKey, "dupvalue");
    }
    serverStream.close(Status.UNKNOWN, new Metadata());
        fail("Too many messages sent before isReady() returned false");
    serverTransport = serverTransportListener.transport;
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
      @Override
    clientStream.request(1);
    assertTrue(serverStreamTracer1.await(TIMEOUT_MS, TimeUnit.MILLISECONDS));
      clientStream.flush();
    });
  @Test
    Metadata metadata = clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  @Test
      return false;

    serverStream.close(status, trailers);
    if (expected == null) {
    TransportStats serverAfter = getTransportStats(serverTransportListener.transport);
      TransportStats serverBefore = getTransportStats(serverTransportListener.transport);
    StreamCreation server
    startTransport(client, mockClientTransportListener);
    MockServerTransportListener serverTransportListener
      TransportStats clientAfter = getTransportStats(client);

      client.ping(mockPingCallback, MoreExecutors.directExecutor());
        client.newStream(
import static org.mockito.Mockito.verify;
    assertEquals("Hi. Who are you?", methodDescriptor.parseResponse(message));
    checkClientStatus(status, clientStreamStatus);
    assertEquals(
    assertNull(clientStreamTracer2.getInboundTrailers());
    server.start(serverListener);
      return new ByteArrayInputStream(value.getBytes(UTF_8));
    // Verify server only receives one message if that's all it requests.
    startTransport(client, mockClientTransportListener);
  @Test
      }
    assertEquals(expectedStatus.getDescription(), clientStreamStatus.getDescription());
   * Helper that simply does an RPC. It can be used similar to a sleep for negative testing: to give
import static org.mockito.Mockito.inOrder;

    serverTransport = serverTransportListener.transport;
    if (!haveTransportTracer()) {
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    server.start(serverListener);
    assertEquals(1, clientAfter.streamsFailed);
    ClientStream stream = client.newStream(
    clientStream.request(1);

        Status.Code.UNKNOWN, Status.Code.RESOURCE_EXHAUSTED, Status.Code.INTERNAL);
        methodDescriptor, clientHeaders, callOptions, tracers);
    serverStreamCreation.stream.close(Status.OK, new Metadata());
  }
    serverTransport = serverTransportListener.transport;
import static com.google.common.truth.Truth.assertThat;

        new MockServerListener(
    return EAG_ATTRS;

    clientReceived += verifyMessageCountAndClose(clientStreamListener.messageQueue, 3);
    when(mockClientTransportListener.filterTransport(any())).thenAnswer(i -> i.getArguments()[0]);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  public void transportInUse_clientCancel() throws Exception {
      serverStream.flush();
    assertTrue(serverTransportListener.waitForTermination(TIMEOUT_MS, TimeUnit.MILLISECONDS));

    ClientStreamListener clientListener = mock(ClientStreamListener.class);
    assertSame(status, serverStreamTracer1.getStatus());
      if (serverSent > maxToSend) {

    if (addr instanceof InetSocketAddress) {
    assertNotNull(serverSocketStats.socketOptions.lingerSeconds);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    // Start server to just acquire a port.
import static org.mockito.ArgumentMatchers.anyString;
    server.start(serverListener);
  @Test
      Thread.interrupted(); // clear interruption

        methodDescriptor, new Metadata(), callOptions, tracers);
    server = newServer(port, Arrays.asList(serverStreamTracerFactory));
  private static TransportStats getTransportStats(InternalInstrumented<SocketStats> socket)
    server.start(serverListener);
    assertSame(status, clientStreamTracer1.getStatus());
      server.shutdown();
/*
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  public void frameAfterRstStreamShouldNotBreakClientChannel() throws Exception {
    assertThat(((ConnectionClientTransport) client).getAttributes()
    client = newClientTransport(server);
    stream2.start(clientStreamListener2);

    serverStream.request(1);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
        "serverLocal " + serverStream.getAttributes(), serverAddress, serverSocketStats.local);
    serverStream.flush();
  public void serverStartInterrupted() throws Exception {
    server.start(serverListener);
    assertEquals(
    assertEquals(status.getCode(), clientStreamStatus.getCode());
    }
      return new String(serialized, UTF_8);
        any(DisconnectError.class));
    TransportStats clientBefore = getTransportStats(client);
    startTransport(client, mockClientTransportListener);
   */
  /**
    boolean success;
      clientStream.flush();


    StreamCreation serverStreamCreation
    ServerStream serverStream = serverStreamCreation.stream;

  public void newStream_afterTermination() throws Exception {
      ServerStream serverStream = serverStreamCreation.stream;
    server.start(serverListener);
  /**
    startTransport(client, mockClientTransportListener);

        serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
import static org.mockito.ArgumentMatchers.anyBoolean;
    ClientStream clientStream = client.newStream(
    stream2.start(clientStreamListener2);
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportReady();
    }
    clientStream.writeMessage(methodDescriptor.streamRequest("foo"));
    Status status = strippedStatus.withCause(new Exception());
  @Test
  private Metadata.Key<String> binaryKey = Metadata.Key.of(
  }
    assertTrue(clientStreamTracer1.getOutboundHeaders());
    serverStream.request(clientSent);

        Lists.newArrayList(clientStreamTrailers.getAll(asciiKey)));
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  }
    return new ChannelLogger() {
    clientStream.start(clientStreamListener);
          .setType(MethodDescriptor.MethodType.UNKNOWN)
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertSame(clientStreamStatus, clientStreamTracer1.getStatus());

    if (!haveTransportTracer()) {
    ManagedClientTransport client = newClientTransport(server);

    MockServerTransportListener serverTransportListener
    startTransport(client, mockClientTransportListener);
        Lists.newArrayList(serverHeadersCopy.getAll(binaryKey)),
      "key-bin", StringBinaryMarshaller.INSTANCE);
  @Test
    TransportStats clientAfter = getTransportStats(client);
    ClientStream stream = client.newStream(
  @Test
      fail("expected should not be null");
    MockServerTransportListener serverTransportListener
    if (isEnabledSupportTracingMessageSizes()) {
    tooLargeMetadata.put(tellTaleKey, "true");
    StreamCreation serverStreamCreation
    StreamCreation serverStreamCreation
    assertEquals(0, clientBefore.streamsFailed);
    client.shutdown(Status.UNAVAILABLE);
    int clientReceived = verifyMessageCountAndClose(clientStreamListener.messageQueue, 1);
    // very basic sanity check that socket options are populated
    assertTrue(clientStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
      return;
    MockServerTransportListener serverTransportListener
    clientStream.writeMessage(methodDescriptor.streamRequest("foo"));
    server.start(serverListener);
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  private Metadata.Key<String> asciiKey = Metadata.Key.of(
    assertEquals(0, serverBefore.streamsFailed);
      fail("Status code was not expected: " + status);
    trailers.put(asciiKey, "dupvalue");
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);


    assertEquals(1, serverAfter.streamsFailed);
    clientHeaders.put(asciiKey, "dupvalue");
    startTransport(client, mockClientTransportListener);
    }
      ServerStreamTracer.Factory.class,
      TransportStats serverBefore = getTransportStats(serverTransportListener.transport);
    assertEquals(0, serverBefore.messagesReceived);
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
        }

        clientStream.cancel(Status.CANCELLED.withCause(status.asRuntimeException()));

    MockServerTransportListener serverTransportListener
import io.grpc.internal.testing.TestServerStreamTracer;
import org.mockito.ArgumentMatchers;
    // further action after sufficient observation.
    trailers.put(asciiKey, "dupvalue");
    ClientStream stream = client.newStream(
    int port = -1;

    server.start(serverListener);
    // stream2 is the normal RPC, and will be counted for in-use
    // differentiate between client and server shutdownNow. The status is not really used on
        assertEquals(Status.CANCELLED.getCode(), status.getCode());
    clientStream.writeMessage(methodDescriptor.streamRequest("MESSAGE"));
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    Status status = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    stream2.halfClose();
    }
  }


    serverTransport = serverTransportListener.transport;
        methodDescriptor, new Metadata(), callOptions, tracers);
    SocketAddress addr = server.getListenSocketAddress();
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  private static void assertCodeEquals(String message, Status expected, Status actual) {
    assertEquals(0, clientAfter.streamsSucceeded);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();

    @Override
  public void earlyServerClose_serverFailure_withClientCancelOnListenerClosed() throws Exception {
    verify(mockPingCallback, timeout(TIMEOUT_MS)).onFailure(statusCaptor.capture());
            }
    }
    // Test that the channel is still usable i.e. we can receive headers from the server on a
    clientStream.writeMessage(methodDescriptor.streamRequest("request"));
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
      @Override
    serverStreamCreation.stream.flush();
  public void interactionsAfterServerStreamCloseAreNoops() throws Exception {
    ClientStream stream2 = client.newStream(
  protected final TestServerStreamTracer serverStreamTracer1 = new TestServerStreamTracer();
    assertSame(clientStreamStatus, clientStreamTracer1.getStatus());
        Lists.newArrayList(trailers.getAll(binaryKey)),
    doPingPong(serverListener);

    client = newClientTransport(server);
      if (clientSent > maxToSend) {
    server.start(serverListener);
    doPingPong(serverListener);
    // Ensure that for a cancelled ClientStream, interactions are noops
        client.newStream(

    MockServerTransportListener serverTransportListener


    Status status = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    ClientStream stream2 = client.newStream(

   */
    clientHeaders.put(asciiKey, "client");
      serverStream.writeMessage(methodDescriptor.streamResponse(largeMessage));
    // Just get free port
    clientStream.halfClose();
  }
                        .set(ADDITIONAL_TRANSPORT_ATTR_KEY, "additional attribute value")
   */
    assertTrue(serverStreamListener.awaitHalfClosed(TIMEOUT_MS, TimeUnit.MILLISECONDS));

        || !Objects.equal(expected.getCause(), actual.getCause())) {
    stream.start(clientStreamListener);
  @Test

    assertTrue(serverTransportListener.isTerminated());
    trailers.put(asciiKey, "trailers");
    TransportStats clientAfter = getTransportStats(client);
    startTransport(client, mockClientTransportListener);
    client = null;
      assertEquals(0, clientBefore.lastRemoteStreamCreatedTimeNanos);
  }
  /**
      ClientStream clientStream = client.newStream(

    client.shutdownNow(status);
    }
      throw new AssertionError(ex);
        serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    serverTransport = null;
    assertTrue(clientStreamTracer1.getOutboundHeaders());
    assertSame(status, clientStreamTracer1.getStatus());
    // setup
    Thread.sleep(100);
    SocketStats clientSocketStats = client.getStats().get();
        = Metadata.Key.of("tell-tale", Metadata.ASCII_STRING_MARSHALLER);
  }
      "GRPC_EXPERIMENTAL_SUPPORT_TRACING_MESSAGE_SIZES";
  }
    assertCodeEquals(Status.OK, clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  }

import io.grpc.internal.testing.TestClientStreamTracer;
    assertNull(clientStreamStatus.getCause());
    MockServerTransportListener serverTransportListener =
          .setFullMethodName("service/method")
          Status status, RpcProgress rpcProgress, Metadata trailers) {

    assertTrue(serverStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    // And now check that the streams can still complete normally.

    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();
  }

    tooLargeMetadata.put(
  public void clientCancel() throws Exception {
    stream1.cancel(Status.CANCELLED);
  }


      assertTrue(serverListener.waitForShutdown(TIMEOUT_MS, TimeUnit.MILLISECONDS));

    ServerStream serverStream = serverStreamCreation.stream;
import com.google.common.collect.Lists;
        serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    clientHeaders.put(binaryKey, "dup,value");
import org.junit.Test;

    client = newClientTransport(server);
    clientStream.start(clientStreamListener);
    StreamCreation serverStreamCreation
        methodDescriptor, new Metadata(), callOptions, noopTracers);
    assertTrue(serverStream.isReady());
import io.grpc.ClientStreamTracer;
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    serverStream.writeHeaders(new Metadata(), true);
    client = newClientTransport(server);
    assertNull(serverStatus.getCause());
        methodDescriptor, new Metadata(), callOptions, tracers);
    MockServerTransportListener serverTransportListener
    ServerStream serverStream = serverStreamCreation.stream;
import org.junit.Before;
    assertTrue(clientStream.isReady());
        client.newStream(
    serverTransport = serverTransportListener.transport;
    }
    assertCodeEquals(Status.UNAVAILABLE, clientStreamStatus2);
    assertTrue(clientSent > 0);
      clientStream.writeMessage(methodDescriptor.streamRequest(largeMessage));
  @Test
        methodDescriptor, new Metadata(), callOptions, tracers);


      @Override
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    server.stream.close(Status.INTERNAL, new Metadata());
  }

    client = newClientTransport(server);
        Status.Code.UNKNOWN, Status.Code.RESOURCE_EXHAUSTED, Status.Code.INTERNAL);
      assertThat(serverStreamTracer1.getInboundWireSize()).isGreaterThan(0L);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase() {
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    serverStream.writeHeaders(new Metadata(), true);
    ServerStream serverStream = serverStreamCreation.stream;
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportInUse(false);
    startTransport(client, mockClientTransportListener);
    assertEquals(0, serverBefore.streamsSucceeded);
    startTransport(client, mockClientTransportListener);
    MockServerTransportListener serverTransportListener
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportReady();


    }
    clientStream.halfClose();
      clientStream.start(clientStreamListener);
    }
      return;
      serverStream.close(Status.OK, new Metadata());
  @Test

    final Status status = Status.CANCELLED.withDescription("nevermind");
 *
            return new TestServerStreamTracer();
    if (actual == null || !expected.getCode().equals(actual.getCode())
          }
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
import java.util.concurrent.TimeUnit;

    message = clientStreamListener.messageQueue.poll(TIMEOUT_MS, TimeUnit.MILLISECONDS);

  @Test

      private boolean messageReceived = false;
import java.util.concurrent.BlockingQueue;
    assertTrue(serverListener.waitForShutdown(TIMEOUT_MS, TimeUnit.MILLISECONDS));

    // Make sure there are at least a few messages buffered.
    StreamCreation serverStreamCreation1
    client = newClientTransport(server);
    inOrder.verify(mockClientTransportListener).transportShutdown(any(Status.class),
    // Stream prevents termination

        "serverRemote " + serverStream.getAttributes(), clientAddress, serverSocketStats.remote);


        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  private static final Attributes.Key<String> ADDITIONAL_TRANSPORT_ATTR_KEY =

    ClientStream clientStream = client.newStream(
  }
    serverStreamCreation.stream.writeMessage(methodDescriptor.streamResponse("bar"));
    serverHeadersCopy.merge(serverHeaders);
    MockServerTransportListener serverTransportListener
    serverStream.flush();

    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
   * callbacks, it generally provides plenty of time for Runnables to execute. But it is also faster
    // do not validate stats until close() has been called on client
      clientStream.writeMessage(methodDescriptor.streamResponse(largeMessage));
    serverStreamCreation.stream.writeMessage(methodDescriptor.streamResponse("response"));
    startTransport(client, mockClientTransportListener);
    final ClientStream clientStream =
  };
    } catch (ExecutionException ex) {
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
      assertNotNull(message);
          .setRequestMarshaller(StringMarshaller.INSTANCE)
        clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  /**
    startTransport(client, mockClientTransportListener);
    clientStream.halfClose();
      TransportStats clientBefore = getTransportStats(client);
    if (isEnabledSupportTracingMessageSizes()) {
    TransportStats serverBefore = getTransportStats(serverTransportListener.transport);
    // stream1 is created by balancer through Subchannel.asChannel(), which is marked by
    serverStream.close(Status.OK, new Metadata());
    serverStream.writeHeaders(new Metadata(), true);
    }
    // Assert no interactions
    // Second cancellation shouldn't trigger additional callbacks
  /** This assumes the client limits metadata size to GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE. */
    // Verify that the callback has been called only once for true and false respectively
    MockServerTransportListener serverTransportListener
    verify(mockClientTransportListener, never()).transportInUse(false);
          TimeUnit.MILLISECONDS.toNanos(elapsedMillis),
    stream2.halfClose();
    serverTransport = serverTransportListener.transport;
    assertStatusEquals(status, clientStreamTracer1.getStatus());

   * Test for issue https://github.com/grpc/grpc-java/issues/1682 .
    verify(mockClientTransportListener, never()).transportReady();
        "clientRemote " + clientStream.getAttributes(), serverAddress, clientSocketStats.remote);
    assertEquals(0, serverBefore.streamsFailed);
    clientStream.halfClose();
  protected boolean haveTransportTracer() {
    server.start(serverListener);
    assertSame(clientStreamTrailers, clientStreamTracer1.getInboundTrailers());
import io.grpc.InternalChannelz.SocketStats;
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertTrue(clientStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
        }
    client = newClientTransport(server);
    doPingPong(serverListener);
    // And now check that the streams can still complete gracefully
      fail("expected should not be null");
    startTransport(client, mockClientTransportListener);
    assertEquals(1, serverAfter.messagesSent);
    // Make sure new streams still work properly
    Metadata headers = clientStreamListener.awaitHeaders(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertSame(clientStreamStatus, clientStreamTracer1.getStatus());
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportShutdown(any(Status.class),
    server.start(serverListener);
    }
  private static final Attributes.Key<String> EAG_ATTR_KEY =
        trailers.getAll(asciiKey), clientStreamTrailers.getAll(asciiKey));
    doPingPong(serverListener);
    assertTrue(serverStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    server.start(serverListener);
    serverStream.request(1);

    serverInOrder.verify(serverStreamTracerFactory).newServerStreamTracer(
    clientStream.halfClose();
    for (; clientSent < 5; clientSent++) {
    assertFalse(clientStreamListener.hasHeaders());
    for (serverSent = 0; serverStream.isReady(); serverSent++) {
    ClientStream clientStream =
import static org.junit.Assert.assertEquals;
  public void ping_duringShutdown() throws Exception {
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
        new byte[GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE]);
    clientStream.halfClose();
        .matches("inboundMessageRead\\(0, -?[0-9]+, -?[0-9]+\\)");
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    doPingPong(serverListener);
    ConnectionClientTransport connectionClient = (ConnectionClientTransport) client;
    StreamCreation serverStreamCreation

    Metadata tooLargeMetadata = new Metadata();
      ManagedClientTransport clientTransport,
    startTransport(client, mockClientTransportListener);
    serverStreamCreation.stream.flush();
        Lists.newArrayList(trailers.getAll(asciiKey)),
    Status status = Status.OK.withDescription("That was normal");
 * you may not use this file except in compliance with the License.
    assertTrue(clientStreamTracer1.await(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    ClientStream stream1 = client.newStream(
    assertSame(status, serverStreamTracer1.getStatus());
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
  @Test
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertEquals(0, clientAfter.streamsFailed);
    server.start(serverListener);
    verify(mockClientTransportListener).transportInUse(false);

    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportShutdown(any(Status.class),

          @Override
    clientStream.start(clientStreamListener);
    startTransport(client, listener);
    StreamCreation serverStreamCreation =
  }
        callOptions.withOption(GrpcUtil.CALL_OPTIONS_RPC_OWNED_BY_BALANCER, Boolean.TRUE),
    Thread.currentThread().interrupt();
      assertEquals(message, expected, actual);
    } catch (UnsupportedOperationException ex) {
    // We expect the same general behavior as duringShutdown, but for some transports (e.g., Netty)
  }
    client.shutdown(shutdownReason);

    assertNotNull(headers);
    assertEquals(methodDescriptor.getFullMethodName(), serverStreamCreation.method);

    MockServerTransportListener serverTransportListener

  @Test
  @Test
        methodDescriptor, new Metadata(), callOptions, tracers);
    doPingPong(serverListener);
    MockServerTransportListener serverTransportListener
      StreamCreation serverStreamCreation = serverTransportListener
  }
    // Generally will be same status provided to shutdownNow, but InProcessTransport can't
    Status strippedStatus = Status.OK.withDescription("Hellogoodbye");
  @Test
  protected final ChannelLogger transportLogger() {
  }
      MethodDescriptor.<String, String>newBuilder()
    clientStream.start(clientStreamListener);
   */
            if (tracer != null) {

    }
    message.close();
    assertSame(clientStreamTrailers, clientStreamTracer1.getInboundTrailers());
    assertTrue(clientStreamTracer1.awaitOutboundHeaders(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();

    // TODO(zdapeng): Increased timeout to 20 seconds to see if flakiness of #2328 persists. Take
    verifyMessageCountAndClose(clientStreamListener.messageQueue, 1);
  }
    doPingPong(serverListener);
        any(DisconnectError.class));
    assertEquals(sbExpected.toString(), sbActual.toString());
  protected abstract InternalServer newServer(
  }
          final ArrayDeque<TestServerStreamTracer> tracers =
    // do not validate stats until close() has been called on server
    Metadata clientStreamTrailers =
    ServerStream serverStream = serverStreamCreation.stream;
    server = newServer(Arrays.asList(serverStreamTracerFactory));
    verify(listener, timeout(TIMEOUT_MS)).transportReady();

    assertTrue(serverStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
        Status.CANCELLED, clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));

    assertEquals(0, serverBefore.messagesSent);
      serverStream.writeMessage(methodDescriptor.streamResponse(largeMessage));
    // boilerplate

  private final ClientStreamTracer[] noopTracers = new ClientStreamTracer[] {
    }
    assertTrue(serverListener.waitForShutdown(TIMEOUT_MS, TimeUnit.MILLISECONDS));

    MockServerTransportListener serverTransportListener
    MockServerTransportListener serverTransportListener
    String largeMessage = newString(TEST_FLOW_CONTROL_WINDOW + 1);
    assumeTrue("transport is not using InetSocketAddress", port != -1);
    // resources. There may be cases this is impossible in the future, but for now it is a useful
    startTransport(client, mockClientTransportListener);
    stream.flush();
    ClientStream clientStream = client.newStream(

    assertEquals(0, clientBefore.streamsFailed);
    };
    }
    serverStreamCreation1.stream.close(Status.OK, new Metadata());
 * Copyright 2016 The gRPC Authors

    if (addr instanceof InetSocketAddress) {

    assertTrue(clientStreamTracer1.getOutboundHeaders());
    Metadata clientHeadersCopy = new Metadata();
    // Drain exactly how many messages are left
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
   */
  private int verifyMessageCountAndClose(BlockingQueue<InputStream> messageQueue, int count)

    return GrpcUtil.getFlag(GRPC_EXPERIMENTAL_SUPPORT_TRACING_MESSAGE_SIZES, false);
  //   flow control pushes back (client and server)
    assertSame(shutdownReason, status);
  }

      assumeTrue(false);
    clientStream.halfClose();

 * You may obtain a copy of the License at
    serverStreamCreation.stream.request(1);
    SocketStats serverSocketStats = serverTransportListener.transport.getStats().get();

    doPingPong(serverListener);
      }
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
    assertTrue(serverStreamListener.awaitHalfClosed(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  public void clientCancelFromWithinMessageRead() throws Exception {
          clientStream.cancel(status);
    // Start an RPC.
    client = newClientTransport(server);
    }
  @Test
    client = newClientTransport(server);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
      assertThat(clientStreamTracer1.getInboundWireSize()).isGreaterThan(0L);
    StreamCreation serverStreamCreation
    server.start(serverListener);

    public byte[] toBytes(String value) {
  }
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    InOrder serverInOrder = inOrder(serverStreamTracerFactory);
    }
    throw new UnsupportedOperationException();
  private void doPingPong(MockServerListener serverListener) throws Exception {
    assertNull(clientStreamTracer1.nextOutboundEvent());
      assertThat(clientStreamTracer1.getInboundUncompressedSize()).isGreaterThan(0L);
    clientStream.halfClose();
    if (!codeOptions.contains(status.getCode())) {
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
    serverTransport = serverTransportListener.transport;
    checkClientStatus(status, clientStreamStatus);
    client = newClientTransport(server);
    server = null;
    }
    verifyMessageCountAndClose(serverStreamListener.messageQueue, 1);

import static org.mockito.Mockito.mock;
      port = ((InetSocketAddress) addr).getPort();
        "clientLocal " + clientStream.getAttributes(), clientAddress, clientSocketStats.local);
import io.grpc.InternalChannelz.TransportStats;
    // Presently we can't sent much back to the client in this case. Verify that is the current

    int clientSent;
    StreamCreation serverStreamCreation
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        Metadata.Key.of("foo-bin", Metadata.BINARY_BYTE_MARSHALLER),
    server.start(serverListener);

    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
    server.start(serverListener);
      return;

    assertEquals(status.getCode(), clientStreamStatus.getCode());
    ServerStream serverStream = serverStreamCreation.stream;
    assertThat(serverStreamTracer1.nextInboundEvent())
    clientStream.start(clientStreamListener);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  }
  public void earlyServerClose_serverFailure() throws Exception {
        client.newStream(methodDescriptor, new Metadata(), callOptions, tracers);
    clientStream.request(1);
  public void flowControlPushBack() throws Exception {
  protected final TestClientStreamTracer clientStreamTracer1 = new TestHeaderClientStreamTracer();
    serverStream.close(status, new Metadata());
    client = newClientTransport(server);


    // Have the client send two messages.
    clientStream.request(1);
    serverStream.writeHeaders(new Metadata(), true);
    assertNotNull(clientStreamListener2.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  public void authorityPropagation() throws Exception {
   */
    clientStream.halfClose();
    assertTrue(clientStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    Metadata serverHeadersCopy = new Metadata();
    ClientStream clientStream = client.newStream(
    assertNotNull(clientStreamTrailers);

    StreamCreation serverStreamCreation
    assertTrue(serverStream.isReady());
  // TODO(ejona):
    client.shutdown(Status.UNAVAILABLE);
      System.out.println("Full Status:  " + clientStreamStatus);
      serverTransport.shutdownNow(Status.UNKNOWN.withDescription("teardown"));
    try {
        .matches("outboundMessageSent\\(0, -?[0-9]+, -?[0-9]+\\)");
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));

      assertThat(serverStreamTracer1.getOutboundWireSize()).isGreaterThan(0L);

    assertNotNull(clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    server.shutdown();

    assertTrue(serverStreamListener.awaitHalfClosed(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    serverStream.close(Status.OK, new Metadata());
    stream.start(clientStreamListener);

import static org.junit.Assume.assumeTrue;
  protected static void runIfNotNull(Runnable runnable) {
    InOrder inOrder = inOrder(mockClientTransportListener);

    assertEquals(
        Lists.newArrayList(headers.getAll(binaryKey)));

import static org.junit.Assert.assertNotEquals;
          messageReceived = true;
    // behavior for consistency between transports.
    assertNull(serverStreamTracer1.nextInboundEvent());
      public void closed(
    assertEquals(clientSent + 6, serverReceived);
    ClientStream clientStream = client.newStream(
    ClientStream clientStream = client.newStream(
  @Test

    assertEquals(
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    // Server shouldn't have created a stream, so nothing to clean up on server-side
    startTransport(connectionClient, mockClientTransportListener);
        verifyMessageCountAndClose(serverStreamListener.messageQueue, clientSent - serverReceived);
    if (!codeOptions.contains(status.getCode())) {
    startTransport(client, mockClientTransportListener);
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
import org.mockito.ArgumentCaptor;
    startTransport(client, mockClientTransportListener);

    assertSame(shutdownReason, clientStreamTracer1.getStatus());
  private final TestServerStreamTracer serverStreamTracer2 = new TestServerStreamTracer();

    clientStream.writeMessage(methodDescriptor.streamRequest("request"));
    MockServerTransportListener serverTransportListener
    if (addr instanceof InetSocketAddress) {
      serverFirstTimestampNanos = serverAfter.lastRemoteStreamCreatedTimeNanos;

        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
                        .build();
  protected InternalServer server;

    ClientStream stream = client.newStream(
    clientStream.request(1);
    assertTrue(serverStreamListener.awaitOnReadyAndDrain(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();
    client = newClientTransport(server);
      List<ServerStreamTracer.Factory> streamTracerFactories);
      throws Exception {
    clientStream.start(clientStreamListener);
        @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
    serverStreamCreation.stream.request(1);
  public void shutdownNowKillsClientStream() throws Exception {
    // Verify that flow control will push back on client.

  public void transportTracer_server_receive_msg() throws Exception {
    clientStream.halfClose();
    verify(mockClientTransportListener, never()).transportInUse(false);
      assertThat(serverStreamTracer1.getOutboundWireSize()).isGreaterThan(0L);
  private static class StringMarshaller implements MethodDescriptor.Marshaller<String> {
    assertEquals(1, clientAfter.messagesSent);
    server.start(serverListener);
    clientStream.start(clientStreamListener);
    assertTrue(clientStreamTracer1.getInboundHeaders());
    Status status = Status.UNKNOWN.withDescription("test shutdownNow");
    assertNotNull(clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS));
import static org.mockito.Mockito.never;
    serverStream.writeMessage(methodDescriptor.streamRequest("foo"));
    Status shutdownStatus = Status.UNKNOWN.withDescription("test shutdownNow");
    // server-side, so we don't care much.
    // Try to create a sequence of frames so that the client receives a HEADERS or DATA frame
    if (expected == null) {
      "ascii-key", Metadata.ASCII_STRING_MARSHALLER);
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    // Make sure there are at least a few messages buffered.
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    {
    @Override
  private final String tracerKeyValue = "tracer-key-value";
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    for (clientSent = 0; clientStream.isReady(); clientSent++) {
    assertEquals(status, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    clientStream.cancel(Status.UNKNOWN);
      }
      throws ExecutionException, InterruptedException {

    Metadata trailers = new Metadata();
    assertNull(clientStreamTracer1.getInboundTrailers());
    assertCodeEquals(null, expected, actual);
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
    assertSame(clientStreamStatus, clientStreamTracer1.getStatus());
    serverTransport = serverTransportListener.transport;
    final long elapsedMillis = 100;
    trailers.put(binaryKey, "äbinarytrailers");



    assertSame(clientStreamStatus, clientStreamTracer1.getStatus());

  @Test
  }
    ClientStream clientStream =
    return true;
  public void transportInUse_normalClose() throws Exception {
    server.start(serverListener);
    MockServerTransportListener serverTransportListener
    // This attribute is still available when the transport is connected

    assertTrue(serverTransportListener.isTerminated());
    serverStream.cancel(status);
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertThat(serverStreamTracer1.nextOutboundEvent())
import org.junit.After;
    assertTrue(clientStreamTracer1.getOutboundHeaders());
    throw new UnsupportedOperationException();


        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    Status clientStreamStatus = clientStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    server.start(serverListener);
        clientStreamListener.awaitTrailers(TIMEOUT_MS, TimeUnit.MILLISECONDS);
      }
    assumeTrue(client instanceof ConnectionClientTransport);
  }
   * subclass's responsibility to implement this method.
        methodDescriptor, new Metadata(), callOptions, tracers);
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;
    Attributes transportAttrs;
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
import com.google.common.io.ByteStreams;
    assertNull(clientStreamStatus.getCause());
    trailers.put(asciiKey, "dupvalue");
    ClientStreamListenerBase clientStreamListener1 = new ClientStreamListenerBase();
    startTransport(client, mockClientTransportListener);
    startTransport(client, mockClientTransportListener);
    server.start(serverListener);
  protected final ClientStreamTracer[] tracers = new ClientStreamTracer[] {
    ClientStream clientStream = client.newStream(
    }
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    assertNotNull(clientStreamListener.awaitHeaders(TIMEOUT_MS, TimeUnit.MILLISECONDS));
    assertCodeEquals(Status.OK, serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  }
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportTerminated();
    serverStreamCreation.stream.close(Status.OK, new Metadata());
    // the stream still functions.
  }
    clientStream.flush();

        public long currentTimeNanos() {
    ClientStreamListenerBase clientStreamListener2 = new ClientStreamListenerBase();
    runIfNotNull(clientTransport.start(listener));
    clientStream.writeMessage(methodDescriptor.streamRequest("foo"));
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();

    clientStream.start(clientStreamListener);
        methodDescriptor, new Metadata(), callOptions, tracers);
   * Builds a new server that is listening on the same port as the given server instance does.
  }
    clientStream.start(clientStreamListener);
    MockServerTransportListener serverTransportListener
    server = newServer(port, Arrays.asList(serverStreamTracerFactory));
    InternalServer server2 = newServer(port, Arrays.asList(serverStreamTracerFactory));
    Status serverStatus = serverStreamListener.awaitClose(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  public void messageProducerOnlyProducesRequestedMessages() throws Exception {
        any(DisconnectError.class));
    verify(mockClientTransportListener, never()).transportInUse(anyBoolean());
    client = newClientTransport(server);
      Attributes.Key.create("eag-attr");
      return;
    assertEquals(0, clientBefore.streamsFailed);
      this.transportAttrs = transportAttrs;
    }
    assertEquals(
    serverStreamCreation1.stream.close(Status.OK, new Metadata());
import java.io.IOException;
