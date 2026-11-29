package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.app.bean.Entrance;
import pantanal.decision.IServiceDecision;

/* JADX INFO: renamed from: com.oplus.systemui.livealert.seedling.origin.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0018d {
    public final Context a;
    public final Entrance b;
    public final InterfaceC0022h c;
    public final G d;
    public final G e;
    public C0016b f;
    public C0017c g;
    public final ArrayList h;

    public AbstractC0018d(Context context, Entrance entryType, InterfaceC0022h seedlingSdkController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(seedlingSdkController, "seedlingSdkController");
        this.a = context;
        this.b = entryType;
        this.c = seedlingSdkController;
        this.d = new G(new ArrayList(), new LinkedHashMap());
        this.e = new G(new ArrayList(), new LinkedHashMap());
        this.h = new ArrayList();
        C0017c c0017c = new C0017c(this);
        this.g = c0017c;
        ((C) seedlingSdkController).c(c0017c);
    }

    public static Triple e(EntryType cornerEntrance, boolean z) {
        Pair pair;
        Intrinsics.checkNotNullParameter(cornerEntrance, "cornerEntrance");
        int iB = com.oplus.systemui.plugins.common.util.k.b();
        int i = 20;
        if (iB == 1) {
            Pair pair2 = cornerEntrance == EntryType.ENTRY_STATUS_BAR ? new Pair(20, Float.valueOf(1.1f)) : new Pair(16, Float.valueOf(1.1f));
            int iIntValue = ((Number) pair2.a()).intValue();
            float fFloatValue = ((Number) pair2.b()).floatValue();
            if (z) {
                return null;
            }
            return new Triple(Integer.valueOf(iB), Integer.valueOf(iIntValue), Float.valueOf(fFloatValue));
        }
        if (iB != 2) {
            if (!z && cornerEntrance == EntryType.ENTRY_STATUS_BAR) {
                i = 26;
            }
            return new Triple(Integer.valueOf(iB), Integer.valueOf(i), Float.valueOf(0.0f));
        }
        if (z) {
            pair = new Pair(20, Float.valueOf(1.0f));
        } else {
            pair = cornerEntrance == EntryType.ENTRY_STATUS_BAR ? new Pair(39, Float.valueOf(3.0f)) : new Pair(28, Float.valueOf(3.0f));
        }
        return new Triple(Integer.valueOf(iB), Integer.valueOf(((Number) pair.a()).intValue()), Float.valueOf(((Number) pair.b()).floatValue()));
    }

    public final void a(com.oplus.systemui.plugins.seedling.data.interactor.e callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = this.h;
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
    }

    public abstract Pair b(v vVar);

    public abstract G c(int i, ArrayList arrayList);

    public final void d() {
        IServiceDecision iServiceDecisionF;
        C0016b c0016b = this.f;
        int i = 0;
        if (c0016b != null && (iServiceDecisionF = ((C) this.c).a().f(this.b)) != null) {
            IServiceDecision.DefaultImpls.unregisterMultiInstanceListCallback$default(iServiceDecisionF, c0016b, 0, 2, null);
        }
        G g = this.d;
        ArrayList arrayList = g.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((v) obj).w();
        }
        g.b();
        this.e.b();
        ArrayList arrayList2 = this.h;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ((com.oplus.systemui.plugins.seedling.data.interactor.e) obj2).b(g.a);
        }
    }

    public void f(v info, SeedlingUIData seedlingUIData) throws JSONException {
        boolean zK;
        Intrinsics.checkNotNullParameter(info, "info");
        info.G = seedlingUIData;
        info.C();
        info.K();
        r rVarN = r.f.n();
        String servicePkgName = info.I;
        if (servicePkgName == null) {
            servicePkgName = "";
        }
        Intrinsics.checkNotNullParameter(servicePkgName, "servicePkgName");
        com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
        if (lVar != null) {
            zK = rVarN.c.K(lVar.a, servicePkgName);
        } else {
            zK = true;
        }
        int i = 0;
        if (this.e.b.containsKey(info.C)) {
            if (zK) {
                G g = this.e;
                synchronized (g) {
                    try {
                        Intrinsics.checkNotNullParameter(info, "info");
                        ArrayList arrayList = g.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            int i4 = i2 + 1;
                            if (i2 < 0) {
                                H6.V();
                                throw null;
                            }
                            v vVar = (v) obj;
                            if (Intrinsics.areEqual(vVar.C, info.C)) {
                                g.a.set(i2, info);
                                g.b.put(vVar.C, info);
                            }
                            i2 = i4;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                this.d.c(info);
                this.e.c(info);
                com.oplus.systemui.plugins.common.track.k.g.r().a(this.a, info.C);
                info.w();
            }
        } else if (zK && info.H == 2) {
            this.e.a(info);
        }
        Object obj2 = ((LinkedHashMap) info.n()).get("milestoneMark");
        String string = "";
        if (!Intrinsics.areEqual(obj2 instanceof String ? (String) obj2 : null, "")) {
            Object obj3 = ((LinkedHashMap) info.n()).get("KEY_SERVICE_FROM");
            Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
            if (num != null && num.intValue() == 3) {
                string = info.t().getString("componentName", "");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", info.C);
            jSONObject.put("task", string);
            String string2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            com.oplus.systemui.plugins.common.track.k.g.r().d(1, this.a, "seeding_statusbar_state_milestone", info.C, string2);
        }
        com.oplus.systemui.plugins.common.util.o.d("Origin", "BaseDataManager", "onReceiveData, key:" + info.C + ", entry:" + this.b + ", mileStone:" + info.E() + ", seedling:" + info.F, null, 8);
        ArrayList arrayList2 = this.h;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            com.oplus.systemui.plugins.seedling.data.interactor.e eVar = (com.oplus.systemui.plugins.seedling.data.interactor.e) obj4;
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "onReceiveData#onDataChanged#" + eVar);
            eVar.b(this.d.a);
            Trace.traceEnd(j);
        }
    }

    public final void g() {
        com.oplus.systemui.plugins.common.util.o.d("Origin", "BaseDataManager", "entrance: " + this.b + ", release", null, 8);
        d();
        this.f = null;
        C0017c listener = this.g;
        if (listener != null) {
            C c = (C) this.c;
            c.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            c.a.remove(listener);
            this.g = null;
        }
    }
}
