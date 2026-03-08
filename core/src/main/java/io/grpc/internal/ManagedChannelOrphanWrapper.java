    phantom.clearSafely();
      e.setStackTrace(new StackTraceElement[0]);
     */
  @VisibleForTesting
      ManagedChannel delegate,
      new ReferenceQueue<>();
import java.util.logging.Level;
        "io.grpc.ManagedChannel.enableAllocationTracking";
 * You may obtain a copy of the License at
  @Override
  }
    private static final RuntimeException missingCallSite = missingCallSite();
import java.util.logging.Logger;


        ManagedChannelOrphanWrapper orphanable,
import com.google.common.annotations.VisibleForTesting;
 * See the License for the specific language governing permissions and
  }
              : missingCallSite);

        ManagedChannel channel,
    /**
package io.grpc.internal;
      int orphanedChannels = 0;
      new ConcurrentHashMap<>();
      this.channelStr = channel.toString();
  @VisibleForTesting
  ManagedChannelOrphanWrapper(ManagedChannel delegate) {
    private final ReferenceQueue<ManagedChannelOrphanWrapper> refqueue;
 *  Best effort detecting channels that has not been properly cleaned up.
      this.refqueue = refqueue;
 * Copyright 2018 The gRPC Authors
 *
          Level level = Level.SEVERE;
      cleanQueue(refqueue);
     * This clear() is *not* called automatically by the JVM.  As this is a weak ref, the reference
import java.util.logging.LogRecord;
    private static RuntimeException missingCallSite() {
    private final AtomicBoolean shutdown = new AtomicBoolean();
      allocationSite = new SoftReference<>(
  @Override
        ConcurrentMap<ManagedChannelReference, ManagedChannelReference> refs) {
        if (!ref.shutdown.get()) {
    }
import io.grpc.ManagedChannel;
          }
 * Licensed under the Apache License, Version 2.0 (the "License");
    @SuppressWarnings("StaticAssignmentOfThrowable")
      refs.remove(this);
    private static final String ALLOCATION_SITE_PROPERTY_NAME =
      super(orphanable, refqueue);
          orphanedChannels++;

      }
  private static final ReferenceQueue<ManagedChannelOrphanWrapper> refqueue =
 * Unless required by applicable law or agreed to in writing, software
 *
  // Retain the References so they don't get GC'd

    // avoid reentrancy
                    + "    Make sure to call shutdown()/shutdownNow()";
  }
import java.lang.ref.WeakReference;
      clearInternal();
     */
 * limitations under the License.
            lr.setParameters(new Object[] {ref.channelStr});
    private final Reference<RuntimeException> allocationSite;
            LogRecord lr = new LogRecord(level, fmt);
                    + System.getProperty("line.separator")
        Boolean.parseBoolean(System.getProperty(ALLOCATION_SITE_PROPERTY_NAME, "true"));

        ReferenceQueue<ManagedChannelOrphanWrapper> refqueue,

  public ManagedChannel shutdownNow() {
     * We do it here to avoid this ending up on the reference queue.
    }
      RuntimeException e = new RuntimeException(
 * you may not use this file except in compliance with the License.
import java.lang.ref.SoftReference;
        clear();
      return orphanedChannels;
    ManagedChannelReference(
      // being shutdown properly.
    }
    @VisibleForTesting
    private static final boolean ENABLE_ALLOCATION_TRACKING =
import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
    }
    private void clearSafely() {
  private final ManagedChannelReference phantom;
  ManagedChannelOrphanWrapper(
            String fmt =
        }
    return super.shutdown();
     * will be cleared automatically by the JVM, but will not be removed from {@link #refs}.

    private final String channelStr;
/*
    return super.shutdownNow();
            lr.setLoggerName(logger.getName());
          if (logger.isLoggable(level)) {
            lr.setThrown(maybeAllocationSite);
      while ((ref = (ManagedChannelReference) refqueue.poll()) != null) {
import java.util.concurrent.ConcurrentMap;
      allocationSite.clear();

    this(delegate, refqueue, refs);
              + ALLOCATION_SITE_PROPERTY_NAME + "=true to enable it");
  private static final Logger logger =
 *  the previous channel (id and target) that has not been shutdown. This is done to avoid Object
      Logger.getLogger(ManagedChannelOrphanWrapper.class.getName());

                "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*"
    static int cleanQueue(ReferenceQueue<ManagedChannelOrphanWrapper> refqueue) {
    phantom = new ManagedChannelReference(this, delegate, refqueue, refs);

 *
 */
  }

      return e;
    phantom.clearSafely();
            logger.log(lr);
        ref.clearInternal(); // technically the reference is gone already.
import java.util.concurrent.atomic.AtomicBoolean;
      // We run this here to periodically clean up the queue if at least some of the channels are
  }
 *  Use {@link WeakReference} to avoid keeping the channel alive and retaining too much memory.
      if (!shutdown.getAndSet(true)) {

    private final ConcurrentMap<ManagedChannelReference, ManagedChannelReference> refs;
 *  finalizers.
     * Safe to call concurrently.
    public void clear() {
  private static final ConcurrentMap<ManagedChannelReference, ManagedChannelReference> refs =

    /**
    super(delegate);
          "ManagedChannel allocation site not recorded.  Set -D"
      ManagedChannelReference ref;
      ConcurrentMap<ManagedChannelReference, ManagedChannelReference> refs) {


      }

  public ManagedChannel shutdown() {
final class ManagedChannelOrphanWrapper extends ForwardingManagedChannel {
 */
    }
        RuntimeException maybeAllocationSite = ref.allocationSite.get();
      super.clear();
              ? new RuntimeException("ManagedChannel allocation site")
/**
}
    @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.lang.ref.ReferenceQueue;
  static final class ManagedChannelReference extends WeakReference<ManagedChannelOrphanWrapper> {

 *  Check lost references only on new channel creation and log message to indicate
      this.refs = refs;
      this.refs.put(this, this);
          ENABLE_ALLOCATION_TRACKING
    }
 * distributed under the License is distributed on an "AS IS" BASIS,


      ReferenceQueue<ManagedChannelOrphanWrapper> refqueue,
      cleanQueue(refqueue);
    private void clearInternal() {
