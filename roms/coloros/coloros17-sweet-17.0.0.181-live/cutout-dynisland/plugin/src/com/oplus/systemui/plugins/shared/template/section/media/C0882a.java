package com.oplus.systemui.plugins.shared.template.section.media;

import android.graphics.Color;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.F3;
import com.oplus.systemui.plugins.r8.G3;
import com.oplus.vfxsdk.rsview.COEShadowDrawable$StatusType;
import com.oplus.wrapper.os.SystemProperties;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0882a {
    public View b;
    public G3 c;
    public int e;
    public int f;
    public int g;
    public int h;
    public final int a = SystemProperties.getInt("persist.systemui.flow_fps", 30);
    public boolean d = true;

    public static void a(G3 g3, String str, Color color) {
        g3.b(str, Float.valueOf(color.red()), Float.valueOf(color.green()), Float.valueOf(color.blue()), Float.valueOf(color.alpha()));
    }

    public final void b(boolean z) {
        this.d = z;
        com.oplus.systemui.plugins.common.util.o.d("Template", "FlowColorShaderAdapter", AbstractC0517rj.j("setAnimStart start=", z), null, 8);
        if (!z) {
            G3 g3 = this.c;
            if (g3 != null) {
                g3.c();
                return;
            }
            return;
        }
        G3 g4 = this.c;
        if (g4 != null) {
            View view = this.b;
            Log.i("VFX:COE_LOGGER", "COE:ShadowDrawable=>start");
            if (g4.k != COEShadowDrawable$StatusType.STOP) {
                return;
            }
            g4.k = COEShadowDrawable$StatusType.RUNNING;
            g4.h = new WeakReference(view);
            if (view != null) {
                F3 f3 = new F3(0, g4);
                g4.i = f3;
                Intrinsics.checkNotNull(f3);
                view.addOnAttachStateChangeListener(f3);
            }
            Choreographer.getInstance().postFrameCallback(g4.m);
        }
    }
}
