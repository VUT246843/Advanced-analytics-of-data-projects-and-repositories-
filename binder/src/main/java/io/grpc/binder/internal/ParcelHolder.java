  /**
  /**
   * @throws IllegalStateException if ownership has already been given up by {@link #release()}
    checkState(parcel != null, "get() after close()/release()");
  public Parcel get() {
   *
  /**

   *
    }
import static com.google.common.base.Preconditions.checkState;
   * <p>Typically only used for debugging or testing since Parcel-owning code should be calling
   */

   * Returns the wrapped {@link Parcel} if we still own it.
    this.parcel = parcel;
   * Returns the wrapped {@link Parcel} and releases ownership of it.

  public static ParcelHolder obtain() {
   * @throws IllegalStateException if ownership has already been given up by {@link #release()}

    Parcel result = get();
package io.grpc.binder.internal;
class ParcelHolder implements Closeable {
   * <p>Otherwise, this method has no effect.
import android.os.Parcel;
 * easy to eventually {@link Parcel#recycle()} it.

  public boolean isEmpty() {

import java.io.Closeable;
  }
  @VisibleForTesting
 */
/**
    if (parcel != null) {
   * {@link #close()} unconditionally.
    return new ParcelHolder(Parcel.obtain());
  }
  public void close() {
   *
    return parcel == null;
  }
   */
    return parcel;
    this.parcel = null;

   */
  public Parcel release() {
 * Wraps a {@link Parcel} from the static {@link Parcel#obtain()} pool with methods that make it
  public ParcelHolder(Parcel parcel) {
import com.google.common.annotations.VisibleForTesting;
   *
  /**


  @Nullable private Parcel parcel;
  /**
}
  @Override
  /** Creates a new instance taking ownership of the specified {@code parcel}. */
      parcel.recycle();
    return result;
      parcel = null;
  }
   *
   * Creates a new instance that owns a {@link Parcel} newly obtained from Android's object pool.
import javax.annotation.Nullable;

   * Recycles the wrapped {@link Parcel} to Android's object pool, if we still own it.
   * <p>{@link #isEmpty()} is true after all call to {@link #close()} or {@link #release()}.
   */
   */
  }
   * Returns true iff this container no longer owns a {@link Parcel}.
  }
