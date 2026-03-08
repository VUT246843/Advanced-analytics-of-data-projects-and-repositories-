   *
  public static <ReqT, RespT> Builder<ReqT, RespT> newBuilder() {
   * Parse an incoming request message.

  public static <RequestT, ResponseT> MethodDescriptor<RequestT, ResponseT> create(
  public String getServiceName() {
   *
   * Extract the fully qualified service name out of a fully qualified method name. May return
 *
        .setResponseMarshaller(responseMarshaller)
     * @since 1.1.0
  public @Nullable Object getSchemaDescriptor() {
    /**
  public boolean isIdempotent() {
  /**
    return MethodDescriptor.<NewReqT, NewRespT>newBuilder()
     * @since 1.1.0
   *

      this.fullMethodName = fullMethodName;
    assert !safe || idempotent : "safe should imply idempotent";


    return new MethodDescriptor<>(
      boolean sampledToLocalTracing) {
     */
    }
      String fullMethodName,
  public interface PrototypeMarshaller<T> extends ReflectableMarshaller<T> {
  public Marshaller<RespT> getResponseMarshaller() {
   *
      boolean idempotent,
   * A convenience method for {@code extractBareMethodName(getFullMethodName())}.
   * @since 1.1.0
      .add("schemaDescriptor", schemaDescriptor)
    /**
  /**
    @CheckReturnValue

     * Sets the fully qualified (service and method) method name.
   * object is specific to the consumer, so both the code setting the schema descriptor and the code
import com.google.common.base.Preconditions;
 * distributed under the License is distributed on an "AS IS" BASIS,
      Marshaller<NewReqT> requestMarshaller, Marshaller<NewRespT> responseMarshaller) {
   * <p>A safe request does nothing except retrieval so it has no side effects on the server side.
  }
    BIDI_STREAMING,
  }
  /**
    }
     * Returns the {@code Class} that this marshaller serializes and deserializes. If inheritance is
     * @param type the type of the method.
  /**
   * used by gRPC core but includes information related to the service method. The type of the
     * @since 1.7.0
     *
  /**
    }
    public Builder<ReqT, RespT> setIdempotent(boolean idempotent) {
     *
    int index = checkNotNull(fullMethodName, "fullMethodName").lastIndexOf('/');
      .omitNullValues()

      this.idempotent = idempotent;
   * @return serialized request message.
     * @since 1.1.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }

  @Nullable
 * Licensed under the Apache License, Version 2.0 (the "License");
  public String toString() {
        .setResponseMarshaller(responseMarshaller);
   * @since 1.1.0
    /**
   * @param fullServiceName the fully qualified service name that is prefixed with the package name
     * {@code builder.setSafe(true).setSafe(false)} will leave {@code isIdempotent() == true}.
   */
   *

      return this;
      return new MethodDescriptor<>(
  }
   */
     *
  /**
      Marshaller<ReqT> requestMarshaller,
  }
  public enum MethodType {
     */
   */

/*
  private final boolean idempotent;
 */
     */
   * Turns this descriptor into a builder, replacing the request and response marshallers.
      Marshaller<RequestT> requestMarshaller,
   * Creates a new {@code MethodDescriptor}.
  }
   * @param response the response message to serialize.
    return toBuilder(requestMarshaller, responseMarshaller);
  @CheckReturnValue

   *
    /**
        .setRequestMarshaller(requestMarshaller)
     * Sets the response marshaller.
    }
     *
    return MoreObjects.toStringHelper(this)
    UNKNOWN;
   * A marshaller that uses a fixed instance of the type it produces.
  private final Marshaller<ReqT> requestMarshaller;
   * The call type of a method.
   * @since 1.33.0
   *
  }
 * Copyright 2014 The gRPC Authors
    return checkNotNull(fullServiceName, "fullServiceName")
   */
    return sampledToLocalTracing;
   *

     */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/5635")

   * @since 1.0.0
  private final boolean sampledToLocalTracing;
   * Convert a request message to an {@link InputStream}.
   * @since 1.1.0
    this.idempotent = idempotent;

     * Sets the method type.
      .add("idempotent", idempotent)
     */
 * used to parse and serialize request and response messages.
      return this;
     * buffering assumptions and should largely treat the same as {@link #BIDI_STREAMING}.
    private Marshaller<RespT> responseMarshaller;
   */


        .setSchemaDescriptor(schemaDescriptor);
      Object schemaDescriptor,
    this.type = Preconditions.checkNotNull(type, "type");
 *
    public Class<T> getMessageClass();
     * @see MethodDescriptor#generateFullMethodName
   *
   * The returned InputStream should be closed by the caller.
    UNARY,
   * @since 1.0.0
 * limitations under the License.
     * server to stream.
  public boolean isSampledToLocalTracing() {
    /**
   * A marshaller that supports retrieving its type parameter {@code T} at runtime.
 * See the License for the specific language governing permissions and
   * Returns the schema descriptor for this method. A schema descriptor is an object that is not
 * You may obtain a copy of the License at
  public Builder<ReqT, RespT> toBuilder() {
    /**
     * @param value to serialize.
 * Description of a remote method used by {@link Channel} to initiate a call.
 *
   *
     */
      return this == UNARY || this == SERVER_STREAMING;
  /**

   *
     */
   * @since 1.1.0
   * Generate the fully qualified method name.  This matches the name
    return fullMethodName;
   * @since 1.7.0
    return safe;
     * @return non-{@code null} base class for all objects produced and consumed by this marshaller
  }
  }
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
  }
     * Given a message, produce an {@link InputStream} for it so that it can be written to the wire.
    return schemaDescriptor;
   */


  }
    /**
  }
     * Builds the method descriptor.
   * @since 1.0.0
    return responseMarshaller;
   * A convenience method for {@code extractFullServiceName(getFullMethodName())}.
     * @since 1.1.0
  /**
      return this;
     *
   */
   *
   * Serialize an outgoing response message.
   * @param requestMarshaller the marshaller used to encode and decode requests

      .add("type", type)
   * The fully qualified name of the method.

     * {@link MethodDescriptor#getSchemaDescriptor()} must coordinate.
  /**
    public T getMessagePrototype();
    this.safe = safe;
     * One request message followed by zero or more response messages.
        .setSafe(safe)
     *
     * @since 1.0.0
    public T parse(InputStream stream);
   * Creates a new builder for a {@link MethodDescriptor}.
     * sampled traces of this method may be kept in memory by tracing libraries.
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/5635")
     * @param stream of bytes for serialized value
        + "/"
    this.schemaDescriptor = schemaDescriptor;
      this.schemaDescriptor = schemaDescriptor;
     *
   * @param fullMethodName the fully qualified name of this method
  }
   * @param methodName the short method name
    this.requestMarshaller = Preconditions.checkNotNull(requestMarshaller, "requestMarshaller");
   *        {@link InternalKnownTransport#ordinal}.
    this.responseMarshaller = Preconditions.checkNotNull(responseMarshaller, "responseMarshaller");
     */
import static com.google.common.base.Preconditions.checkNotNull;
  public RespT parseResponse(InputStream input) {

      return this;
  private final Marshaller<RespT> responseMarshaller;

     *
  /**
     * @return serialized value as stream of bytes.

    if (index == -1) {
    }
    public Builder<ReqT, RespT> setType(MethodType type) {
     * client to stream.
    }
     * is specific to the consumer, so both the code calling this and the code calling
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
  }
     * calling {@code builder.setIdempotent(false).setIdempotent(true)} will leave {@code
     * An instance of the expected message type, typically used as a schema and helper for producing
      .add("responseMarshaller", responseMarshaller)
     * have side effects. If {@code true}, method is also idempotent. Note that implies calling
   * specific, and should be set using {@link #setRawMethodName} by the transport.
   * @since 1.21.0
 *

   *
   */
  }
      }
  /**
import javax.annotation.Nullable;
   * @return parsed response message object.
  public ReqT parseRequest(InputStream input) {
  public boolean isSafe() {
   */
import java.util.concurrent.atomic.AtomicReferenceArray;
   * Creates a new builder for a {@link MethodDescriptor}.
   */
  /**
     * Returns {@code true} for {@code UNARY} and {@code CLIENT_STREAMING}, which do not permit the
      }
   * The call type of the method.
   * @param <T> type of serializable message
    private boolean idempotent;
   * @since 1.1.0
     *
  /**
    /**
  final void setRawMethodName(int transportOrdinal, Object o) {
   * Returns the marshaller for the response type. Allows introspection of the response marshaller.
    int index = checkNotNull(fullMethodName, "fullMethodName").lastIndexOf('/');
     * Sets whether the method is idempotent.  If true, calling this method more than once doesn't
  public interface Marshaller<T> {
  private final String fullMethodName;
    /**
     * not a requirement.
      MethodType type, String fullMethodName,
   * @param type the call type of this method
   * Returns whether this method is safe.
   *
  /**
     * isSafe() == false}.
     * @param schemaDescriptor an object that describes the service structure.  Should be immutable.
          sampledToLocalTracing);
      Marshaller<ResponseT> responseMarshaller) {

   */



    return fullMethodName.substring(index + 1);
  private final MethodType type;
     * Sets the request marshaller.

   * <p>Stub implementations will define implementations of this interface for each of the request
   * A typed abstraction over message serialization and deserialization, a.k.a. marshalling and
   *
      MethodType type,
   * @since 1.0.0
  public InputStream streamResponse(RespT response) {
import java.io.InputStream;
  @CheckReturnValue
   * @since 1.1.0
     *
    public InputStream stream(T value);
          requestMarshaller,
   * @since 1.0.0
    private Object schemaDescriptor;
    return fullMethodName.substring(0, index);
   *
   */
      return this;
  }
     * Zero or more request and response messages arbitrarily interleaved in time.
   * @since 1.1.0
     */
  public Marshaller<ReqT> getRequestMarshaller() {
     * Sets whether RPCs for this method may be sampled into the local tracing store.  If true,
   * {@code io.grpc.protobuf.ProtoMethodDescriptorSupplier}.
 * @since 1.0.0

     * used by gRPC core but includes information related to the methods. The type of the object
   * @return the serialized message as a byte stream.
  /**
   * @since 1.0.0

  private final @Nullable Object schemaDescriptor;
   * sets this value, in order to be consumed by the server reflection service.  See also:
   *
     * have additional side effects. If {@code false}, method is also not safe. Note that implies
 * <p>Can be constructed manually but will often be generated by stub code generators.
     */
  /**
 *
   * Returns the marshaller for the request type. Allows introspection of the request marshaller.
      this.type = type;
   *
  }
          fullMethodName,
      boolean safe,
     */
      this.safe = safe;

      Marshaller<ReqT> requestMarshaller, Marshaller<RespT> responseMarshaller) {
  @Nullable
    if (index == -1) {
    public Builder<ReqT, RespT> setRequestMarshaller(Marshaller<ReqT> requestMarshaller) {
   * Turns this descriptor into a builder.
  }
        .setIdempotent(idempotent)
   *
   * calling {@link #getSchemaDescriptor()} must coordinate.  For example, protobuf generated code
  /**

   * Returns whether this method is idempotent.
   * @since 1.33.0
   * if the input is malformed, but you cannot rely on it for the validity of the input.
      .add("fullMethodName", fullMethodName)
   */
import com.google.common.base.MoreObjects;
        + checkNotNull(methodName, "methodName");
   */
    }
  /**
    }
    return extractBareMethodName(fullMethodName);
    private MethodType type;
  /**
     * (like the equivalent of {@link Void}), so it is a valid return value. {@code null} does
  @Nullable

  @Nullable private final String serviceName;
          idempotent,
   */
    rawMethodNames.lazySet(transportOrdinal, o);
   * @since 1.0.0
      this.responseMarshaller = responseMarshaller;
     */
    public final boolean clientSendsOneMessage() {
     * @since 1.1.0
  public static String extractBareMethodName(String fullMethodName) {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/5635")
    /**

   */
     * Where possible implementations should produce streams that are {@link io.grpc.KnownLength}

     */
     * @since 1.1.0

      return null;
    this.serviceName = extractFullServiceName(fullMethodName);
    return requestMarshaller.parse(input);

   * @param responseMarshaller the marshaller used to encode and decode responses
        this.safe = false;
      .add("requestMarshaller", requestMarshaller)
import com.google.errorprone.annotations.CheckReturnValue;
  }
  public MethodType getType() {
  }
      this.sampledToLocalTracing = value;
    public Builder<ReqT, RespT> setSafe(boolean safe) {

     * Cardinality and temporal relationships are not known. Implementations should not make
     */
   * Returns whether RPCs for this method may be sampled into the local tracing store.


     * other message instances. The {@code null} value may be a special value for the marshaller
  final Object getRawMethodName(int transportOrdinal) {
  public <NewReqT, NewRespT> Builder<NewReqT, NewRespT> toBuilder(
    /**
      Marshaller<RespT> responseMarshaller,
     * @since 1.8.0
    private String fullMethodName;
     * @param responseMarshaller the marshaller to use.
   * and response messages provided by a service.
     * <em>not</em> mean "unsupported" or "unknown".
   * @since 1.0.0
    public Builder<ReqT, RespT> setSchemaDescriptor(@Nullable Object schemaDescriptor) {
   * @param input stream containing response message to parse.
   */
   * @since 1.0.0
  /**
      return null;
   *
   */
    }
  }
   */
    }
   * @since 1.1.0
  }
   * @deprecated use {@link #newBuilder()}.
    return serviceName;
   *
  /**

   * @since 1.1.0
    return requestMarshaller;
   */
  private final AtomicReferenceArray<Object> rawMethodNames = new AtomicReferenceArray<>(2);
   * @param input the serialized message as a byte stream.
   * Safely, but weakly, sets the raw method name for this Method Descriptor.  This should only be

     */
    return new Builder<ReqT, RespT>()
  }
  }
   */
}
     * allowed, this is the base class or interface for all supported classes.
    return responseMarshaller.parse(input);
   *
import javax.annotation.concurrent.Immutable;
   */
  @Nullable
      return this;


     *

  /**

  }
  /**
    return idempotent;
  @Override
  }
     */
   * A builder for a {@link MethodDescriptor}.
 * Unless required by applicable law or agreed to in writing, software
   *
  public String getBareMethodName() {
      this.requestMarshaller = requestMarshaller;
    private boolean sampledToLocalTracing;
  /**
   * called by the transport.  See {@link #getRawMethodName} for more detail.
  }
    private Marshaller<ReqT> requestMarshaller;
  @CheckReturnValue
   * @since 1.0.0
        .setSampledToLocalTracing(sampledToLocalTracing)
package io.grpc;
    public Builder<ReqT, RespT> setFullMethodName(String fullMethodName) {
   * Gets the cached "raw" method name for this Method Descriptor.  The raw name is transport
     * @since 1.1.0
   *
  }
  public static String generateFullMethodName(String fullServiceName, String methodName) {
  }
public final class MethodDescriptor<ReqT, RespT> {
    private boolean safe;
  public InputStream streamRequest(ReqT requestMessage) {
     * @return parsed value
   * Parse a response payload from the given {@link InputStream}.
   */
    public Builder<ReqT, RespT> setResponseMarshaller(Marshaller<RespT> responseMarshaller) {
    private Builder() {}
  /**
  }
   * @return a parsed instance of the message.
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
      if (safe) {
   *
   *
   * input.
     *
   * @since 1.1.0
    /**
    /**
  public static String extractFullServiceName(String fullMethodName) {
    public Builder<ReqT, RespT> setSampledToLocalTracing(boolean value) {
/**
    return newBuilder(null, null);
     * Given an {@link InputStream} parse it into an instance of the declared type so that it can be
        this.idempotent = true;
  private MethodDescriptor(

      return this == UNARY || this == CLIENT_STREAMING;
    }
  public static <ReqT, RespT> Builder<ReqT, RespT> newBuilder(
     *
   * The returned InputStream should be closed by the caller.
     *
  /**
        type, fullMethodName, requestMarshaller, responseMarshaller, null, false, false, false);
        .setFullMethodName(fullMethodName)
     */
          type,
   *
  /**

    /**
          responseMarshaller,
 * <p>Provides the name of the operation to execute as well as {@link Marshaller} instances
  /**
@Immutable
   * @since 1.0.0
   * @param requestMessage to serialize using the request {@link Marshaller}.
     * Returns {@code true} for {@code UNARY} and {@code SERVER_STREAMING}, which do not permit the
    /**
 * you may not use this file except in compliance with the License.
   * Extract the method name out of a fully qualified method name. May return {@code null}

     */
   */
     */
    public MethodDescriptor<ReqT, RespT> build() {

    /**
     * passed to application code.

     *
    return responseMarshaller.stream(response);
   *
  public interface ReflectableMarshaller<T> extends Marshaller<T> {
 */
   */
  /**
    }
     * Zero or more request messages with one response message.
   */
      return this;
    public final boolean serverSendsOneMessage() {
   */

    return requestMarshaller.stream(requestMessage);
    /**
   *
  @CheckReturnValue
     * to improve transport efficiency.
  }
     * Sets whether this method is safe.  If true, calling this method any number of times doesn't
    this.fullMethodName = Preconditions.checkNotNull(fullMethodName, "fullMethodName");
   */
    this.sampledToLocalTracing = sampledToLocalTracing;
    SERVER_STREAMING,
    CLIENT_STREAMING,
     * @param requestMarshaller the marshaller to use.
   */
    return rawMethodNames.get(transportOrdinal);
  @Deprecated
   * unmarshalling.
  public String getFullMethodName() {
      if (!idempotent) {
    return type;
    /**
        .setType(type)

  public static final class Builder<ReqT, RespT> {
   * @return a transport specific representation of the method name.
   * @since 1.0.0
   * @param transportOrdinal the unique ID of the transport, given by
    /**
    /**
          schemaDescriptor,
          safe,
     */
      .toString();
        .setRequestMarshaller(requestMarshaller)
      .add("safe", safe)
  // Not referenced to break the dependency.
  // Must be set to InternalKnownTransport.values().length
  private final boolean safe;
     * @since 1.0.0
     * <p>It is generally expected this would return the same instance each invocation, but it is
 *

      return this;
    @Nullable
   * {@code null} if the input is malformed, but you cannot rely on it for the validity of the
     * Sets the schema descriptor for this builder.  A schema descriptor is an object that is not
     * One request message followed by one response message.
      .add("sampledToLocalTracing", sampledToLocalTracing)
