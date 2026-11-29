package com.oplus.systemui.plugins.r8;

import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class F3 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ F3(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(v, "v");
                Log.i("VFX:COE_LOGGER", "COE:ShadowDrawable=>Host onViewAttachedToWindow");
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(v, "v");
                Log.i("VFX:COE_LOGGER", "COE:ShadowDrawable=>Host onViewDetachedFromWindow");
                ((G3) this.c).c();
                break;
            case 1:
                T5 t5 = (T5) this.c;
                ViewTreeObserver viewTreeObserver = t5.y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        t5.y = v.getViewTreeObserver();
                    }
                    t5.y.removeGlobalOnLayoutListener(t5.j);
                }
                v.removeOnAttachStateChangeListener(this);
                break;
            default:
                Fm fm = (Fm) this.c;
                ViewTreeObserver viewTreeObserver2 = fm.p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        fm.p = v.getViewTreeObserver();
                    }
                    fm.p.removeGlobalOnLayoutListener(fm.j);
                }
                v.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
