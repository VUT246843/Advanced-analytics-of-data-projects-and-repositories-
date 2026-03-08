   # Timeout after 5 minutes.
   let "failcounter += 1"
      exit 1
      echo "Can not find device after 5 minutes..."
   if [[ $failcounter -gt 300 ]]; then


until [[ "$bootanim" =~ "stopped" ]]; do
   bootanim=`adb -e shell getprop init.svc.bootanim 2>&1`
echo "Waiting for emulator to start..."
#!/bin/bash
   sleep 1
   fi
bootanim=""
done
failcounter=0
