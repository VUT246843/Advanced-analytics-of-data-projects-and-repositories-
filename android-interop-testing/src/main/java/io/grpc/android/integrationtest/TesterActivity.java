        Log.e(LOG_TAG, "Failed to start UDS-TCP Endpoint Connector.");
  private void startTest(String testCase) {
    buttons.add((Button) findViewById(R.id.empty_unary_button));
    enableButtons(true);
      result = executor.submit(new TestCallable(channel, testCase)).get();
import android.os.Bundle;
  @Override
      } catch (IOException e) {
  private CheckBox testCertCheckBox;
      }
 * Unless required by applicable law or agreed to in writing, software
    executor = Executors.newSingleThreadExecutor();
package io.grpc.android.integrationtest;
  protected void onCreate(Bundle savedInstanceState) {
    portEdit = (EditText) findViewById(R.id.port_edit_text);
    setContentView(R.layout.activity_tester);
    // Disable buttons until the security provider installing finishes.
import android.content.Intent;
 */
    String serverHostOverride;
    String portStr = portEdit.getText().toString();
import android.view.View;
    buttons.add((Button) findViewById(R.id.server_streaming_button));

import android.widget.CheckBox;
 *

    buttons = new ArrayList<>();

  private EditText portEdit;
  public void startServerStreaming(View view) {
    enableButtons(false);
    buttons.add((Button) findViewById(R.id.ping_pong_button));
  private ExecutorService executor;
    // Provider is up-to-date, app can make secure network calls.
    testCertCheckBox.setEnabled(!enabled);
import android.view.inputmethod.InputMethodManager;
import java.io.InputStream;

import io.grpc.android.UdsChannelBuilder;

    startTest("ping_pong");
    if (testCertCheckBox.isChecked()) {
    startTest("empty_unary");
    // Create Channel
}
    ProviderInstaller.installIfNeededAsync(this, this);
    useUdsCheckBox = (CheckBox) findViewById(R.id.use_uds_checkbox);
    boolean udsEnabled = useUdsCheckBox.isChecked();

    startTest("large_unary");
      try {
  }
    udsEdit.setEnabled(enabled);
  public void startLargeUnary(View view) {
    ManagedChannel channel;
import java.util.List;
    resultText.setText(R.string.testing_message);
import android.content.Context;
    int port = TextUtils.isEmpty(portStr) ? 8080 : Integer.valueOf(portStr);

    super.onCreate(savedInstanceState);
    if (udsEnabled) {
    } else {


    Log.w(LOG_TAG, "Failed installing security provider, error code: " + errorCode);
  private EditText udsEdit;
  public void startPingPong(View view) {

 *     http://www.apache.org/licenses/LICENSE-2.0
    ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(
    } finally {
  private CheckBox useUdsCheckBox;

  }
  private List<Button> buttons;
      enableButtons(true);
  public void enableUds(View view) {
    String result = null;
 * limitations under the License.
    if (udsEnabled) {
    }
  public void startClientStreaming(View view) {
      serverHostOverride = "foo.test.google.fr";

    String udsPath =
    udsEdit = (EditText) findViewById(R.id.uds_proxy_edit_text);
  public void onProviderInstallFailed(int errorCode, Intent recoveryIntent) {
  private TextView resultText;
 * See the License for the specific language governing permissions and
    }
/*
 *
 *
    implements ProviderInstaller.ProviderInstallListener {
  }
  public void startEmptyUnary(View view) {
        endpointConnector.start();
    buttons.add((Button) findViewById(R.id.large_unary_button));

      channel = UdsChannelBuilder.forPath(udsPath, Namespace.ABSTRACT).build();
    }
        endpointConnector.shutDown();
public class TesterActivity extends AppCompatActivity
import android.util.Log;
  public void onProviderInstalled() {
      if (endpointConnector != null) {

 * Copyright 2015 The gRPC Authors

    // The provider is helpful, but it is possible to succeed without it.
    String host = hostEdit.getText().toString();
  private UdsTcpEndpointConnector endpointConnector;
    }
      testCertCheckBox.setChecked(false);
    enableButtons(true);
    // Port-forward uds local port to server exposing tcp endpoint.
      button.setEnabled(enable);


        TextUtils.isEmpty(udsEdit.getText()) ? "default" : udsEdit.getText().toString();
import java.util.concurrent.Executors;

    // Hope that the system-provided libraries are new enough.
      testCert = getResources().openRawResource(R.raw.ca);
import android.net.LocalSocketAddress.Namespace;
    buttons.add((Button) findViewById(R.id.client_streaming_button));
  private void enableButtons(boolean enable) {
  }
  @Override
    if (enabled) {
  private static final String LOG_TAG = "GrpcTesterActivity";
    resultText = (TextView) findViewById(R.id.grpc_response_text);
import android.widget.EditText;
  }
        hostEdit.getWindowToken(), 0);
  }
    boolean enabled = ((CheckBox) view).isChecked();
    } catch (ExecutionException | InterruptedException e) {
  /** Click handler for unix domain socket. */
    for (Button button : buttons) {
  }
import java.util.concurrent.ExecutionException;


    try {
    enableButtons(false);
import android.text.TextUtils;
    hostEdit = (EditText) findViewById(R.id.host_edit_text);
      testCert = null;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
    }
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    testCertCheckBox = (CheckBox) findViewById(R.id.test_cert_checkbox);
    startTest("client_streaming");
 * distributed under the License is distributed on an "AS IS" BASIS,
    InputStream testCert;
  @Override
  }
    } else {
    // Start Test.
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.io.IOException;
    }


 * you may not use this file except in compliance with the License.
        endpointConnector = null;
      serverHostOverride = null;

      channel = TesterOkHttpChannelBuilder.build(host, port, serverHostOverride, true, testCert);
import io.grpc.ManagedChannel;
 * You may obtain a copy of the License at
      resultText.setText(result);
      result = e.getMessage();

      }
    startTest("server_streaming");
  private EditText hostEdit;
      endpointConnector = new UdsTcpEndpointConnector(udsPath, host, port);
import android.widget.Button;
  }
import com.google.android.gms.security.ProviderInstaller;
import java.util.concurrent.ExecutorService;
import java.util.ArrayList;
  }
