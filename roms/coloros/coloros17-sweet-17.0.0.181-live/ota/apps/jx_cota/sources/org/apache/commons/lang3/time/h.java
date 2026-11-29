package org.apache.commons.lang3.time;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f7985b;

    public /* synthetic */ h(StringBuilder sb, int i7) {
        this.f7984a = i7;
        this.f7985b = sb;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7984a;
        StringBuilder sb = this.f7985b;
        String str = (String) obj;
        switch (i7) {
            case 0:
                FastDateParser.TimeZoneStrategy.lambda$new$0(sb, str);
                break;
            default:
                FastDateParser.lambda$appendDisplayNames$1(sb, str);
                break;
        }
    }
}
