  public T disableServiceConfigLookUp() {
  @Override
  }
  public T intercept(List<ClientInterceptor> interceptors) {
    delegate().retryBufferSize(bytes);
  public T keepAliveWithoutCalls(boolean enable) {
  @Override

    return thisT();
    delegate().keepAliveWithoutCalls(enable);
    delegate().addMetricSink(metricSink);

    delegate().disableServiceConfigLookUp();

    delegate().enableRetry();
  }
    return thisT();
    delegate().keepAliveTimeout(keepAliveTimeout, timeUnit);
    delegate().maxTraceEvents(maxTraceEvents);
  }
  }

  protected T interceptWithTarget(InterceptorFactory factory) {
  }

  @Override
  }

    return thisT();
  }
  public T perRpcBufferLimit(long bytes) {
  }

   */
  @Override
  public static ManagedChannelBuilder<?> forTarget(String target) {
}
  @Override
  @Override
  public T maxHedgedAttempts(int maxHedgedAttempts) {
  }
    return thisT();

  }
    delegate().idleTimeout(value, unit);
    delegate().directExecutor();
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  public T disableRetry() {
    return thisT();
    return thisT();

   * Returns the {@link ManagedChannel} built by the delegate by default. Overriding method can

    return thisT();
    delegate().disableRetry();


/*

    return thisT();

  @Deprecated
 * Unless required by applicable law or agreed to in writing, software
  @Override

  @DoNotCall("Unsupported")
    delegate().defaultServiceConfig(serviceConfig);
  public T offloadExecutor(Executor executor) {
import javax.annotation.Nullable;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
  }
  /**
  @Override
 *
  public T directExecutor() {
    return thisT();
    return thisT();
    delegate().setNameResolverArg(key, value);
    return thisT();
    return thisT();
    delegate().intercept(interceptors);
    delegate().nameResolverFactory(resolverFactory);
 * You may obtain a copy of the License at

  public T overrideAuthority(String authority) {
  public T retryBufferSize(long bytes) {

  @Override
  }
    delegate().perRpcBufferLimit(bytes);
  /**
    return delegate().build();
  }
  /**
  }
  }
    delegate().intercept(interceptors);
 * limitations under the License.
   */
    return thisT();
  @Override
  }
    delegate().useTransportSecurity();
  }
   */
  @Override
 * @since 1.59.0

  }
  public T maxRetryAttempts(int maxRetryAttempts) {
    delegate().maxHedgedAttempts(maxHedgedAttempts);
  /**
  }
    return thisT();
  public T intercept(ClientInterceptor... interceptors) {

  }
  public T usePlaintext() {

    return thisT();
    return thisT();

 *
    delegate().offloadExecutor(executor);
 * you may not use this file except in compliance with the License.
  public T keepAliveTime(long keepAliveTime, TimeUnit timeUnit) {

  }
 * See the License for the specific language governing permissions and
 * A {@link ManagedChannelBuilder} that delegates all its builder methods to another builder by
    throw new UnsupportedOperationException("Subclass failed to hide static factory");
   * The default constructor.
 * {@link ForwardingChannelBuilder2} is ABI-safe.
   * Returns the correctly typed version of the builder.
  @Override
  public T userAgent(String userAgent) {

  @Override
    return thisT();
    throw new UnsupportedOperationException("Subclass failed to hide static factory");
  public T useTransportSecurity() {
  public T compressorRegistry(CompressorRegistry registry) {
    delegate().compressorRegistry(registry);
    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  }
    delegate().userAgent(userAgent);
/**
  @Override
  @Override
    return thisT();
  @Override
  @Override
  }
    return thisT();
    delegate().proxyDetector(proxyDetector);
  }
    return thisT();
  }


    return thisT();
  public T maxInboundMessageSize(int max) {
  @DoNotCall("Unsupported")
  @Override
 *
 * Copyright 2023 The gRPC Authors
  }
  @Override
 * default.
    delegate().addTransportFilter(transportFilter);
  public T maxInboundMetadataSize(int max) {
    delegate().keepAliveTime(keepAliveTime, timeUnit);

  @Override

  }
  @Override
 *
  public T executor(Executor executor) {
    return thisT();
    return thisT();
    return thisT();
  protected T addMetricSink(MetricSink metricSink) {

   */
  @Override
    return thisT();
  private T thisT() {
    delegate().maxInboundMetadataSize(max);
  public String toString() {
import java.util.Map;
  @Override
  @Override
    return thisT;
   */
  }

  }
  protected abstract ManagedChannelBuilder<?> delegate();
 *
    return thisT();
  @Override
  }
  @Override
    delegate().maxInboundMessageSize(max);
   * return different value.
  }
    T thisT = (T) this;
 *     http://www.apache.org/licenses/LICENSE-2.0

public abstract class ForwardingChannelBuilder2<T extends ManagedChannelBuilder<T>>

    return thisT();
  @Override
import com.google.common.base.MoreObjects;
  public T enableRetry() {
    delegate().usePlaintext();
import com.google.errorprone.annotations.DoNotCall;

  @Override
    delegate().executor(executor);
   * This method serves to force subclasses to "hide" this static factory.
  }
  public T setBinaryLog(BinaryLog binaryLog) {
package io.grpc;



 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.concurrent.Executor;
    extends ManagedChannelBuilder<T> {
    delegate().decompressorRegistry(registry);
  public T decompressorRegistry(DecompressorRegistry registry) {
 */
    return thisT();
  }
  /**
    return thisT();
   * Returns the delegated {@code ManagedChannelBuilder}.
  @Override

    delegate().interceptWithTarget(factory);
    delegate().setBinaryLog(binaryLog);
  public ManagedChannel build() {

   * This method serves to force subclasses to "hide" this static factory.
  public T idleTimeout(long value, TimeUnit unit) {
  @Override

 * @param <T> The type of the subclass extending this abstract class.

    return thisT();
  @Override
  protected ForwardingChannelBuilder2() {
  public T maxTraceEvents(int maxTraceEvents) {
  public T keepAliveTimeout(long keepAliveTimeout, TimeUnit timeUnit) {
    return thisT();
    delegate().defaultLoadBalancingPolicy(policy);
  public <X> T setNameResolverArg(NameResolver.Args.Key<X> key, X value) {
import java.util.concurrent.TimeUnit;
  public T addTransportFilter(ClientTransportFilter transportFilter) {
  public T defaultLoadBalancingPolicy(String policy) {
  }
  @Override
  }
 * <p>Always choose this over {@link ForwardingChannelBuilder}, because
  }
    return thisT();
  public T proxyDetector(ProxyDetector proxyDetector) {

    delegate().maxRetryAttempts(maxRetryAttempts);
  }
  public T nameResolverFactory(NameResolver.Factory resolverFactory) {
  @Override

    delegate().overrideAuthority(authority);
    @SuppressWarnings("unchecked")
  @Override
  /**
  }
    return thisT();
  public static ManagedChannelBuilder<?> forAddress(String name, int port) {
 */
    return thisT();
   */


  }
  public T defaultServiceConfig(@Nullable Map<String, ?> serviceConfig) {
import java.util.List;

  }
