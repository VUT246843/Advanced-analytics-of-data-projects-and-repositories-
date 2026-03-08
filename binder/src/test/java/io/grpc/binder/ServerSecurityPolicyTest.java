        .isEqualTo(Status.OK.getCode());
            .build();
                    uid ->
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE3))
                          anotherUid -> anotherUid ? Status.OK : Status.PERMISSION_DENIED,
  }
      public Status checkAuthorization(int uid) {
  }
                      return Futures.transform(
    policy = ServerSecurityPolicy.newBuilder().build();
    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE1).getCode())
        .isEqualTo(Status.OK.getCode());


      fail(e.getMessage());
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE2))
  @Deprecated
        .isEqualTo(Status.INTERNAL.getCode());
import com.google.common.util.concurrent.Uninterruptibles;
  public void testBuilderDefault_legacyApi() {
        .isEqualTo(Status.OK.getCode());
              unsatisfiedLatch.await(); // waits forever
            .servicePolicy(
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE1))
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
    // Uses the specified policy for service2.
      }
  }
        .isEqualTo(Status.OK.getCode());
 * Copyright 2020 The gRPC Authors
public final class ServerSecurityPolicyTest {
    policy =
  }
        .isEqualTo(Status.OK.getCode());
    };
    };
  @Test
            .servicePolicy(SERVICE2, policy((uid) -> Status.OK))
    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE2).getCode())
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE1))
                      // of futures gets properly handled.

  /**
    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE1).getCode())
    ListenableFuture<Status> statusFuture =
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE1))
}
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE1))
    // Uses the specified policy for service2.
  private static AsyncSecurityPolicy asyncPolicy(Function<Integer, ListenableFuture<Status>> func) {
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE3))
  @Test
  }
                          MoreExecutors.directExecutor());
    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE1).getCode())
        .isEqualTo(Status.OK.getCode());
            .servicePolicy(
                SERVICE2,
    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE2).getCode())
    assertThrows(InterruptedException.class, statusFuture::get);
            .build();
  @Deprecated
        .isEqualTo(Status.OK.getCode());
        ServerSecurityPolicy.newBuilder()
            .build();
            .build();
        ServerSecurityPolicy.newBuilder()
    // Uses the specified policy for service1.
 *
    policy =
                      // Add some extra future transformation to confirm that a chain
import static com.google.common.truth.Truth.assertThat;
    return new AsyncSecurityPolicy() {
        .isEqualTo(Status.OK.getCode());

        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  public void testPerServiceNoDefaultAsync() throws Exception {
              awaitOrFail(barrier);
        .isEqualTo(Status.OK.getCode());
        listeningExecutorService.submit(

        .isEqualTo(Status.PERMISSION_DENIED.getCode());

                    }))

            .servicePolicy(
                      ListenableFuture<Boolean> anotherUidFuture =
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
 */
    policy =
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  private static final int OTHER_UID = MY_UID + 1;
  }
  }


        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  private static final String SERVICE3 = "service_three";
import io.grpc.Status;
  public void testInternalOnly_AnotherUid() throws Exception {
    // Falls back to the default.

import java.util.concurrent.CancellationException;
              testThread.interrupt();
                      ListenableFuture<Void> dependency = Futures.immediateVoidFuture();
import android.os.Process;
            .servicePolicy(SERVICE1, policy((uid) -> Status.INTERNAL))
  }
    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE3).getCode())
    return Uninterruptibles.getUninterruptibly(statusFuture).getCode();
      @Override
            .servicePolicy(

  public void testInternalOnly_AnotherUid_legacyApi() {
    new Thread(
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE2))
                    }))
                asyncPolicy(

    policy =
        policy.checkAuthorizationForServiceAsync(MY_UID, SERVICE1);
 * See the License for the specific language governing permissions and

                      return toBeInterruptedFuture;
            });
  public void testPerService_failedSecurityPolicyFuture_returnsAFailedFuture() {
      @Override
  private static final int MY_UID = Process.myUid();
            .build();
            .build();
                        Futures.immediateFailedFuture(
        .isEqualTo(Status.OK.getCode());
        .isEqualTo(Status.OK.getCode());
    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE1).getCode())
            () -> {
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE1))
                SERVICE1,
  }
        .isEqualTo(Status.OK.getCode());
                      // Add some extra future transformation to confirm that a chain
  @Test
    policy = ServerSecurityPolicy.newBuilder().build();
    policy = new ServerSecurityPolicy();
 * You may obtain a copy of the License at
        ServerSecurityPolicy.newBuilder()
import java.util.concurrent.BrokenBarrierException;
                      awaitOrFail(barrier);
    return new SecurityPolicy() {

    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE1))


    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE2).getCode())
                SERVICE2, policy((uid) -> uid == OTHER_UID ? Status.OK : Status.PERMISSION_DENIED))
import com.google.common.util.concurrent.ListeningExecutorService;
            })
import com.google.common.util.concurrent.Futures;
                asyncPolicy(
                    }))
  @Test
import org.junit.runner.RunWith;
 * Unless required by applicable law or agreed to in writing, software
import org.junit.Test;
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE2))
            .build();
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .isEqualTo(Status.INTERNAL.getCode());
    policy =


        ServerSecurityPolicy.newBuilder()
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE2))
            () -> {

  @Test
            .build();
 * limitations under the License.
    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE2).getCode())
/*

    // Falls back to the default.
  }

    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE1))
    CountDownLatch unsatisfiedLatch = new CountDownLatch(1);
    assertThrows(CancellationException.class, statusFuture::get);
                            new IllegalStateException("something went wrong"))))
                      // of futures gets properly handled.
    ListenableFuture<Status> statusFuture =
  public void testPerServiceAsync_interrupted_cancelledFuture() {
 *
    policy =
  public void testPerServiceNoDefault_legacyApi() {
        .start();
import com.google.common.util.concurrent.MoreExecutors;
    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE3).getCode())
   */
      ServerSecurityPolicy policy, int callerUid, String service) throws ExecutionException {
    } catch (InterruptedException e) {
        .isEqualTo(Status.PERMISSION_DENIED.getCode());

        .isEqualTo(Status.OK.getCode());
  @Test
        policy.checkAuthorizationForServiceAsync(callerUid, service);
                    unused -> {

        return func.apply(uid);
        .isEqualTo(Status.INTERNAL.getCode());

package io.grpc.binder;

  public void testBuilderDefault() throws Exception {
import org.robolectric.RobolectricTestRunner;
  private static SecurityPolicy policy(Function<Integer, Status> func) {
 * you may not use this file except in compliance with the License.

    policy =
        .isEqualTo(Status.OK.getCode());
 * Licensed under the Apache License, Version 2.0 (the "License");
    ListenableFuture<Status> toBeInterruptedFuture =
        .isEqualTo(Status.INTERNAL.getCode());
    policy =
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
        ServerSecurityPolicy.newBuilder()
            .servicePolicy(
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE2).getCode())
import static org.junit.Assert.assertThrows;
            .servicePolicy(
    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE2).getCode())
                          anotherUidFuture,
        policy.checkAuthorizationForServiceAsync(MY_UID, SERVICE1);
            .build();

    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE2))
  }
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE2))
    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE1).getCode())
    policy = new ServerSecurityPolicy();
    }
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  @Test
                asyncPolicy(
    assertThrows(ExecutionException.class, statusFuture::get);
  public void testPerServiceAsync() throws Exception {
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE1))
  private static Status.Code checkAuthorizationForServiceAsync(
            .servicePolicy(SERVICE1, asyncPolicy((uid) -> Futures.immediateFuture(Status.INTERNAL)))
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
        .isEqualTo(Status.OK.getCode());
import java.util.concurrent.CountDownLatch;
        .isEqualTo(Status.OK.getCode());
        return func.apply(uid);

      public ListenableFuture<Status> checkAuthorizationAsync(int uid) {
        .isEqualTo(Status.OK.getCode());
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE1))
                          dependency, unused -> Status.OK, MoreExecutors.directExecutor());
  @Test
            .servicePolicy(SERVICE1, asyncPolicy(unused -> Futures.immediateCancelledFuture()))
        .isEqualTo(Status.OK.getCode());
                asyncPolicy(
  }
                      return Futures.transform(
                    (uid) -> {
        ServerSecurityPolicy.newBuilder()
  public void testDefaultInternalOnly_legacyApi() {
  private static final String SERVICE2 = "service_two";
  }
    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE1).getCode())
  @Test
                SERVICE1,
  public void testPerServiceAsync_cancelledFuture_propagatesStatus() {
  @Test
    policy = new ServerSecurityPolicy();
      }
  }
        .isEqualTo(Status.OK.getCode());

    // Uses the specified policy for service1.
        .isEqualTo(Status.INTERNAL.getCode());

        .isEqualTo(Status.OK.getCode());
   * Shortcut for invoking {@link ServerSecurityPolicy#checkAuthorizationForServiceAsync} without
        MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Deprecated
            .servicePolicy(SERVICE2, policy((uid) -> Status.OK))
  }
  public void testDefaultInternalOnly() throws Exception {
    // Falls back to the default.
  public void testPerServiceNoDefault() throws Exception {
    try {
import static org.junit.Assert.fail;
                SERVICE2,
      fail(e.getMessage());
import com.google.common.util.concurrent.ListenableFuture;
              return null;
    policy = new ServerSecurityPolicy();

  @Test

    Thread testThread = Thread.currentThread();
  private static void awaitOrFail(CyclicBarrier barrier) {
  @Deprecated
  }

        policy.checkAuthorizationForServiceAsync(MY_UID, SERVICE1);
    policy =

import com.google.common.base.Function;
                    uid -> {


    ListenableFuture<Status> statusFuture =
  private static final String SERVICE1 = "service_one";
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE3))
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
  public void testPerService() throws Exception {
    listeningExecutorService.shutdownNow();
    ListenableFuture<Status> statusFuture =
  @Test

  }
import java.util.concurrent.Executors;
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE2))
  @Test
    assertThat(policy.checkAuthorizationForService(OTHER_UID, SERVICE1).getCode())
  public void testPerService_legacyApi() {

  }
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE2))
  @Deprecated


        ServerSecurityPolicy.newBuilder()
    CyclicBarrier barrier = new CyclicBarrier(2);
import java.util.concurrent.ExecutionException;
            .servicePolicy(SERVICE1, policy((uid) -> Status.INTERNAL))

    // Uses the specified policy for service1.
        .isEqualTo(Status.OK.getCode());
  }
        .isEqualTo(Status.INTERNAL.getCode());
  ServerSecurityPolicy policy;
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE2))
    } catch (BrokenBarrierException e) {
        ServerSecurityPolicy.newBuilder()

    ListeningExecutorService listeningExecutorService =
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE1))
  @Test

    assertThat(policy.checkAuthorizationForService(MY_UID, SERVICE1).getCode())
      barrier.await();
        .isEqualTo(Status.PERMISSION_DENIED.getCode());
   * dealing with concurrency details. Returns a {link @Status.Code} for convenience.
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE3))
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE2))
@RunWith(RobolectricTestRunner.class)
                          Futures.immediateFuture(uid == OTHER_UID);
      Thread.currentThread().interrupt();


    // Uses the specified policy for service2.
  @Test
        ServerSecurityPolicy.newBuilder()
    assertThat(checkAuthorizationForServiceAsync(policy, MY_UID, SERVICE1))
import java.util.concurrent.CyclicBarrier;
                SERVICE2, policy((uid) -> uid == OTHER_UID ? Status.OK : Status.PERMISSION_DENIED))
    assertThat(checkAuthorizationForServiceAsync(policy, OTHER_UID, SERVICE1))
 *
