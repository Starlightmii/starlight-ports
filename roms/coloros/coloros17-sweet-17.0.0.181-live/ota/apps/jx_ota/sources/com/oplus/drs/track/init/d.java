package com.oplus.drs.track.init;

import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7823b;

    public /* synthetic */ d(String str, int i9) {
        this.f7822a = i9;
        this.f7823b = str;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i9 = this.f7822a;
        String value = this.f7823b;
        Long l4 = (Long) obj;
        e eVar = (e) obj2;
        switch (i9) {
            case 0:
                kotlin.jvm.internal.j.g(value, "$value");
                kotlin.jvm.internal.j.g(l4, "<anonymous parameter 0>");
                if (eVar == null) {
                    eVar = new e();
                }
                eVar.f7824a = value;
                break;
            case 1:
                kotlin.jvm.internal.j.g(value, "$value");
                kotlin.jvm.internal.j.g(l4, "<anonymous parameter 0>");
                if (eVar == null) {
                    eVar = new e();
                }
                eVar.c = value;
                break;
            case 2:
                kotlin.jvm.internal.j.g(value, "$value");
                kotlin.jvm.internal.j.g(l4, "<anonymous parameter 0>");
                if (eVar == null) {
                    eVar = new e();
                }
                eVar.f7826e = value;
                break;
            default:
                kotlin.jvm.internal.j.g(value, "$value");
                kotlin.jvm.internal.j.g(l4, "<anonymous parameter 0>");
                if (eVar == null) {
                    eVar = new e();
                }
                eVar.f7825b = value;
                break;
        }
        return eVar;
    }
}
