package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class CharRange implements Iterable<Character>, Serializable {
    static final CharRange[] EMPTY_ARRAY = new CharRange[0];
    private static final long serialVersionUID = 8270183163158333422L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient String f12343a;
    private final char end;
    private final boolean negated;
    private final char start;

    public CharRange(char c, char c4, boolean z10) {
        if (c > c4) {
            c4 = c;
            c = c4;
        }
        this.start = c;
        this.end = c4;
        this.negated = z10;
    }

    public static CharRange is(char c) {
        return new CharRange(c, c, false);
    }

    public static CharRange isIn(char c, char c4) {
        return new CharRange(c, c4, false);
    }

    public static CharRange isNot(char c) {
        return new CharRange(c, c, true);
    }

    public static CharRange isNotIn(char c, char c4) {
        return new CharRange(c, c4, true);
    }

    public boolean contains(char c) {
        return (c >= this.start && c <= this.end) != this.negated;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CharRange)) {
            return false;
        }
        CharRange charRange = (CharRange) obj;
        return this.start == charRange.start && this.end == charRange.end && this.negated == charRange.negated;
    }

    public char getEnd() {
        return this.end;
    }

    public char getStart() {
        return this.start;
    }

    public int hashCode() {
        return (this.end * 7) + this.start + 'S' + (this.negated ? 1 : 0);
    }

    public boolean isNegated() {
        return this.negated;
    }

    @Override // java.lang.Iterable
    public Iterator<Character> iterator() {
        return new g(this);
    }

    public String toString() {
        if (this.f12343a == null) {
            StringBuilder sb2 = new StringBuilder(4);
            if (isNegated()) {
                sb2.append('^');
            }
            sb2.append(this.start);
            if (this.start != this.end) {
                sb2.append('-');
                sb2.append(this.end);
            }
            this.f12343a = sb2.toString();
        }
        return this.f12343a;
    }

    public boolean contains(CharRange charRange) {
        Objects.requireNonNull(charRange, "range");
        if (this.negated) {
            if (charRange.negated) {
                return this.start >= charRange.start && this.end <= charRange.end;
            }
            return charRange.end < this.start || charRange.start > this.end;
        }
        if (charRange.negated) {
            return this.start == 0 && this.end == 65535;
        }
        return this.start <= charRange.start && this.end >= charRange.end;
    }
}
