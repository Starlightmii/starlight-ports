package com.oplus.drs.track.init;

import java.util.function.BiFunction;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7821b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f7820a = i9;
        this.f7821b = obj;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i9 = this.f7820a;
        Object obj3 = this.f7821b;
        switch (i9) {
            case 0:
                zb.a process = (zb.a) obj3;
                e eVar = (e) obj2;
                kotlin.jvm.internal.j.g(process, "$process");
                kotlin.jvm.internal.j.g((Long) obj, "<anonymous parameter 0>");
                if (eVar == null) {
                    eVar = new e();
                }
                eVar.f7827f = process;
                return eVar;
            default:
                JSONObject jSONObject = (JSONObject) obj3;
                e eVar2 = (e) obj2;
                kotlin.jvm.internal.j.g((Long) obj, "<anonymous parameter 0>");
                if (eVar2 == null) {
                    eVar2 = new e();
                }
                eVar2.d = jSONObject;
                return eVar2;
        }
    }
}
