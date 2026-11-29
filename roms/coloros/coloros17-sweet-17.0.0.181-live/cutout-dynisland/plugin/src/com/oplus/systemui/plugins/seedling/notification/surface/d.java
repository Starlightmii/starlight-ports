package com.oplus.systemui.plugins.seedling.notification.surface;

import android.view.View;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements View.OnAttachStateChangeListener {
    public final /* synthetic */ e b;

    public d(e eVar) {
        this.b = eVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        e eVar = this.b;
        i iVarA = e.a(eVar, view);
        if (iVarA != null) {
            o.t("Notification", "SurfaceViewProxy", "[onViewAttachedToWindow]cardKey=" + iVarA.b + ", tryBindService");
            b bVarD = eVar.d();
            bVarD.getClass();
            kotlinx.coroutines.a.d(bVarD.d, null, new IntentMessenger$tryBindService$1(bVarD, null), 3);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        e eVar = this.b;
        i iVarA = e.a(eVar, view);
        if (iVarA != null) {
            LinkedHashMap linkedHashMap = eVar.g;
            String str = iVarA.b;
            if (((i) linkedHashMap.remove(str)) != null) {
                view.removeOnAttachStateChangeListener(this);
            }
            o.t("Notification", "SurfaceViewProxy", "[onViewDetachedFromWindow] cardKey=" + str);
            int i = 0;
            iVarA.n(false);
            iVarA.m();
            LinkedHashMap linkedHashMap2 = eVar.f;
            if (linkedHashMap2.get(str) != null) {
                if (!linkedHashMap2.isEmpty()) {
                    Iterator it = linkedHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        if (((i) ((Map.Entry) it.next()).getValue()).c.isAttachedToWindow()) {
                            i++;
                        }
                    }
                }
                if (i == 1) {
                    o.t("Notification", "SurfaceViewProxy", "[onViewDetachedFromWindow] cardKey=" + str + ", unbindService");
                    eVar.d().g();
                }
            }
        }
    }
}
