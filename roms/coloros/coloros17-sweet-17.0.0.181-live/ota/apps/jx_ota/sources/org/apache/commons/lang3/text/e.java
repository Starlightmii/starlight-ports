package org.apache.commons.lang3.text;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char f12383g;

    public e(char c) {
        this.f12383g = c;
    }

    @Override // org.apache.commons.lang3.text.h
    public final int a(int i9, char[] cArr) {
        return this.f12383g == cArr[i9] ? 1 : 0;
    }
}
