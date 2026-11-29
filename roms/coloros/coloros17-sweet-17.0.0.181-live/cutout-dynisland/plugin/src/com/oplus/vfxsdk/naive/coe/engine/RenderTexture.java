package com.oplus.vfxsdk.naive.coe.engine;

/* JADX INFO: loaded from: classes2.dex */
public class RenderTexture extends Texture {
    public RenderTexture(NativeEngine nativeEngine, int i, int i2) {
        if (nativeEngine == null) {
            return;
        }
        synchronized (nativeEngine.mLock) {
            try {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    TexCreateInfo[] texCreateInfoArr = {new TexCreateInfo()};
                    texCreateInfoArr[0].setWidth(i);
                    texCreateInfoArr[0].setHeight(i2);
                    texCreateInfoArr[0].setFilterMode(TexCreateInfo.FilterMode.LINEAR);
                    texCreateInfoArr[0].setWrapMode(TexCreateInfo.WrapMode.CLAMP);
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, texCreateInfoArr);
                }
                this.mEngine.setNativeObjectLocked(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static native long nativeInit(long j, TexCreateInfo[] texCreateInfoArr);

    @Override // com.oplus.vfxsdk.naive.coe.engine.Texture, com.oplus.vfxsdk.naive.coe.engine.NativeObject
    public final void release() {
        releaseWithCtx(true);
    }
}
