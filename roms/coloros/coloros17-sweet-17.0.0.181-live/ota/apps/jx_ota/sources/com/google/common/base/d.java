package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f6021a;

    public d(char c) {
        this.f6021a = c;
    }

    @Override // com.google.common.base.g
    public final boolean d(char c) {
        return c == this.f6021a;
    }

    public final String toString() {
        return "CharMatcher.is('" + g.a(this.f6021a) + "')";
    }
}
