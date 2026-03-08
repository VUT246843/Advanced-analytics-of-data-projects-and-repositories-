   * 
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.nio.file.Files;
 */
 * Copyright 2022 The gRPC Authors
    String currentPolicyContents = new String(Files.readAllBytes(policyFile.toPath()), UTF_8);
      return;

import java.util.concurrent.ScheduledExecutorService;
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
      ServerCallHandler<ReqT, RespT> next) {
    };

        executor.scheduleWithFixedDelay(new Runnable() {
            } catch (Exception e) {
    final ScheduledFuture<?> future = 
          public void run() {
 * gRPC Authorization policy</a> from a JSON file during initialization.
/**
import io.grpc.ServerInterceptor;
import java.util.logging.Logger;
}
    if (currentPolicyContents.equals(policyContents)) {
    policyContents = currentPolicyContents;
   * constructor, exception thrown during reload will be caught and logged and the
        }, period, period, unit);
    checkNotNull(policyFile, "policyFile");
  }
    return new Closeable() {
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

  }
import io.grpc.Metadata;
            }
   * decisions.
   */
    updateInternalInterceptor();
import static java.nio.charset.StandardCharsets.UTF_8;
      throws IOException {
import java.util.logging.Level;
  }
   * Policy is reloaded periodically as per the provided refresh interval. Unlike the
              updateInternalInterceptor();
   * @param unit the time unit for period parameter
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9746")
              logger.log(Level.WARNING, "Authorization Policy file reload failed", e);
    }
  @Override
 * The class will get <a href="https://github.com/grpc/proposal/blob/master/A43-grpc-authorization-api.md#user-facing-authorization-policy">

 * You may obtain a copy of the License at
  private FileWatcherAuthorizationServerInterceptor(File policyFile) throws IOException {

  private final File policyFile;

    this.policyFile = policyFile;

      Logger.getLogger(FileWatcherAuthorizationServerInterceptor.class.getName());
import java.io.Closeable;
    return new FileWatcherAuthorizationServerInterceptor(policyFile);
    }
import io.grpc.ExperimentalApi;
package io.grpc.authz;
    if (period <= 0) {
 * you may not use this file except in compliance with the License.
  public Closeable scheduleRefreshes(

 * Authorization server interceptor for policy from file with refresh capability.
 * limitations under the License.
 *
        future.cancel(false);
import static com.google.common.base.Preconditions.checkNotNull;
import java.util.concurrent.TimeUnit;
            try {
    internalAuthzServerInterceptor = AuthorizationServerInterceptor.create(policyContents);
 * distributed under the License is distributed on an "AS IS" BASIS,
   * @param executor the execute service we use to read and update authorization policy
import io.grpc.ServerCall;
      @Override public void close() {
  private static final Logger logger = 
      long period, TimeUnit unit, ScheduledExecutorService executor) throws IOException {
  private volatile AuthorizationServerInterceptor internalAuthzServerInterceptor;
  private String policyContents;
import java.io.IOException;
      ServerCall<ReqT, RespT> call, Metadata headers,

 *
  }
      throw new IllegalArgumentException("Refresh interval must be greater than 0");

import java.util.concurrent.ScheduledFuture;
  /** 
   * @return an object that caller should close when the file refreshes are not needed
/*
import java.io.File;
 * Unless required by applicable law or agreed to in writing, software
      }
   * previous AuthorizationServerInterceptor will be used to make authorization
 *
          @Override
          }
  public static FileWatcherAuthorizationServerInterceptor create(File policyFile) 
public final class FileWatcherAuthorizationServerInterceptor implements ServerInterceptor {
   * @param period the period between successive file load executions.
    checkNotNull(executor, "scheduledExecutorService");
 */
    return internalAuthzServerInterceptor.interceptCall(call, headers, next);

import io.grpc.ServerCallHandler;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
  void updateInternalInterceptor() throws IOException {
