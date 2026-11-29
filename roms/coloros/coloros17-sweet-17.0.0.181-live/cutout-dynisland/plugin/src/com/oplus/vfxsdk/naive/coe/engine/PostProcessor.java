package com.oplus.vfxsdk.naive.coe.engine;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class PostProcessor extends NativeObject {
    public PostProcessor(NativeEngine nativeEngine) {
        new ConcurrentHashMap();
        if (nativeEngine == null) {
            return;
        }
        synchronized (nativeEngine.mLock) {
            try {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle);
                }
                this.mEngine.setNativeObjectLocked(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static native void nativeAddEffect(long j, String str, Material material, long j2);

    private static native long nativeInit(long j);

    private static native void nativeSetBatchEnabled(long j, boolean z);

    private static native void nativeSetStandalone(long j, boolean z);

    public final void a(String str, Material material) {
        synchronized (this.mLock) {
            try {
                if (CheckHandle()) {
                    nativeAddEffect(this.mNativeHandle, str, material, this.mEngine.mNativeHandle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0) {
                    nativeSetBatchEnabled(j, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(boolean z) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0) {
                    nativeSetStandalone(j, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
