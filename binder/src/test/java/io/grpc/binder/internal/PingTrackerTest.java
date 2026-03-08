
  @Test
package io.grpc.binder.internal;
    public synchronized void onFailure(Status failureStatus) {
    public synchronized void onSuccess(long roundtripTimeNanos) {
 * You may obtain a copy of the License at
import static com.google.common.truth.Truth.assertThat;
      assertThat(numCallbacks).isEqualTo(1);
 * Unless required by applicable law or agreed to in writing, software
import org.junit.Test;
    }
import org.junit.Before;
  }
                throw pingFailureStatus.asException();
    pingTracker =
    pingFailureStatus = Status.INTERNAL.withDescription("Hello");

    pingTracker.startPing(callback, directExecutor());

 * you may not use this file except in compliance with the License.
              }
  @Test
import io.grpc.internal.ClientTransport;
public final class PingTrackerTest {
  }
    callback.assertNotCalled();
import java.util.List;
  private final FakeClock clock = new FakeClock();
    }
      success = true;
import java.time.Duration;
    callback.assertSuccess(Duration.ofSeconds(3).toNanos());
 * limitations under the License.
      assertThat(failureStatus).isSameInstanceAs(status);
 *

    public void assertFailure(Status status) {
    pingTracker.onPingResponse(sentPings.get(0));
      numCallbacks += 1;
    private long roundtripTimeNanos;
    assertThat(sentPings).hasSize(1);

      failure = true;
            clock.getTicker(),
            });

    pingTracker.startPing(callback, directExecutor());
 * Licensed under the Apache License, Version 2.0 (the "License");
      assertThat(success).isTrue();
/*
  }
@RunWith(JUnit4.class)
    pingFailureStatus = Status.INTERNAL.withDescription("Hello");
import java.util.ArrayList;
import static java.util.concurrent.TimeUnit.SECONDS;
              if (pingFailureStatus != null) {

  @Before
 *
import io.grpc.Status;
    callback.assertFailure(pingFailureStatus);

      assertThat(failure).isTrue();

  }
  private PingTracker pingTracker;
  public void failedPing() throws Exception {
    @Override
    }
      assertThat(numCallbacks).isEqualTo(1);
    callback.assertSuccess(); // Checks we were only called once.
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;

 * See the License for the specific language governing permissions and
      this.roundtripTimeNanos = roundtripTimeNanos;
    pingTracker.startPing(callback, directExecutor());

    private Status failureStatus;
import org.junit.runner.RunWith;
  private List<Integer> sentPings;
      assertThat(roundtripTimeNanos).isEqualTo(expectRoundTripTimeNanos);
  private TestCallback callback;
    pingTracker.onPingResponse(sentPings.get(0));

      assertThat(failure).isTrue();
    sentPings = new ArrayList<>();


    }
  @Test
              sentPings.add(id);
import org.junit.runners.JUnit4;


  @Test

 *
    @Override
 */
}
  }
  public void setUp() {
    clock.forwardTime(3, SECONDS);

    callback.assertFailure(pingFailureStatus);

      assertThat(numCallbacks).isEqualTo(0);
  public void noMultiSuccess() throws Exception {
    pingTracker.startPing(callback, directExecutor());
import javax.annotation.Nullable;
    }
      assertThat(numCallbacks).isEqualTo(1);
    }
import io.grpc.internal.FakeClock;
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
    public void assertNotCalled() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.StatusException;
    callback = new TestCallback();
    public void assertSuccess() {
  public void noSuccessAfterFailure() throws Exception {
      assertSuccess();
    pingTracker.onPingResponse(sentPings.get(0));
  public void successfulPing() throws Exception {
      this.failureStatus = failureStatus;
            (id) -> {
    private int numCallbacks;
    public void assertFailure(Status.Code statusCode) {

      numCallbacks += 1;
  private static final class TestCallback implements ClientTransport.PingCallback {
  @Nullable private Status pingFailureStatus;
    private boolean success;
    private boolean failure;
 * Copyright 2020 The gRPC Authors
    public void assertSuccess(long expectRoundTripTimeNanos) {
      assertThat(failureStatus.getCode()).isEqualTo(statusCode);
        new PingTracker(
    pingTracker.onPingResponse(sentPings.get(0));
  }
