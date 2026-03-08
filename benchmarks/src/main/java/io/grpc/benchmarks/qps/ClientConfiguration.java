      @Override
      if (config.tls) {
      return new ClientConfiguration();
    private static Set<Param> supportedOptionsSet(ClientParam... supportedParams) {
      protected void setClientValue(ClientConfiguration config, String value) {
import static io.grpc.benchmarks.Utils.parseBoolean;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
      }
 * Copyright 2015 The gRPC Authors
  PayloadType payloadType = PayloadType.COMPRESSABLE;

      protected void setClientValue(ClientConfiguration config, String value) {
              "Transport " + config.transport + " does not support TLS.");
  }
      }
      protected void setClientValue(ClientConfiguration config, String value) {
        config.testca = parseBoolean(value);
  public Messages.SimpleRequest newRequest() {
  boolean tls;
      }
 * Unless required by applicable law or agreed to in writing, software
 */
      }
      }
 */

      protected void setClientValue(ClientConfiguration config, String value) {
    private Builder(ClientParam... supportedParams) {
      @Override
    OUTSTANDING_RPCS("INT", "Number of outstanding RPCs per Channel.",
      config.transport.validateSocketAddress(config.target);
      @Override
  boolean testca;
 * You may obtain a copy of the License at


  // seconds
      @Override
    @Override
      }
        config.targetQps = parseInt(value);

package io.grpc.benchmarks.qps;
  private static final ClientConfiguration DEFAULT = new ClientConfiguration();
    public boolean isRequired() {
    ClientParam(String type, String description, String defaultValue) {
      protected void setClientValue(ClientConfiguration config, String value) {
    TRANSPORT("STR", Transport.getDescriptionString(), DEFAULT.transport.toString()) {
    return Utils.newClientChannel(transport, target, tls, testca, authorityOverride,
      @Override
        config.outstandingRpcsPerChannel = parseInt(value);
}
    }
      setClientValue((ClientConfiguration) config, value);
        // If no options are supplied, default to including all options.
    },
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.internal.testing.TestUtils;
    }
      protected void setClientValue(ClientConfiguration config, String value) {
        config.rpcType = RpcType.STREAMING;


 * Licensed under the Apache License, Version 2.0 (the "License");
      return type;
      this(type, description, defaultValue, false);
      @Override
    },
        config.target = value;

        "Don't use a threadpool for RPC calls, instead execute calls directly "
      protected void setClientValue(ClientConfiguration config, String value) {
   * parameters are provided, all parameters are assumed to be supported.
      @Override
      @Override
    }
        }
    },
        config.histogramFile = value;
    protected ClientConfiguration newConfiguration() {
    },
  enum ClientParam implements AbstractConfigurationBuilder.Param {
      return Collections.unmodifiableSet(new LinkedHashSet<Param>(asList(supportedParams)));

      }
    DIRECTEXECUTOR("",
        supportedParams = ClientParam.values();
    TLS("", "Enable TLS.", "" + DEFAULT.tls) {
    private final boolean required;
    },
    }
      return supportedParams;
    private final String type;
  // seconds
      @Override
          throw new IllegalArgumentException(
import static java.lang.Integer.parseInt;
      }
      protected void setClientValue(ClientConfiguration config, String value) {

      return name().toLowerCase(Locale.ROOT);
  }
   */
    protected Collection<Param> getParams() {
    }
      // Verify that the address type is correct for the transport type.
      }
        "" + DEFAULT.flowControlWindow) {
    },
 *
        config.channels = parseInt(value);
    }

    }
    },
    },

      this.description = description;

  int targetQps;
    STREAMING_RPCS("", "Use Streaming RPCs.", "false") {
    SAVE_HISTOGRAM("FILE", "Write the histogram with the latency recordings to file.", null) {
    DURATION("SECONDS", "Duration of the benchmark.", "" + DEFAULT.duration) {
      }
  }
      protected void setClientValue(ClientConfiguration config, String value) {


      this.defaultValue = defaultValue;

        if (!config.transport.tlsSupported) {
import io.grpc.benchmarks.Transport;
      return config;

      }
import static java.util.Arrays.asList;
    CHANNELS("INT", "Number of Channels.", "" + DEFAULT.channels) {
  private ClientConfiguration() {
  int serverPayload;
    public String getName() {
      protected void setClientValue(ClientConfiguration config, String value) {

import io.grpc.benchmarks.Utils;
  int flowControlWindow = Utils.DEFAULT_FLOW_CONTROL_WINDOW;
    }
    public String getDefaultValue() {
import io.grpc.benchmarks.proto.Messages;
    ADDRESS("STR", "Socket address (host:port) or Unix Domain Socket file name "
    @Override
  static final class Builder extends AbstractConfigurationBuilder<ClientConfiguration> {
    @Override
      }

      }
      protected void setClientValue(ClientConfiguration config, String value) {
        config.duration = parseInt(value);

    }

  int outstandingRpcsPerChannel = 10;
import java.util.Set;
import io.grpc.ManagedChannel;
    }
    private final String description;
    },
  int channels = 4;
  int warmupDuration = 10;
    return new Builder(supportedParams);

    @Override
public class ClientConfiguration implements Configuration {
      this.required = required;
    @Override
        config.serverPayload = parseInt(value);
 * See the License for the specific language governing permissions and
      @Override
/*
 *
      return defaultValue;
      if (supportedParams.length == 0) {
    @Override
      protected void setClientValue(ClientConfiguration config, String value) {
    },
  boolean useDefaultCiphers;
      protected void setClientValue(ClientConfiguration config, String value) {

    }
      @Override
import io.grpc.benchmarks.proto.Control.RpcType;
   * Constructs a builder for configuring a client application with supported parameters. If no
import java.util.LinkedHashSet;

  static Builder newBuilder(ClientParam... supportedParams) {
    FLOW_CONTROL_WINDOW("BYTES", "The HTTP/2 flow control window.",
import java.util.Collection;
    protected ClientConfiguration build0(ClientConfiguration config) {
        flowControlWindow, directExecutor);
  /**
 *
      @Override
    TESTCA("", "Use the provided Test Certificate for TLS.", "" + DEFAULT.testca) {
  }
  String target;
    @Override
    public void setValue(Configuration config, String value) {
    @Override
        + "(unix:///path/to/file), depending on the transport selected.", null, true) {
    }
        config.flowControlWindow = parseInt(value);
            + "in the transport thread.", "" + DEFAULT.directExecutor) {
      @Override
      this.supportedParams = supportedOptionsSet(supportedParams);
    public String getDescription() {
  Transport transport = Transport.NETTY_NIO;
 * limitations under the License.
import java.util.Collections;
      this.type = type;
      }
    WARMUP_DURATION("SECONDS", "Warmup Duration of the benchmark.", "" + DEFAULT.warmupDuration) {
    return Utils.makeRequest(payloadType, clientPayload, serverPayload);
      return description;
import java.util.Locale;
  public ManagedChannel newChannel() throws IOException {
    protected abstract void setClientValue(ClientConfiguration config, String value);
    @Override

    SERVER_PAYLOAD("BYTES", "Payload Size of the Response.", "" + DEFAULT.serverPayload) {
    private final String defaultValue;
/**

      protected void setClientValue(ClientConfiguration config, String value) {
        config.transport = Transport.valueOf(value.toUpperCase(Locale.ROOT));
      }
        config.tls = parseBoolean(value);
    CLIENT_PAYLOAD("BYTES", "Payload Size of the Request.", "" + DEFAULT.clientPayload) {
        config.clientPayload = parseInt(value);
 * you may not use this file except in compliance with the License.
        config.warmupDuration = parseInt(value);
      @Override
    },
    },
  boolean directExecutor;
import java.io.IOException;
    };
 * Configuration options for benchmark clients.
  String histogramFile;

        "" + DEFAULT.outstandingRpcsPerChannel) {
      @Override
  String authorityOverride = TestUtils.TEST_SERVER_HOST;
    ClientParam(String type, String description, String defaultValue, boolean required) {
    },
    }
      }
  }
  int duration = 60;

  RpcType rpcType = RpcType.UNARY;
 *     http://www.apache.org/licenses/LICENSE-2.0
    public String getType() {
    },
    TARGET_QPS("INT", "Average number of QPS to shoot for.", "" + DEFAULT.targetQps, true) {
      return required;
  int clientPayload;
      }
import io.grpc.benchmarks.proto.Messages.PayloadType;
        config.directExecutor = parseBoolean(value);
    private final Collection<Param> supportedParams;
      protected void setClientValue(ClientConfiguration config, String value) {
