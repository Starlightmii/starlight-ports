package com.oplus.vfxsdk.naive.coe.engine;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Material extends NativeObject {
    public final ArrayList a;
    public final ConcurrentLinkedQueue b;

    public Material(NativeEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.a = new ArrayList();
        this.b = new ConcurrentLinkedQueue();
        Object mLock = engine.mLock;
        Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
        synchronized (mLock) {
            try {
                this.mEngine = engine;
                if (engine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle);
                }
                this.mEngine.setNativeObjectLocked(this);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final native void nativeAddPass(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final native float nativeGetFloatProperty(long j, String str, long j2);

    @JvmStatic
    public static final native long nativeInit(long j);

    @JvmStatic
    private static final native <T> void nativeSetProperty(long j, String str, T[] tArr, boolean z, int i, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final native void nativeSetPropertyBatch(long j, ArrayList<ParameterEntry<?>> arrayList, long j2);

    public final Pass d(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.a;
        if (i < arrayList.size()) {
            return (Pass) arrayList.get(i);
        }
        return null;
    }

    public final void e(int i, String paraName, boolean z, Object... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        Object mLock = this.mLock;
        Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
        synchronized (mLock) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                nativeSetProperty(this.mNativeHandle, paraName, values, z, i, this.mEngine.mNativeHandle);
                Unit unit = Unit.a;
            }
        }
    }

    public final void f(String paraName, Object... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        Object mLock = this.mLock;
        Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
        synchronized (mLock) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                nativeSetProperty(this.mNativeHandle, paraName, values, false, 0, this.mEngine.mNativeHandle);
                Unit unit = Unit.a;
            }
        }
    }

    public final void g(int i, String paraName, boolean z, int i2, Object... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        Object mLock = this.mLock;
        Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
        synchronized (mLock) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                this.b.add(new ParameterEntry(i, paraName, z, i2, values));
            }
        }
    }

    public final void h(int i, String paraName, Object... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        Object mLock = this.mLock;
        Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
        synchronized (mLock) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                this.b.add(new ParameterEntry(i, paraName, false, 0, values));
            }
        }
    }
}
