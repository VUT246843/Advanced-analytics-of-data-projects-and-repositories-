      queuingExecutor.runAllQueued();
  }
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
import org.mockito.junit.MockitoRule;
      }
      parcel.get().writeInt(123);
    InProcessImpl proxy = new InProcessImpl(recordingBinder, queuingExecutor);
  public void shouldNotLeakParcelsInCaseOfRejectedExecution() throws RemoteException {
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
    public void shutdown() {
    OutOfProcessImpl proxy = new OutOfProcessImpl(mockBinder);

    InProcessImpl proxy = new InProcessImpl(mockBinder, queuingExecutor);
      assertThat(recordingBinder.txnLog.get(0).argument).isEqualTo(123);
import io.grpc.binder.internal.OneWayBinderProxy.OutOfProcessImpl;

import org.junit.runner.RunWith;
    @Override
      assertThat(recordingBinder.txnLog.get(0).argument).isEqualTo(123);
  static class QueuingExecutor implements Executor {
      if (isShutdown) {
  static class TransactionRecord {
      queuingExecutor.runAllQueued();

  @Test
      assertThat(recordingBinder.txnLog.get(0).flags).isEqualTo(IBinder.FLAG_ONEWAY);
  }
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
    queuingExecutor.shutdown();
  static class RecordingBinder extends Binder {
  public void shouldIgnoreInProcessRemoteExceptions() throws RemoteException {
  @Test
  interface ThrowingRunnable {

    }

      verify(mockBinder, never()).transact(anyInt(), any(), any(), anyInt());
      throws RemoteException {
  public void shouldProxyOutOfProcessTransactionsSynchronously() throws RemoteException {
        T retVal = (T) actualThrown;
import static com.google.common.truth.Truth.assertThat;
import android.os.Parcel;
package io.grpc.binder.internal;
import java.util.Queue;

        @SuppressWarnings("unchecked")
  }
  }
    }
  }
  @Test
    }
      isShutdown = true;
import org.mockito.junit.MockitoJUnit;
    }
      verify(mockBinder).transact(eq(123), any(), any(), anyInt());
import static org.mockito.ArgumentMatchers.eq;
  /** An immutable record of a call to {@link IBinder#transact(int, Parcel, Parcel, int)}. */
        throws RemoteException {
    when(mockBinder.transact(anyInt(), any(), any(), anyInt())).thenReturn(false);
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
      verify(mockBinder).transact(eq(123), any(), any(), anyInt());
      return true;
      assertThat(recordingBinder.txnLog).hasSize(1);
    when(mockBinder.transact(anyInt(), any(), any(), anyInt())).thenThrow(RemoteException.class);
    InProcessImpl proxy = new InProcessImpl(recordingBinder, queuingExecutor);

    try (ParcelHolder parcel = ParcelHolder.obtain()) {
    try (ParcelHolder parcel = ParcelHolder.obtain()) {
/** Unit tests for the {@link OneWayBinderProxy} implementations. */
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
  }
  }
      assertThrows(RemoteException.class, () -> proxy.transact(123, parcel));
import io.grpc.binder.internal.OneWayBinderProxy.InProcessImpl;
import java.util.ArrayDeque;
      assertThrows(RejectedExecutionException.class, () -> proxy.transact(123, parcel));
        throw new RejectedExecutionException();
import java.util.ArrayList;
public class OneWayBinderProxyTest {
    void run() throws Throwable;
  public void shouldExposeOutOfProcessRemoteExceptions() throws RemoteException {
    OutOfProcessImpl proxy = new OutOfProcessImpl(mockBinder);
      verify(mockBinder, never()).transact(anyInt(), any(), any(), anyInt());
    when(mockBinder.transact(anyInt(), any(), any(), anyInt())).thenReturn(false);

        next.run();
      assertThat(recordingBinder.txnLog).isEmpty();
    private volatile boolean isShutdown;
      parcel.get().writeInt(123);
import org.robolectric.RobolectricTestRunner;
  }
      while ((next = runnables.poll()) != null) {
    when(mockBinder.transact(anyInt(), any(), any(), anyInt())).thenThrow(RemoteException.class);
import org.junit.Test;

    private final int argument;
        assertionError.initCause(actualThrown);
      proxy.transact(123, parcel); // Doesn't throw.
      proxy.transact(456, parcel);
    }
      }
      queuingExecutor.runAllQueued();
      this.code = code;
    public void runAllQueued() {
    try {
      assertThat(parcel.isEmpty()).isTrue();
  RecordingBinder recordingBinder = new RecordingBinder();
import android.os.RemoteException;
        AssertionError assertionError = new AssertionError("Unexpected type thrown");
    private final Queue<Runnable> runnables = new ArrayDeque<>();
      runnables.add(r);
      assertThat(recordingBinder.txnLog.get(0).code).isEqualTo(456);


  }
        throw assertionError;

    @Override

  public void shouldProxyInProcessTransactionsOnExecutor() throws RemoteException {
  /** An Executor that queues up Runnables for later manual execution by a unit test. */
      proxy.transact(456, parcel);
      assertThat(parcel.isEmpty()).isFalse(); // Parcel didn't leak because we still own it.

import java.util.concurrent.Executor;

      if (expectedThrowable.isInstance(actualThrown)) {


      assertThat(recordingBinder.txnLog.get(0).code).isEqualTo(456);
        return retVal;
    }
      txnLog.add(new TransactionRecord(code, data.readInt(), flags));
  @Test
      }

    }
  // TODO(jdcormie): Replace with Assert.assertThrows() once we upgrade to junit 4.13.
  @Mock IBinder mockBinder;

      runnable.run();
    private TransactionRecord(int code, int argument, int flags) {
import static org.mockito.ArgumentMatchers.any;

    }
      this.argument = argument;
  public void shouldReportImpossibleUnknownTransactionReturnValueOutOfProcess()
    public void execute(Runnable r) {
import static org.mockito.Mockito.never;
      proxy.transact(123, parcel); // Doesn't throw.
  QueuingExecutor queuingExecutor = new QueuingExecutor();
import static org.mockito.ArgumentMatchers.anyInt;
      assertThat(recordingBinder.txnLog.get(0).flags).isEqualTo(IBinder.FLAG_ONEWAY);
  @Test
      assertThat(parcel.isEmpty()).isTrue();
  private static <T extends Throwable> T assertThrows(
  @Test
    } catch (Throwable actualThrown) {
import android.os.Binder;
    InProcessImpl proxy = new InProcessImpl(mockBinder, queuingExecutor);

import java.util.concurrent.RejectedExecutionException;
      parcel.get().writeInt(123);
    private final int code;
  }
      } else {
    OutOfProcessImpl proxy = new OutOfProcessImpl(recordingBinder);
    }
      Class<T> expectedThrowable, ThrowingRunnable runnable) {
      assertThrows(RemoteException.class, () -> proxy.transact(123, parcel));
import static org.mockito.Mockito.when;
      assertThat(recordingBinder.txnLog).hasSize(1);
    private final ArrayList<TransactionRecord> txnLog = new ArrayList<>();

  @Test
@RunWith(RobolectricTestRunner.class)
}
  public void shouldIgnoreUnknownTransactionReturnValueInProcess() throws RemoteException {
    }
  /** A {@link Binder} that simply records every transaction it receives. */
  @Rule public final MockitoRule mockito = MockitoJUnit.rule();
      this.flags = flags;
import org.junit.Rule;
import android.os.IBinder;
    }
    }
  }

    try (ParcelHolder parcel = ParcelHolder.obtain()) {
    private final int flags;
  }
      Runnable next = null;
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags)
    }
    throw new AssertionError("Expected " + expectedThrowable + " but nothing was thrown");
