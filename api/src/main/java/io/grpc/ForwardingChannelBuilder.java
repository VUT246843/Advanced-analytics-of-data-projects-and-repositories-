    delegate().maxTraceEvents(maxTraceEvents);
 * A {@link ManagedChannelBuilder} that delegates all its builder methods to another builder by
    return thisT();

  @Override
  }
import java.util.concurrent.Executor;

    return thisT();
package io.grpc;

  @Override
  public T keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {
  @Override
  }
import java.util.List;
    return thisT();
    return thisT;
  @Deprecated
  }
    delegate().perRpcBufferLimit(bytes);
  public T useTransportSecurity() {
    delegate().setBinaryLog(binaryLog);
   * {@code @SuppressWarnings("deprecation")} annotation. Such annotation would suppress all
  @Override
  @Override
   */
  }
    return thisT();
  public T intercept(ClientInterceptor... interceptors) {
  public T keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
    delegate().maxInboundMetadataSize(max);
  @Override
 * return types to be {@link ForwardingChannelBuilder} instead of {@link ManagedChannelBuilder}.
 * <p>This class mistakenly used {@code <T extends ForwardingChannelBuilder<T>>} which causes
    delegate().maxInboundMessageSize(max);
  /**

 * you may not use this file except in compliance with the License.
 * @param <T> The type of the subclass extending this abstract class.
  @Deprecated
    return thisT();
 *
public abstract class ForwardingChannelBuilder<T extends ForwardingChannelBuilder<T>>
  }
    return thisT();
  }
    return thisT();

  public T executor(Executor executor) {

  }
  @Override
  }
    @SuppressWarnings("unchecked")

  public T intercept(List<ClientInterceptor> interceptors) {
  public T compressorRegistry(CompressorRegistry registry) {
  public T directExecutor() {

  }
  }

 * This pollutes the ABI of its subclasses with undesired method signatures.
import java.util.concurrent.TimeUnit;
  }
  }
  private T thisT() {

    delegate().idleTimeout(value, unit);
  public T enableRetry() {

    return thisT();
 * default.

    delegate().retryBufferSize(bytes);
    delegate().keepAliveTimeout(keepAliveTimeout, timeUnit);

  public T decompressorRegistry(DecompressorRegistry registry) {
  }
 *
  }
    delegate().decompressorRegistry(registry);
    delegate().enableRetry();
  public T disableServiceConfigLookUp() {
   */
    return thisT();
  /**
    delegate().proxyDetector(proxyDetector);
 * distributed under the License is distributed on an "AS IS" BASIS,

    return thisT();
  @Override
   * @deprecated As of 1.60.0, use {@link ForwardingChannelBuilder2} instead.
   *
    delegate().nameResolverFactory(resolverFactory);
 */
  @Override
    delegate().useTransportSecurity();
  @Override
  @Override
  }
   * The default constructor.
  }
  }
  public T keepAliveWithoutCalls(boolean enable) {
 * {@link ForwardingChannelBuilder2} generates correct return types; use it instead.
  }
  @Override
    delegate().keepAliveTime(keepAliveTime, timeUnit);
    return thisT();
  @Override
   * Therefore, the {@code @Deprecated} annotation is added to this method, and not to the class.
  public T maxRetryAttempts(int maxRetryAttempts) {
 *
  protected ForwardingChannelBuilder() {
 * Unless required by applicable law or agreed to in writing, software
  public T disableRetry() {
    return thisT();
 *
  }
   * <p>NOTE: this method is marked deprecated instead the class itself, so that classes extending
  @Override
    delegate().userAgent(userAgent);
import javax.annotation.Nullable;
  public T maxTraceEvents(int maxTraceEvents) {


  }
   * deprecation warnings in all methods, inadvertently hiding any real deprecation warnings needing
 *
    delegate().defaultLoadBalancingPolicy(policy);
    return thisT();

  }


/*
  }
}
 *
 * @since 1.7.0
    delegate().maxRetryAttempts(maxRetryAttempts);
    return thisT();

  @Override
    delegate().keepAliveWithoutCalls(enable);

    return thisT();
import java.util.Map;
  }

  public T nameResolverFactory(NameResolver.Factory resolverFactory) {
  }
    return thisT();
    delegate().directExecutor();
  @Override
    T thisT = (T) this;
   * Returns the delegated {@code ManagedChannelBuilder}.
    delegate().usePlaintext();
  @Override
  @Override

  public T maxInboundMetadataSize(int max) {
  }
    delegate().defaultServiceConfig(serviceConfig);
 * Copyright 2017 The gRPC Authors
   * {@link ForwardingChannelBuilder2} won't need class-level
  /**
    return thisT();
 * limitations under the License.
    return thisT();
    delegate().executor(executor);
  protected abstract ManagedChannelBuilder<?> delegate();
    delegate().overrideAuthority(authority);
  public T maxHedgedAttempts(int maxHedgedAttempts) {
  }
  }
   *
  @Override

  @Override
  @Override


  }
    return thisT();
  @Override
  public T idleTimeout(long value, TimeUnit unit) {
  public T userAgent(String userAgent) {
  }
    return thisT();
    delegate().maxHedgedAttempts(maxHedgedAttempts);

    return thisT();
    delegate().offloadExecutor(executor);
    return thisT();
    delegate().intercept(interceptors);
  public T overrideAuthority(String authority) {
  @Override
  public T setBinaryLog(BinaryLog binaryLog) {
    extends ForwardingChannelBuilder2<T> {
  public T defaultLoadBalancingPolicy(String policy) {
  public T defaultServiceConfig(@Nullable Map<String, ?> serviceConfig) {
  }
  @Override
   * to be addressed. However, each child class is expected to implement {@code delegate()}.

  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
    delegate().disableServiceConfigLookUp();

 */
 * You may obtain a copy of the License at

   * Returns the correctly typed version of the builder.
 * <p>DEPRECATED: Use {@link ForwardingChannelBuilder2} instead!
  }
    return thisT();
    return thisT();
  @Override
   */
  public T retryBufferSize(long bytes) {
  public T maxInboundMessageSize(int max) {
    return thisT();
  @Override
  public T offloadExecutor(Executor executor) {
  public T perRpcBufferLimit(long bytes) {
    delegate().intercept(interceptors);
    delegate().compressorRegistry(registry);
    return thisT();

 * See the License for the specific language governing permissions and
/**
  @Override
  public T usePlaintext() {
    delegate().disableRetry();
  public T proxyDetector(ProxyDetector proxyDetector) {

  @Override
    return thisT();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
    return thisT();
    return thisT();
  @Override
  @Override

  }



    return thisT();
