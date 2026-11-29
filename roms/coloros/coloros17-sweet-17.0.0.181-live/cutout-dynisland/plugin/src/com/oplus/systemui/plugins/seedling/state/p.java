package com.oplus.systemui.plugins.seedling.state;

import com.android.systemui.plugins.statusbar.SysUiStateController;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p implements SysUiStateController.ISysUiStateListener {
    public final /* synthetic */ q a;

    public p(q qVar) {
        this.a = qVar;
    }

    public final void onBrickModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onBrickModeChanged isBrickMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (nVar.d != z) {
            nVar.d = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onBrickModeChanged(z);
            }
        }
    }

    public final void onChildrenModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onChildrenModeChanged isChildrenMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (nVar.c != z) {
            nVar.c = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onChildrenModeChanged(z);
            }
        }
    }

    public final void onDeepBrickModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onDeepBrickModeChanged isDeepBrickMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (nVar.f != z) {
            nVar.f = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onDeepBrickModeChanged(z);
            }
        }
    }

    public final void onFullscreenStateChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onFullscreenStateChanged isFullscreen: ", z), null, 8);
        q qVar = this.a;
        com.oplus.systemui.plugins.baseservice.g gVar = qVar.c;
        if (z != gVar.e) {
            gVar.e = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onFullscreenStateChanged(z);
            }
        }
    }

    public final void onGameModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onGameModeChanged gameMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (z != nVar.h) {
            nVar.h = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onGameModeChanged(z);
            }
        }
    }

    public final void onLightBrickModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onLightBrickModeChanged lightBrickMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (nVar.e != z) {
            nVar.e = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onLightBrickModeChanged(z);
            }
        }
    }

    public final void onOneHandedModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onOneHandedModeChanged gameMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (z != nVar.i) {
            nVar.i = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onOneHandedModeChanged(z);
            }
        }
    }

    public final void onQSExpandedChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onQSExpandedChanged isExpanded: ", z), null, 8);
        com.oplus.systemui.plugins.common.util.n.a.removeCallbacksAndMessages("SysUiStateHelper_QS_EXPANDED");
        q qVar = this.a;
        if (z != qVar.c.c) {
            com.oplus.systemui.plugins.common.util.n.b("SysUiStateHelper_QS_EXPANDED", 0L, "SysUiStateHelper", new com.oplus.systemui.livealert.classic.origin.h(z, qVar, 6));
        }
    }

    public final void onSimpleModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onSimpleModeChanged isSimpleMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (nVar.g != z) {
            nVar.g = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onSimpleModeChanged(z);
            }
        }
    }

    public final void onStatusBarStateChanged(int i) {
        q qVar = this.a;
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", "onStateChanged: " + i + " " + qVar.a, null, 8);
        boolean z = qVar.a;
        com.oplus.systemui.plugins.baseservice.g gVar = qVar.c;
        if (!z) {
            gVar.b = i > 0;
            Iterator it = qVar.f.iterator();
            while (it.hasNext()) {
                ((e) it.next()).h(gVar.b);
            }
        }
        if (gVar.j != i) {
            gVar.j = i;
            Iterator it2 = qVar.e.iterator();
            while (it2.hasNext()) {
                ((f) it2.next()).c(gVar.j, gVar.b);
            }
        }
    }

    public final void onSuperPowerModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onSuperPowerModeChanged isSuperPowerMode: ", z), null, 8);
        q qVar = this.a;
        n nVar = qVar.b;
        if (nVar.a != z) {
            nVar.a = z;
            Iterator it = qVar.e.iterator();
            while (it.hasNext()) {
                ((f) it.next()).onSuperPowerModeChanged(z);
            }
        }
    }
}
