    }
 * <p>NB: Unlike most robolectric tests, we run in {@link LooperMode.Mode#INSTRUMENTATION_TEST},
        .setServerAddress(server.getListenSocketAddress())

            .setFactory(
import io.grpc.internal.InternalServer;
    return binderServer;

import java.util.List;
import io.grpc.internal.SharedResourcePool;
import io.grpc.binder.ApiConstants;
  // today's binder client and server transports have different ideas of each others' address.

    SocketStats clientSocketStats = client.getStats().get();
    //  affects the server's view of the client's uid too. For now this doesn't matter because this
 * real Android.
    return ImmutableList.of(
  @Parameter(value = 1)
        .isEqualTo(((AndroidComponentAddress) server.getListenSocketAddress()).getPackage());

  }
      preAuthRequest.setResult(Status.OK);
 *
import static org.mockito.Mockito.verify;
import io.grpc.internal.MockServerTransportListener;
    if (port > 0) {

  public boolean preAuthServersParam;
 * limitations under the License.
    server.start(serverListener);
      assertThat(authRequest.uid).isEqualTo(EPHEMERAL_SERVER_UID);

    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Status.Code.PERMISSION_DENIED);
    AuthRequest authRequest = securityPolicy.takeNextAuthRequest(TIMEOUT_MS, MILLISECONDS);
    server.start(serverListener);
    MockServerTransportListener serverTransportListener =
    runIfNotNull(client.start(mockClientTransportListener));
  @Test
    server.start(serverListener);
        .transportShutdown(statusCaptor.capture(), any(DisconnectError.class));
 * Unless required by applicable law or agreed to in writing, software
        serverListener.takeListenerOrFail(TIMEOUT_MS, MILLISECONDS);
        new Object[] {false, false},
  public void setUp() {
    client = newClientTransport(server);

    assertThat(((ConnectionClientTransport) client).getAttributes().get(REMOTE_UID))
    //  test never exercises server SecurityPolicy.
        new BinderServer.Builder()
import static org.mockito.ArgumentMatchers.anyLong;
            .build();
  @Rule public MockitoRule mocks = MockitoJUnit.rule();
    MockServerTransportListener serverTransportListener =
    // This test is not applicable to the new auth strategy which keeps the client Binder a secret.
      setupParcel.writeInt(WIRE_FORMAT_VERSION);
  public void socketStats() throws Exception {
  @Override
      assertThat(preAuthRequest.uid).isEqualTo(SERVER_APP_UID);
import org.robolectric.annotation.LooperMode.Mode;
    server = newServer(ImmutableList.of());

    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  }
  public static ImmutableList<Object[]> data() {
  public void clientReportsAuthzErrorToServer() throws Exception {
 * Copyright 2025 The gRPC Authors
    assertThat(((ConnectionClientTransport) client).getAttributes().get(REMOTE_UID))

import org.mockito.ArgumentCaptor;
    shadowOf(application.getPackageManager()).addOrUpdateService(serviceInfo);
    AuthRequest authRequest = securityPolicy.takeNextAuthRequest(TIMEOUT_MS, MILLISECONDS);
        AndroidComponentAddress.forBindIntent(
                    .setSecurityPolicy(securityPolicy)

    Parcel setupParcel = Parcel.obtain();
    }
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportReady();
  }
import androidx.test.core.app.ApplicationProvider;
    ClientTransportOptions options = new ClientTransportOptions();
import static java.util.concurrent.TimeUnit.MILLISECONDS;
    options.setChannelLogger(transportLogger());
  private final ObjectPool<Executor> offloadExecutorPool =
/*
        .setScheduledExecutorPool(executorServicePool)
import io.grpc.internal.ClientTransport;
    serverPkgInfo.applicationInfo.uid = SERVER_APP_UID;
    ClientTransport.PingCallback mockPingCallback = mock(ClientTransport.PingCallback.class);
          .onTransact(SHUTDOWN_TRANSPORT, null, null, FLAG_ONEWAY);
  public void requestRealisticBindServiceBehavior() {

            .setFactory(
    assertThat(serverTransportListener.isTerminated()).isTrue();
  public void clientAuthorizesServerUidsInOrder() throws Exception {
    verify(mockClientTransportListener, never()).transportReady();
            .setFactory(
 *     http://www.apache.org/licenses/LICENSE-2.0

      // TODO: TCP ports have no place in an *abstract* transport test. Replace with SocketAddress.
        newClientTransportBuilder()
  BinderClientTransportFactory.Builder newClientTransportFactoryBuilder() {
      ((BinderClientTransport) client).handleTransaction(SETUP_TRANSPORT, setupParcel);

    verify(mockClientTransportListener, never()).transportReady();
    server.start(serverListener);
import io.grpc.internal.GrpcUtil;
      ((BinderClientTransport) client)
        .setSourceContext(application)

    serverTransportListener.waitForTermination(TIMEOUT_MS, MILLISECONDS);
import android.content.pm.ApplicationInfo;
  @Before
import org.junit.Before;
    }
    runIfNotNull(client.start(mockClientTransportListener));
    runIfNotNull(client.start(mockClientTransportListener));
    return new BinderClientTransportBuilder()
      SharedResourcePool.forResource(GrpcUtil.TIMER_SERVICE);
        .transportShutdown(statusCaptor.capture(), any(DisconnectError.class));
import org.junit.runner.RunWith;
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;
import org.junit.Rule;
    serviceInfo.packageName = serverAppInfo.packageName;
import io.grpc.binder.AsyncSecurityPolicy;
  @Test
 * You may obtain a copy of the License at

  public void flowControlPushBack() {}
import android.content.pm.PackageInfo;
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportReady();
            .setPackageName(serverAppInfo.packageName)
    int originalUid = Binder.getCallingUid();
  // TODO(#12347): Remove this @Override once this difference is resolved.
    startTransport(client, mockClientTransportListener);
    serverAppInfo.uid = myUid();
      ShadowBinder.setCallingUid(1 + myUid());

    ShadowBinder.setCallingUid(EPHEMERAL_SERVER_UID);
  protected ManagedClientTransport newClientTransport(InternalServer server) {
  // We don't quite pass the official/abstract version of this test yet because

      setupParcel.setDataPosition(0);
          .getIncomingBinderForTesting()
  public void clientIgnoresDuplicateSetupTransaction() throws Exception {
 * Somewhat less realistic but allows simulating behavior that would be difficult or impossible with
import static org.mockito.ArgumentMatchers.any;
    serviceInfo = new ServiceInfo();
            new Intent()
    assertThat(serverSocketStats.local).isEqualTo(server.getListenSocketAddress());
import org.mockito.junit.MockitoJUnit;
    int someOtherUid = 1 + serverUid;
      ShadowBinder.setCallingUid(originalUid);
    server.start(serverListener);
    TruthJUnit.assume().that(useLegacyAuthStrategy).isTrue();
  ServiceInfo serviceInfo;
 * All of the AbstractTransportTest cases applied to {@link BinderTransport} running in a
      throw new UnsupportedOperationException();
    options.setEagAttributes(eagAttrs());
  @Override
import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
    if (preAuthServersParam) {
    // Demonstrate that the transport is still working and that shutdown transaction was ignored.
      setupParcel.recycle();
  static final int SERVER_APP_UID = 11111;
 * meaning test cases don't run on the main thread. This supports the AbstractTransportTest approach
  protected String testAuthority(InternalServer server) {

    // Try again as the expected uid to demonstrate that this wasn't ignored for some other reason.
import static io.grpc.binder.internal.BinderTransport.SHUTDOWN_TRANSPORT;
    verify(mockPingCallback, timeout(TIMEOUT_MS)).onSuccess(anyLong());
    shadowOf(application).setBindServiceCallsOnServiceConnectedDirectly(false);
import org.robolectric.ParameterizedRobolectricTestRunner.Parameter;
        .setFactory(newClientTransportFactoryBuilder().buildClientTransportFactory())
    TruthJUnit.assume().that(preAuthServersParam).isFalse();
      ShadowBinder.setCallingUid(sendingUid);
import androidx.test.core.content.pm.PackageInfoBuilder;
  @Mock AsyncSecurityPolicy mockClientSecurityPolicy;
    assumeTrue(useLegacyAuthStrategy);
  static void sendShutdownTransportTransactionAsUid(ClientTransport client, int sendingUid) {
  }
        .isEqualTo(myUid());
    preAuthRequest.setResult(Status.OK);

    client.ping(mockPingCallback, directExecutor());
    client =
                newClientTransportFactoryBuilder()

  private final ObjectPool<ScheduledExecutorService> executorServicePool =
        newClientTransportBuilder()
        .setOptions(options)
  @Parameters(name = "preAuthServersParam={0};useLegacyAuthStrategy={1}")
      ShadowBinder.setCallingUid(myUid());
    } else {
import static io.grpc.binder.internal.BinderTransport.REMOTE_UID;
    startTransport(client, mockClientTransportListener);
        PackageInfoBuilder.newBuilder()
        .setOffloadExecutorPool(offloadExecutorPool);
    serverAppInfo =


            .build();
      int port, List<ServerStreamTracer.Factory> streamTracerFactories) {
        newClientTransportBuilder()
  public boolean useLegacyAuthStrategy;
import io.grpc.binder.internal.SettableAsyncSecurityPolicy.AuthRequest;

 */
import java.util.concurrent.Executor;
import io.grpc.internal.ObjectPool;
                    .setSecurityPolicy(SecurityPolicies.permissionDenied("test"))
import io.grpc.binder.AndroidComponentAddress;

import io.grpc.InternalChannelz.SocketStats;
    shadowOf(application.getPackageManager()).installPackage(serverPkgInfo);
                .setClassName(serviceInfo.packageName, serviceInfo.name)
 *
  @Test
public final class RobolectricBinderTransportTest extends AbstractTransportTest {
  protected InternalServer newServer(
    try {
import android.content.Intent;
import io.grpc.Attributes;
import io.grpc.internal.ConnectionClientTransport;


  @Test


    shadowOf(application).setUnbindServiceCallsOnServiceDisconnected(false);
    }

        serverListener.takeListenerOrFail(TIMEOUT_MS, MILLISECONDS);
      setupParcel.writeStrongBinder(new Binder());

import static org.junit.Assume.assumeTrue;
        new Object[] {true, true});

  static final int EPHEMERAL_SERVER_UID = 22222; // UID of isolated server process.
    // Similar story here. The client won't send a setup transaction to an unauthorized server.
  private final ObjectPool<Executor> serverExecutorPool =
        new Object[] {true, false},
                newClientTransportFactoryBuilder()

  }
            .setApplicationInfo(serverAppInfo)
  @Test
  }
    assertThat(clientSocketStats.local).isInstanceOf(AndroidComponentAddress.class);

  public void serverAlreadyListening() {}
    shadowOf(application.getPackageManager()).addServiceIfNotPresent(listenAddr.getComponent());
 *
package io.grpc.binder.internal;
    authRequest.setResult(Status.OK);
 * where the test thread frequently blocks waiting for transport state changes to take effect.
  }


    shadowOf(application.getPackageManager()).addOrUpdateService(serviceInfo);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.Test;
                    .setSecurityPolicy(SecurityPolicies.internalOnly())
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
  }
import org.mockito.Mock;
    server.start(serverListener);
  }
    return ((AndroidComponentAddress) server.getListenSocketAddress()).getAuthority();
            .setOptions(options)
  PackageInfo serverPkgInfo;
  @Override
import static org.mockito.Mockito.never;
    assertThat(statusCaptor.getValue().getDescription()).contains("shutdown");
    AndroidComponentAddress listenAddr =
import org.junit.Ignore;
import static org.robolectric.Shadows.shadowOf;

                    .buildClientTransportFactory())
    verify(mockClientTransportListener, timeout(TIMEOUT_MS))
                .setAction("io.grpc.action.BIND." + nextServerAddress++));
  }
  private final Application application = ApplicationProvider.getApplicationContext();
  }

    super.setUp();
    client =
import android.os.Parcel;
  @Override
                    .buildClientTransportFactory())

  }

    shadowOf(application.getPackageManager()).installPackage(serverPkgInfo);
    try {
  private int nextServerAddress;
 *
    serviceInfo.name = "SomeService";
import com.google.common.collect.ImmutableList;
  }
import static org.mockito.Mockito.mock;
                    .buildClientTransportFactory())


    serverPkgInfo =
import org.robolectric.annotation.LooperMode;
 * Robolectric environment.
import org.robolectric.ParameterizedRobolectricTestRunner;

    return newServer(streamTracerFactories);
  public void eagAttributeCanOverrideChannelPreAuthServerSetting() throws Exception {
  @Override

  @Override

            .setListenAddress(listenAddr)
    int serverUid = ((ConnectionClientTransport) client).getAttributes().get(REMOTE_UID);
/**
                    .setSecurityPolicy(securityPolicy)
  }
import static android.os.Process.myUid;
            .build();
    ManagedClientTransport client = newClientTransport(server);
                newClientTransportFactoryBuilder()
    client =
            .build();
  }
        .isEqualTo(myUid());
  @Override
                    .setPreAuthorizeServers(preAuthServersParam) // To be overridden.
    //  lets us fake value this *globally*. So the ShadowBinder#setCallingUid() here unrealistically
    authRequest.setResult(Status.OK);
        newClientTransportBuilder()
            .build();
import androidx.test.core.content.pm.ApplicationInfoBuilder;
    if (useLegacyAuthStrategy) {
                newClientTransportFactoryBuilder()
                    .buildClientTransportFactory())
import org.robolectric.shadows.ShadowBinder;
    sendShutdownTransportTransactionAsUid(client, someOtherUid);

import io.grpc.internal.ManagedClientTransport;

    verify(mockClientTransportListener, never()).transportReady();
    return new BinderClientTransportFactory.Builder()
    verify(mockClientTransportListener, timeout(TIMEOUT_MS)).transportReady();
  @Ignore("See BinderTransportTest#flowControlPushBack")
 * <p>Runs much faster than BinderTransportTest and doesn't require an Android device/emulator.
        .setServerAddress(server.getListenSocketAddress());

    runIfNotNull(client.start(mockClientTransportListener));
        .build();
import static org.mockito.Mockito.timeout;
    } finally {
import io.grpc.binder.SecurityPolicies;
        .setPreAuthorizeServers(preAuthServersParam)
    SocketStats serverSocketStats = serverTransportListener.transport.getStats().get();
  @Test
        new Object[] {false, true},
    sendShutdownTransportTransactionAsUid(client, serverUid);
import static android.os.IBinder.FLAG_ONEWAY;
    BinderServer binderServer =
            .setFactory(
    } finally {
    ClientTransportOptions options = new ClientTransportOptions();
import org.robolectric.ParameterizedRobolectricTestRunner.Parameters;
  BinderClientTransportBuilder newClientTransportBuilder() {
        ApplicationInfoBuilder.newBuilder().setPackageName("the.server.package").build();
@RunWith(ParameterizedRobolectricTestRunner.class)
import io.grpc.internal.AbstractTransportTest;
import io.grpc.ServerStreamTracer;
    assertThat(serverSocketStats.remote).isEqualTo(new BoundClientAddress(myUid()));
import com.google.common.truth.TruthJUnit;
    assertThat(((AndroidComponentAddress) clientSocketStats.remote).getPackage())
import org.mockito.Captor;
import java.util.concurrent.ScheduledExecutorService;
  @Ignore("See BinderTransportTest#serverAlreadyListening")
import org.mockito.junit.MockitoRule;

  public void clientIgnoresTransactionFromNonServerUids() throws Exception {
  }
  @Test
    shadowOf(application)

 * Licensed under the Apache License, Version 2.0 (the "License");
@LooperMode(Mode.INSTRUMENTATION_TEST)
    // Client doesn't tell the server in this case by design -- we don't even want to start it!

 * you may not use this file except in compliance with the License.
  protected InternalServer newServer(List<ServerStreamTracer.Factory> streamTracerFactories) {
}
import android.content.pm.ServiceInfo;
    verify(mockClientTransportListener, timeout(TIMEOUT_MS))

            .setExecutorServicePool(executorServicePool)
import io.grpc.internal.DisconnectError;
import io.grpc.Status;
import static com.google.common.truth.Truth.assertThat;
    return newClientTransportBuilder()

 * See the License for the specific language governing permissions and
import android.app.Application;
import static io.grpc.binder.internal.BinderTransport.SETUP_TRANSPORT;
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
            .setStreamTracerFactories(streamTracerFactories)
            listenAddr.asBindIntent(), listenAddr.getComponent(), binderServer.getHostBinder());

  @Captor ArgumentCaptor<Status> statusCaptor;
    // TODO(jdcormie): In real Android, Binder#getCallingUid is thread-local but Robolectric only
    options.setEagAttributes(
 *
    AuthRequest preAuthRequest = securityPolicy.takeNextAuthRequest(TIMEOUT_MS, MILLISECONDS);
      verify(mockClientTransportListener, never()).transportReady();
            .build();
  @Test
  @Override
      AuthRequest preAuthRequest = securityPolicy.takeNextAuthRequest(TIMEOUT_MS, MILLISECONDS);
            .setExecutorPool(serverExecutorPool)
    }
        .setUseLegacyAuthStrategy(useLegacyAuthStrategy)

      assertThat(authRequest.uid).isEqualTo(SERVER_APP_UID);
import android.os.Binder;
  @Parameter(value = 0)
  ApplicationInfo serverAppInfo;

    serviceInfo.applicationInfo = serverAppInfo;
      SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);
        Attributes.newBuilder().set(ApiConstants.PRE_AUTH_SERVER_OVERRIDE, true).build());

import static io.grpc.binder.internal.BinderTransport.WIRE_FORMAT_VERSION;

        .setComponentNameAndServiceForBindServiceForIntent(
    client =
    SettableAsyncSecurityPolicy securityPolicy = new SettableAsyncSecurityPolicy();
      SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);
