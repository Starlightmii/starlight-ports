package com.oplus.systemui.plugins.seedling.capsule.data.repo;

import android.view.View;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.seedling.data.interactor.m;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.data.interactor.r;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final /* synthetic */ n a;

    public /* synthetic */ c(n nVar) {
        this.a = nVar;
    }

    public Boolean a(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        com.oplus.systemui.plugins.livealert.lib.h hVarE = this.a.E(ViewSize.c);
        if (hVarE != null) {
            return hVarE.performClick(map);
        }
        return null;
    }

    public boolean b(Map map) {
        Boolean boolPerformClick;
        Intrinsics.checkNotNullParameter(map, "map");
        ViewSize viewSize = ViewSize.e;
        n nVar = this.a;
        com.oplus.systemui.plugins.livealert.lib.h hVarE = nVar.E(viewSize);
        if (nVar.I()) {
            com.oplus.systemui.plugins.common.util.n.a.postDelayed(new x(21, this), 500L);
        }
        if (hVarE == null || (boolPerformClick = hVarE.performClick(map)) == null) {
            return false;
        }
        return boolPerformClick.booleanValue();
    }

    public void c() {
        m.o.b(this.a, true);
    }

    public View d() {
        com.oplus.systemui.plugins.livealert.lib.h hVarE = this.a.E(ViewSize.c);
        if (hVarE != null) {
            return hVarE.f(true);
        }
        return null;
    }

    public View e() {
        com.oplus.systemui.plugins.livealert.lib.h hVarE = this.a.E(ViewSize.e);
        if (hVarE != null) {
            return hVarE.f(true);
        }
        return null;
    }

    public View f() {
        com.oplus.systemui.plugins.livealert.lib.h hVarE = this.a.E(ViewSize.c);
        if (hVarE != null) {
            return hVarE.f(true);
        }
        return null;
    }

    public void g(boolean z) {
        m mVar = m.o;
        m mVar2 = m.o;
        n nVar = this.a;
        r rVar = nVar.c;
        r newState = r.f;
        rVar.getClass();
        Intrinsics.checkNotNullParameter(newState, "newState");
        mVar2.i(nVar, rVar.c(newState), z);
    }

    public int h() {
        Integer numW = this.a.w(100);
        if (numW != null && numW.intValue() == 2) {
            return 2;
        }
        return (numW != null && numW.intValue() == 3) ? 3 : 1;
    }
}
