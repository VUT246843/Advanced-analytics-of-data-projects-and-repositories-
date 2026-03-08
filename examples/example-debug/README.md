| socket     |     \<socket ID>     | Displays socket states in a human readable way.   |

```bash
State:             READY                                                                        
Socket ID:                       19                         

Created Time:                        
```text
Last Local Stream Created:                                  

#### Getting details for a service
<br><br>
bin/grpcdebug/grpcdebug localhost:50051 channelz channels


Listen Addresses:    [[::]:50051]   
bin/grpcdebug/grpcdebug localhost:50051 channelz channel 3
Target:            [[[localhost/127.0.0.1:50051]/{}], [[localhost/0:0:0:0:0:0:0:1:50051]/{}]]   
```bash
example.
$ mvn verify
11          127.0.0.1:48536->127.0.0.1:50051   16/16/0                             12/12                     
```
This creates the script
```

IP_TRANSPARENT                                                                     false                                                                         
Keep Alives Sent:                0                          
AUTO_CLOSE                                                                         true                                                                          

```
```

If you prefer to use Maven:
```
(https://github.com/grpc-ecosystem/grpcdebug/releases/latest) (recommended) or
$ ../gradlew installDist
debug enabled client
Generally, you will start with either `servers` or `channels` and then work down
Subchannel ID:     10                                                                           
Output
1. Build the hello-world example client. See [the examples README](../README.md)
SO_SNDBUF                                                                          2626560                                                                       
$ ./build/install/example-debug/bin/hello-world-debuggable-client
```text
servers, then this table will be empty.

The example requires grpc-java to already be built. You are strongly encouraged
Last Message Sent Created:                                  
Target:            localhost:50051   
SO_LINGER                                                                          [type.googleapis.com/grpc.channelz.v1.SocketOptionLinger]:{}                  
```text
RCVBUF_ALLOCATOR                                                                   io.grpc.netty.shaded.io.netty.channel.AdaptiveRecvByteBufAllocator@360691a0   

```
MAX_MESSAGES_PER_READ                                                              16                                                                            
```bash
---
$ ../build/install/examples/bin/hello-world-client
hostname. It demonstrates usage of the AdminInterface and the grpcdebug
| subchannel |        \<id>         | Display subchannel states in human readable way.  |
ALLOCATOR                                                                          PooledByteBufAllocator(directByDefault: true)                                 
1. Optional:  Build the hello-world-debug example client.
Output
```
$ # In another terminal run the client (from the examples directory)
### Build the example
WRITE_BUFFER_LOW_WATER_MARK                                                        32768                                                                         

SO_KEEPALIVE                                                                       true                                                                          
| channel    | \<channel id or URL> | Display channel states in a human readable way.   |
follow the README.md to build it yourself.
|:-----------|:--------------------:|:--------------------------------------------------|
SINGLE_EVENTEXECUTOR_PER_GROUP                                                     true                                                                          
SO_REUSEADDR                                                                       true                                                                          
| channels   |                      | Lists client channels for the target application. |
MESSAGE_SIZE_ESTIMATOR                                                             io.grpc.netty.shaded.io.netty.channel.DefaultMessageSizeEstimator@48d475b6    
Server Id:           2              
bin/grpcdebug/grpcdebug localhost:50051 channelz socket 19

io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#TCP_NOTSENT_LOWAT   0                                                                             
WRITE_SPIN_COUNT                                                                   16                                                                            
can either download [the latest built version]


```
Subchannel ID   Target                                               State     Calls(Started/Succeeded/Failed)   CreatedTime   
10              [[[localhost/127.0.0.1:50051]/{}], [[localhost/0:0   READY     16/16/0                                                                                
Calls Succeeded:   16                                                                           
Channel ID   Target            State     Calls(Started/Succeeded/Failed)   Created Time   
2. Build the debuggable server and client. From the
| server     |     \<server ID>     | Displays server state in a human readable way.    |
Calls Failed:      0                 
| servers    |                      | Lists servers in a human readable way.            |
Server ID   Listen Addresses   Calls(Started/Succeeded/Failed)   Last Call Started   


$ mvn exec:java -Dexec.mainClass=io.grpc.examples.helloworld.HelloWorldClient
Calls Started:     16                                                                           
Socket Options Name                                                                Value                                                                         
Streams Succeeded:               0                          
currently connected clients

Simple client
Last Remote Stream Created:      now                        
still see results on the server. However, if you want to get debug information
Socket ID   Local->Remote                      Streams(Started/Succeeded/Failed)   Messages(Sent/Received)   
[grpc-ecosystem/grpcdebug](https://github.com/grpc-ecosystem/grpcdebug). You
Command
### Running the grpcdebug tool
#### Usage
```bash
to check out a git release tag, since there will already be a build of grpc
to the details
Calls Started:       33             
`build/install/example-debug/bin/hostname-debuggable-server` that runs the
commandline tool.
available. Otherwise, you must follow [COMPILING](../../COMPILING.md).
```
SO_RCVBUF                                                                          131072                                                                        
   See [the examples README](../README.md)
This will show you the server ids with their activity
IP_TOS                                                                             0                                                                             
MAX_MESSAGES_PER_WRITE                                                             2147483647                                                                    
## Using grpcdebug
### Maven
```bash
```
channelz and health services.

$ ./build/install/example-debug/bin/hostname-debuggable-server
ALLOW_HALF_CLOSURE                                                                 false                                                                         
The source code is located in a github project

Calls Succeeded:     29             


19          [::1]:50051->[::1]:39834   4/3/0                               3/4
---
# gRPC Debug Example

Calls Started:     16                

io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#TCP_KEEPINTVL       75                                                                            

Note:  If you have a simple server that doesn't use gRPC clients to contact other


```text
```

   `grpc-java/examples/example-debug` directory run:
```text
WRITE_BUFFER_HIGH_WATER_MARK                                                       65536                                                                         
Address:                         [::1]:50051->[::1]:50094   
Note:  You can use the standard hello-world client with no debugging enabled and
TCP_FASTOPEN_CONNECT                                                               false                                                                         
Streams Started:                 1                          
```

io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#TCP_QUICKACK        false                                                                         
```bash
```bash

Command
```bash
bin/grpcdebug/grpcdebug localhost:50051 channelz server 2

io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#TCP_KEEPCNT         9                                                                             

This will show a lot of gRPC internal information
Calls Failed:        3              
```

1            localhost:50051   READY     34/34/0                                          
Last Call Started:   now

---
```
#### Displaying details of a gRPC client subchannel
Remote Flow Control Window:      1048569

The output will include more communication details and will show socket ids for
#### Getting overall server info
| Command    |       Argument       | Description                                       |
io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#TCP_CORK            false                                                                         
grpcdebug is a tool that has been created to access the metrics from the
<br>
TCP_NODELAY                                                                        true                                                                          
And in a different terminal window run the client.
The debug example uses a Hello World style server whose response includes its
$ mvn exec:java -Dexec.mainClass=io.grpc.examples.debug.HostnameServer
`grpcdebug <target address> [flags] channelz <command> [argument]`
bin/grpcdebug/grpcdebug localhost:50051 channelz subchannel 10
```

io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#TCP_KEEPIDLE        7200                                                                          
To run the debug example, run:
Calls Succeeded:   16                
Output
```text   
2           [[::]:50051]       38/34/3                           now                 
#### Displaying the list of gRPC client channels
```
```bash

Socket ID   Local->Remote              Streams(Started/Succeeded/Failed)   Messages(Sent/Received)   
TCP_MD5SIG                                                                         null                                                                          
```bash
$ cd ..
CONNECT_TIMEOUT_MILLIS                                                             30000                                                                         
Messages Received:               1                          
2. Run in this directory:
Channel ID:        3                 

### Installing the grpcdebug tool
#### Displaying detailed info for a server side connection (socket)
Created Time:                                                                                   
Command
Messages Sent:                   0                          
Last Message Received Created:   now                        
Local Flow Control Window:       65535                      
```
#### Displaying details of a gRPC client channel
State:             READY             
bin/grpcdebug/grpcdebug localhost:50051 channelz servers
---
$ # Run the server (from the example-debug directory)
io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#SO_BUSY_POLL        0                                                                             
```bash
Calls Failed:      0                                                                            
Streams Failed:                  0                          
io.grpc.netty.shaded.io.netty.channel.epoll.EpollChannelOption#EPOLL_MODE          EDGE_TRIGGERED                                                                

AUTO_READ                                                                          true                                                                          
about the client you need to run the hello-world-debuggable client.
3            localhost:50051   READY     16/16/0
WRITE_BUFFER_WATER_MARK                                                            WriteBufferWaterMark(low: 32768, high: 65536)                                 
