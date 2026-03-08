    InOrder order = Mockito.inOrder(delegate);
    listener.onMessage(message);
    listener.onComplete();


    Status status = statusCaptor.getValue();

  @Test
  }
public final class PendingAuthListenerTest {

import org.mockito.InOrder;
package io.grpc.binder.internal;
    listener.onComplete();
import org.mockito.Mockito;
    verifyNoInteractions(delegate);
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
  @Captor ArgumentCaptor<Status> statusCaptor;
    // Act 1
  @Before
import io.grpc.ServerCall;
    listener.onHalfClose();
    order.verify(delegate).onMessage(message);
    when(next.startCall(any(), any())).thenThrow(exception);
  public void whenStartCallFails_closesTheCallWithInternalStatus() {
  @Mock ServerCall.Listener<Object> delegate;
import org.junit.Rule;

    listener.onCancel();


    listener.onReady();
import org.mockito.Mock;
  public void onCallbacks_withCancellation_runsPendingCallbacksAfterStartCall() {
  @Test
  public void setUp() {
import io.grpc.Status;
  private final PendingAuthListener<Object, Object> listener = new PendingAuthListener<>();
  @Mock ServerCallHandler<Object, Object> next;
import org.junit.runners.JUnit4;
    listener.startCall(call, headers, next);
    // Act 2
import org.mockito.Captor;

  @Test

    IllegalStateException exception = new IllegalStateException("oops");
import static org.mockito.Mockito.verify;
    listener.startCall(call, headers, next);
    InOrder order = Mockito.inOrder(delegate);

  }
    listener.onMessage("foo");

    assertThat(status.getCode()).isEqualTo(Status.Code.INTERNAL);
import org.mockito.junit.MockitoJUnit;
import static org.mockito.Mockito.when;
  private final Metadata headers = new Metadata();
    order.verify(delegate).onReady();
    listener.onReady();

  }

@RunWith(JUnit4.class)
    // Assert 1
  public void onCallbacks_runsPendingCallbacksAfterStartCall() {
    order.verify(delegate).onCancel();
}
import static org.mockito.ArgumentMatchers.any;
  }
import org.junit.Test;
import io.grpc.Metadata;

import org.junit.Before;
import org.mockito.ArgumentCaptor;
    listener.onHalfClose();
    verify(call).close(statusCaptor.capture(), any());
    // Assert 2
    String message = "foo";
    order.verify(delegate).onHalfClose();
import static com.google.common.truth.Truth.assertThat;
import io.grpc.ServerCallHandler;
  @Test

    listener.onReady();

    listener.onReady();
  }
  @Mock ServerCall<Object, Object> call;

import static org.mockito.Mockito.verifyNoInteractions;
    order.verify(delegate).onComplete();
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoRule;
    order.verify(delegate).onReady();

    listener.startCall(call, headers, next);
    when(next.startCall(call, headers)).thenReturn(delegate);

  public void onCallbacks_noOpBeforeStartCall() {
    assertThat(status.getCause()).isSameInstanceAs(exception);
