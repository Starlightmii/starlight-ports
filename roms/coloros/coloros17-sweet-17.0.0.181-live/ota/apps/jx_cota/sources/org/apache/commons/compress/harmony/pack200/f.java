package org.apache.commons.compress.harmony.pack200;

import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements IntConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7664b;

    public /* synthetic */ f(int i7, Object obj) {
        this.f7663a = i7;
        this.f7664b = obj;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i7) {
        int i10 = this.f7663a;
        Object obj = this.f7664b;
        switch (i10) {
            case 0:
                ((IntList) obj).add(i7);
                break;
            default:
                ((SegmentHeader) obj).appendBandCodingSpecifier(i7);
                break;
        }
    }
}
