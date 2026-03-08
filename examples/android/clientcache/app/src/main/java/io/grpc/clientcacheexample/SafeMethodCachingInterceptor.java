      Cache cache, int defaultMaxAge) {
    }
  private static final String TAG = "grpcCacheExample";

                        }
  }
              @Override
      @Override
      @Override
            cacheResponse = false; // already cached
      private boolean cacheResponse = true;
 *
          }

import java.util.concurrent.TimeUnit;
  }
        if (cacheOptionsErrorMsg != null) {
                        cacheResponse = false;
  }
 * An example of an on-device cache for Android implemented using the {@link ClientInterceptor} API.
import io.grpc.ForwardingClientCallListener;

      }
      }
            Metadata metadata = new Metadata();
  }

    void clear();
import io.grpc.Metadata;
  }
    @Override
      @Override
    }
              private int maxAge = -1;

      public void put(Key key, Value value) {
                      Status.UNAVAILABLE.withDescription(cacheOptionsErrorMsg), new Metadata());
        boolean onlyIfCached = callOptions.getOption(ONLY_IF_CACHED_CALL_OPTION);
/**
              public void onClose(Status status, Metadata trailers) {


  private final int defaultMaxAge;
    private final Deadline maxAgeDeadline;
                if (cacheResponse) {
    public boolean equals(Object object) {
                  }
                }
        super.halfClose();

import io.grpc.Deadline;
                  // by the built-in Android HTTP request cache).
   * Obtain a new cache with a least-recently used eviction policy and the specified size limit. The
    this.internalCache = cache;
    @Override
      }
                  super.onClose(status, trailers);
              return value.response.getSerializedSize();
        return Objects.equals(this.fullMethodName, other.fullMethodName)
                super.onHeaders(headers);

              }
  public interface Cache {
                  Value value = new Value((MessageLite) message, deadline);
                }
        return Objects.equals(this.response, other.response)
                  internalCache.put(requestKey, value);
  public static final class Key {
          return;

    };
    private final MessageLite request;
 * be added to the call: no-cache (always go to the network) or only-if-cached (never use network;

      private Key requestKey;
      public void start(Listener<RespT> responseListener, Metadata headers) {
import java.util.Objects;
      return next.newCall(method, callOptions);


  private static int DEFAULT_MAX_AGE_SECONDS = 3600;
            super.cancel(cacheOptionsErrorMsg, null);
              public void onHeaders(Metadata headers) {
      }
  private SafeMethodCachingInterceptor(Cache cache, int defaultMaxAge) {
 * if response is not in cache, the request fails).
  private final Cache internalCache;
        }
    }

              "Unsatisfiable Request (only-if-cached set, but value not in cache)";
  private static final Splitter CACHE_CONTROL_SPLITTER =
 * caching of the response. must-revalidate is ignored, as the cache does not support returning
}
          super.sendMessage(message);
        requestKey = new Key(fullMethodName, (MessageLite) message);
                      } else if (directive.toLowerCase(Locale.US).startsWith("max-age")) {
    public Value(MessageLite response, Deadline maxAgeDeadline) {
                  }
        interceptedListener =
 * <p>Client-side cache-control directives are not directly supported. Instead, two call options can
final class SafeMethodCachingInterceptor implements ClientInterceptor {
        if (onlyIfCached) {

    public Key(String fullMethodName, MessageLite request) {
      @Override
                        cacheResponse = false;
            new ForwardingClientCallListener.SimpleForwardingClientCallListener<RespT>(
          return;

      }
import io.grpc.ClientCall;
                            continue;
    private final MessageLite response;

  }
                  // UNAVAILABLE is the canonical gRPC mapping for HTTP response code 504 (as used
        delegate().start(interceptedListener, headers);
import io.grpc.Channel;
                  if (maxAge > -1) {
    void remove(Key key);
            return;
        }
      @Override

import android.util.Log;
      public void sendMessage(ReqT message) {
                    deadline = Deadline.after(defaultMaxAge, TimeUnit.SECONDS);
            && Objects.equals(this.request, other.request);
import android.util.LruCache;
  static CallOptions.Key<Boolean> NO_CACHE_CALL_OPTION = CallOptions.Key.of("no-cache", false);
  /**
              }
        super.sendMessage(message);
                        if (parts.length == 2) {
      public void clear() {
    public int hashCode() {
 * this implementation.
      public void remove(Key key) {
  }
                if (cacheResponse && !deadline.isExpired()) {

   * backing caching implementation is provided by {@link LruCache}. It is safe for a single cache
    return new SafeMethodCachingInterceptor(cache, defaultMaxAge);
          new LruCache<Key, Value>(cacheSizeInBytes) {
          }

import com.google.common.base.Splitter;
        boolean noCache = callOptions.getOption(NO_CACHE_CALL_OPTION);
                      if (directive.equalsIgnoreCase("no-cache")) {
                  for (String cacheControlHeader : cacheControlHeaders) {
      CallOptions.Key.of("only-if-cached", false);
          return;


                        String[] parts = directive.split("=");
          cacheOptionsErrorMsg =
    // Currently only unary methods can be marked safe, but check anyways.

          if (onlyIfCached) {

    return new Cache() {
        lruCache.remove(key);
      if (object instanceof Value) {
          };
      return Objects.hash(response, maxAgeDeadline);
                    }
    public boolean equals(Object object) {
      }
import io.grpc.ClientInterceptor;

      Splitter.on(',').trimResults().omitEmptyStrings();
                      }
      this.response = response;
    private final String fullMethodName;
                if (cacheResponse && cacheControlHeaders != null) {
            interceptedListener.onClose(Status.OK, metadata);
                        cacheResponse = false;
        }

      public void halfClose() {

                } else {
import java.util.Locale;
          } else {
                }
                    deadline = Deadline.after(maxAge, TimeUnit.SECONDS);
        Value cachedResponse = internalCache.get(requestKey);
   * to be shared across multiple {@link SafeMethodCachingInterceptor}s without synchronization.
  public static SafeMethodCachingInterceptor newSafeMethodCachingInterceptor(Cache cache) {
      @Override
        next.newCall(method, callOptions)) {
        Key other = (Key) object;

                            Log.e(TAG, "max-age directive failed to parse", e);
  static CallOptions.Key<Boolean> ONLY_IF_CACHED_CALL_OPTION =
      }
  }
      return false;
      Metadata.Key.of("cache-control", Metadata.ASCII_STRING_MARSHALLER);
      return Objects.hash(fullMethodName, request);
              private Deadline deadline;
  public static SafeMethodCachingInterceptor newSafeMethodCachingInterceptor(
    };
                Iterable<String> cacheControlHeaders = headers.getAll(CACHE_CONTROL_KEY);
    return new ForwardingClientCall.SimpleForwardingClientCall<ReqT, RespT>(
  public static Cache newLruCache(final int cacheSizeInBytes) {
  public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    @Override
  public static final class Value {
      public Value get(Key key) {
        }

        return lruCache.get(key);
                          } catch (NumberFormatException e) {
          // already canceled




import com.google.protobuf.MessageLite;
                          }
    @Override
   */
        // Check the cache
import io.grpc.Status;
  private static final Metadata.Key<String> CACHE_CONTROL_KEY =
                            maxAge = Integer.parseInt(parts[1]);
                  } else {
 * determines when the cache entry goes stale. no-cache, no-store, and no-transform entirely skip
                      } else if (directive.equalsIgnoreCase("no-store")) {
 *
      }
        lruCache.evictAll();
    void put(Key key, Value value);
                if (cacheOptionsErrorMsg != null) {
            internalCache.remove(requestKey);
              @Override
                      } else if (directive.equalsIgnoreCase("no-transform")) {
              @Override
import io.grpc.MethodDescriptor;
            interceptedListener.onMessage((RespT) cachedResponse.response);
      @Override
 * <p>This interceptor respects the cache-control directives in the server's response: max-age
            cacheOptionsErrorMsg = "Unsatisfiable Request (no-cache and only-if-cached conflict)";
          super.cancel(cacheOptionsErrorMsg, null);
              public void onMessage(RespT message) {
            return;
    final String fullMethodName = method.getFullMethodName();
    Value get(Key key);
      private volatile String cacheOptionsErrorMsg;
                }

      this.maxAgeDeadline = maxAgeDeadline;
package io.grpc.clientcacheexample;
                super.onMessage(message);
    }
    public int hashCode() {
                        break;
                responseListener) {
              }
      private final LruCache<Key, Value> lruCache =
          cacheResponse = false;
            && Objects.equals(this.maxAgeDeadline, other.maxAgeDeadline);

      this.request = request;
        if (cachedResponse != null) {
 *
    this.defaultMaxAge = defaultMaxAge;
      }
        Value other = (Value) object;
      final MethodDescriptor<ReqT, RespT> method, final CallOptions callOptions, Channel next) {
        if (noCache) {
      this.fullMethodName = fullMethodName;
 * <p>Note: other response headers besides cache-control (such as Expiration, Varies) are ignored by
      if (object instanceof Key) {
                  super.onClose(
                        break;
    return newSafeMethodCachingInterceptor(cache, DEFAULT_MAX_AGE_SECONDS);
                        break;
                    for (String directive : CACHE_CONTROL_SPLITTER.split(cacheControlHeader)) {
    }
import io.grpc.ForwardingClientCall;
            protected int sizeOf(Key key, Value value) {
 */
          if (cachedResponse.maxAgeDeadline.isExpired()) {
            }
import io.grpc.CallOptions;
            };
    }
                          try {
  @Override
      private Listener<RespT> interceptedListener;

    if (!method.isSafe() || method.getType() != MethodDescriptor.MethodType.UNARY) {
 * stale responses.
      return false;
    }

        lruCache.put(key, value);

