    ManagedChannel channel = mock(ManagedChannel.class);
    // verify
    inOrder.verify(channel).shutdown();

    Server server = null;
 *
  public void multiResource_cleanupGracefully() throws Throwable {
    inOrder.verifyNoMoreInteractions();
    grpcCleanup.register(resource2);
    grpcCleanup.register(resource1);
    private final long awaitReleaseNanos;
  public static class FakeResource implements Resource {
      assertThat(failure).isSameInstanceAs(cleanupFailure);

  }
    try {
    @Override
 * You may obtain a copy of the License at
    inOrder.verify(resource1).awaitReleased(anyLong(), any(TimeUnit.class));

    } catch (AssertionError e) {
  }
    if (failure instanceof MultipleFailureException) {

  public static final FakeClock fakeClock = new FakeClock();
        delegatesTo(new FakeResource(1 /* cleanupNanos */, 10 /* awaitReleaseNanos */)));
 * you may not use this file except in compliance with the License.
    // verify
  }

    // verify
    boolean awaitTerminationFailed = false;
      grpcCleanup.apply(statement, null /* description*/).evaluate();
  @Test
  public void multiResource_timeoutCalculation_customTimeout() throws Throwable {
import io.grpc.Server;
    assertTrue(Thread.interrupted());
    grpcCleanup.apply(statement, null /* description*/).evaluate();
    NullPointerException e = assertThrows(NullPointerException.class,
    doThrow(new InterruptedException())
import org.junit.runners.JUnit4;
      grpcCleanup.apply(statement, null /* description*/).evaluate();
    grpcCleanup.register(resource1);
    InOrder inOrder = inOrder(statement, resource1, resource2, resource3);
    inOrder.verify(resource1).cleanUp();

    inOrder.verify(resource2).forceCleanUp();

    Exception baseTestFailure = new Exception("base test failure");
      // JUnit 4.12. Suffers from https://github.com/junit-team/junit4/issues/1334
    Resource resource2 = mock(Resource.class);
    assertThat(e).hasMessageThat().isEqualTo("channel");
    inOrder.verify(resource3).awaitReleased(anyLong(), any(TimeUnit.class));
    boolean cleanupFailed = false;
    inOrder.verify(resource2).cleanUp();

    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
    verify(resource1, never()).awaitReleased(anyLong(), any(TimeUnit.class));

    Resource resource3 = mock(Resource.class);

  }
 *
        () -> grpcCleanup.register(server));
    doReturn(true).when(resource1).awaitReleased(anyLong(), any(TimeUnit.class));
    grpcCleanup.register(channel);
/*

    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule().setTicker(fakeClock.getTicker());
import static org.mockito.ArgumentMatchers.any;


 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2018 The gRPC Authors
import io.grpc.ManagedChannel;

        .when(resource2).awaitReleased(anyLong(), any(TimeUnit.class));
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertTrue(awaitTerminationFailed);
    // run

  }
    grpcCleanup.register(resource3);
    } else {
import static com.google.common.truth.Truth.assertThat;
 * Unit tests for {@link GrpcCleanupRule}.
    private final long cleanupNanos;
    doThrow(baseTestFailure).when(statement).evaluate();
        delegatesTo(new FakeResource(100 /* cleanupNanos */, 1000 /* awaitReleaseNanos */)));
    grpcCleanup.register(resource);
    } catch (Exception e) {
    verify(resource, never()).cleanUp();

    inOrder.verify(resource2).cleanUp();
    doReturn(true).when(resource3).awaitReleased(anyLong(), any(TimeUnit.class));
      // will throw because channel.awaitTermination(long, TimeUnit) will return false;

    @Override
    assertThat(e).hasMessageThat().isEqualTo("server");
    Resource resource2 = mock(Resource.class);
    // setup
  public void multiResource_timeoutCalculation() throws Throwable {
    inOrder.verify(resource1).awaitReleased(

  }
    verify(resource2, never()).forceCleanUp();
import static org.mockito.ArgumentMatchers.anyLong;
    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
    Statement statement = mock(Statement.class);
    public void cleanUp() {

    }
 * limitations under the License.
    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule()
import static org.junit.Assert.assertThrows;
    // verify
    // verify

    inOrder.verify(resource3).awaitReleased(anyLong(), any(TimeUnit.class));
    Resource resource2 = mock(FakeResource.class,
    grpcCleanup.register(resource1);

    Statement statement = mock(Statement.class);
    inOrder.verify(resource2).cleanUp();
    try {
    boolean baseTestFailed = false;

    // run

        .setTicker(fakeClock.getTicker()).setTimeout(3000, TimeUnit.NANOSECONDS);
    @Override
import io.grpc.internal.FakeClock;

import java.util.concurrent.TimeUnit;
    // setup
    inOrder.verify(resource3).cleanUp();
 */

    ManagedChannel channel = mock(ManagedChannel.class);
    inOrder.verify(statement).evaluate();
    Throwable failure = null;
    inOrder.verify(statement).evaluate();
    InOrder inOrder = inOrder(statement, server);
@RunWith(JUnit4.class)
    verify(resource1, never()).forceCleanUp();
    inOrder.verify(resource2).forceCleanUp();

 * See the License for the specific language governing permissions and
    inOrder.verify(channel).shutdownNow();
import org.junit.runners.model.MultipleFailureException;
    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
    verify(resource1, never()).forceCleanUp();

    inOrder.verify(resource1).awaitReleased(anyLong(), any(TimeUnit.class));
    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
import io.grpc.testing.GrpcCleanupRule.Resource;
    // setup
    // run
    Resource resource3 = mock(Resource.class);
  }
  }
    // run
  public void registerNullChannelThrowsNpe() {
    doReturn(true).when(resource3).awaitReleased(anyLong(), any(TimeUnit.class));


    inOrder.verify(resource1).cleanUp();
package io.grpc.testing;
    inOrder.verify(channel).awaitTermination(anyLong(), any(TimeUnit.class));
    Statement statement = mock(Statement.class);
    Statement statement = mock(Statement.class);
    doReturn(false).when(resource2).awaitReleased(anyLong(), any(TimeUnit.class));

    verify(resource3, never()).forceCleanUp();
  }
import static org.junit.Assert.assertTrue;
    inOrder.verify(resource2).awaitReleased(anyLong(), any(TimeUnit.class));
  }

    Statement statement = mock(Statement.class);
    Resource resource1 = mock(Resource.class);
  public void registerServerReturnSameServer() {

    try {
    doReturn(true).when(resource1).awaitReleased(anyLong(), any(TimeUnit.class));

import static org.mockito.Mockito.doReturn;
    inOrder.verify(statement).evaluate();
    Resource resource1 = mock(Resource.class);

  @Test

    grpcCleanup.register(resource1);
  public void registerNullServerThrowsNpe() {
    inOrder.verify(resource2).forceCleanUp();
    InOrder inOrder = inOrder(statement, resource1, resource2, resource3);
    inOrder.verify(resource3).cleanUp();
    grpcCleanup.register(resource2);
    inOrder.verify(statement).evaluate();
import static org.mockito.Mockito.mock;

    inOrder.verify(resource3).forceCleanUp();
      grpcCleanup.apply(statement, null /* description*/).evaluate();


    Statement statement = mock(Statement.class);
    grpcCleanup.register(resource2);
      grpcCleanup.apply(statement, null /* description*/).evaluate();
    // Verify.
    inOrder.verify(resource1).awaitReleased(3000 - 100 - 1 - 1000, TimeUnit.NANOSECONDS);

      awaitTerminationFailed = true;
    inOrder.verify(resource2).cleanUp();
    }
    inOrder.verifyNoMoreInteractions();
      fakeClock.forwardTime(awaitReleaseNanos, TimeUnit.NANOSECONDS);
import org.mockito.InOrder;
      this.awaitReleaseNanos = awaitReleaseNanos;
        delegatesTo(new FakeResource(100 /* cleanupNanos */, 1000 /* awaitReleaseNanos */)));
    grpcCleanup.register(resource3);
  @Test


    grpcCleanup.register(server);
  @Test
    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();


    Resource resource2 = mock(FakeResource.class,
          .containsExactly(baseTestFailure, cleanupFailure);
    }
    grpcCleanup.register(resource1);
    grpcCleanup.register(resource2);
    verifyNoMoreInteractions(resource);
      awaitTerminationFailed = true;
/**
      grpcCleanup.apply(statement, null /* description*/).evaluate();
    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();


    Resource resource1 = mock(Resource.class);
    }

    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
  public void baseTestFailsThenCleanupFails() throws Throwable {
import static org.junit.Assert.assertSame;
    verify(resource2, never()).forceCleanUp();
    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
 * Unless required by applicable law or agreed to in writing, software


    GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();

      return true;
    inOrder.verify(resource2).awaitReleased(anyLong(), any(TimeUnit.class));
    doThrow(new Exception()).when(statement).evaluate();
    inOrder.verify(resource3).cleanUp();
    Resource resource3 = mock(Resource.class);
    // setup
    inOrder.verify(statement).evaluate();

    public void forceCleanUp() {
      baseTestFailed = true;

    InOrder inOrder = inOrder(statement, resource1, resource2);
      this.cleanupNanos = cleanupNanos;
    doReturn(true).when(resource1).awaitReleased(anyLong(), any(TimeUnit.class));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    // verify
    }
  }
    doReturn(true).when(resource2).awaitReleased(anyLong(), any(TimeUnit.class));
    grpcCleanup.register(resource3);
    }
    inOrder.verify(server).awaitTermination(anyLong(), any(TimeUnit.class));
      cleanupFailed = true;
    // verify
    verify(resource).forceCleanUp();
    } catch (AssertionError e) {
    // verify

    } catch (Throwable e) {
  @Test
  }
    // run
    inOrder.verifyNoMoreInteractions();
  @Test
    } catch (Throwable e) {
    Server server = mock(Server.class);
    verify(resource1, never()).cleanUp();
    InOrder inOrder = inOrder(statement, resource1, resource2, resource3);
    assertTrue(cleanupFailed);

    verify(resource1, never()).forceCleanUp();
    }
    verify(resource1, never()).forceCleanUp();
  @Test

    }
    inOrder.verify(statement).evaluate();


    // run
    try {
  @Test
        () -> grpcCleanup.register(channel));
      // will throw because channel.awaitTermination(long, TimeUnit) will return false;


    Statement statement = mock(Statement.class);
    inOrder.verify(resource1).cleanUp();
  }
    Statement statement = mock(Statement.class);
import static org.mockito.AdditionalAnswers.delegatesTo;
  @Test
      assertThat(((MultipleFailureException) failure).getFailures())
    // run
  @Test
import static org.mockito.Mockito.inOrder;
        TimeUnit.SECONDS.toNanos(10) - 100 - 1, TimeUnit.NANOSECONDS);
    Resource resource3 = mock(Resource.class);
    Resource resource1 = mock(Resource.class);
        TimeUnit.SECONDS.toNanos(10) - 100 - 1 - 1000, TimeUnit.NANOSECONDS);

    boolean cleanupFailed = false;
public class GrpcCleanupRuleTest {
    inOrder.verify(resource1).cleanUp();

    // setup
  @Test
    grpcCleanup.register(resource3);
    InOrder inOrder = inOrder(statement, resource1, resource2, resource3);
    Resource resource1 = mock(FakeResource.class,
    inOrder.verify(server).shutdown();
import static org.mockito.Mockito.doThrow;

    InOrder inOrder = inOrder(statement, channel);
      fakeClock.forwardTime(cleanupNanos, TimeUnit.NANOSECONDS);

    private FakeResource(long cleanupNanos, long awaitReleaseNanos) {
  public void baseTestFails() throws Throwable {
    Exception cleanupFailure = new RuntimeException("force cleanup failed");

    grpcCleanup.apply(statement, null /* description*/).evaluate();
    assertSame(server, new GrpcCleanupRule().register(server));

    verify(resource, never()).awaitReleased(anyLong(), any(TimeUnit.class));

 * Licensed under the Apache License, Version 2.0 (the "License");

    inOrder.verifyNoMoreInteractions();
    try {
    inOrder.verify(resource1).forceCleanUp();
import static org.mockito.Mockito.verifyNoMoreInteractions;
      cleanupFailed = true;
    }
import org.junit.runners.model.Statement;
    public boolean awaitReleased(long duration, TimeUnit timeUnit) {
    inOrder.verifyNoMoreInteractions();
    NullPointerException e = assertThrows(NullPointerException.class,
        delegatesTo(new FakeResource(1 /* cleanupNanos */, 10 /* awaitReleaseNanos */)));

    Statement statement = mock(Statement.class);

    verify(resource3, never()).cleanUp();
    // run
    inOrder.verify(statement).evaluate();
    inOrder.verify(resource1).cleanUp();
    Resource resource1 = mock(FakeResource.class,

  @Test
  @Test
    grpcCleanup.register(resource2);
    inOrder.verify(resource2).awaitReleased(anyLong(), any(TimeUnit.class));
 */

    inOrder.verify(resource2).cleanUp();
    } catch (AssertionError e) {

  public void singleServerCleanup() throws Throwable {
      failure = e;
    ManagedChannel channel = null;
    // run
    inOrder.verify(server).shutdownNow();
    verify(resource1, never()).forceCleanUp();
    Resource resource2 = mock(Resource.class);

    }


    grpcCleanup.register(resource2);
  public void multiResource_awaitReleasedInterrupted() throws Throwable {
import org.junit.runner.RunWith;
      grpcCleanup.apply(statement, null /* description*/).evaluate();
    Resource resource2 = mock(Resource.class);
    doThrow(cleanupFailure).when(resource2).forceCleanUp();


    assertTrue(baseTestFailed);
    // setup
    verify(resource2, never()).cleanUp();


    // setup

    Resource resource = mock(Resource.class);
import static org.mockito.Mockito.never;
    inOrder.verify(resource3).awaitReleased(anyLong(), any(TimeUnit.class));

    grpcCleanup.register(resource1);

      // JUnit 4.13+
import static org.mockito.Mockito.verify;
    verify(resource3, never()).forceCleanUp();
    verify(resource2, never()).forceCleanUp();


    assertTrue(awaitTerminationFailed);

    InOrder inOrder = inOrder(statement, resource1, resource2);
    assertTrue(cleanupFailed);
    }
    boolean awaitTerminationFailed = false;
    inOrder.verify(resource2).awaitReleased(3000 - 100 - 1, TimeUnit.NANOSECONDS);
    inOrder.verify(resource2).awaitReleased(
import org.junit.Test;
    try {
    doReturn(true).when(resource3).awaitReleased(anyLong(), any(TimeUnit.class));
    // setup
 *
}
  public void singleChannelCleanup() throws Throwable {


    Server server = mock(Server.class);
    // setup

  public void multiResource_awaitReleasedFails() throws Throwable {
    grpcCleanup.apply(statement, null /* description*/).evaluate();
    inOrder.verifyNoMoreInteractions();
  public void registerChannelReturnSameChannel() {
    verify(resource3, never()).forceCleanUp();
    assertSame(channel, new GrpcCleanupRule().register(channel));


  }
    inOrder.verify(statement).evaluate();
