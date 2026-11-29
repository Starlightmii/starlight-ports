package org.apache.commons.lang3.time;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f12447b;

    public /* synthetic */ h(StringBuilder sb2, int i9) {
        this.f12446a = i9;
        this.f12447b = sb2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = (String) obj;
        switch (this.f12446a) {
            case 0:
                StringBuilder sb2 = this.f12447b;
                FastDateParser.d(sb2, str);
                sb2.append('|');
                break;
            default:
                StringBuilder sb3 = this.f12447b;
                sb3.append('|');
                FastDateParser.access$600(sb3, str);
                break;
        }
    }
}
