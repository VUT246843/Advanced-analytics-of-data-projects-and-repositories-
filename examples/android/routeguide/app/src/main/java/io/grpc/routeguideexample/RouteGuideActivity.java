
        e.printStackTrace(pw);
            "Could not finish rpc within 1 minute, the server is likely down");
            // Sending further requests won't error, but they will just be thrown away.
          asyncStub.routeChat(
          new StreamObserver<RouteSummary>() {
            break;
    private String recordRoute(List<Point> points, int numPoints, RouteGuideStub asyncStub)
              request.getMessage(),
    /** Blocking unary call example. Calls getFeature and prints the response. */
      }
  @Override
          }
    routeChatButton.setEnabled(true);
    getFeatureButton = (Button) findViewById(R.id.get_feature_button);
          // Sleep for a bit before sending the next one.
    disableButtons();
    disableButtons();
  }

public class RouteGuideActivity extends AppCompatActivity {
    }
  private static class RouteChatRunnable implements GrpcRunnable {
            logs,
      return logs.toString();
        for (RouteNote request : requests) {
import java.util.List;
    private String routeChat(RouteGuideStub asyncStub)
      } catch (RuntimeException e) {
  private void disableButtons() {

    }
      }
    @Override
    private String getFeature(int lat, int lon, RouteGuideBlockingStub blockingStub)
                      "Got message \"{0}\" at {1}, {2}",
    @Override
  public void getFeature(View view) {
      logs.append(MessageFormat.format(msg, params));
package io.grpc.routeguideexample;
  private interface GrpcRunnable {
            RouteGuideUtil.getLatitude(feature.getLocation()),
      final CountDownLatch finishLatch = new CountDownLatch(1);

      try {
                  finishLatch.countDown();

  public void recordRoute(View view) {
    public String run(RouteGuideBlockingStub blockingStub, RouteGuideStub asyncStub)
import android.widget.EditText;
  }
              logs,
    public String run(RouteGuideBlockingStub blockingStub, RouteGuideStub asyncStub)

  private TextView resultText;
    setResultText("");


  private ManagedChannel channel;
    }

    }
    listFeaturesButton.setEnabled(false);
      if (RouteGuideUtil.exists(feature)) {
    public String run(RouteGuideBlockingStub blockingStub, RouteGuideStub asyncStub)
    /** Perform a grpcRunnable and return all the logs. */
          requestObserver.onNext(request);
import io.grpc.stub.StreamObserver;
    new GrpcTask(new ListFeaturesRunnable(), channel, this).execute();
                      logs,
    hostEdit = (EditText) findViewById(R.id.host_edit_text);
          Rectangle.newBuilder()
      StreamObserver<RouteSummary> responseObserver =
     * each response feature as it arrives.
        .setMessage(message)
  }
import android.widget.TextView;

                  appendLogs(logs, "Finished RouteChat");

                @Override
              finishLatch.countDown();

 *
        // Cancel RPC
  private Button recordRouteButton;

 * Licensed under the Apache License, Version 2.0 (the "License");
            public void onNext(RouteSummary summary) {
            @Override
          logs,
            "Found no feature at {0}, {1}",
      return logs.toString();
    String portStr = portEdit.getText().toString();
      } catch (RuntimeException e) {
              failed = t;
  private static RouteNote newNote(String message, int lat, int lon) {
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
      StreamObserver<RouteNote> requestObserver =
      }
    setResultText("");
import java.util.ArrayList;
  }
      Point request = Point.newBuilder().setLatitude(lat).setLongitude(lon).build();
  }
        throws InterruptedException, RuntimeException {
      // Mark the end of requests
        requestObserver.onError(e);
    }
    setContentView(R.layout.activity_routeguide);
        .build();
      this.channel = channel;
    /**
    @Override
    @Override
                  failed = t;
                public void onCompleted() {
      try {
      return listFeatures(400000000, -750000000, 420000000, -730000000, blockingStub);
            public void onError(Throwable t) {
import android.content.Context;
              appendLogs(
    if (params.length > 0) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      StreamObserver<Point> requestObserver = asyncStub.recordRoute(responseObserver);
      Iterator<Feature> features;
      final StringBuffer logs = new StringBuffer();
    getFeatureButton.setEnabled(false);
        throw e;
      } else {
import io.grpc.StatusRuntimeException;
    exitRouteGuideButton.setEnabled(true);
      Feature feature;
    channel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
      points.add(Point.newBuilder().setLatitude(407838351).setLongitude(-746143763).build());
    private Throwable failed;
    private String listFeatures(
import android.view.View;
  public void exitRouteGuide(View view) {
          if (finishLatch.getCount() == 0) {
      // Receiving happens asynchronously
            RouteGuideUtil.getLatitude(feature.getLocation()),
                  summary.getElapsedTime());
 * See the License for the specific language governing permissions and
     * features} with a variable delay in between. Prints the statistics when they are sent from the

  private void enableButtons() {
                }
                  "Finished trip with {0} points. Passed {1} features. "

        throw new RuntimeException(

        throw new RuntimeException(failed);
    recordRouteButton = (Button) findViewById(R.id.record_route_button);
      return getFeature(409146138, -746188906, blockingStub);
  private void setResultText(String text) {
        return;
    /**
      }
    listFeaturesButton.setEnabled(true);
    channel.shutdown();
  }
    }
          newNote("Second message", 0, 1),
    GrpcTask(GrpcRunnable grpcRunnable, ManagedChannel channel, RouteGuideActivity activity) {
            }
import io.grpc.routeguideexample.RouteGuideGrpc.RouteGuideStub;
    portEdit.setEnabled(true);
                  summary.getPointCount(),
              request.getLocation().getLongitude());
                @Override
import io.grpc.ManagedChannel;
 * you may not use this file except in compliance with the License.
        StringWriter sw = new StringWriter();
      activity.setResultText(result);
 * limitations under the License.
    }
    protected void onPostExecute(String result) {

      StringBuffer logs = new StringBuffer("Result: ");
import io.grpc.ManagedChannelBuilder;
      requestObserver.onCompleted();
        throw e;
        throws Exception {
      if (failed != null) {
        appendLogs(logs, feature.toString());
     * Async client-streaming example. Sends {@code numPoints} randomly chosen points from {@code
  private static class GetFeatureRunnable implements GrpcRunnable {
import android.text.method.ScrollingMovementMethod;
      if (activity == null) {
    return RouteNote.newBuilder()
                      note.getLocation().getLatitude(),
            // RPC completed or errored before we finished sending.
    startRouteGuideButton = (Button) findViewById(R.id.start_route_guide_button);
    disableButtons();
          hiLon);
                      note.getMessage(),
        int lowLat, int lowLon, int hiLat, int hiLon, RouteGuideBlockingStub blockingStub)

  private static class ListFeaturesRunnable implements GrpcRunnable {
        for (int i = 0; i < numPoints; ++i) {
 * You may obtain a copy of the License at
  private Button exitRouteGuideButton;
    resultText.setText(text);
    String host = hostEdit.getText().toString();
      if (!finishLatch.await(1, TimeUnit.MINUTES)) {
        RouteNote[] requests = {

        };


          newNote("Third message", 1, 0),
                public void onNext(RouteNote note) {
import java.util.Random;
            @Override
    protected String doInBackground(Void... nothing) {
import android.text.TextUtils;
      points.add(Point.newBuilder().setLatitude(408122808).setLongitude(-743999179).build());
    routeChatButton = (Button) findViewById(R.id.route_chat_button);
    resultText.setMovementMethod(new ScrollingMovementMethod());

        return "Failed... :\n" + sw;
      }
    }
        throws StatusRuntimeException {

     * Blocking server-streaming example. Calls listFeatures with a rectangle of interest. Prints

      return recordRoute(points, 5, asyncStub);
    private final ManagedChannel channel;
}
     * server.
        throw new RuntimeException(failed);
    portEdit = (EditText) findViewById(R.id.port_edit_text);
  }
    private final GrpcRunnable grpcRunnable;
                      + "Travelled {2} meters. It took {3} seconds.",
                }
              .build();
              });
            public void onCompleted() {
import java.text.MessageFormat;
              finishLatch.countDown();
        PrintWriter pw = new PrintWriter(sw);
      while (features.hasNext()) {
      appendLogs(logs, "*** GetFeature: lat={0} lon={1}", lat, lon);
        throw new RuntimeException(
          requestObserver.onNext(point);
  protected void onCreate(Bundle savedInstanceState) {
          "*** ListFeatures: lowLat={0} lowLon={1} hiLat={2} hiLon={3}",

            feature.getName(),
    public String run(RouteGuideBlockingStub blockingStub, RouteGuideStub asyncStub)
        }
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    new GrpcTask(new GetFeatureRunnable(), channel, this).execute();
import java.util.concurrent.CountDownLatch;
        // Cancel RPC
      appendLogs(logs, "*** RouteChat");
      return routeChat(asyncStub);
     * Bi-directional example, which can only be asynchronous. Send some chat messages, and print
      }
                RouteGuideGrpc.newBlockingStub(channel), RouteGuideGrpc.newStub(channel));
import java.util.concurrent.TimeUnit;
              RouteGuideUtil.getLatitude(point),

    }
     */
                @Override
    setResultText("");
    exitRouteGuideButton = (Button) findViewById(R.id.exit_route_guide_button);
import android.widget.Button;
    /**
import java.lang.ref.WeakReference;
              appendLogs(logs, "Finished RecordRoute");
      appendLogs(logs, "*** RecordRoute");
      this.grpcRunnable = grpcRunnable;
      return logs.toString();
        String logs =
  private EditText hostEdit;
  private static class RecordRouteRunnable implements GrpcRunnable {

  }
      }

      activity.enableButtons();
    portEdit.setEnabled(false);
  private Button getFeatureButton;
     */
    private Throwable failed;
      RouteGuideActivity activity = activityReference.get();
    disableButtons();
            @Override
        throws Exception {
  }
    hostEdit.setEnabled(false);
                      note.getLocation().getLongitude());
      logs.append(msg);
    new GrpcTask(new RouteChatRunnable(), channel, this).execute();
    } else {
  private Button startRouteGuideButton;
  public void listFeatures(View view) {
              new StreamObserver<RouteNote>() {
 * Copyright 2016 The gRPC Authors
        // Send numPoints points randomly selected from the points list.
                  appendLogs(
        throws StatusRuntimeException {
        requestObserver.onError(e);
            logs,
                public void onError(Throwable t) {
        return "Success!\n" + logs;

        .setLocation(Point.newBuilder().setLatitude(lat).setLongitude(lon).build())
            "Could not finish rpc within 1 minute, the server is likely down");
            RouteGuideUtil.getLongitude(feature.getLocation()));
      return logs.toString();
      Rectangle request =
        }
    String run(RouteGuideBlockingStub blockingStub, RouteGuideStub asyncStub) throws Exception;
          appendLogs(
    super.onCreate(savedInstanceState);
    @Override
                  finishLatch.countDown();
    startRouteGuideButton.setEnabled(true);
  }
import java.io.StringWriter;
 */
        throws Exception {
      // Receiving happens asynchronously
    startRouteGuideButton.setEnabled(false);
import java.util.Iterator;
    @Override
      appendLogs(
              .setLo(Point.newBuilder().setLatitude(lowLat).setLongitude(lowLon).build())
  }
        pw.flush();
 * Unless required by applicable law or agreed to in writing, software
    int port = TextUtils.isEmpty(portStr) ? 0 : Integer.valueOf(portStr);
            "Found feature called \"{0}\" at {1}, {2}",

          hiLat,
  private static void appendLogs(StringBuffer logs, String msg, Object... params) {

    exitRouteGuideButton.setEnabled(false);

      }

      points.add(Point.newBuilder().setLatitude(413628156).setLongitude(-749015468).build());
              logs,
    }
    resultText = (TextView) findViewById(R.id.result_text);
    getFeatureButton.setEnabled(true);

    hostEdit.setEnabled(true);
            }
          appendLogs(
      List<Point> points = new ArrayList<>();
                  summary.getDistance(),
      requestObserver.onCompleted();
    disableButtons();
  private static class GrpcTask extends AsyncTask<Void, Void, String> {
      final StringBuffer logs = new StringBuffer();
import androidx.appcompat.app.AppCompatActivity;
      if (failed != null) {



        throws Exception {
 *
    disableButtons();
 *
          newNote("Fourth message", 1, 1)
      features = blockingStub.listFeatures(request);
  }
    listFeaturesButton = (Button) findViewById(R.id.list_features_button);
  public void startRouteGuide(View view) {
                  logs,
        .hideSoftInputFromWindow(hostEdit.getWindowToken(), 0);
              request.getLocation().getLatitude(),
import android.os.Bundle;
import android.os.AsyncTask;
  private Button routeChatButton;

     * any chat messages that are sent from the server.
    new GrpcTask(new RecordRouteRunnable(), channel, this).execute();
          Thread.sleep(rand.nextInt(1000) + 500);
                }


            grpcRunnable.run(
      } catch (Exception e) {
  }
            RouteGuideUtil.getLongitude(feature.getLocation()));

        throws InterruptedException, RuntimeException {
      // Mark the end of requests
  }

              RouteGuideUtil.getLongitude(point));
    ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE))
      StringBuffer logs = new StringBuffer();
    }

      if (!finishLatch.await(1, TimeUnit.MINUTES)) {
        Random rand = new Random();
    private final WeakReference<RouteGuideActivity> activityReference;
      final CountDownLatch finishLatch = new CountDownLatch(1);
import java.io.PrintWriter;
  }
  private Button listFeaturesButton;
    routeChatButton.setEnabled(false);
              "Visiting point {0}, {1}",
  }
              "Sending message \"{0}\" at {1}, {2}",
import io.grpc.routeguideexample.RouteGuideGrpc.RouteGuideBlockingStub;
          lowLon,
              .setHi(Point.newBuilder().setLatitude(hiLat).setLongitude(hiLon).build())
  }

          lowLat,
        appendLogs(
    setResultText("");
  public void routeChat(View view) {
    enableButtons();
    recordRouteButton.setEnabled(false);

  private EditText portEdit;
          int index = rand.nextInt(points.size());
          };
      try {
    }
        Feature feature = features.next();
import android.view.inputmethod.InputMethodManager;
          Point point = points.get(index);
    recordRouteButton.setEnabled(true);
      feature = blockingStub.getFeature(request);
      }
            }
/*
      this.activityReference = new WeakReference<RouteGuideActivity>(activity);
                  summary.getFeatureCount(),
          newNote("First message", 0, 0),
    logs.append("\n");
        appendLogs(
     */

