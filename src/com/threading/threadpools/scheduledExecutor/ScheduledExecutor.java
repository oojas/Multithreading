package com.threading.threadpools.scheduledExecutor;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutor {
    public static void main(String[] args) {
        ScheduledExecutorService executorService= Executors.newScheduledThreadPool(4);
        executorService.schedule(()->System.out.println("Task executed after 5 secs...."),5, TimeUnit.SECONDS);
        executorService.shutdown();

        ScheduledExecutorService scheduledExecutorService=Executors.newScheduledThreadPool(9);
        scheduledExecutorService.scheduleAtFixedRate(()->System.out.println("Task executed........."),5,5,TimeUnit.SECONDS);
        // if we will use normal shutdown then the tasks will not even get in a queue because there is an initial delay. In order for the tasks to properly
        // be done and then let the service shutdown after a given interval we will schedule the shutdown.
        scheduledExecutorService.schedule(scheduledExecutorService::shutdown,20,TimeUnit.SECONDS);

    }
}
