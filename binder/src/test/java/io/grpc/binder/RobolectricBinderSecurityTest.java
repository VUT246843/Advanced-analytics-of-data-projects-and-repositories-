      new ArrayBlockingQueue<>(128);
    channel.shutdownNow();
        ServerMethodDefinition.create(methodDesc, callHandler);
import androidx.test.core.content.pm.ApplicationInfoBuilder;
        ApplicationInfoBuilder.newBuilder().setPackageName(context.getPackageName()).build();
    statusesToSet.take().set(Status.OK);
  }
    serviceInfo.name = "SomeService";


  }
        ProtoLiteUtils.marshaller(Empty.getDefaultInstance());
        PackageInfoBuilder.newBuilder()
    return MethodDescriptor.newBuilder(marshaller, marshaller)
    shadowOf(context.getPackageManager()).addOrUpdateService(serviceInfo);
            .preAuthorizeServers(preAuthServersParam)

@RunWith(ParameterizedRobolectricTestRunner.class)
 * Copyright 2020 The gRPC Authors
            .securityPolicy(
 * limitations under the License.
    serverAppInfo.uid = android.os.Process.myUid();
import androidx.test.core.app.ApplicationProvider;

    MethodDescriptor.Marshaller<Empty> marshaller =
  private static final String FULL_METHOD_NAME = "fake_service/fake_method";
            .build();
 * you may not use this file except in compliance with the License.
        StatusRuntimeException::getStatus,
        BinderServerBuilder.forAddress(listenAddress, binderReceiver)
import org.robolectric.ParameterizedRobolectricTestRunner.Parameter;
import org.junit.runner.RunWith;
    assertThat(status.get().getCode()).isEqualTo(Status.Code.ALREADY_EXISTS);
    server =
import com.google.common.util.concurrent.ListenableFuture;
            listenAddress.asBindIntent(),
import io.grpc.MethodDescriptor;
            .setPackageName(serverAppInfo.packageName)
 * See the License for the specific language governing permissions and
            .addService(def)
import io.grpc.Status;
                    .servicePolicy(
                            return status;
@LooperMode(Mode.INSTRUMENTATION_TEST)
import android.app.Application;

}
        .setComponentNameAndServiceForBindServiceForIntent(
  public void testAsyncServerSecurityPolicy_allowed_returnsOkStatus() throws Exception {

  private final ArrayBlockingQueue<SettableFuture<Status>> statusesToSet =
        .setType(MethodDescriptor.MethodType.UNARY)
import static com.google.common.base.Preconditions.checkNotNull;

    return ImmutableList.of(true, false);
        .setFullMethodName(FULL_METHOD_NAME)
            });
import io.grpc.ClientCall;
                        })

    }
                          public ListenableFuture<Status> checkAuthorizationAsync(int uid) {
    ServerMethodDefinition<Empty, Empty> methodDef =
  @Before
import static com.google.common.truth.Truth.assertThat;
import androidx.test.core.content.pm.PackageInfoBuilder;

  @Parameters(name = "preAuthServersParam={0}")
    shadowOf(context.getPackageManager()).installPackage(serverPkgInfo);
            .build();
              respObserver.onNext(req);
import io.grpc.ServerCallHandler;
    assertThat(status.get().getCode()).isEqualTo(Status.Code.OK);
    } catch (IOException e) {
  private static final String SERVICE_NAME = "fake_service";
    ListenableFuture<Status> status = makeCall();
import static org.robolectric.Shadows.shadowOf;
        ServerServiceDefinition.builder(SERVICE_NAME).addMethod(methodDef).build();
        .setSampledToLocalTracing(true)
                          }
  }
                            statusesToSet.add(status);
    assertThat(status.get().getCode()).isEqualTo(Status.Code.INTERNAL);

    server.shutdownNow();
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;
import org.robolectric.annotation.LooperMode.Mode;
                        SERVICE_NAME,
import java.util.concurrent.ArrayBlockingQueue;
    IBinderReceiver binderReceiver = new IBinderReceiver();
import io.grpc.ServerMethodDefinition;
    ServerCallHandler<Empty, Empty> callHandler =
                ServerSecurityPolicy.newBuilder()
        StatusRuntimeException.class,
import io.grpc.CallOptions;
import com.google.common.collect.ImmutableList;
                          @Override
    ServerServiceDefinition def =
        directExecutor());
      throw new IllegalStateException(e);
    MethodDescriptor<Empty, Empty> methodDesc = getMethodDescriptor();
        ServerCalls.asyncUnaryCall(
  private Server server;
  public void testAsyncServerSecurityPolicy_failed_returnsFailureStatus() throws Exception {
public final class RobolectricBinderSecurityTest {
    serviceInfo.applicationInfo = serverAppInfo;

            (req, respObserver) -> {
 * Licensed under the Apache License, Version 2.0 (the "License");

            checkNotNull(binderReceiver.get()));
import io.grpc.ServerServiceDefinition;
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @After
  }

import org.robolectric.annotation.LooperMode;
    ListenableFuture<Status> status = makeCall();
                        new AsyncSecurityPolicy() {
        Futures.transform(responseFuture, unused -> Status.OK, directExecutor()),
        ClientCalls.futureUnaryCall(call, Empty.getDefaultInstance());

  public void testAsyncServerSecurityPolicy_failedFuture_failsWithCodeInternal() throws Exception {
import com.google.common.util.concurrent.SettableFuture;
    serviceInfo.packageName = serverAppInfo.packageName;
  private final Application context = ApplicationProvider.getApplicationContext();

    ServiceInfo serviceInfo = new ServiceInfo();
import android.content.pm.PackageInfo;
    ApplicationInfo serverAppInfo =
            .setApplicationInfo(serverAppInfo)
import android.content.pm.ApplicationInfo;
import io.grpc.ManagedChannel;
      server.start();
                    .build())

import org.junit.After;
import com.google.common.util.concurrent.Futures;
            listenAddress.getComponent(),
  private ManagedChannel channel;
  }
import io.grpc.StatusRuntimeException;
  @Test
    ClientCall<Empty, Empty> call = channel.newCall(getMethodDescriptor(), CallOptions.DEFAULT);
    return Futures.catching(
        AndroidComponentAddress.forRemoteComponent(serviceInfo.packageName, serviceInfo.name);
        .build();
    statusesToSet.take().setException(new IllegalStateException("oops"));
import org.robolectric.ParameterizedRobolectricTestRunner.Parameters;
 */
package io.grpc.binder;
/*
import org.junit.Before;
  }
            .build();
  public void tearDown() {
  public static ImmutableList<Boolean> data() {
  @Test
 * You may obtain a copy of the License at


 *     http://www.apache.org/licenses/LICENSE-2.0

    ListenableFuture<Status> status = makeCall();
  private static MethodDescriptor<Empty, Empty> getMethodDescriptor() {
    shadowOf(context)
import io.grpc.protobuf.lite.ProtoLiteUtils;
 * distributed under the License is distributed on an "AS IS" BASIS,
    statusesToSet.take().set(Status.ALREADY_EXISTS);
    channel =
    AndroidComponentAddress listenAddress =
    PackageInfo serverPkgInfo =
  public void setUp() {
        BinderChannelBuilder.forAddress(listenAddress, context)

  @Test
import com.google.protobuf.Empty;
              respObserver.onCompleted();
import org.junit.Test;
import android.content.pm.ServiceInfo;
  }
import org.robolectric.ParameterizedRobolectricTestRunner;
import io.grpc.stub.ServerCalls;
  private ListenableFuture<Status> makeCall() {

 * Unless required by applicable law or agreed to in writing, software

  @Parameter public boolean preAuthServersParam;
 *

  }
import java.io.IOException;
    try {
                            SettableFuture<Status> status = SettableFuture.create();
 *

import io.grpc.stub.ClientCalls;
import io.grpc.Server;
    ListenableFuture<Empty> responseFuture =
