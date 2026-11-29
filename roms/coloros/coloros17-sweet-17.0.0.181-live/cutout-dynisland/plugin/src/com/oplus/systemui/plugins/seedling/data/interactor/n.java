package com.oplus.systemui.plugins.seedling.data.interactor;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.LiveAlertType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.utrace.lib.SdkConfigData;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n implements com.oplus.systemui.plugins.livealert.lib.m {
    public final com.oplus.systemui.plugins.livealert.lib.m a;
    public long b;
    public r c;
    public com.oplus.systemui.plugins.seedling.data.config.e d;
    public boolean e;
    public boolean f;
    public boolean g;
    public ViewSize h;
    public final int i;
    public boolean j;
    public Integer k;
    public boolean l;
    public boolean m;
    public boolean n;

    public n(com.oplus.systemui.plugins.livealert.lib.m baseModel) {
        Intrinsics.checkNotNullParameter(baseModel, "baseModel");
        this.a = baseModel;
        this.b = baseModel.u();
        this.c = r.b;
        this.h = ViewSize.b;
        Map mapN = baseModel.n();
        Object obj = mapN != null ? mapN.get("service_from") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        this.i = num != null ? num.intValue() : 0;
        this.k = Integer.valueOf(C());
        this.l = K();
    }

    public final String A() {
        Map mapN = this.a.n();
        Object obj = mapN != null ? mapN.get("liveAlertService") : null;
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final int B() {
        Map mapN = this.a.n();
        Object obj = mapN != null ? mapN.get("quitHideOrBubble") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int C() {
        Map mapN = this.a.n();
        Object obj = mapN != null ? mapN.get("requestLockScreenImmersive") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue >= 0) {
            return iIntValue;
        }
        Integer num2 = this.k;
        if (num2 != null) {
            return num2.intValue();
        }
        return -1;
    }

    public final String D() {
        String string = this.a.t().getString("serviceTitleName", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final com.oplus.systemui.plugins.livealert.lib.h E(ViewSize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        List listJ = this.a.j();
        Object obj = null;
        if (listJ == null) {
            return null;
        }
        for (Object obj2 : listJ) {
            if (((com.oplus.systemui.plugins.livealert.lib.h) obj2).d() == size) {
                obj = obj2;
                break;
            }
        }
        return (com.oplus.systemui.plugins.livealert.lib.h) obj;
    }

    public final com.oplus.systemui.plugins.livealert.lib.h F(View view) {
        List listJ = this.a.j();
        Object obj = null;
        if (listJ == null) {
            return null;
        }
        for (Object obj2 : listJ) {
            if (Intrinsics.areEqual(((com.oplus.systemui.plugins.livealert.lib.h) obj2).f(true), view)) {
                obj = obj2;
                break;
            }
        }
        return (com.oplus.systemui.plugins.livealert.lib.h) obj;
    }

    public final void G() {
        com.oplus.systemui.plugins.livealert.lib.m mVar = this.a;
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onHide-capsule " + mVar.getKey() + ", " + this.m + ", " + this.n);
        boolean z = this.m || this.n;
        this.m = false;
        if (!z || this.n) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onHide-capsule " + mVar.getKey());
        mVar.l().onHide();
    }

    public final void H() {
        com.oplus.systemui.plugins.livealert.lib.m mVar = this.a;
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onHide-card " + mVar.getKey() + ", " + this.m + ", " + this.n);
        boolean z = this.m;
        boolean z2 = z || this.n;
        this.n = false;
        if (!z2 || z) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onHide-card " + mVar.getKey());
        mVar.l().onHide();
    }

    public final boolean I() {
        Map mapN = this.a.n();
        Object obj = mapN != null ? mapN.get("isAutoCancel") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean J() {
        com.oplus.systemui.plugins.livealert.lib.m mVar = this.a;
        if (mVar.d() != 0) {
            return true;
        }
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        return Intrinsics.areEqual(mVar.v(), Boolean.TRUE) && (eVar != null && eVar.b == 1);
    }

    public final boolean K() {
        if (com.heytap.log.core.bean.b.z(this.a.q())) {
            com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "media do not check service, return true");
            return true;
        }
        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
        if (pluginCtx == null || A().length() <= 0) {
            com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "liveAlertService has no permission");
            return false;
        }
        try {
            Intent uri = Intent.parseUri(A(), 1);
            Intrinsics.checkNotNull(uri);
            boolean zA = com.oplus.systemui.plugins.common.util.f.a(pluginCtx, uri);
            com.oplus.systemui.plugins.common.util.o.d("StatusBar", "LiveAlertModel", "liveAlertService intent:" + uri + ", servicePermissionEnable is " + zA, null, 8);
            return zA;
        } catch (URISyntaxException e) {
            com.heytap.log.a.q(8, "parse liveAlertService uri error: ", e.getMessage(), "StatusBar", "LiveAlertModel");
            return false;
        }
    }

    public final boolean L() {
        return this.a.i() == LiveAlertType.b;
    }

    public final boolean M() {
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        return eVar != null && eVar.w == 1 && this.a.d() == 13;
    }

    public final void N() {
        List<Object> listJ = this.a.j();
        if (listJ != null) {
            for (Object obj : listJ) {
                if (obj instanceof com.oplus.systemui.plugins.livealert.lib.a) {
                    ((com.oplus.systemui.plugins.livealert.lib.a) obj).E();
                }
            }
        }
    }

    public final boolean O() {
        Map mapN = this.a.n();
        Object obj = mapN != null ? mapN.get("overrideTransition") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void P() {
        com.oplus.systemui.plugins.livealert.lib.m mVar = this.a;
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onShow-capsule " + mVar.getKey() + ", " + this.m + ", " + this.n);
        boolean z = this.m || this.n;
        this.m = true;
        if (z) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onShow-capsule " + mVar.getKey());
        mVar.l().onShow();
    }

    public final void Q() {
        com.oplus.systemui.plugins.livealert.lib.m mVar = this.a;
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onShow-card " + mVar.getKey() + ", " + this.m + ", " + this.n);
        boolean z = this.m || this.n;
        this.n = true;
        if (z) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LiveAlertModel", "onShow-card " + mVar.getKey());
        mVar.l().onShow();
    }

    public final long R() {
        Map mapN = this.a.n();
        Object obj = mapN != null ? mapN.get("stateDuration") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 5;
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        return (iIntValue <= 0 || iIntValue > (eVar != null ? eVar.h : 5)) ? SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND : ((long) iIntValue) * 60000;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean a() {
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        if (eVar != null) {
            Integer num = eVar.z;
            Boolean boolValueOf = num != null ? Boolean.valueOf(num.equals(1)) : null;
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return this.a.a();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long b() {
        return this.a.b();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final float c() {
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        Float fValueOf = eVar != null ? Float.valueOf(eVar.r) : null;
        if (fValueOf != null && !Intrinsics.areEqual(fValueOf, -1.0f)) {
            return fValueOf.floatValue();
        }
        Object obj = com.oplus.systemui.plugins.seedling.data.config.n.h;
        Float f = (Float) com.heytap.log.strategy.f.z().c().g.get(this.i);
        return f != null ? f.floatValue() : this.a.c();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int d() {
        return this.a.d();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return Intrinsics.areEqual(this.a.getKey(), ((n) obj).a.getKey());
        }
        com.oplus.systemui.plugins.common.util.o.d("Origin", "LiveAlertModel", "not seedling info " + (obj != null ? obj.getClass() : null), null, 8);
        return false;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long f() {
        return this.a.f();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int g() {
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        Integer numValueOf = eVar != null ? Integer.valueOf(eVar.s) : null;
        if (numValueOf != null && numValueOf.intValue() != -1) {
            return numValueOf.intValue();
        }
        Object obj = com.oplus.systemui.plugins.seedling.data.config.n.h;
        Float f = (Float) com.heytap.log.strategy.f.z().c().h.get(this.i);
        Integer numValueOf2 = f != null ? Integer.valueOf((int) f.floatValue()) : null;
        return numValueOf2 != null ? numValueOf2.intValue() : this.a.g();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String getKey() {
        return this.a.getKey();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final SourceType getSourceType() {
        return this.a.getSourceType();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final int getUserId() {
        return this.a.getUserId();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean h() {
        return this.a.h();
    }

    public final int hashCode() {
        return this.a.getKey().hashCode();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final LiveAlertType i() {
        return this.a.i();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final List j() {
        return this.a.j();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final EntryType k() {
        return this.a.k();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final com.oplus.systemui.plugins.livealert.lib.j l() {
        return this.a.l();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean m() {
        return this.a.m();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Map n() {
        return this.a.n();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String o() {
        return this.a.o();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean p() {
        return this.a.p();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final String q() {
        return this.a.q();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean r() {
        return this.a.r();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final boolean s() {
        return this.a.s();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Bundle t() {
        return this.a.t();
    }

    public final String toString() {
        com.oplus.systemui.plugins.livealert.lib.m mVar = this.a;
        String key = mVar.getKey();
        EntryType entryTypeK = mVar.k();
        float fC = c();
        int iG = g();
        LiveAlertType liveAlertTypeI = mVar.i();
        boolean zA = a();
        boolean zR = mVar.r();
        boolean zS = mVar.s();
        SourceType sourceType = mVar.getSourceType();
        int iD = mVar.d();
        String strE = mVar.e();
        String strO = mVar.o();
        boolean z = this.e;
        boolean zP = mVar.p();
        boolean zJ = J();
        int iD2 = mVar.d();
        long j = 5000;
        if (iD2 != 0 && iD2 == 11) {
            j = 3000;
        }
        long j2 = j;
        Boolean boolV = mVar.v();
        long jR = R();
        String strD = D();
        boolean zO = O();
        int iZ = z();
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        ViewSize viewSize = this.h;
        boolean z2 = this.f;
        r rVar = this.c;
        List listJ = mVar.j();
        Integer numValueOf = listJ != null ? Integer.valueOf(listJ.size()) : null;
        boolean z3 = this.j;
        int iB = B();
        String strA = A();
        int iY = y();
        Integer num = this.k;
        Map mapN = mVar.n();
        Object obj = mapN != null ? mapN.get("ignoreEntry") : null;
        Integer num2 = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num2 != null ? num2.intValue() : -1;
        StringBuilder sb = new StringBuilder("LiveAlertModel: [key: ");
        sb.append(key);
        sb.append(", entranceType: ");
        sb.append(entryTypeK);
        sb.append(", score: ");
        sb.append(fC);
        sb.append(", groupPriority: ");
        sb.append(iG);
        sb.append(" type: ");
        sb.append(liveAlertTypeI);
        sb.append(", isSystemService: ");
        sb.append(zA);
        sb.append(", shouldShow: ");
        com.heytap.log.a.A(sb, zR, ", lockscreenShouldShow: ", zS, ", sourceType: ");
        sb.append(sourceType);
        sb.append(", remindLevel: ");
        sb.append(iD);
        sb.append(", pkg: ");
        com.heytap.log.a.z(sb, strE, ", hostPkgName=", strO, " front: ");
        com.heytap.log.a.A(sb, z, ", forceRebuild: ", zP, ", isForcedReminder: ");
        sb.append(zJ);
        sb.append(", InstantDuration: ");
        sb.append(j2);
        sb.append(", requestPanel: ");
        sb.append(boolV);
        sb.append(", capsuleTimeOut: ");
        sb.append(jR);
        sb.append(", serviceTitleName: ");
        sb.append(strD);
        sb.append(", overrideTransition: ");
        sb.append(zO);
        sb.append(" level: ");
        sb.append(iZ);
        sb.append(",\n rusBaseData: ");
        sb.append(eVar);
        sb.append(", showSize: ");
        sb.append(viewSize);
        sb.append(", isPinFiltered: ");
        sb.append(z2);
        sb.append(" serviceFrom: ");
        sb.append(this.i);
        sb.append(", liveAlertState: ");
        sb.append(rVar);
        sb.append(", wrapperSize: ");
        sb.append(numValueOf);
        sb.append(", duplicateChips: ");
        sb.append(z3);
        sb.append(", quitHideOrBubble:");
        sb.append(iB);
        sb.append(", liveAlertService:");
        sb.append(strA);
        sb.append(", immersiveCardType:");
        sb.append(iY);
        sb.append(", requestLockScreenImmersive:");
        sb.append(num);
        sb.append(", ignoreEntry:");
        sb.append(iIntValue);
        return sb.toString();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final long u() {
        return this.a.u();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.m
    public final Boolean v() {
        return this.a.v();
    }

    public final Integer w(int i) {
        com.oplus.systemui.plugins.livealert.lib.m mVar = this.a;
        Map mapN = mVar.n();
        Object obj = mapN != null ? mapN.get("panelActionConfigMap") : null;
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null || map.isEmpty() || !map.containsKey(Integer.valueOf(i))) {
            Map mapN2 = mVar.n();
            Object obj2 = mapN2 != null ? mapN2.get("cancelPanelActionConfig") : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            int iIntValue = num != null ? num.intValue() : 1;
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LiveAlertModel", AbstractC0517rj.h(iIntValue, "getCancelPanelActioncardActionType="), null, 8);
            return Integer.valueOf(iIntValue);
        }
        Integer num2 = (Integer) map.get(Integer.valueOf(i));
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LiveAlertModel", "getCancelPanelActioncardActionType=" + i + " " + num2, null, 8);
        if (num2 != null && num2.intValue() == 3 && i == 100) {
            return null;
        }
        return num2;
    }

    public final boolean x() {
        com.oplus.systemui.plugins.seedling.data.config.e eVar;
        if (!com.oplus.systemui.plugins.seedling.state.q.i.D().b.a && (eVar = this.d) != null) {
            if (eVar.x != 0) {
                return true;
            }
        }
        return false;
    }

    public final int y() {
        Map mapN = this.a.n();
        Object obj = mapN != null ? mapN.get("immersiveCardType") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final int z() {
        com.oplus.systemui.plugins.seedling.data.config.e eVar = this.d;
        if (eVar != null && eVar.f == 0) {
            return 0;
        }
        if ((eVar != null && eVar.f == 1) || ((J() && !L()) || (a() && L()))) {
            return 1;
        }
        com.oplus.systemui.plugins.seedling.data.config.e eVar2 = this.d;
        if (eVar2 == null || eVar2.f != 2) {
            return ((eVar2 == null || eVar2.f != 3) && (a() || !L())) ? 2 : 3;
        }
        return 2;
    }
}
