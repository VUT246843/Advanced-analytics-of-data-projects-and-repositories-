

  REFUSED_STREAM(7, 3, -1),
package io.grpc.okhttp.internal.framed;
 * Forked from OkHttp 2.5.0
  private ErrorCode(int httpCode, int spdyRstCode, int spdyGoAwayCode) {
  /** A subtype of PROTOCOL_ERROR used by SPDY. */

  NO_ERROR(0, -1, 0),


  INADEQUATE_SECURITY(12, -1, -1),
 * Licensed under the Apache License, Version 2.0 (the "License");
  INVALID_STREAM(1, 2, -1),

 * See the License for the specific language governing permissions and
  CANCEL(8, 5, -1),
 *
 * Unless required by applicable law or agreed to in writing, software
  INVALID_CREDENTIALS(-1, 10, -1);
  INTERNAL_ERROR(2, 6, 2),
    for (ErrorCode errorCode : ErrorCode.values()) {

  FLOW_CONTROL_ERROR(3, 7, -1),
      if (errorCode.spdyRstCode == code) return errorCode;
  STREAM_IN_USE(1, 8, -1),
  PROTOCOL_ERROR(1, 1, 1),

  /** A subtype of PROTOCOL_ERROR used by SPDY. */


  public final int httpCode;
  HTTP_1_1_REQUIRED(13, -1, -1),
  /** A subtype of PROTOCOL_ERROR used by SPDY. */
  UNSUPPORTED_VERSION(1, 4, -1),

public enum ErrorCode {

    }

  STREAM_ALREADY_CLOSED(1, 9, -1),
  public final int spdyRstCode;
 * Copyright (C) 2013 Square, Inc.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.spdyGoAwayCode = spdyGoAwayCode;
  STREAM_CLOSED(5, -1, -1),
 */
    return null;
    return null;
  public static ErrorCode fromHttp2(int code) {
  ENHANCE_YOUR_CALM(11, -1, -1),
  }
  COMPRESSION_ERROR(9, -1, -1),
    this.spdyRstCode = spdyRstCode;



    }
  CONNECT_ERROR(10, -1, -1),
    this.httpCode = httpCode;
    return null;

 * limitations under the License.


  /** A subtype of PROTOCOL_ERROR used by SPDY. */
  }
      if (errorCode.httpCode == code) return errorCode;
  /** Not an error! For SPDY stream resets, prefer null over NO_ERROR. */
 * distributed under the License is distributed on an "AS IS" BASIS,

 * You may obtain a copy of the License at
/*
  }
  public final int spdyGoAwayCode;
  public static ErrorCode fromSpdy3Rst(int code) {
 *
/*
 *      http://www.apache.org/licenses/LICENSE-2.0
  }
// http://tools.ietf.org/html/draft-ietf-httpbis-http2-17#section-7
  public static ErrorCode fromSpdyGoAway(int code) {

 */


 * you may not use this file except in compliance with the License.
 *
    }
  FRAME_TOO_LARGE(6, 11, -1),
}
    for (ErrorCode errorCode : ErrorCode.values()) {

      if (errorCode.spdyGoAwayCode == code) return errorCode;
    for (ErrorCode errorCode : ErrorCode.values()) {
