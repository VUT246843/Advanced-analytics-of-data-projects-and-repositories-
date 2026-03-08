     * Some resource has been exhausted, perhaps a per-user quota, or
   */
  }
import com.google.errorprone.annotations.CheckReturnValue;
     * Unknown error.  An example of where this error may be returned is


     * instead for those errors).
  public Status augmentDescription(String additionalDetail) {

    /**

     * Deadline expired before operation could complete.  For operations
  /** The request does not have valid authentication credentials for the operation. */
      return STATUS_LIST.get(codeValue);
   * @return the trailers or {@code null} if not found.
    }
        byte b = valueBytes[ri];
  }
        .add("description", description)
    /**
  /**
        codeValue += (asciiCodeValue[index++] - '0') * 10;
  }
   */
   *
        .add("cause", cause != null ? getStackTraceAsString(cause) : cause)
 * information: {@code Status.NOT_FOUND.withDescription("Could not find 'important_file.txt'");}
      if (ri != 0) {
  public static final Status PERMISSION_DENIED = Code.PERMISSION_DENIED.toStatus();
   */
     * Unrecoverable data loss or corruption.
  public StatusException asException(@Nullable Metadata trailers) {
import com.google.common.base.Objects;
    /**
   */
        }
   * Hash codes on Statuses are not well defined.
import static java.nio.charset.StandardCharsets.UTF_8;
   * is encoded to such a header, it needs to not use forbidden characters.
      }
 * status may be propagated to blocking stubs as a {@link RuntimeException} or to a listener as an
      Code.FAILED_PRECONDITION.toStatus();
     * reading past end of file.
    public Status parseAsciiString(byte[] serialized) {
    return super.equals(obj);

     * like sequencer check failures, transaction aborts, etc.
    private static boolean isEscapingChar(byte b) {

      for (int i = 0; i < value.length;) {
     * <p>See litmus test above for deciding between FAILED_PRECONDITION,
    return super.hashCode();
   */

     * Operation was attempted past the valid range.  E.g., seeking or
          escapedBytes[wi + 2] = HEX[b & 0xF];
  }
     */
     * Some requested entity (e.g., file or directory) was not found.
  /** Deadline expired before operation could complete. See {@link Code#DEADLINE_EXCEEDED}. */
     * The caller does not have permission to execute the specified
  @Nullable
    public byte[] toAsciiString(String value) {

     *
     * a space can easily look for an OUT_OF_RANGE error to detect when they are done.
  @Nullable
        // fall through
  private final String description;
 * Licensed under the Apache License, Version 2.0 (the "License");
     * (e.g., a malformed file name).
      cause = cause.getCause();

     * operation.

   */
     * non-idempotent operations.
  private static final List<Status> STATUS_LIST = buildStatusList();
    @Override


        return ((StatusRuntimeException) cause).getStatus();
   * However, the cause is not transmitted from server to client.
     * fails because the directory is non-empty, FAILED_PRECONDITION
    /**
    public Status toStatus() {
   * <p>By default, the HTTP spec says that header values must be encoded using a strict subset of
     * ABORTED, and UNAVAILABLE.

    return Collections.unmodifiableList(new ArrayList<>(canonicalizer.values()));
  /** Operation is not implemented or not supported/enabled in this service. */
     *
   */
    return code;
  public enum Code {
   * The operation was aborted, typically due to a concurrency issue like sequencer check failures,
   * Create a derived instance of {@link Status} with the given description.  Leading and trailing
        buf.put(value[i]);
   */
     * a non-directory, etc.
     * if a Status value received from another address space belongs to
  }
  private static final class StatusMessageMarshaller implements TrustedAsciiMarshaller<String> {
    return Code.OK == code;

     */
  public static final Status INTERNAL = Code.INTERNAL.toStatus();
    }
    }
   * exception.
    switch (asciiCodeValue.length) {
  }

    /**
   */
   * @return non-{@code null} status
  /** The service is currently unavailable. See {@link Code#UNAVAILABLE}. */
   * is out of space.
   * reinterpretted back as a string.
   * Return a {@link Status} given a canonical error {@link Code} object.

    INVALID_ARGUMENT(3),
  }
  public static final Status NOT_FOUND = Code.NOT_FOUND.toStatus();
     *
  }
        return ((StatusException) cause).getStatus();
  /** Operation was attempted past the valid range. See {@link Code#OUT_OF_RANGE}. */

   * uses ASCII printable characters by default, and percent encodes (e.g. %0A) all non ASCII bytes.
  public String toString() {

    }
 * optional descriptive message. Instances of {@code Status} are created by starting with the

    return new Status(this.code, description, this.cause);
  }
      if (cause instanceof StatusException) {

  }
 */
     * The request does not have valid authentication credentials for the
        break;
  private static Status fromCodeValueSlow(byte[] asciiCodeValue) {
  /** The operation completed successfully. */
import com.google.common.base.MoreObjects;
    /**

     * something is very broken.
  }
   *
  private Status(Code code, @Nullable String description, @Nullable Throwable cause) {
  }

  public static Status fromCodeValue(int codeValue) {
   * sequence.  After the input header bytes are converted into UTF-8 bytes, the new byte array is
import javax.annotation.Nullable;

 * can be found at
     * The numerical value of the code.
   */
 *
    }
    }
     * Operation is not implemented or not supported/enabled in this service.
     * successful response from a server could have been delayed long
     * errors raised by APIs that do not return enough error information

 * <p>Similarly servers can report a status by throwing {@link StatusRuntimeException}
   * Code#PERMISSION_DENIED}.
    if (status.description == null) {
import io.grpc.Metadata.TrustedAsciiMarshaller;
    } else {
    return description;
      return this;
/*
    private final int value;
    public int value() {
    }
  /**
   * Equality on Statuses is not well defined.  Instead, do comparison based on their Code with
   * <p>When unmarshalling, bytes are passed through unless they match the "%XX" pattern.  If they
     * The operation was aborted, typically due to a concurrency issue
          wi += 3;
    private static String parseAsciiStringSlow(byte[] value) {
     * @param valueBytes the UTF-8 bytes
    }
      for (int i = 0; i < valueBytes.length; i++) {
 * <a href="https://github.com/grpc/grpc/blob/master/doc/statuscodes.md">doc/statuscodes.md</a>
   * Create a derived instance of {@link Status} augmenting the current description with
    return cause;
  public boolean isOk() {
  /**
  public static final Status OK = Code.OK.toStatus();
}
  /** Some entity that we attempted to create (e.g., file or directory) already exists. */
    this.description = description;
    UNAVAILABLE(14),
   * text still being sent.
     */
        return ((StatusRuntimeException) cause).getTrailers();
   * prepended.
  }
      }
     * an error-space that is not known in this address space.  Also
  private static Status fromCodeValue(byte[] asciiCodeValue) {
  /**
   * Same as {@link #asException()} but includes the provided trailers in the returned exception.
   * @see #equals

   * transaction aborts, etc. See {@link Code#ABORTED}.
   */
  public Status withCause(Throwable cause) {
      this.value = value;
    private static final byte[] HEX =
     * <p>Unlike INVALID_ARGUMENT, this error indicates a problem that may
  /**
    /**
  public static final Status DATA_LOSS = Code.DATA_LOSS.toStatus();
   * a numerical value that does not collide with any previously used value.
    @SuppressWarnings("ImmutableEnumChecker") // we make sure the byte[] can't be modified
     * offset that is not in the range [0,2^32-1], but it will generate

  }

      }
    this.code = checkNotNull(code, "code");
  /**
  private final Code code;
    @Override
    return UNKNOWN.withDescription("Unknown code " + new String(asciiCodeValue, US_ASCII));
        if (codeValue < STATUS_LIST.size()) {
 * Unless required by applicable law or agreed to in writing, software
        if (b < ' ' || b >= '~' || (b == '%' && i + 2 < value.length)) {
   * to recover this {@link Status} instance when the returned exception is in the causal chain.

      }
   * whitespace may be removed; this may change in the future.
    /**
  /**
  public Code getCode() {
     * even if the operation has completed successfully.  For example, a
     * Operation was rejected because the system is not in a state
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
     * <p>There is a fair bit of overlap between FAILED_PRECONDITION and OUT_OF_RANGE.
      new StatusMessageMarshaller();
    return code.toStatus();
    return new StatusException(this);
    UNIMPLEMENTED(12),
     *
  /**
     * system will generate INVALID_ARGUMENT if asked to read at an
    if (codeValue < 0 || codeValue >= STATUS_LIST.size()) {
  /** The operation was cancelled (typically by the caller). */
     * between FAILED_PRECONDITION, ABORTED, and UNAVAILABLE:
        .add("code", code.name())
      return this;
        byte b = value[i];
     */
    } else {
      byte[] escapedBytes = new byte[ri + (valueBytes.length - ri) * 3];
  /** Internal errors. See {@link Code#INTERNAL}. */
   * Key to bind status message to trailing metadata.
   * ASCII (See RFC 7230 section 3.2.6).  HTTP/2 HPACK allows use of arbitrary binary headers, but
            i += 3;
   * additional detail.  Leading and trailing whitespace may be removed; this may change in the
  }
   * {@link #getCode}.  The description and cause of the Status are unlikely to be stable, and
     * The service is currently unavailable.  This is a most likely a
          escapedBytes[wi] = '%';
   * The caller does not have permission to execute the specified operation. See {@link
  public StatusRuntimeException asRuntimeException() {
        return ((StatusException) cause).getTrailers();
    if (Objects.equal(this.description, description)) {
      } else if (cause instanceof StatusRuntimeException) {
        }
        escapedBytes[wi++] = b;
      return status.code + ": " + status.description;
    int codeValue = 0;

   */
import java.util.Collections;
 * You may obtain a copy of the License at
  public static final Status UNKNOWN = Code.UNKNOWN.toStatus();
     * should be returned since the client should not retry unless
   * Create a derived instance of {@link Status} with the given cause.
 */

          return STATUS_LIST.get(codeValue);
  /**
        // If there are only non escaping characters, skip the slow path.

     * required for the operation's execution.  For example, directory
  public static final Status UNAUTHENTICATED = Code.UNAUTHENTICATED.toStatus();
  public StatusException asException() {
     */
    if (additionalDetail == null) {
    }
 * template for the appropriate {@link Status.Code} and supplementing it with additional
     */
   * Some resource has been exhausted, perhaps a per-user quota, or perhaps the entire file system
     */
  /**
import static java.nio.charset.StandardCharsets.US_ASCII;
  public static final Status UNAVAILABLE = Code.UNAVAILABLE.toStatus();
   */
 *
        if (isEscapingChar(b)) {
    UNKNOWN(2),
    /**
    }
     * Some entity that we attempted to create (e.g., file or directory) already exists.
 * or by passing the status to a callback.
    @SuppressWarnings("deprecation") // Use fast but deprecated String ctor
     * caused by exhausting some resource (use RESOURCE_EXHAUSTED
    /**
  private static final class StatusCodeMarshaller implements TrustedAsciiMarshaller<Status> {
      }
   * Extract an error {@link Status} from the causal chain of a {@link Throwable}.
  /**
    CANCELLED(1),
   */
  public static final Status FAILED_PRECONDITION =
   * to recover this {@link Status} instance when the returned exception is in the causal chain.
    /**
  public int hashCode() {

 *
      Status replaced = canonicalizer.put(code.value(), new Status(code));
     * used if the caller cannot be identified (use UNAUTHENTICATED

    DEADLINE_EXCEEDED(4),
    return new StatusException(this, trailers);
    PERMISSION_DENIED(7),
  private static final TrustedAsciiMarshaller<String> STATUS_MESSAGE_MARSHALLER =
   * future.
     * a backoff. Note that it is not always safe to retry
      return status.code.toString();
            buf.put((byte)Integer.parseInt(new String(value, i + 1, 2, US_ASCII), 16));
   * Note that the cause is not transmitted from server to client.
  public static final Status OUT_OF_RANGE = Code.OUT_OF_RANGE.toStatus();
  /**
      if (cause instanceof StatusException) {
  public static final Status UNIMPLEMENTED = Code.UNIMPLEMENTED.toStatus();
  /**
     * transient condition and may be corrected by retrying with
     */
import javax.annotation.concurrent.Immutable;
        throw new IllegalStateException("Code value duplication between "
      return new Status(this.code, additionalDetail, this.cause);
     */
          break;
  public String getDescription() {
    return new Status(this.code, this.description, cause);
  /**
     * (c) Use FAILED_PRECONDITION if the client should not retry until
   * This leads to normal text being mostly readable (especially useful for debugging), and special

  }
     */
   * do match, the unmarshaller attempts to convert them back into their original UTF-8 byte
      case 1:
    /**
import java.util.TreeMap;
  public static Metadata trailersFromThrowable(Throwable t) {
    /**
   */
 *
   */
    } else if (this.description == null) {

 * limitations under the License.



  }
      } else if (cause instanceof StatusRuntimeException) {
   * Convert this {@link Status} to a {@link RuntimeException}. Use {@link #fromThrowable}
  }
  }
     *
    /**
 *
package io.grpc;
  /**
   */
    /**
   */
          escapedBytes[wi + 1] = HEX[(b >> 4) & 0xF];
    while (cause != null) {
   */
  /**
      return fromCodeValue(serialized);
   * we do not use them for interoperating with existing HTTP/1.1 code.  Since the grpc-message
      // copy over the good bytes
     */
    }
 *
        // Manually implement URL encoding, per the gRPC spec.
    ALREADY_EXISTS(6),
     * may be converted to this error.

  /**
  /** Unknown error. See {@link Code#UNKNOWN}. */
    }
  public Status withDescription(String description) {
  static String formatThrowableMessage(Status status) {
   *
    public byte[] toAsciiString(Status status) {
      return new String(buf.array(), 0, buf.position(), UTF_8);
      }
  /**
     * system has been broken.  If you see one of these errors,
  @SuppressWarnings("fallthrough")

    private static byte[] toAsciiStringSlow(byte[] valueBytes, int ri) {
    OK(0),
    return new StatusRuntimeException(this);
    }
      return value;
    TreeMap<Integer, Status> canonicalizer = new TreeMap<>();

   */
  }
            + replaced.getCode().name() + " & " + code.name());
  // A pseudo-enum of Status instances mapped 1:1 with values in Code. This simplifies construction
        byte b = valueBytes[i];
     */
     */
  /**
     */
     * Internal errors.  Means some invariants expected by underlying
     * the system state has been explicitly fixed.  E.g., if an "rmdir"



import java.util.ArrayList;

  /**
     * The operation completed successfully.
     * <p>See litmus test above for deciding between FAILED_PRECONDITION,
      = Metadata.Key.of("grpc-status", false /* not pseudo */, new StatusCodeMarshaller());
     */
import static com.google.common.base.Throwables.getStackTraceAsString;
@CheckReturnValue
  @Override
     * <p>A litmus test that may help a service implementor in deciding
      return valueBytes;
   */
     * (a) Use UNAVAILABLE if the client can retry just the failing call.
    /**

   * through.  When percent encoding, the byte is converted into hexadecimal notation with a '%'
  // Create the canonical list of Status instances indexed by their code values.
   * Extract an error trailers from the causal chain of a {@link Throwable}.
        codeValue += asciiCodeValue[index] - '0';
          continue;
          return parseAsciiStringSlow(value);

        }
   * status messages by default, which makes sending arbitrary strings difficult.  This marshaller
 *     http://www.apache.org/licenses/LICENSE-2.0
  static final Metadata.Key<String> MESSAGE_KEY =
  public static final Status ALREADY_EXISTS = Code.ALREADY_EXISTS.toStatus();
     * The operation was cancelled (typically by the caller).
 * <p>Extended descriptions, including a list of codes that should not be generated by the library,
     * from FAILED_PRECONDITION.  INVALID_ARGUMENT indicates arguments
     * enough for the deadline to expire.
     * they have first fixed up the directory by deleting files from it.
   *
        .toString();
    Throwable cause = checkNotNull(t, "t");
    } else {
   */
  }
  @Override
   * additional fields may be added to Status in the future.
@Immutable
    }
        }
   * The underlying cause of an error.
    FAILED_PRECONDITION(9),
      Metadata.Key.of("grpc-message", false /* not pseudo */, STATUS_MESSAGE_MARSHALLER);
  /**
    }
    @Override
     * to be deleted may be non-empty, an rmdir operation is applied to


     */
 *
  @Nullable
import java.util.List;
  }
     * ABORTED, and UNAVAILABLE.
    @Override
        }
   */

    DATA_LOSS(15),
      return valueAscii;
    while (cause != null) {
    RESOURCE_EXHAUSTED(8),
     * (b) Use ABORTED if the client should retry at a higher-level
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return UNKNOWN.withCause(t);
  private final Throwable cause;
   * Is this status OK, i.e., not an error.
        System.arraycopy(valueBytes, 0, escapedBytes, 0, ri);

     * that change the state of the system, this error may be returned
    return new StatusRuntimeException(this, trailers);
     *
        }
   */
    public String parseAsciiString(byte[] value) {
   *
   * Same as {@link #asRuntimeException()} but includes the provided trailers in the returned
   * A description of this status for human consumption.
      return new Status(this.code, this.description + "\n" + additionalDetail, this.cause);
  public static Status fromCode(Code code) {
   *

      ByteBuffer buf = ByteBuffer.allocate(value.length);
     * OUT_OF_RANGE if asked to read from an offset past the current
     * Returns a {@link Status} object corresponding to this status code.
   * Return a {@link Status} given a canonical error {@link Code} value.
  static final Metadata.Key<Status> CODE_KEY
    this.cause = cause;
  public static Status fromThrowable(Throwable t) {
        if (asciiCodeValue[index] < '0' || asciiCodeValue[index] > '9') {
    return MoreObjects.toStringHelper(this)
      return b < ' ' || b >= '~' || b == '%';
        i += 1;
   * The set of canonical status codes. If new codes are added over time they must choose
      case 2:
    }
   * Marshals status messages for ({@link #MESSAGE_KEY}.  gRPC does not use binary coding of
          } catch (NumberFormatException e) {
      int wi = ri;
public final class Status {
 * See the License for the specific language governing permissions and
      }
    /**
   * Key to bind status code to trailing metadata.
  private Status(Code code) {
  public Throwable getCause() {
  /**

    /**
    NOT_FOUND(5),
  }
      return Arrays.copyOf(escapedBytes, wi);
import static com.google.common.base.Preconditions.checkNotNull;
     * that are problematic regardless of the state of the system
    this(code, null, null);
     * operation.  PERMISSION_DENIED must not be used for rejections
    /**
  public static final Status ABORTED = Code.ABORTED.toStatus();
        if (asciiCodeValue[index] < '0' || asciiCodeValue[index] > '9') {
      if (replaced != null) {
  /**
    int index = 0;
   * If no status can be found, a status is created with {@link Code#UNKNOWN} as its code and
  public static final Status RESOURCE_EXHAUSTED = Code.RESOURCE_EXHAUSTED.toStatus();
import java.nio.ByteBuffer;
   * Convert this {@link Status} to an {@link Exception}. Use {@link #fromThrowable}
  public boolean equals(Object obj) {
        if (value[i] == '%' && i + 2 < value.length) {
     */

     * Percent encode bytes to make them ASCII.
    if (asciiCodeValue.length == 1 && asciiCodeValue[0] == '0') {
   * <p>This marshaller works by converting the passed in string into UTF-8, checking to see if
      return this;
      for (; ri < valueBytes.length; ri++) {
     * perhaps the entire file system is out of space.
      }
    private byte[] valueAscii() {
 * Defines the status of an operation by providing a standard {@link Code} in conjunction with an

    INTERNAL(13),
  }
     * so that callers who are iterating through
 * <p>For clients, every remote call will return a status on completion. In the case of errors this
    /**
    }
/**
  public static final Status CANCELLED = Code.CANCELLED.toStatus();
  /** Unrecoverable data loss or corruption. */
      byte[] valueBytes = value.getBytes(UTF_8);
          return toAsciiStringSlow(valueBytes, i);

        }
import java.util.Arrays;
   * The canonical status code.
     * We recommend using OUT_OF_RANGE (the more specific error) when it applies
      for (int i = 0; i < value.length; i++) {

  private static List<Status> buildStatusList() {
      return Status.OK;
 * Copyright 2014 The gRPC Authors
        break;
    ABORTED(10),
   * execution. See {@link Code#FAILED_PRECONDITION}.
     * (e.g., restarting a read-modify-write sequence).
    UNAUTHENTICATED(16);

      return new String(value, 0);
      return status.getCode().valueAscii();
     * be fixed if the system state changes. For example, a 32-bit file
      this.valueAscii = Integer.toString(value).getBytes(US_ASCII);
  public static final Status DEADLINE_EXCEEDED = Code.DEADLINE_EXCEEDED.toStatus();
  /**
  }
            // ignore, fall through, just push the bytes.
 * explicit parameter.

   * each individual byte is an allowable byte, and then either percent encoding or passing it
     */
   */
    private Code(int value) {

     * file size.
  // patterns for derived instances of Status.
      return STATUS_LIST.get(value);
      default:
    // Couldn't find a cause with a Status
    }

            continue;

  public StatusRuntimeException asRuntimeException(@Nullable Metadata trailers) {
 * <p>Utility functions are provided to convert a status to an exception and to extract them


     */
  /** Some requested entity (e.g., file or directory) was not found. */
  }
          try {
    Throwable cause = checkNotNull(t, "t");
    }
          }
  /** Client specified an invalid argument. See {@link Code#INVALID_ARGUMENT}. */
    OUT_OF_RANGE(11),
  public static final Status INVALID_ARGUMENT = Code.INVALID_ARGUMENT.toStatus();
  /** A string representation of the status useful for debugging. */
    if (Objects.equal(this.cause, cause)) {
    }
     * instead for those errors).  PERMISSION_DENIED must not be
  /**
   * {@code t} as its cause.
    private final byte[] valueAscii;
     * Client specified an invalid argument.  Note that this differs
      return UNKNOWN.withDescription("Unknown code " + codeValue);
   * Operation was rejected because the system is not in a state required for the operation's
        if (isEscapingChar(b)) {
  }
      cause = cause.getCause();
    }
        {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    return null;
     * @param ri The reader index, pointed at the first byte that needs escaping.
  @Override
          break;
 * back out.
    return fromCodeValueSlow(asciiCodeValue);

    for (Code code : Code.values()) {
     */
