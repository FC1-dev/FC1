package com.flonker.fc1;

/**
 * Runtime settings for FC1's conservative optimization controls.
 * Settings are session-only in this first implementation.
 */
public final class FC1OptimizationSettings {
    public static final int POTATO = 0;
    public static final int LOW = 1;
    public static final int BALANCED = 2;
    public static final int HIGH_FPS = 3;
    public static final int CUSTOM = 4;

    public static int profile = BALANCED;
    public static boolean entityDistanceCulling = true;
    public static boolean performanceHud = true;
    public static int particleMode = 1; // vanilla: 0 all, 1 decreased, 2 minimal

    private FC1OptimizationSettings() {}

    public static String getProfileName() {
        switch (profile) {
            case POTATO: return "POTATO";
            case LOW: return "LOW";
            case HIGH_FPS: return "HIGH FPS";
            case CUSTOM: return "CUSTOM";
            default: return "BALANCED";
        }
    }

    public static double getEntityDistance() {
        switch (profile) {
            case POTATO: return 16.0D;
            case LOW: return 24.0D;
            case HIGH_FPS: return 32.0D;
            case CUSTOM: return 32.0D;
            default: return 48.0D;
        }
    }

    public static void applyProfile(int selected) {
        profile = selected;
        switch (selected) {
            case POTATO:
                entityDistanceCulling = true;
                particleMode = 2;
                break;
            case LOW:
                entityDistanceCulling = true;
                particleMode = 1;
                break;
            case BALANCED:
                entityDistanceCulling = true;
                particleMode = 1;
                break;
            case HIGH_FPS:
                entityDistanceCulling = true;
                particleMode = 2;
                break;
            case CUSTOM:
                // Preserve the user's manually selected switches.
                break;
            default:
                profile = BALANCED;
                entityDistanceCulling = true;
                particleMode = 1;
        }
    }
}
