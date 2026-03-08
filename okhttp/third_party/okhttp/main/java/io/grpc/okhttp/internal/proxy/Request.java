}
 * Forked from OkHttp 2.7.0 com.squareup.okhttp.Request
    public Builder header(String name, String value) {
    this.headers = builder.headers.build();
    private Headers.Builder headers;

/**
     * already has any headers with that name, they are all replaced.
 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
  public Headers headers() {
      if (url == null) throw new IllegalStateException("url == null");


    }
    }

  }
    public Builder() {
  private final HttpUrl url;
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 */
      return this;
    return "Request{"
    }
 * An HTTP ProxyRequest. Instances of this class are immutable.
 * See the License for the specific language governing permissions and

 * Unless required by applicable law or agreed to in writing, software
/*
  private final Headers headers;
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.url = builder.url;
    return new Builder();
        '}';
    public Builder url(HttpUrl url) {

import io.grpc.okhttp.internal.Headers;
public final class Request {
        + "url=" + url +
     */
 *
 * Copyright (C) 2013 Square, Inc.
      return new Request(this);
     this.headers = new Headers.Builder();
/*
 * Licensed under the Apache License, Version 2.0 (the "License");
    public Request build() {
  }
  }

     * Sets the header named {@code name} to {@code value}. If this request
  public Builder newBuilder() {

    private HttpUrl url;
      headers.set(name, value);
package io.grpc.okhttp.internal.proxy;
    return url;
      return this;
  public static class Builder {
    }
    /**
  }
  private Request(Builder builder) {
    return headers;
      if (url == null) throw new IllegalArgumentException("url == null");
 * You may obtain a copy of the License at
  }


  public HttpUrl httpUrl() {
      this.url = url;
 * limitations under the License.
  }

  @Override public String toString() {

 */

 */
