package com.oplus.systemui.plugins.seedling.state;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents$InstantCardModel;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
import com.oplus.wrapper.util.StatsEvent;
import com.oplus.wrapper.util.StatsLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e f = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(17);
    public static volatile u g;
    public boolean a;
    public final JSONObject b;
    public boolean c;
    public final s d;
    public final t e;

    public u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enable", 1);
        jSONObject.put("curState", -1);
        jSONObject.put("curList", new JSONArray());
        this.b = jSONObject;
        this.d = new s(this);
        this.e = new t(this);
    }

    public static final void a(u uVar) {
        com.oplus.systemui.plugins.seedling.capsule.n nVar;
        com.heytap.log.a.u("resetCapsuleVisibleIfNeeded ", "Base", "WindowController", uVar.a);
        if (uVar.a) {
            Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
            if (pluginCtx != null && (nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(pluginCtx).c) != null) {
                nVar.w(true);
            }
            uVar.a = false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void b(u uVar, AbstractC0825d abstractC0825d, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r rVar) {
        boolean zD;
        boolean zE;
        boolean zBooleanValue;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVarZ;
        uVar.getClass();
        String str = abstractC0825d.i;
        switch (str.hashCode()) {
            case -1900669310:
                if (!str.equals("CARD_STATE")) {
                    uVar.a = true;
                    zD = uVar.d(-1);
                    zE = uVar.e(1);
                } else {
                    if (Intrinsics.areEqual(rVar.b.d, "EVENT_CAPSULE_LONG_CLICK")) {
                        zD = uVar.d(21);
                    } else {
                        uVar.a = true;
                        zD = uVar.d(22);
                    }
                    zE = uVar.e(1);
                }
                break;
            case -1698707520:
                if (!str.equals("INSTANT_CARD_STATE")) {
                    uVar.a = true;
                    zD = uVar.d(-1);
                    zE = uVar.e(1);
                } else {
                    C0822a c0822a = rVar.b;
                    if ((c0822a instanceof z) && ((z) c0822a).e.q()) {
                        zD = uVar.d(31);
                    } else {
                        uVar.a = true;
                        zD = uVar.d(32);
                    }
                    C0822a c0822a2 = rVar.b;
                    zE = ((c0822a2 instanceof z) && ((z) c0822a2).e.w() != FluidEvents$InstantCardModel.c) ? uVar.e(0) : uVar.e(1);
                }
                break;
            case 371363775:
                if (!str.equals("CAPSULE_STATE")) {
                    uVar.a = true;
                    zD = uVar.d(-1);
                    zE = uVar.e(1);
                } else {
                    zD = uVar.d(1);
                    Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
                    ContentState contentState = null;
                    if (pluginCtx == null) {
                        zBooleanValue = true;
                    } else {
                        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(pluginCtx).c;
                        Boolean boolValueOf = nVar != null ? Boolean.valueOf(nVar.H) : null;
                        if (boolValueOf != null) {
                            zBooleanValue = boolValueOf.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                    }
                    if (!zBooleanValue) {
                        zE = uVar.e(1);
                    } else {
                        C0822a c0822a3 = rVar.b;
                        if (c0822a3 instanceof C0833g) {
                            InterfaceC0831e interfaceC0831e = ((C0833g) c0822a3).e;
                            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o ? (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e : null;
                            if (oVar != null && (fVarZ = oVar.z()) != null) {
                                contentState = fVarZ.c;
                            }
                            if (contentState == ContentState.d) {
                                zE = uVar.e(1);
                            }
                        }
                        zE = uVar.e(0);
                    }
                }
                break;
            case 1545617972:
                if (!str.equals("START_STATE")) {
                    uVar.a = true;
                    zD = uVar.d(-1);
                    zE = uVar.e(1);
                } else {
                    uVar.a = true;
                    zD = uVar.d(0);
                    zE = uVar.e(1);
                }
                break;
            default:
                uVar.a = true;
                zD = uVar.d(-1);
                zE = uVar.e(1);
                break;
        }
        if (zD || zE) {
            uVar.f();
        }
    }

    public final boolean c(int i) {
        com.oplus.systemui.plugins.seedling.capsule.n nVar;
        com.oplus.systemui.plugins.seedling.card.window.f fVar;
        com.oplus.systemui.plugins.seedling.card.window.d dVar;
        JSONObject jSONObject = this.b;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("curList");
            List<String> arrayList = new ArrayList<>();
            if (i != 1) {
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.card.window.i.o;
                if (i == 32) {
                    Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
                    if (pluginCtx != null && ((fVar = eVar.s(pluginCtx, null).h) == null || (arrayList = fVar.r.getShowingKeyList()) == null)) {
                        arrayList = new ArrayList<>();
                    }
                } else if (i == 21 || i == 22) {
                    Context pluginCtx2 = ContextHandler.Companion.getInstance().getPluginCtx();
                    if (pluginCtx2 != null && ((dVar = eVar.s(pluginCtx2, null).l) == null || (arrayList = dVar.s.getShowingKeyList()) == null)) {
                        arrayList = new ArrayList<>();
                    }
                } else {
                    com.oplus.systemui.plugins.common.util.o.d("Base", "WindowController", "empty list.", null, 8);
                }
            } else {
                Context pluginCtx3 = ContextHandler.Companion.getInstance().getPluginCtx();
                if (pluginCtx3 != null && ((nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(pluginCtx3).c) == null || (arrayList = nVar.l().getShowingKeyList()) == null)) {
                    arrayList = new ArrayList<>();
                }
            }
            JSONArray jSONArray = new JSONArray();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                jSONArray.put(arrayList.get(i2));
            }
            com.oplus.systemui.plugins.common.util.o.t("Base", "WindowController", "curState:" + i + " curKeyArray: " + jSONArray + " lastJsonArray:" + jSONArrayOptJSONArray);
            if (Intrinsics.areEqual(jSONArray, jSONArrayOptJSONArray)) {
                com.oplus.systemui.plugins.common.util.o.d("Base", "WindowController", " no need update, equals.", null, 8);
                return false;
            }
            jSONObject.put("curList", jSONArray);
            return true;
        } catch (JSONException unused) {
            com.oplus.systemui.plugins.common.util.o.d("Base", "WindowController", "updateCurListFromState: JsonException", null, 8);
            return false;
        }
    }

    public final boolean d(int i) {
        JSONObject jSONObject = this.b;
        if (jSONObject.optInt("curState", -1) == i) {
            return false;
        }
        jSONObject.put("curState", i);
        return true;
    }

    public final boolean e(int i) {
        JSONObject jSONObject = this.b;
        if (jSONObject.optInt("enable", 1) == i) {
            return false;
        }
        jSONObject.put("enable", i);
        return true;
    }

    public final void f() {
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.data.interactor.a(6, this));
        JSONObject jSONObject = this.b;
        final boolean z = (jSONObject.getInt("curState") == -1 || jSONObject.getJSONArray("curList").length() == 0) ? false : true;
        if (this.c != z) {
            this.c = z;
            com.heytap.log.core.bean.b.q().a().post(new Runnable() { // from class: com.oplus.systemui.plugins.seedling.state.r
                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = new StringBuilder("onSystemUiVisibilityChanged, uiType: 2, isVisible:");
                    boolean z2 = z;
                    sb.append(z2);
                    com.oplus.systemui.plugins.common.util.o.d("Base", "JankUtils", sb.toString(), null, 8);
                    StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
                    builderNewBuilder.setAtomId(100270);
                    builderNewBuilder.writeInt(2);
                    builderNewBuilder.writeBoolean(z2);
                    builderNewBuilder.writeLong(System.currentTimeMillis());
                    StatsLog.write(builderNewBuilder.build());
                }
            });
        }
    }
}
