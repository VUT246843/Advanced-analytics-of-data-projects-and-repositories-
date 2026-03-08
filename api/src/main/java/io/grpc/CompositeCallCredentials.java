    @Override
import com.google.common.base.Preconditions;
      this.requestInfo = requestInfo;

    public void fail(Status status) {
  private final class WrappingMetadataApplier extends MetadataApplier {
  public void applyRequestMetadata(
        RequestInfo requestInfo, Executor appExecutor, MetadataApplier delegate, Context context) {
    this.credentials2 = Preconditions.checkNotNull(creds2, "creds2");
  }
    private final RequestInfo requestInfo;
package io.grpc;

    public CombiningMetadataApplier(MetadataApplier delegate, Metadata firstHeaders) {
    private final MetadataApplier delegate;
      this.firstHeaders = firstHeaders;
    }
 *

    private final Metadata firstHeaders;
  public CompositeCallCredentials(CallCredentials creds1, CallCredentials creds2) {
    public void apply(Metadata headers) {
    }
  private final CallCredentials credentials2;

}
      RequestInfo requestInfo, Executor appExecutor, MetadataApplier applier) {
      } finally {
 *
public final class CompositeCallCredentials extends CallCredentials {
    this.credentials1 = Preconditions.checkNotNull(creds1, "creds1");
            requestInfo, appExecutor, new CombiningMetadataApplier(delegate, headers));
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    @Override
    @Override
    private final Context context;
 * you may not use this file except in compliance with the License.

 * Copyright 2020 The gRPC Authors
  }
  private static final class CombiningMetadataApplier extends MetadataApplier {
    }
      delegate.apply(combined);
      Preconditions.checkNotNull(headers, "headers");

      combined.merge(firstHeaders);
 * second will not be used. Both must succeed to allow the RPC.
      try {
 *
    }
    @Override
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1914")
        credentials2.applyRequestMetadata(
    public void fail(Status status) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      delegate.fail(status);
 */
  @Override
 * Uses multiple {@code CallCredentials} as if they were one. If the first credential fails, the
 *     http://www.apache.org/licenses/LICENSE-2.0
      this.delegate = delegate;
      combined.merge(headers);
      this.context = Preconditions.checkNotNull(context, "context");

  private final CallCredentials credentials1;
      Metadata combined = new Metadata();
      this.delegate = Preconditions.checkNotNull(delegate, "delegate");

      }
 */
 * Unless required by applicable law or agreed to in writing, software
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
  }
        new WrappingMetadataApplier(requestInfo, appExecutor, applier, Context.current()));
/**
    public void apply(Metadata headers) {
import java.util.concurrent.Executor;

      Preconditions.checkNotNull(headers, "headers");

    private final MetadataApplier delegate;
 * See the License for the specific language governing permissions and
      Context previous = context.attach();
    }
      this.appExecutor = appExecutor;
        context.detach(previous);

      delegate.fail(status);
    private final Executor appExecutor;
/*

    credentials1.applyRequestMetadata(requestInfo, appExecutor,
    public WrappingMetadataApplier(
 * You may obtain a copy of the License at
