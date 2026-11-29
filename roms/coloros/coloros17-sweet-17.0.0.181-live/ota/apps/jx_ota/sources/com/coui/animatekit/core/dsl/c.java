package com.coui.animatekit.core.dsl;

import android.util.Log;
import com.oplus.ota.shelf.s;
import hg.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.n;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PlayMode f3107b;
    public String c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f3108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3109f;

    public c(Object target) {
        j.g(target, "target");
        this.f3106a = target;
        this.f3107b = PlayMode.PARALLEL;
        this.f3108e = new ArrayList();
    }

    public static void c(com.coui.animatekit.view.dsl.a aVar, z0.h property, float f3, Float f10, a1.b bVar, int i9) {
        if ((i9 & 4) != 0) {
            f10 = null;
        }
        aVar.getClass();
        j.g(property, "property");
        aVar.f3108e.add(new AnimationBuilder$option$1(property, aVar, f3, f10, bVar, null));
    }

    public static void d(c cVar, z0.h property, Float f3, float f10, a1.a aVar) {
        j.g(property, "property");
        cVar.f3108e.add(new AnimationBuilder$option$1(property, cVar, f10, f3, aVar, null));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, sf.b] */
    public final com.coui.animatekit.core.engine.c a() {
        com.coui.animatekit.core.engine.c cVar;
        int i9 = 0;
        if (this.f3109f) {
            throw new IllegalArgumentException("AnimationBuilder has already been built. Each AnimationBuilder instance can only be built once.");
        }
        this.f3109f = true;
        ArrayList arrayList = this.f3108e;
        List listK0 = n.K0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            com.coui.animatekit.core.engine.c cVarA = ((h) ((sf.a) it.next()).mo43invoke()).a();
            if (cVarA != null) {
                arrayList2.add(cVarA);
            }
        }
        int size = arrayList2.size();
        PlayMode playMode = this.f3107b;
        if (size == 0) {
            cVar = null;
        } else if (size != 1) {
            int i10 = a.$EnumSwitchMapping$0[playMode.ordinal()];
            if (i10 == 1) {
                com.coui.animatekit.core.engine.e eVar = new com.coui.animatekit.core.engine.e(new ArrayList(arrayList2), 0);
                eVar.f3148q = new com.coui.animatekit.core.engine.d(eVar, i9);
                cVar = eVar;
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                com.coui.animatekit.core.engine.e eVar2 = new com.coui.animatekit.core.engine.e(arrayList3, 1);
                eVar2.f3148q = new com.coui.animatekit.core.engine.g(arrayList3, eVar2);
                cVar = eVar2;
            }
        } else {
            cVar = (com.coui.animatekit.core.engine.c) n.H0(arrayList2);
        }
        String builderId = Integer.toHexString(System.identityHashCode(this));
        String str = builderId + "-" + System.nanoTime();
        Object obj = this.f3106a;
        if (cVar != null) {
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationBuilder", 3)) {
                Pair[] pairArr = (Pair[]) a.a.R(null).toArray(new Pair[0]);
                s sVar = new s(11);
                sVar.g(new Pair("buildId", str));
                String str2 = this.c;
                if (str2 == null) {
                    str2 = "unknown";
                }
                sVar.g(new Pair("scene", str2));
                sVar.g(new Pair("targetType", obj.getClass().getSimpleName()));
                sVar.g(new Pair("builderClass", getClass().getSimpleName()));
                sVar.g(new Pair("builderId", builderId));
                sVar.g(new Pair("animatorClass", cVar.getClass().getSimpleName()));
                sVar.g(new Pair("animatorId", Integer.valueOf(cVar.hashCode())));
                sVar.g(new Pair("subCount", Integer.valueOf(arrayList2.size())));
                sVar.g(new Pair("playMode", playMode.name()));
                sVar.g(new Pair("delayMs", 0L));
                sVar.h(pairArr);
                ArrayList arrayList4 = (ArrayList) sVar.f8189a;
                Log.d("AnimationBuilder", a.a.g("builderBuild", (Pair[]) arrayList4.toArray(new Pair[arrayList4.size()])));
            }
            j.f(builderId, "builderId");
            String simpleName = getClass().getSimpleName();
            String str3 = this.c;
            if (str3 == null) {
                str3 = "unknown";
            }
            cVar.e(str, builderId, simpleName, str3);
            ?? r0 = this.d;
            if (r0 != 0) {
                Lazy lazy = com.coui.animatekit.core.context.a.c;
                cVar.a(new b(k.i(), r0));
            }
        } else if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationBuilder", 3)) {
            String str4 = this.c;
            if (str4 == null) {
                str4 = "unknown";
            }
            Log.d("AnimationBuilder", a.a.g("builderBuildEmpty", new Pair("scene", str4), new Pair("targetType", obj.getClass().getSimpleName()), new Pair("builderClass", getClass().getSimpleName()), new Pair("builderId", builderId), new Pair("planCount", Integer.valueOf(arrayList.size()))));
        }
        return cVar;
    }

    public abstract c b();

    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object, sf.b] */
    public final void e(com.coui.animatekit.core.manager.c registry) {
        String str;
        int i9;
        j.g(registry, "registry");
        com.coui.animatekit.core.engine.c cVarA = a();
        if (cVarA == null) {
            ?? r1 = this.d;
            if (r1 != 0) {
                r1.invoke(Boolean.TRUE);
            }
            if (Log.isLoggable("AnimateKit", 5) || Log.isLoggable("AnimationBuilder", 5)) {
                Log.w("AnimationBuilder", "start: skipped (build returned null) scene=" + this.c);
                return;
            }
            return;
        }
        boolean z10 = Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationBuilder", 3);
        Object obj = this.f3106a;
        if (z10) {
            Pair pair = new Pair("buildId", cVarA.d);
            String str2 = this.c;
            if (str2 == null) {
                str2 = "unknown";
                str = str2;
            } else {
                str = "unknown";
            }
            Log.d("AnimationBuilder", a.a.g("builderStartRegister", pair, new Pair("scene", str2), new Pair("targetType", obj.getClass().getSimpleName()), new Pair("builderClass", getClass().getSimpleName()), new Pair("builderId", Integer.toHexString(System.identityHashCode(this))), new Pair("registryClass", com.coui.animatekit.core.manager.c.class.getSimpleName()), new Pair("animatorClass", cVarA.getClass().getSimpleName()), new Pair("animatorId", Integer.valueOf(cVarA.hashCode()))));
            i9 = 3;
        } else {
            str = "unknown";
            i9 = 3;
        }
        if (Log.isLoggable("AnimateKit", i9) || Log.isLoggable("AnimationBuilder", i9)) {
            Pair pair2 = new Pair("buildId", cVarA.d);
            String str3 = this.c;
            Log.d("AnimationBuilder", a.a.g("builderStart", pair2, new Pair("scene", str3 == null ? str : str3), new Pair("targetType", obj.getClass().getSimpleName()), new Pair("builderClass", getClass().getSimpleName()), new Pair("builderId", Integer.toHexString(System.identityHashCode(this))), new Pair("animatorClass", cVarA.getClass().getSimpleName()), new Pair("animatorId", Integer.valueOf(cVarA.hashCode()))));
        }
        cVarA.l(null, registry, new sf.b() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder$start$4
            {
                super(1);
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke(((Number) obj2).intValue());
                return kotlin.n.f10928a;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, sf.b] */
            public final void invoke(int i10) {
                ?? r0 = this.this$0.d;
                if (r0 != 0) {
                    r0.invoke(Boolean.FALSE);
                }
                c cVar = this.this$0;
                if (Log.isLoggable("AnimateKit", 5) || Log.isLoggable("AnimationBuilder", 5)) {
                    Log.w("AnimationBuilder", "start: skipped (timeout-" + i10 + ") scene=" + cVar.c);
                }
            }
        });
    }
}
