 * limitations under the License.
  @Test
  }
    verify(mockRetryScheduler).schedule(isA(Runnable.class));
import org.mockito.Mock;
    retryingNameResolver.start(mockListener);
 * you may not use this file except in compliance with the License.
  private ArgumentCaptor<Listener2> listenerCaptor;
  // A retry should get scheduled when name resolution fails.

  public void startAndShutdown() {
  @Test


 * Copyright 2023 The gRPC Authors
    verify(mockNameResolver).start(listenerCaptor.capture());
  public void onResult2_sucesss() {
import org.mockito.junit.MockitoRule;
  private RetryScheduler mockRetryScheduler;
 *
import org.junit.runner.RunWith;
    verify(mockRetryScheduler).schedule(isA(Runnable.class));
  @Test
 * See the License for the specific language governing permissions and
    assertThat(listenerCaptor.getValue().onResult2(ResolutionResult.newBuilder().build()))
    verify(mockRetryScheduler).reset();
 *
    verify(mockNameResolver).start(listenerCaptor.capture());
import static org.mockito.Mockito.mock;
    listenerCaptor.getValue().onError(Status.DEADLINE_EXCEEDED);
 */

public class RetryingNameResolverTest {

  public void onResult2_failure() {
 * Unless required by applicable law or agreed to in writing, software
import org.junit.Test;
import static com.google.common.truth.Truth.assertThat;
  public void onError() {

    verify(mockNameResolver).start(listenerCaptor.capture());
    assertThat(listenerCaptor.getValue().onResult2(ResolutionResult.newBuilder().build()))
import org.junit.runners.JUnit4;
 *     http://www.apache.org/licenses/LICENSE-2.0
    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.OK);
    retryingNameResolver.start(mockListener);
  @Before

    verify(mockNameResolver).start(listenerCaptor.capture());
import io.grpc.NameResolver.Listener2;


import static org.mockito.Mockito.when;
 */
@RunWith(JUnit4.class)
    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.UNAVAILABLE);
  public final MockitoRule mocks = MockitoJUnit.rule();
import io.grpc.Status;

import org.mockito.junit.MockitoJUnit;
  public void onResult_success() {
  @Rule
import org.mockito.Captor;
 * You may obtain a copy of the License at
    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.OK);

  public void onResult_failure() {
      mock(UncaughtExceptionHandler.class));
        syncContext);
}
    retryingNameResolver.start(mockListener);
  // Make sure that a retry gets scheduled when the resolution results are rejected.
  @Captor

    listenerCaptor.getValue().onResult(ResolutionResult.newBuilder().build());
  @Mock
  @Test
  private final SynchronizationContext syncContext = new SynchronizationContext(
  }
  }
  private Listener2 mockListener;
  @Mock
    retryingNameResolver = new RetryingNameResolver(mockNameResolver, mockRetryScheduler,
import org.junit.Rule;
    retryingNameResolver.shutdown();
import org.junit.Before;
    retryingNameResolver.start(mockListener);
import io.grpc.NameResolver;
  @Test
/*
    verify(mockRetryScheduler).schedule(isA(Runnable.class));
  }
 *
  }
    verify(mockNameResolver).start(listenerCaptor.capture());
 * Unit test for {@link RetryingNameResolver}.
 * distributed under the License is distributed on an "AS IS" BASIS,


  private NameResolver mockNameResolver;
        .isEqualTo(Status.OK);
package io.grpc.internal;
  // Make sure that a retry gets scheduled when the resolution results are rejected.
  }
    retryingNameResolver.start(mockListener);
import java.lang.Thread.UncaughtExceptionHandler;
import io.grpc.NameResolver.ResolutionResult;

  @Mock
import static org.mockito.ArgumentMatchers.isA;

import io.grpc.SynchronizationContext;
/**
  @Test

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


        .isEqualTo(Status.UNAVAILABLE);


 * Licensed under the Apache License, Version 2.0 (the "License");
  private RetryingNameResolver retryingNameResolver;

import static org.mockito.Mockito.verify;
    verify(mockRetryScheduler).reset();
    listenerCaptor.getValue().onResult(ResolutionResult.newBuilder().build());
import org.mockito.ArgumentCaptor;
    retryingNameResolver.start(mockListener);
    verify(mockListener).onError(Status.DEADLINE_EXCEEDED);
  }
    when(mockListener.onResult2(isA(ResolutionResult.class))).thenReturn(Status.UNAVAILABLE);
  public void setup() {
