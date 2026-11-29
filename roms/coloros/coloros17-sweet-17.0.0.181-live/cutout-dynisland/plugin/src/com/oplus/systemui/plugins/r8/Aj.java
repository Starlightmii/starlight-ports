package com.oplus.systemui.plugins.r8;

import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Aj implements Function0 {
    public final /* synthetic */ Regex b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ int d;

    public /* synthetic */ Aj(Regex regex, CharSequence charSequence, int i) {
        this.b = regex;
        this.c = charSequence;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.b.find(this.c, this.d);
    }
}
