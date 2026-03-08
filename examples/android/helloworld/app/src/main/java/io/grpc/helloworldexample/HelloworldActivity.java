 * See the License for the specific language governing permissions and
  private EditText portEdit;
      } catch (Exception e) {

      int port = TextUtils.isEmpty(portStr) ? 0 : Integer.valueOf(portStr);
      String portStr = params[2];
    resultText.setMovementMethod(new ScrollingMovementMethod());
    }
import android.os.Bundle;
import io.grpc.examples.helloworld.HelloRequest;
            });
    private GrpcTask(Activity activity) {
import android.text.method.ScrollingMovementMethod;
      String host = params[0];
 *
import io.grpc.ManagedChannelBuilder;
import android.widget.TextView;
        HelloReply reply = stub.sayHello(request);
        channel.shutdown().awaitTermination(1, TimeUnit.SECONDS);
              }
}

  }
 * Copyright 2015 The gRPC Authors
  private EditText hostEdit;
      try {
 * limitations under the License.
import android.os.AsyncTask;
 * You may obtain a copy of the License at
      }
    sendButton.setOnClickListener(
      Activity activity = activityReference.get();
            messageEdit.getText().toString(),

 */
      sendButton.setEnabled(true);
  @Override
import android.view.inputmethod.InputMethodManager;
    sendButton = (Button) findViewById(R.id.send_button);
    @Override
      resultText.setText(result);

import java.lang.ref.WeakReference;

  protected void onCreate(Bundle savedInstanceState) {
  }
  private EditText messageEdit;

import android.widget.EditText;
    hostEdit = (EditText) findViewById(R.id.host_edit_text);
 * you may not use this file except in compliance with the License.
      if (activity == null) {

  private TextView resultText;
    messageEdit = (EditText) findViewById(R.id.message_edit_text);

    @Override
 *
import android.view.View;
            hostEdit.getText().toString(),
                sendMessage(v);
    private final WeakReference<Activity> activityReference;
import java.io.StringWriter;
import android.app.Activity;
import io.grpc.ManagedChannel;
/*
    resultText.setText("");
        channel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
        pw.flush();
            portEdit.getText().toString());
        StringWriter sw = new StringWriter();
        e.printStackTrace(pw);
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 * Unless required by applicable law or agreed to in writing, software
import androidx.appcompat.app.AppCompatActivity;
  private Button sendButton;
import android.content.Context;
 *
public class HelloworldActivity extends AppCompatActivity {
import java.util.concurrent.TimeUnit;
import java.io.PrintWriter;
        return String.format("Failed... : %n%s", sw);
  public void sendMessage(View view) {
    private ManagedChannel channel;
            new View.OnClickListener() {

      Button sendButton = (Button) activity.findViewById(R.id.send_button);
    new GrpcTask(this)
              @Override
    }
    super.onCreate(savedInstanceState);
package io.grpc.helloworldexample;
    portEdit = (EditText) findViewById(R.id.port_edit_text);
  private static class GrpcTask extends AsyncTask<String, Void, String> {
        .hideSoftInputFromWindow(hostEdit.getWindowToken(), 0);
      }
      this.activityReference = new WeakReference<Activity>(activity);
      }
      TextView resultText = (TextView) activity.findViewById(R.id.grpc_response_text);
import android.widget.Button;
 *     http://www.apache.org/licenses/LICENSE-2.0
              public void onClick(View v) {
    protected String doInBackground(String... params) {
import io.grpc.examples.helloworld.GreeterGrpc;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        PrintWriter pw = new PrintWriter(sw);
    setContentView(R.layout.activity_helloworld);
import android.text.TextUtils;
      } catch (InterruptedException e) {
      String message = params[1];
        return reply.getMessage();
      try {
        GreeterGrpc.GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channel);
    }
    resultText = (TextView) findViewById(R.id.grpc_response_text);
    ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE))
        Thread.currentThread().interrupt();
        HelloRequest request = HelloRequest.newBuilder().setName(message).build();
 * Licensed under the Apache License, Version 2.0 (the "License");
        .execute(
    protected void onPostExecute(String result) {
        return;
    sendButton.setEnabled(false);
import io.grpc.examples.helloworld.HelloReply;
