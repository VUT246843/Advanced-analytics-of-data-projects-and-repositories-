     */
      RequestInfo requestInfo, Executor appExecutor, CallCredentials.MetadataApplier applier);
   * @param appExecutor The application thread-pool. It is provided to the implementation in case it
  }
    /**
 * pass that reference to gRPC for usage. However, code may not call or implement the {@code

  /**
   * stream is about to be created on a transport. Implementations should not block in this
   *        method returns.
 *

  public void thisUsesUnstableApi() {
   * implementation may give the {@code appExecutor} an asynchronous task which will eventually call
 * See the License for the specific language governing permissions and
/**
  public abstract void applyRequestMetadata(
    /**
 * you may not use this file except in compliance with the License.
     * headers.
     */
}

   * @param requestInfo request-related information
 * response = stub.withCallCredentials(creds).bar(request);
     * Called when headers are successfully generated. They will be merged into the original
 *
   * method. If metadata is not immediately available, e.g., needs to be fetched from network, the
   * <p>It is called for each individual RPC, within the {@link Context} of the call, before the
   * propagate it to the request metadata.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2016 The gRPC Authors
   * a no-op implementation. This method is marked deprecated to allow extenders time to remove the
 * <p>This is used by {@link CallOptions#withCallCredentials} and {@code withCallCredentials()} on
 */
    /**
 * Unless required by applicable law or agreed to in writing, software
 * </pre>
     * Returns the authority string used to authenticate the server for this call.
  }
    /**
    public abstract void apply(Metadata headers);
  /**

   * the {@code applier}. The RPC proceeds only after the {@code applier} is called.
   * method before it is removed here.
   * With this class now being stable this method moves from an abstract one to a normal one with

     * The call options used to call this RPC.
  }
     */
 * limitations under the License.
 * Carries credential data that will be propagated to the server via request metadata for each RPC.
    public abstract void fail(Status status);
     * The method descriptor of this RPC.
     * The security level on the transport.
    /**
   *
   *        needs to perform blocking operations.

    /**
   *
 * CallCredentials} itself if it wishes to only use stable APIs.
 *
    public abstract MethodDescriptor<?, ?> getMethodDescriptor();
   */
 *
public abstract class CallCredentials {
    /**
   * Pass the credential data to the given {@link CallCredentials.MetadataApplier}, which will
    public abstract String getAuthority();
     * Called when there has been an error when preparing the headers. This will fail the RPC.
 * the generated stub, for example:
   * <p>Exactly one of its methods must be called to make the RPC proceed.
    public abstract SecurityLevel getSecurityLevel();
 *
   * The request-related information passed to {@code CallCredentials.applyRequestMetadata()}.
 */
  public abstract static class MetadataApplier {

   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
     */
      throw new UnsupportedOperationException("Not implemented");
 * <p>The contents and nature of this class (and whether it remains an abstract class) is
     */
  public abstract static class RequestInfo {
  /**
import java.util.concurrent.Executor;
     * Returns the transport attributes.
   * @param applier The outlet of the produced headers. It can be called either before or after this
    public abstract Attributes getTransportAttrs();
    }
  @Deprecated
  /**

 * You may obtain a copy of the License at
 * <pre>
 * distributed under the License is distributed on an "AS IS" BASIS,

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1914")
    @Grpc.TransportAttr

     */
 * experimental, in that it can change. However, we are guaranteeing stability for the
   */
   *
   */

 * <em>name</em>. That is, we are guaranteeing stability for code to be returned a reference and
 * FooGrpc.FooStub stub = FooGrpc.newStub(channel);
     */
package io.grpc;
/*
   * The outlet of the produced headers. Not thread-safe.
    public CallOptions getCallOptions() {

