  }
 * limitations under the License.
    @Override
    return shutdown.get();
  }
    }
      this("<BLANK>", DEFAULT_TYPE_URL);
 */
      @Nullable FilterConfig overrideConfig) {

    if (lastCfg != null) {
    public Config(String config) {
    }
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      checkNotNull(rawProtoMessage, "rawProtoMessage");

    }
    Config cfg = (Config) config;

 *
/*


    @Override
    lastCfg = cfg.getConfig();
class StatefulFilter implements Filter {
  @Override
    public String typeUrl() {
  }
    public String getConfig() {
 * Licensed under the Apache License, Version 2.0 (the "License");
    @Override
    private final String config;
    public static Config fromProto(Message rawProtoMessage, String typeUrl) {


    Provider() {
    private final String typeUrl;

      sb.append(", name=").append(lastCfg);
import static com.google.common.collect.ImmutableList.toImmutableList;
    public Config() {
  static final class Provider implements Filter.Provider {
import java.util.concurrent.ConcurrentHashMap;
 *

  }
 *     http://www.apache.org/licenses/LICENSE-2.0

          "Unexpected: StatefulFilter#close called multiple times");
      this.config = config;
  }

    }
      throw new ConcurrentModificationException(
 *
        .append("idx=").append(idx);
      FilterConfig config,
    public ConfigOrError<Config> parseFilterConfig(Message rawProtoMessage) {

    private final ConcurrentMap<Integer, StatefulFilter> instances = new ConcurrentHashMap<>();
      return typeUrl;

  public String toString() {
  public void close() {
    }

  public ServerInterceptor buildServerInterceptor(

    @Override


      this(config, DEFAULT_TYPE_URL);
import com.google.common.collect.ImmutableList;
      return true;

  }
 */
    @Override
    public Config(String config, String typeUrl) {
    this.idx = idx;
import io.grpc.ServerInterceptor;
    }



  @Nullable volatile String lastCfg = null;
      return new String[]{ typeUrl };

package io.grpc.xds;
import java.util.concurrent.atomic.AtomicBoolean;
      return counter;
import javax.annotation.Nullable;
    public synchronized StatefulFilter getInstance(int idx) {
import java.util.concurrent.ConcurrentMap;
 * See the License for the specific language governing permissions and
    public synchronized int getCount() {
    @Override
    }
    }
    }
    return sb.append("}").toString();
      return true;
    }
    return null;
    volatile int counter;

    Provider(String typeUrl) {

  static final String DEFAULT_TYPE_URL = "type.googleapis.com/grpc.test.StatefulFilter";
 * You may obtain a copy of the License at
import static com.google.common.base.Preconditions.checkNotNull;
    }
    public boolean isServerFilter() {
    }
    }

    @SuppressWarnings("UnusedMethod")
    public String[] typeUrls() {
    StringBuilder sb = new StringBuilder().append("StatefulFilter{")

    if (!shutdown.compareAndSet(false, true)) {
  private final AtomicBoolean shutdown = new AtomicBoolean();
      instances.put(filter.idx, filter);
    public boolean isClientFilter() {
 * Copyright 2025 The gRPC Authors
  static final class Config implements FilterConfig {
      this(DEFAULT_TYPE_URL);
    }
  public boolean isShutdown() {
  final int idx;
      return filter;
 * Unlike most singleton-based filters, each StatefulFilter object has a distinct identity.
      return new Config(rawProtoMessage.toString(), typeUrl);
  @Nullable
      this.typeUrl = typeUrl;
    public synchronized StatefulFilter newInstance(String name) {
    // TODO(sergiitk): to be replaced when name argument passed to the constructor.
    }
      return instances.get(idx);
    public ConfigOrError<Config> parseFilterConfigOverride(Message rawProtoMessage) {
      this.typeUrl = typeUrl;

/**
    @Override


      return ConfigOrError.fromConfig(Config.fromProto(rawProtoMessage, typeUrl));
    }

import com.google.protobuf.Message;
    private final String typeUrl;
}

    }

      return IntStream.range(0, counter).mapToObj(this::getInstance).collect(toImmutableList());
 * you may not use this file except in compliance with the License.

      return ConfigOrError.fromConfig(Config.fromProto(rawProtoMessage, typeUrl));
      return config;
 * Unless required by applicable law or agreed to in writing, software
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  public StatefulFilter(int idx) {
import java.util.stream.IntStream;

  @Override
  @Override
    public synchronized ImmutableList<StatefulFilter> getAllInstances() {
import java.util.ConcurrentModificationException;
    }
      StatefulFilter filter = new StatefulFilter(counter++);
