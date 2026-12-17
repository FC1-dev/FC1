package com.flonker.fc1;

import java.util.Arrays;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class FC1PerformanceMonitor {
    private static final int SAMPLE_COUNT = 120;

    private final long[] frameTimes = new long[SAMPLE_COUNT];

    private int next;
    private int count;
    private long previousFrame;

    private double averageMs;
    private double percentile99Ms;

    @SubscribeEvent
    public void onHud(RenderGameOverlayEvent.Text event) {
        long now = System.nanoTime();

        if (previousFrame != 0L) {
            long elapsed = now - previousFrame;

            if (elapsed > 0L && elapsed < 1000000000L) {
                frameTimes[next] = elapsed;
                next = (next + 1) % SAMPLE_COUNT;

                if (count < SAMPLE_COUNT) {
                    count++;
                }

                calculate();
            }
        }

        previousFrame = now;
    }

    private void calculate() {
        long total = 0L;
        long[] copy = new long[count];

        for (int i = 0; i < count; i++) {
            copy[i] = frameTimes[i];
            total += frameTimes[i];
        }

        averageMs = (total / (double) count) / 1000000.0D;

        Arrays.sort(copy);

        int index = Math.max(0,
            (int) Math.ceil(count * 0.99D) - 1);

        percentile99Ms = copy[index] / 1000000.0D;
    }

    public double getAverageMs() {
        return averageMs;
    }

    public double getOnePercentLowMs() {
        return percentile99Ms;
    }

    public int getEstimatedFps() {
        return averageMs <= 0.0D
            ? 0 : (int) Math.round(1000.0D / averageMs);
    }

    public int getOnePercentLowFps() {
        return percentile99Ms <= 0.0D
            ? 0 : (int) Math.floor(1000.0D / percentile99Ms);
    }

    public boolean hasSamples() {
        return count > 0;
    }
}
