import time
from datetime import datetime

# Take input from user
alarm_hour = int(input("Set alarm hour (0-23): "))
alarm_minute = int(input("Set alarm minute (0-59): "))

print(f"Alarm set for {alarm_hour:02d}:{alarm_minute:02d}")

# Infinite loop to check time
while True:
    now = datetime.now()
    
    if now.hour == alarm_hour and now.minute == alarm_minute:
        print("⏰ Alarm Ringing! Wake up!")
        break
    
    time.sleep(1)  # wait for 1 second
