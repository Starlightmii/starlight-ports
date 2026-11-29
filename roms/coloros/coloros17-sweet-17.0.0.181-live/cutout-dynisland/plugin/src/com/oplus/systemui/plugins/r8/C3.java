package com.oplus.systemui.plugins.r8;

import android.util.Log;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ COERenderer c;
    public final /* synthetic */ String d;
    public final /* synthetic */ NativeEngine e;

    public /* synthetic */ C3(COERenderer cOERenderer, String str, NativeEngine nativeEngine, int i) {
        this.b = i;
        this.c = cOERenderer;
        this.d = str;
        this.e = nativeEngine;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                COERenderer this$0 = this.c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String key = this.d;
                Intrinsics.checkNotNullParameter(key, "$key");
                NativeEngine engine = this.e;
                Intrinsics.checkNotNullParameter(engine, "$engine");
                Log.i("VFX:COE_LOGGER", this$0.getTAG() + "=>onAnimStart: java animator " + key);
                engine.onAnimStart(this$0.getLayerIndex(), key);
                break;
            default:
                COERenderer this$1 = this.c;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                String key2 = this.d;
                Intrinsics.checkNotNullParameter(key2, "$key");
                NativeEngine engine2 = this.e;
                Intrinsics.checkNotNullParameter(engine2, "$engine");
                Log.i("VFX:COE_LOGGER", this$1.getTAG() + "=>onAnimEnd: java animator " + key2);
                engine2.onAnimEnd(this$1.getLayerIndex(), key2);
                break;
        }
    }
}
