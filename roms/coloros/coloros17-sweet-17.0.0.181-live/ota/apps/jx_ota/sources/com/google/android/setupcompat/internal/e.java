package com.google.android.setupcompat.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5940a;

    static {
        int[] iArr = new int[SetupCompatServiceProvider$State.values().length];
        f5940a = iArr;
        try {
            iArr[SetupCompatServiceProvider$State.CONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5940a[SetupCompatServiceProvider$State.SERVICE_NOT_USABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5940a[SetupCompatServiceProvider$State.BIND_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f5940a[SetupCompatServiceProvider$State.DISCONNECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f5940a[SetupCompatServiceProvider$State.BINDING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f5940a[SetupCompatServiceProvider$State.REBIND_REQUIRED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f5940a[SetupCompatServiceProvider$State.NOT_STARTED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
