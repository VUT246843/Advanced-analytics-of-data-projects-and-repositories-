    ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE))
 *
      } catch (InterruptedException e) {
import io.grpc.ManagedChannel;
    super.onCreate(savedInstanceState);
    messageEdit = (EditText) findViewById(R.id.message_edit_text);
 * you may not use this file except in compliance with the License.
      this.activityReference = new WeakReference<Activity>(activity);
  private EditText portEdit;
    }
import io.grpc.examples.helloworld.GreeterGrpc;
      Activity activity = activityReference.get();
          0,
import android.widget.EditText;
    VmPolicy policy =
  protected void onCreate(Bundle savedInstanceState) {
                  }
    protected String doInBackground(String... params) {
                          public void run() {

                    runOnUiThread(

                                .setMessage(v.getLocalizedMessage())
                            new AlertDialog.Builder(StrictModeHelloworldActivity.this)
    resultText = (TextView) findViewById(R.id.grpc_response_text);
        channel.shutdown().awaitTermination(1, TimeUnit.SECONDS);
    StrictMode.setVmPolicy(policy);
    resultText.setText("");
 *     http://www.apache.org/licenses/LICENSE-2.0
            .build();
      super(
            .penaltyLog()
 * distributed under the License is distributed on an "AS IS" BASIS,
    private GrpcTask(Activity activity) {
      }
  private TextView resultText;
        PrintWriter pw = new PrintWriter(sw);
        HelloRequest request = HelloRequest.newBuilder().setName(message).build();
  public void sendMessage(View view) {
  private static class GrpcTask extends AsyncTask<String, Void, String> {
      try {
            hostEdit.getText().toString(),
import android.os.Bundle;
                          }
    private final WeakReference<Activity> activityReference;
    hostEdit = (EditText) findViewById(R.id.host_edit_text);


    }


import android.net.TrafficStats;
    sendButton.setEnabled(false);
  }
      if (activity == null) {
import java.util.concurrent.SynchronousQueue;
import com.google.common.util.concurrent.MoreExecutors;
    NetworkTaggingExecutor(int tag) {
import io.grpc.okhttp.OkHttpChannelBuilder;
        channel =
            messageEdit.getText().toString(),
  }
    }
      String message = params[1];
 */
            portEdit.getText().toString());
  private EditText messageEdit;
      String host = params[0];
 *
                })
          Integer.MAX_VALUE,
    portEdit = (EditText) findViewById(R.id.port_edit_text);
import java.io.PrintWriter;
    protected void onPostExecute(String result) {
import android.os.StrictMode.OnVmViolationListener;
      } catch (Exception e) {
    }
package io.grpc.strictmodehelloworldexample;
import io.grpc.examples.helloworld.HelloRequest;
 * Unless required by applicable law or agreed to in writing, software
import android.text.TextUtils;
 *
    @Override
                .build();
    protected void beforeExecute(Thread t, Runnable r) {
        HelloReply reply = stub.sayHello(request);
import androidx.appcompat.app.AppCompatActivity;
    private ManagedChannel channel;
      }
                                .setTitle("StrictMode VM Violation")
      sendButton.setEnabled(true);
          TimeUnit.SECONDS,
      String portStr = params[2];

 * See the License for the specific language governing permissions and
import android.os.StrictMode;
  private static class NetworkTaggingExecutor extends ThreadPoolExecutor {

                .transportExecutor(new NetworkTaggingExecutor(0xFDD))
      try {
          new SynchronousQueue<Runnable>(),
import java.util.concurrent.TimeUnit;
                        new Runnable() {
import android.view.inputmethod.InputMethodManager;
        return;
import android.widget.TextView;
      int port = TextUtils.isEmpty(portStr) ? 0 : Integer.valueOf(portStr);
                  @Override
import android.app.AlertDialog;
        e.printStackTrace(pw);

    protected void afterExecute(Runnable r, Throwable t) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      TrafficStats.setThreadStatsTag(trafficStatsTag);
    }
  private Button sendButton;
  }
    new GrpcTask(this)
import android.app.Activity;


import android.widget.Button;
 * Copyright 2019 The gRPC Authors
        StringWriter sw = new StringWriter();
    setContentView(R.layout.activity_strictmodehelloworld);
      Button sendButton = (Button) activity.findViewById(R.id.send_button);
 * limitations under the License.
      TrafficStats.clearThreadStatsTag();
import android.os.StrictMode.VmPolicy;
    @Override
import com.google.common.util.concurrent.ThreadFactoryBuilder;
          new ThreadFactoryBuilder().setDaemon(true).setNameFormat("grpc-android-%d").build());
import java.lang.ref.WeakReference;
        Thread.currentThread().interrupt();
import android.os.strictmode.Violation;
        .hideSoftInputFromWindow(hostEdit.getWindowToken(), 0);
    @Override
import android.text.method.ScrollingMovementMethod;
    }
    resultText.setMovementMethod(new ScrollingMovementMethod());
                .usePlaintext()
                  public void onVmViolation(final Violation v) {
import android.content.Context;
            .penaltyListener(
    private int trafficStatsTag;
        new StrictMode.VmPolicy.Builder()
import android.view.View;
                          @Override
        .execute(
      super.afterExecute(r, t);
      }
                MoreExecutors.directExecutor(),
                                .show();
          60L,
            .detectCleartextNetwork()
/*
                new OnVmViolationListener() {
        return String.format("Failed... : %n%s", sw);
public class StrictModeHelloworldActivity extends AppCompatActivity {
        GreeterGrpc.GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channel);
      super.beforeExecute(t, r);
  @Override
import java.util.concurrent.ThreadPoolExecutor;
                        });
      trafficStatsTag = tag;
            OkHttpChannelBuilder.forAddress(host, port)
 * You may obtain a copy of the License at
      resultText.setText(result);
  private EditText hostEdit;
    @Override
}
    sendButton = (Button) findViewById(R.id.send_button);
import java.io.StringWriter;
      TextView resultText = (TextView) activity.findViewById(R.id.grpc_response_text);

        return reply.getMessage();

        pw.flush();
import android.os.AsyncTask;
import io.grpc.examples.helloworld.HelloReply;

  }
