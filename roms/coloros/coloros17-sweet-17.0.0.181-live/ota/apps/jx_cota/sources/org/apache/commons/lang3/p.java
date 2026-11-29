package org.apache.commons.lang3;

import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7952b;

    public /* synthetic */ p(String str, int i7) {
        this.f7951a = i7;
        this.f7952b = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i7 = this.f7951a;
        String str = this.f7952b;
        switch (i7) {
            case 0:
                return LocaleUtils.lambda$countriesByLanguage$1(str, (String) obj);
            case 1:
                return LocaleUtils.lambda$languagesByCountry$3(str, (String) obj);
            default:
                return ThreadUtils.lambda$findThreadsByName$2(str, (ThreadGroup) obj);
        }
    }
}
