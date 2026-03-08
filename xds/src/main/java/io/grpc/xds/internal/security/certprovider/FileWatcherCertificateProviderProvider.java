
 * limitations under the License.
    }
      try {
      } catch (ParseException e) {
    abstract ScheduledExecutorService create();
/**
  final FileWatcherCertificateProvider.Factory fileWatcherCertificateProviderFactory;
import static com.google.common.base.Preconditions.checkNotNull;

    String rootFile;


 * See the License for the specific language governing permissions and
  @VisibleForTesting static final long REFRESH_INTERVAL_DEFAULT = 600L;
    String keyFile;
      FileWatcherCertificateProvider.Factory fileWatcherCertificateProviderFactory,
 * Provider of {@link FileWatcherCertificateProvider}s.
                new ThreadFactoryBuilder()
    this(
            return Executors.newSingleThreadScheduledExecutor(
                    .build());
        configObj.rootFile = JsonUtil.getString(map, ROOT_FILE_KEY);

import java.text.ParseException;
                ROOT_FILE_KEY, SPIFFE_TRUST_MAP_FILE_KEY));
import com.google.protobuf.Duration;
package io.grpc.xds.internal.security.certprovider;

      }

  private static String checkForNullAndGet(Map<String, ?> map, String key) {
  private static final String ROOT_FILE_KEY = "ca_certificate_file";
    return fileWatcherCertificateProviderFactory.create(
 * you may not use this file except in compliance with the License.
 */
    String certFile;
public final class FileWatcherCertificateProviderProvider implements CertificateProviderProvider {
            String.format("either '%s' or '%s' is required in the config",
  private static final String SPIFFE_TRUST_MAP_FILE_KEY = "spiffe_trust_bundle_map_file";
      if (!map.containsKey(ROOT_FILE_KEY) && !map.containsKey(SPIFFE_TRUST_MAP_FILE_KEY)) {

 *
 * distributed under the License is distributed on an "AS IS" BASIS,
          }
  }
        new ScheduledExecutorServiceFactory() {

    configObj.certFile = checkForNullAndGet(map, CERT_FILE_KEY);
  public static boolean enableSpiffe = GrpcUtil.getFlag("GRPC_EXPERIMENTAL_SPIFFE_TRUST_BUNDLE_MAP",
      Object config, CertificateProvider.DistributorWatcher watcher, boolean notifyCertUpdates) {
    Config configObj = validateAndTranslateConfig(config);
    return configObj;
                    .setDaemon(true)
        TimeProvider.SYSTEM_TIME_PROVIDER);
  }

  }
        configObj.spiffeTrustMapFile = JsonUtil.getString(map, SPIFFE_TRUST_MAP_FILE_KEY);

  public CertificateProvider createCertificateProvider(
        timeProvider);
          ScheduledExecutorService create() {
 * Unless required by applicable law or agreed to in writing, software
import static com.google.common.base.Preconditions.checkArgument;
  FileWatcherCertificateProviderProvider() {
 *
      configObj.refrehInterval = REFRESH_INTERVAL_DEFAULT;
    return FILE_WATCHER_PROVIDER_NAME;
      }
        configObj.refrehInterval,
  public String getName() {
    if (enableSpiffe) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.Map;
        configObj.refrehInterval = duration.getSeconds();
  static class Config {
  private static Config validateAndTranslateConfig(Object config) {
  private final ScheduledExecutorServiceFactory scheduledExecutorServiceFactory;
        configObj.rootFile,
 * Copyright 2020 The gRPC Authors
  }

    private static final ScheduledExecutorServiceFactory DEFAULT_INSTANCE =
  @VisibleForTesting
import io.grpc.internal.TimeProvider;
    String refreshIntervalString = JsonUtil.getString(map, REFRESH_INTERVAL_KEY);
}
  }
  }
import com.google.protobuf.util.Durations;

          @Override
    } else {
        notifyCertUpdates,
        configObj.certFile,
    Long refrehInterval;

    if (configObj.refrehInterval == null) {
        };
    }
  @VisibleForTesting
        configObj.keyFile,
      TimeProvider timeProvider) {
import java.util.concurrent.Executors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
        watcher,

  @Override
    return checkNotNull(JsonUtil.getString(map, key), "'" + key + "' is required in the config");

    configObj.keyFile = checkForNullAndGet(map, KEY_FILE_KEY);
  private static final String CERT_FILE_KEY = "certificate_file";
import io.grpc.internal.JsonUtil;
  abstract static class ScheduledExecutorServiceFactory {
  private static final String KEY_FILE_KEY = "private_key_file";

/*
 * Licensed under the Apache License, Version 2.0 (the "License");
        configObj.spiffeTrustMapFile,
        ScheduledExecutorServiceFactory.DEFAULT_INSTANCE,

  /** POJO class for storing various config values. */
  }
    Config configObj = new Config();
    }
  @VisibleForTesting
      } else {
  static final String FILE_WATCHER_PROVIDER_NAME = "file_watcher";
    String spiffeTrustMapFile;
  FileWatcherCertificateProviderProvider(
 */
    this.timeProvider = timeProvider;
 *
        scheduledExecutorServiceFactory.create(),
    checkArgument(config instanceof Map, "Only Map supported for config");
        FileWatcherCertificateProvider.Factory.getInstance(),
    this.fileWatcherCertificateProviderFactory = fileWatcherCertificateProviderFactory;


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
import java.util.concurrent.ScheduledExecutorService;
  private static final String REFRESH_INTERVAL_KEY = "refresh_interval";
      }
        checkArgument(configObj.refrehInterval > 0L, "refreshInterval needs to be greater than 0");
      configObj.rootFile = checkForNullAndGet(map, ROOT_FILE_KEY);
      false) || GrpcUtil.getFlag("GRPC_EXPERIMENTAL_XDS_MTLS_SPIFFE", false);
        throw new NullPointerException(
        throw new IllegalArgumentException(e);
      ScheduledExecutorServiceFactory scheduledExecutorServiceFactory,
 * You may obtain a copy of the License at
        Duration duration = Durations.parse(refreshIntervalString);

                    .setNameFormat("fileWatcher" + "-%d")
    if (refreshIntervalString != null) {
    @SuppressWarnings("unchecked") Map<String, ?> map = (Map<String, ?>)config;
  // TODO(lwge): Remove the old env var check once it's confirmed to be unused.
      if (map.containsKey(SPIFFE_TRUST_MAP_FILE_KEY)) {
  private final TimeProvider timeProvider;
import io.grpc.internal.GrpcUtil;
  @Override
import com.google.common.annotations.VisibleForTesting;

    this.scheduledExecutorServiceFactory = scheduledExecutorServiceFactory;
