package com.oplus.utrace.hlog;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ c(Function2 function2, int i) {
        this.a = i;
        this.b = function2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        Function2 function2 = this.b;
        switch (i) {
            case 0:
                return HLogConfigHelper.AnonymousClass1.invoke$lambda$5$lambda$2(function2, obj, obj2);
            default:
                return HLogReceiver.Companion.getLogFiles$lambda$7(function2, obj, obj2);
        }
    }
}
