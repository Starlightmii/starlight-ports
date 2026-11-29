package org.apache.commons.lang3.text;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f12385g;

    @Override // org.apache.commons.lang3.text.h
    public final int a(int i9, char[] cArr) {
        switch (this.f12385g) {
            case 0:
                return 0;
            default:
                return cArr[i9] <= ' ' ? 1 : 0;
        }
    }
}
