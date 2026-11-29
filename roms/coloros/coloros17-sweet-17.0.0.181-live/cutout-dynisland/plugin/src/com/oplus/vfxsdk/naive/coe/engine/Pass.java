package com.oplus.vfxsdk.naive.coe.engine;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class Pass extends NativeObject {
    public final RenderStateInfo a = new RenderStateInfo();
    public WeakReference b = null;

    public Pass(NativeEngine nativeEngine, String str, String str2, int i) {
        if (nativeEngine == null) {
            return;
        }
        synchronized (nativeEngine.mLock) {
            try {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, str, str2, true, i, null);
                }
                this.mEngine.setNativeObjectLocked(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static native long nativeInit(long j, String str, String str2, boolean z, int i, RenderStateInfo renderStateInfo);

    private static native void nativeSetRenderState(long j, RenderStateInfo renderStateInfo);

    private static native void nativeSetRenderTexture(long j, long j2, long j3);

    public final void a(int i) {
        synchronized (this.mLock) {
            try {
                this.a.setBlendDstFactorAlpha(i);
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeSetRenderState(j, this.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(int i) {
        synchronized (this.mLock) {
            try {
                this.a.setBlendSrcFactorAlpha(i);
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeSetRenderState(j, this.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(boolean z) {
        synchronized (this.mLock) {
            try {
                this.a.setBlendEnable(z);
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeSetRenderState(j, this.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(RenderTexture renderTexture) {
        synchronized (this.mLock) {
            try {
                if (this.mNativeHandle != 0 && CheckEngine()) {
                    nativeSetRenderTexture(this.mNativeHandle, renderTexture.mNativeHandle, this.mEngine.mNativeHandle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setBlendDstFactor(int i) {
        synchronized (this.mLock) {
            try {
                this.a.setBlendDstFactor(i);
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeSetRenderState(j, this.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setBlendSrcFactor(int i) {
        synchronized (this.mLock) {
            try {
                this.a.setBlendSrcFactor(i);
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeSetRenderState(j, this.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setParameter(String str, Object... objArr) {
        synchronized (this.mLock) {
            try {
                WeakReference weakReference = this.b;
                if (weakReference != null) {
                    ((Material) weakReference.get()).f(str, objArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
