package com.hotelmanagement.async;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class AsyncExecutor {

    private static final ExecutorService EXECUTOR =
            Executors.newFixedThreadPool(5);

    private AsyncExecutor() {
    }

    public static ExecutorService getExecutor() {
        return EXECUTOR;
    }

    public static void shutdown() {

        if(!EXECUTOR.isShutdown()) {

            EXECUTOR.shutdown();

            System.out.println("Async Executor Shutdown");
        }
    }
}