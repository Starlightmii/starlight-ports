package org.apache.commons.lang3.time;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12448b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i9, int i10) {
        super(i9);
        this.f12448b = i10;
    }

    @Override // org.apache.commons.lang3.time.m
    public final int c(FastDateParser fastDateParser, int i9) {
        switch (this.f12448b) {
            case 0:
                return i9 < 100 ? FastDateParser.access$700(fastDateParser, i9) : i9;
            case 1:
                return i9 - 1;
            case 2:
                if (i9 == 7) {
                    return 1;
                }
                return 1 + i9;
            case 3:
                if (i9 == 24) {
                    return 0;
                }
                return i9;
            default:
                if (i9 == 12) {
                    return 0;
                }
                return i9;
        }
    }
}
