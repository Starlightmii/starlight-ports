package org.apache.commons.lang3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f12363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharRange f12364b;
    public boolean c;

    public g(CharRange charRange) {
        this.f12364b = charRange;
        this.c = true;
        if (!charRange.negated) {
            this.f12363a = charRange.start;
            return;
        }
        if (charRange.start != 0) {
            this.f12363a = (char) 0;
        } else if (charRange.end == 65535) {
            this.c = false;
        } else {
            this.f12363a = (char) (charRange.end + 1);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.c) {
            throw new NoSuchElementException();
        }
        char c = this.f12363a;
        CharRange charRange = this.f12364b;
        if (charRange.negated) {
            char c4 = this.f12363a;
            if (c4 == 65535) {
                this.c = false;
            } else if (c4 + 1 != charRange.start) {
                this.f12363a = (char) (this.f12363a + 1);
            } else if (charRange.end == 65535) {
                this.c = false;
            } else {
                this.f12363a = (char) (charRange.end + 1);
            }
        } else if (this.f12363a < charRange.end) {
            this.f12363a = (char) (this.f12363a + 1);
        } else {
            this.c = false;
        }
        return Character.valueOf(c);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
