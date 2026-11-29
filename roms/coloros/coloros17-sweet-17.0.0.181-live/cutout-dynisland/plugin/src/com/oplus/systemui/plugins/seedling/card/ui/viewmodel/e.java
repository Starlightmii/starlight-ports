package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import android.animation.LayoutTransition;
import android.content.Context;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.seedling.state.u;
import com.oplus.systemui.plugins.shared.template.section.entity.x;
import java.util.Iterator;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.oplus.systemui.plugins.shared.template.animator.immersive.c, com.oplus.systemui.plugins.shared.template.animator.media.immersive.i, com.oplus.systemui.plugins.shared.template.common.c {
    public final /* synthetic */ int b;

    public /* synthetic */ e(int i) {
        this.b = i;
    }

    public static final LayoutTransition l() {
        C0057b4 c0057b4 = x.j;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(200L);
        C0057b4 c0057b5 = x.j;
        layoutTransition.setInterpolator(2, c0057b5);
        layoutTransition.setInterpolator(3, c0057b5);
        layoutTransition.setInterpolator(4, c0057b5);
        layoutTransition.setInterpolator(0, c0057b5);
        layoutTransition.setInterpolator(1, c0057b5);
        layoutTransition.setAnimateParentHierarchy(false);
        layoutTransition.enableTransitionType(4);
        return layoutTransition;
    }

    public static final String m(String str) {
        Object objA;
        try {
            objA = o(new JSONObject(str)).toString();
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Object obj = str;
        if (!(objA instanceof Result.Failure)) {
            obj = objA;
        }
        return (String) obj;
    }

    public static JSONArray n(JSONArray jSONArray) throws JSONException {
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objN = jSONArray.get(i);
            if (objN instanceof JSONObject) {
                objN = o((JSONObject) objN);
            } else if (objN instanceof JSONArray) {
                objN = n((JSONArray) objN);
            }
            jSONArray2.put(objN);
        }
        return jSONArray2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v8, types: [org.json.JSONObject] */
    public static JSONObject o(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objN = jSONObject.get(next);
            if ((Intrinsics.areEqual(next, "text") || Intrinsics.areEqual(next, "desc")) && (objN instanceof String)) {
                objN = (String) objN;
                if (objN.length() > 2) {
                    objN = (StringsKt___StringsKt.first(objN) + StringsKt__StringsJVMKt.repeat("*", objN.length() - 2)) + StringsKt.last(objN);
                }
            } else if (objN instanceof JSONObject) {
                objN = o((JSONObject) objN);
            } else if (objN instanceof JSONArray) {
                objN = n((JSONArray) objN);
            }
            jSONObject2.put(next, objN);
        }
        return jSONObject2;
    }

    public com.oplus.systemui.plugins.seedling.state.g A() {
        com.oplus.systemui.plugins.seedling.state.g gVar;
        com.oplus.systemui.plugins.seedling.state.g gVar2 = com.oplus.systemui.plugins.seedling.state.g.g;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (this) {
            gVar = com.oplus.systemui.plugins.seedling.state.g.g;
            if (gVar == null) {
                gVar = new com.oplus.systemui.plugins.seedling.state.g();
                com.oplus.systemui.plugins.seedling.state.g.g = gVar;
            }
        }
        return gVar;
    }

    public com.oplus.systemui.plugins.seedling.state.k B() {
        com.oplus.systemui.plugins.seedling.state.k kVar;
        com.oplus.systemui.plugins.seedling.state.k kVar2 = com.oplus.systemui.plugins.seedling.state.k.g;
        if (kVar2 != null) {
            return kVar2;
        }
        synchronized (this) {
            kVar = com.oplus.systemui.plugins.seedling.state.k.g;
            if (kVar == null) {
                kVar = new com.oplus.systemui.plugins.seedling.state.k();
                com.oplus.systemui.plugins.seedling.state.k.g = kVar;
            }
        }
        return kVar;
    }

    public com.oplus.systemui.plugins.seedling.state.m C() {
        com.oplus.systemui.plugins.seedling.state.m mVar;
        synchronized (this) {
            mVar = com.oplus.systemui.plugins.seedling.state.m.g;
            if (mVar == null) {
                mVar = new com.oplus.systemui.plugins.seedling.state.m();
                com.oplus.systemui.plugins.seedling.state.m.g = mVar;
            }
        }
        return mVar;
    }

    public com.oplus.systemui.plugins.seedling.state.q D() {
        com.oplus.systemui.plugins.seedling.state.q qVar;
        com.oplus.systemui.plugins.seedling.state.q qVar2 = com.oplus.systemui.plugins.seedling.state.q.j;
        if (qVar2 != null) {
            return qVar2;
        }
        synchronized (this) {
            qVar = com.oplus.systemui.plugins.seedling.state.q.j;
            if (qVar == null) {
                qVar = new com.oplus.systemui.plugins.seedling.state.q();
                com.oplus.systemui.plugins.seedling.state.q.j = qVar;
            }
        }
        return qVar;
    }

    public u E() {
        u uVar;
        u uVar2 = u.g;
        if (uVar2 != null) {
            return uVar2;
        }
        synchronized (this) {
            uVar = u.g;
            if (uVar == null) {
                uVar = new u();
                u.g = uVar;
            }
        }
        return uVar;
    }

    public com.oplus.systemui.plugins.shared.data.protocol.a F() {
        com.oplus.systemui.plugins.shared.data.protocol.a aVar;
        com.oplus.systemui.plugins.shared.data.protocol.a aVar2 = com.oplus.systemui.plugins.shared.data.protocol.a.d;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (this) {
            aVar = com.oplus.systemui.plugins.shared.data.protocol.a.d;
            if (aVar == null) {
                aVar = new com.oplus.systemui.plugins.shared.data.protocol.a();
                com.oplus.systemui.plugins.shared.data.protocol.a.d = aVar;
            }
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.shared.template.animator.media.immersive.i
    public com.oplus.systemui.plugins.shared.template.animator.spring.e a(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Float f = null;
        Float f2 = null;
        Float f3 = null;
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, null, null, null, f3, f, f2, 254), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, com.oplus.systemui.plugins.shared.template.animator.media.common.a.a, 0 == true ? 1 : 0, 29), new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), f3, f, f2, null, null, null, null, 254));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public com.oplus.systemui.plugins.shared.template.animator.spring.e b(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Intrinsics.checkNotNullParameter(context, "context");
                boolean z = context.g;
                Float f = null;
                Float f2 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(!z ? 0.0f : 1.0f), null, null, Float.valueOf(!z ? 0.0f : 1.0f), Float.valueOf(z ? 1.0f : 0.0f), null, f, f2, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.1f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.5f, 0.0f), 25), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f, f2, null, null, null, null, null, null, 255));
            case 21:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf = Float.valueOf(0.0f);
                Float f3 = null;
                Float f4 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, null, fValueOf, fValueOf, null, f3, f4, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.1f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.5f, 0.0f), 25), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f3, f4, null, null, null, null, null, null, 255));
            case 22:
                Intrinsics.checkNotNullParameter(context, "context");
                boolean z2 = context.f;
                boolean z3 = context.e;
                Float f5 = null;
                Float f6 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf((!z2 || z3) ? 0.0f : 1.0f), null, null, Float.valueOf((!z2 || z3) ? 0.0f : 1.0f), Float.valueOf((!z2 || z3) ? 0.0f : 1.0f), null, f5, f6, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.1f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.5f, 0.0f), 25), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f5, f6, null, null, null, null, null, null, 255));
            case 23:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f7 = null;
                Float f8 = null;
                Float f9 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, f9, f7, f8, 254), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), 0 == true ? 1 : 0, 29), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f9, f7, f8, null, null, null, null, null, 255));
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.i.a.getClass();
                return com.oplus.systemui.plugins.shared.template.animator.media.immersive.h.b;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.common.c
    public boolean d() {
        switch (this.b) {
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public com.oplus.systemui.plugins.shared.template.animator.spring.e e(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf = Float.valueOf(1.0f);
                Float f = null;
                Float f2 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, null, fValueOf, fValueOf, null, f, f2, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.3f, 0.0f), 25), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f, f2, null, null, null, null, null, null, 255));
            case 21:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf2 = Float.valueOf(1.0f);
                Float f3 = null;
                Float f4 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, fValueOf2, fValueOf2, null, f3, f4, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.3f, 0.0f), 25), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f3, f4, null, null, null, null, null, null, 255));
            case 22:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf3 = Float.valueOf(0.0f);
                Float f5 = null;
                Float f6 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf3, null, null, fValueOf3, fValueOf3, null, f5, f6, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), 25), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f5, f6, null, null, null, null, null, null, 255));
            case 23:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f7 = null;
                Float f8 = null;
                Float f9 = null;
                com.oplus.systemui.plugins.shared.template.animator.spring.d dVar = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, null, null, null, f9, f7, f8, 254), new com.oplus.systemui.plugins.shared.template.animator.spring.b(dVar, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), dVar, 29), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f9, f7, f8, null, null, null, null, null, 255));
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.i.a.getClass();
                return com.oplus.systemui.plugins.shared.template.animator.media.immersive.h.b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public com.oplus.systemui.plugins.shared.template.animator.spring.e g(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f = null;
                Float f2 = null;
                Float f3 = null;
                Float f4 = null;
                com.oplus.systemui.plugins.shared.template.animator.spring.d dVar = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, null, null, f3, f4, f, f2, 254), new com.oplus.systemui.plugins.shared.template.animator.spring.b(dVar, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), dVar, 29), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f3, f4, f, f2, null, null, null, null, 255));
            case 21:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f5 = null;
                Float f6 = null;
                Float f7 = null;
                Float f8 = null;
                Float f9 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, f7, f8, f9, f5, f6, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f7, f8, f9, f5, f6, null, null, null, 255));
            case 22:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f10 = null;
                Float f11 = null;
                Float f12 = null;
                Float f13 = null;
                Float f14 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, f12, f13, f14, f10, f11, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f12, f13, f14, f10, f11, null, null, null, 255));
            case 23:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f15 = null;
                Float f16 = null;
                Float f17 = null;
                Float f18 = null;
                Float f19 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, f17, f18, f19, f15, f16, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f17, f18, f19, f15, f16, null, null, null, 255));
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.i.a.getClass();
                return com.oplus.systemui.plugins.shared.template.animator.media.immersive.h.b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public com.oplus.systemui.plugins.shared.template.animator.spring.e h(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf = Float.valueOf(1.0f);
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, null, fValueOf, fValueOf, null, null, null, 230);
                com.oplus.systemui.plugins.shared.template.animator.spring.b bVar = new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.2f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.3f, 0.0f), 25);
                Float fValueOf2 = Float.valueOf(0.0f);
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, fValueOf2, fValueOf2, null, null, null, 230));
            case 21:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f = null;
                Float f2 = null;
                Float f3 = null;
                Float f4 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, f3, f4, f, f2, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f3, f4, f, f2, null, null, null, null, 255));
            case 22:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f5 = null;
                Float f6 = null;
                Float f7 = null;
                Float f8 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, f7, f8, f5, f6, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f7, f8, f5, f6, null, null, null, null, 255));
            case 23:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f9 = null;
                Float f10 = null;
                Float f11 = null;
                Float f12 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, f11, f12, f9, f10, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f11, f12, f9, f10, null, null, null, null, 255));
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.i.a.getClass();
                return com.oplus.systemui.plugins.shared.template.animator.media.immersive.h.b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public com.oplus.systemui.plugins.shared.template.animator.spring.e i(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf = Float.valueOf(0.0f);
                Float f = null;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, null, fValueOf, fValueOf, null, null, f, 230);
                com.oplus.systemui.plugins.shared.template.animator.spring.b bVar = new com.oplus.systemui.plugins.shared.template.animator.spring.b(null, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.1f, 0.0f), new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.5f, 0.0f), 25);
                Float fValueOf2 = Float.valueOf(1.0f);
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, f, null, fValueOf2, fValueOf2, null, null, null, 230));
            case 21:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f2 = null;
                Float f3 = null;
                Float f4 = null;
                Float f5 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, f4, f5, f2, f3, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f4, f5, f2, f3, null, null, null, null, 255));
            case 22:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f6 = null;
                Float f7 = null;
                Float f8 = null;
                Float f9 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, f8, f9, f6, f7, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f8, f9, f6, f7, null, null, null, null, 255));
            case 23:
                Intrinsics.checkNotNullParameter(context, "context");
                Float f10 = null;
                Float f11 = null;
                Float f12 = null;
                Float f13 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, f12, f13, f10, f11, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f12, f13, f10, f11, null, null, null, null, 255));
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.i.a.getClass();
                return com.oplus.systemui.plugins.shared.template.animator.media.immersive.h.b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.shared.template.animator.media.immersive.i
    public com.oplus.systemui.plugins.shared.template.animator.spring.e j(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Float f = null;
        Float f2 = null;
        Float f3 = null;
        Float f4 = null;
        Float f5 = null;
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, f3, f4, f5, f, f2, 255), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(f3, f4, f5, f, f2, null, null, null, 255));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public com.oplus.systemui.plugins.shared.template.animator.spring.e k(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Intrinsics.checkNotNullParameter(context, "context");
                boolean z = context.g;
                com.oplus.systemui.plugins.shared.template.animator.spring.d dVar = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(z ? 1.0f : 0.0f), null, null, Float.valueOf(z ? 1.0f : 0.0f), Float.valueOf(z ? 1.0f : 0.0f), null, null, null, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(dVar, new com.oplus.systemui.plugins.shared.template.animator.spring.d(0.1f, 0.0f), dVar, 29), new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(z ? 1.0f : 0.0f), null, null, Float.valueOf(z ? 1.0f : 0.0f), Float.valueOf(z ? 1.0f : 0.0f), null, null, null, 230));
            case 21:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf = Float.valueOf(0.0f);
                Float f = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, null, fValueOf, fValueOf, null, null, f, 230), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, null, fValueOf, fValueOf, f, null, null, 230));
            case 22:
                Intrinsics.checkNotNullParameter(context, "context");
                boolean z2 = context.f;
                float f2 = 0.0f;
                boolean z3 = context.e;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf((!z2 || z3) ? 0.0f : 1.0f), null, null, Float.valueOf((!z2 || z3) ? 0.0f : 1.0f), Float.valueOf((!z2 || z3) ? 0.0f : 1.0f), null, null, null, 230);
                com.oplus.systemui.plugins.shared.template.animator.spring.b bVar = new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31);
                Float fValueOf2 = Float.valueOf((!z2 || z3) ? 0.0f : 1.0f);
                Float fValueOf3 = Float.valueOf((!z2 || z3) ? 0.0f : 1.0f);
                if (z2 && !z3) {
                    f2 = 1.0f;
                }
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, fValueOf3, Float.valueOf(f2), null, null, null, 230));
            case 23:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf4 = Float.valueOf(0.0f);
                Float f3 = null;
                Float f4 = null;
                Float f5 = null;
                Float f6 = null;
                Float f7 = null;
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf4, null, null, f5, f6, f7, f3, f4, 254), new com.oplus.systemui.plugins.shared.template.animator.spring.b(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf4, f5, f6, f7, f3, f4, null, null, 254));
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.i.a.getClass();
                return com.oplus.systemui.plugins.shared.template.animator.media.immersive.h.b;
        }
    }

    public h p(Context context) {
        h hVar;
        Intrinsics.checkNotNullParameter(context, "context");
        h hVar2 = h.s;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (this) {
            hVar = h.s;
            if (hVar == null) {
                hVar = new h(context);
                h.s = hVar;
            }
        }
        return hVar;
    }

    public o q(Context context) {
        o oVar;
        Intrinsics.checkNotNullParameter(context, "context");
        o oVar2 = o.A;
        if (oVar2 != null) {
            return oVar2;
        }
        synchronized (this) {
            oVar = o.A;
            if (oVar == null) {
                oVar = new o(context);
                o.A = oVar;
            }
        }
        return oVar;
    }

    public s r(Context context) {
        s sVar;
        Intrinsics.checkNotNullParameter(context, "context");
        s sVar2 = s.p;
        if (sVar2 != null) {
            return sVar2;
        }
        synchronized (this) {
            sVar = s.p;
            if (sVar == null) {
                sVar = new s(context);
                s.p = sVar;
            }
        }
        return sVar;
    }

    public com.oplus.systemui.plugins.seedling.card.window.i s(Context context, Context context2) {
        com.oplus.systemui.plugins.seedling.card.window.i iVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.card.window.i iVar2 = com.oplus.systemui.plugins.seedling.card.window.i.p;
        if (iVar2 != null) {
            return iVar2;
        }
        synchronized (this) {
            iVar = com.oplus.systemui.plugins.seedling.card.window.i.p;
            if (iVar == null) {
                iVar = new com.oplus.systemui.plugins.seedling.card.window.i(context, context2);
                com.oplus.systemui.plugins.seedling.card.window.i.p = iVar;
            }
        }
        return iVar;
    }

    public com.oplus.systemui.plugins.seedling.common.transition.r t() {
        com.oplus.systemui.plugins.seedling.common.transition.r rVar;
        com.oplus.systemui.plugins.seedling.common.transition.r rVar2 = com.oplus.systemui.plugins.seedling.common.transition.r.k;
        if (rVar2 != null) {
            return rVar2;
        }
        synchronized (this) {
            rVar = com.oplus.systemui.plugins.seedling.common.transition.r.k;
            if (rVar == null) {
                rVar = new com.oplus.systemui.plugins.seedling.common.transition.r();
                com.oplus.systemui.plugins.seedling.common.transition.r.k = rVar;
            }
        }
        return rVar;
    }

    public com.oplus.systemui.plugins.seedling.data.config.l u(Context context) {
        com.oplus.systemui.plugins.seedling.data.config.l lVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.data.config.l lVar2 = com.oplus.systemui.plugins.seedling.data.config.l.m;
        if (lVar2 != null) {
            return lVar2;
        }
        synchronized (this) {
            lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
            if (lVar == null) {
                lVar = new com.oplus.systemui.plugins.seedling.data.config.l(context);
                com.oplus.systemui.plugins.seedling.data.config.l.m = lVar;
            }
        }
        return lVar;
    }

    public com.oplus.systemui.plugins.seedling.data.interactor.q v() {
        com.oplus.systemui.plugins.seedling.data.interactor.q qVar;
        com.oplus.systemui.plugins.seedling.data.interactor.q qVar2 = com.oplus.systemui.plugins.seedling.data.interactor.q.e;
        if (qVar2 != null) {
            return qVar2;
        }
        synchronized (this) {
            qVar = com.oplus.systemui.plugins.seedling.data.interactor.q.e;
            if (qVar == null) {
                qVar = new com.oplus.systemui.plugins.seedling.data.interactor.q();
                com.oplus.systemui.plugins.seedling.data.interactor.q.e = qVar;
            }
        }
        return qVar;
    }

    public com.oplus.systemui.plugins.seedling.notification.c w(Context context) {
        com.oplus.systemui.plugins.seedling.notification.c cVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.notification.c cVar2 = com.oplus.systemui.plugins.seedling.notification.c.h;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (this) {
            cVar = com.oplus.systemui.plugins.seedling.notification.c.h;
            if (cVar == null) {
                cVar = new com.oplus.systemui.plugins.seedling.notification.c(context);
                com.oplus.systemui.plugins.seedling.notification.c.h = cVar;
            }
        }
        return cVar;
    }

    public com.oplus.systemui.plugins.seedling.notification.d x(Context context) {
        com.oplus.systemui.plugins.seedling.notification.d dVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.notification.d dVar2 = com.oplus.systemui.plugins.seedling.notification.d.f;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (this) {
            dVar = com.oplus.systemui.plugins.seedling.notification.d.f;
            if (dVar == null) {
                dVar = new com.oplus.systemui.plugins.seedling.notification.d(context);
                com.oplus.systemui.plugins.seedling.notification.d.f = dVar;
            }
        }
        return dVar;
    }

    public com.oplus.systemui.plugins.seedling.notification.j y(Context context) {
        com.oplus.systemui.plugins.seedling.notification.j jVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.notification.j jVar2 = com.oplus.systemui.plugins.seedling.notification.j.x;
        if (jVar2 != null) {
            return jVar2;
        }
        synchronized (this) {
            jVar = com.oplus.systemui.plugins.seedling.notification.j.x;
            if (jVar == null) {
                jVar = new com.oplus.systemui.plugins.seedling.notification.j(context);
                com.oplus.systemui.plugins.seedling.notification.j.x = jVar;
            }
        }
        return jVar;
    }

    public com.oplus.systemui.plugins.seedling.state.c z() {
        com.oplus.systemui.plugins.seedling.state.c cVar;
        synchronized (this) {
            cVar = com.oplus.systemui.plugins.seedling.state.c.h;
            if (cVar == null) {
                cVar = new com.oplus.systemui.plugins.seedling.state.c();
                com.oplus.systemui.plugins.seedling.state.c.h = cVar;
                Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
                com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.state.a(cVar, 2));
            }
        }
        return cVar;
    }
}
