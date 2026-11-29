package com.oplus.vfxsdk.naive.coe.engine;

/* JADX INFO: loaded from: classes2.dex */
public class Transform extends NativeObject {
    public Transform(NativeEngine nativeEngine) {
        if (nativeEngine == null || !nativeEngine.CheckHandle()) {
            return;
        }
        this.mNativeHandle = nativeInit(nativeEngine.mNativeHandle, null);
        this.mEngine = nativeEngine;
        nativeEngine.setNativeObjectLocked(this);
    }

    private static native long nativeInit(long j, float[] fArr);

    private static native void nativeSetEuler(long j, float f, float f2, float f3);

    private static native void nativeSetPosition(long j, float f, float f2, float f3);

    private static native void nativeSetScale(long j, float f, float f2, float f3);

    public final void a(float f, float f2, float f3) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0) {
                    nativeSetEuler(j, f, f2, f3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(float f, float f2) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0) {
                    nativeSetPosition(j, f, f2, 0.0f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(float f, float f2) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0) {
                    nativeSetScale(j, f, f2, 1.0f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
