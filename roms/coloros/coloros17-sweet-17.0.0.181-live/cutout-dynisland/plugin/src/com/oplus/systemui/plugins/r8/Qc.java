package com.oplus.systemui.plugins.r8;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class Qc extends Oc {
    public final int b;
    public final int c;
    public boolean d;
    public int e;

    public Qc(int i, int i2, int i3) {
        this.b = i3;
        this.c = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.d = z;
        this.e = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.Oc
    public final int nextInt() {
        int i = this.e;
        if (i != this.c) {
            this.e = this.b + i;
            return i;
        }
        if (!this.d) {
            throw new NoSuchElementException();
        }
        this.d = false;
        return i;
    }
}
