package com.oplus.vfxsdk.naive.coe.engine;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class Mesh extends NativeObject {
    public static final ByteBuffer a;

    static {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(1024).order(ByteOrder.nativeOrder());
        a = byteBufferOrder;
        float[] fArr = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f};
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
        float[] fArr3 = {0.0f, 0.0f, 1.0f};
        int[] iArr = {0, 0, 0, 1, 1, 0, 2, 2, 0, 2, 2, 0, 3, 3, 0, 0, 0, 0};
        byteBufferOrder.limit(1024);
        byteBufferOrder.putInt(4);
        for (int i = 0; i < 12; i++) {
            a.putFloat(fArr[i]);
        }
        a.putInt(4);
        for (int i2 = 0; i2 < 8; i2++) {
            a.putFloat(fArr2[i2]);
        }
        a.putInt(1);
        for (int i3 = 0; i3 < 3; i3++) {
            a.putFloat(fArr3[i3]);
        }
        a.putInt(2);
        for (int i4 = 0; i4 < 18; i4++) {
            a.putInt(iArr[i4]);
        }
        a.flip();
    }

    public Mesh(NativeEngine nativeEngine, ByteBuffer byteBuffer) {
        if (nativeEngine == null) {
            return;
        }
        synchronized (nativeEngine.mLock) {
            try {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, byteBuffer);
                }
                this.mEngine.setNativeObjectLocked(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static native long nativeInit(long j, ByteBuffer byteBuffer);

    private static native void nativeUpdateMesh(long j, ByteBuffer byteBuffer);

    public final void updateMesh(ByteBuffer byteBuffer) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeUpdateMesh(j, byteBuffer);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
