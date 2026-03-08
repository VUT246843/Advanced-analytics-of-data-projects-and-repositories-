import io.grpc.internal.DnsNameResolver.SrvRecord;
      dirContext.close();
    /**
   * using a service provider when a hostname query is present, so the {@code DnsContextFactory}
          // SRV requires the host name to be absolute
  // The lint issue id is supposed to be "InvalidPackage" but it doesn't work, don't know why.
      if (logger.isLoggable(Level.FINER)) {
    private final RecordFetcher recordFetcher;
        try {
          String[] parts = whitespace.split(rawSrv, 5);
 *
      List<SrvRecord> srvRecords = new ArrayList<>(rawSrvRecords.size());
      for (String serviceConfigRawTxtRecord : serviceConfigRawTxtRecords) {
      }
  }
        closeThenThrow(dirContext, ne);
    public JndiResourceResolver(RecordFetcher recordFetcher) {
  @Nullable
      } catch (NamingException ignored) {
      return null;
import android.annotation.SuppressLint;
  @VisibleForTesting
        rrGroups.close();
import javax.naming.directory.Attribute;

      if (srvRecords.isEmpty() && first != null) {
    }
      try {
  private static final Throwable JNDI_UNAVAILABILITY_CAUSE = initJndi();
   * used.  It is provided by the OpenJDK, but unlikely Android.  Actual resolution will be done by
        namingEnumeration.close();
      Class.forName("com.sun.jndi.dns.DnsContextFactory");

      Class.forName("javax.naming.directory.InitialDirContext");
      }
          if (first == null) {
    } catch (Error e) {
          if (c == '"') {
    public List<String> resolveTxt(String serviceConfigHostname) throws NamingException {
 * limitations under the License.
            Level.FINER, "About to query SRV records for {0}", new Object[]{host});
 * Licensed under the Apache License, Version 2.0 (the "License");
            inquote = true;
import javax.naming.NamingEnumeration;
  // @UsedReflectively
        } catch (RuntimeException e) {
      boolean inquote = false;
    try {
    }
          while (rrGroups.hasMore()) {
      String[] rrType = new String[]{recordType};
        ctx.close();
          if (!parts[3].endsWith(".")) {

      return e;
        throws NamingException {
        throw new UnsupportedOperationException(

import java.util.Collections;
          }
    }
        }
        }
import javax.naming.NamingException;
  @SuppressWarnings({"JdkObsolete", "BanJNDI"})
        }
 * Copyright 2018 The gRPC Authors
 * See the License for the specific language governing permissions and
      if (logger.isLoggable(Level.FINER)) {
      throw e;
      List<String> records = new ArrayList<>();
import com.google.common.base.Verify;
  }
          closeThenThrow(rrGroups, ne);
import javax.naming.directory.DirContext;
      return records;
      return Collections.unmodifiableList(srvRecords);

     */
import java.util.logging.Level;
    return JNDI_UNAVAILABILITY_CAUSE;
      return sb.toString();
            }
    public List<String> getAllRecords(String recordType, String name) throws NamingException {
            throw new RuntimeException("Returned SRV host does not end in period: " + parts[3]);
            try {
      return e;
  }

        javax.naming.directory.Attributes attrs = dirContext.getAttributes(name, rrType);
            first = e;
        // ignore
      try {
              }
   */
    @VisibleForTesting
    } catch (ClassNotFoundException e) {
    @Override
  public JndiResourceResolverFactory() {}
      if (JNDI_UNAVAILABILITY_CAUSE != null) {
              while (rrValues.hasMore()) {
  @Nullable
    return new JndiResourceResolver(new JndiRecordFetcher());
  @Override
      }
  @IgnoreJRERequirement
      DirContext dirContext = new InitialDirContext(env);
          logger.log(level, "Failed to construct SRV record " + rawSrv, e);
  public ResourceResolver newResourceResolver() {

          }
      }
      return e;
  @SuppressLint("all")
      List<String> serviceConfigRawTxtRecords =
 * {@link JndiResourceResolverFactory} resolves additional records for the DnsNameResolver.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      } catch (NamingException ne) {
   * may not actually be used to perform the query.  This is believed to be "okay."
      try {
            Level.FINER, "About to query TXT records for {0}", new Object[]{serviceConfigHostname});
}
      }
            NamingEnumeration<?> rrValues = rrEntry.getAll();
  interface RecordFetcher {

        NamingEnumeration<? extends Attribute> rrGroups = attrs.getAll();
      this.recordFetcher = recordFetcher;
import javax.naming.directory.InitialDirContext;

            rrValues.close();

        throw first;
          } else if (c == '\\') {
    }
  /**
        serviceConfigTxtRecords.add(unquote(serviceConfigRawTxtRecord));
    static String unquote(String txtRecord) {
import java.util.Arrays;
  static final class JndiRecordFetcher implements RecordFetcher {
      throw e;
          if (c == ' ') {
        if (!inquote) {
      if (logger.isLoggable(Level.FINER)) {
  private static Throwable initJndi() {
              closeThenThrow(rrValues, ne);
      List<String> serviceConfigTxtRecords =
        logger.log(
          Verify.verify(parts.length == 4, "Bad SRV Record: %s", rawSrv);
      List<String> rawSrvRecords =
      env.put("com.sun.jndi.ldap.connect.timeout", "5000");
final class JndiResourceResolverFactory implements DnsNameResolver.ResourceResolverFactory {
 * You may obtain a copy of the License at
import javax.annotation.Nullable;
 * you may not use this file except in compliance with the License.
            c = txtRecord.charAt(++i);
    return null;


        sb.append(c);
          srvRecords.add(new SrvRecord(parts[3], Integer.parseInt(parts[2])));
      }
      }
  // javax.naming.* is only loaded reflectively and is never loaded for Android
 *
 */

import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
            Level.FINER, "Found {0} SRV records", new Object[]{rawSrvRecords.size()});
import io.grpc.internal.DnsNameResolver.ResourceResolver;
  // Use "all" as the lint issue id to suppress all types of lint error.
        Logger.getLogger(JndiResourceResolver.class.getName());
          }
            Attribute rrEntry = rrGroups.next();
    private static void closeThenThrow(NamingEnumeration<?> namingEnumeration, NamingException e)
 *
      Exception first = null;

            Level.FINER, "Found {0} TXT records", new Object[]{serviceConfigRawTxtRecords.size()});
    private static final Logger logger =
    @Override
  }
import java.util.List;
            continue;
      }
          recordFetcher.getAllRecords("TXT", "dns:///" + serviceConfigHostname);
            continue;

            "JNDI is not currently available", JNDI_UNAVAILABILITY_CAUSE);
 *     http://www.apache.org/licenses/LICENSE-2.0
        } else {
  }
 */
  }
    public List<SrvRecord> resolveSrv(String host) throws Exception {
 * Unless required by applicable law or agreed to in writing, software
     * Undo the quoting done in {@link com.sun.jndi.dns.ResourceRecord#decodeTxt}.
      if (logger.isLoggable(Level.FINER)) {

  @VisibleForTesting
      for (int i = 0; i < txtRecord.length(); i++) {
    }

        logger.log(
import java.util.Hashtable;
/*
        logger.log(

    if (unavailabilityCause() != null) {
import java.util.ArrayList;
    }
            assert Arrays.asList(rrType).contains(rrEntry.getID());

      for (String rawSrv : rawSrvRecords) {
    }
            assert c == '"' || c == '\\';
    @Override
  static final class JndiResourceResolver implements DnsNameResolver.ResourceResolver {
    private static final Pattern whitespace = Pattern.compile("\\s+");
      } catch (NamingException ignored) {
            inquote = false;
    private static void closeThenThrow(DirContext ctx, NamingException e) throws NamingException {
      Hashtable<String, String> env = new Hashtable<>();
      }
    List<String> getAllRecords(String recordType, String name) throws NamingException;
        // ignore
      Level level = Level.WARNING;
      return Collections.unmodifiableList(serviceConfigTxtRecords);
      StringBuilder sb = new StringBuilder(txtRecord.length());
package io.grpc.internal;
          new ArrayList<>(serviceConfigRawTxtRecords.size());
        try {
    }
import java.util.logging.Logger;

  @VisibleForTesting
      checkAvailable();
          } else if (c == '"') {
          recordFetcher.getAllRecords("SRV", "dns:///" + host);
        logger.log(
import java.util.regex.Pattern;
  @SuppressWarnings("StaticAssignmentOfThrowable")
      }
  @Nullable
                records.add(String.valueOf(rrValues.next()));
   * Returns whether the JNDI DNS resolver is available.  This is accomplished by looking up a


        char c = txtRecord.charAt(i);

    } catch (RuntimeException e) {
   * particular class.  It is believed to be the default (only?) DNS resolver that will actually be
          }
          }
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
        } catch (NamingException ne) {
import com.google.common.annotations.VisibleForTesting;
      }
      }
    }
/**
      env.put("com.sun.jndi.ldap.read.timeout", "5000");
  public Throwable unavailabilityCause() {
            level = Level.FINE;
            } catch (NamingException ne) {

    }
            continue;
  @Nullable
    private static void checkAvailable() {
