package org.apache.commons.io.input;

import java.io.Reader;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CharSequenceReader extends Reader implements Serializable {
    private static final long serialVersionUID = 3724187752191401220L;
    private final CharSequence charSequence;
    private final Integer end;
    private int idx;
    private int mark;
    private final int start;

    public CharSequenceReader(CharSequence charSequence) {
        this(charSequence, 0);
    }

    private int end() {
        int length = this.charSequence.length();
        Integer num = this.end;
        return Math.min(length, num == null ? Integer.MAX_VALUE : num.intValue());
    }

    private int start() {
        return Math.min(this.charSequence.length(), this.start);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i7 = this.start;
        this.idx = i7;
        this.mark = i7;
    }

    @Override // java.io.Reader
    public void mark(int i7) {
        this.mark = this.idx;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public int read() {
        if (this.idx >= end()) {
            return -1;
        }
        CharSequence charSequence = this.charSequence;
        int i7 = this.idx;
        this.idx = i7 + 1;
        return charSequence.charAt(i7);
    }

    @Override // java.io.Reader
    public boolean ready() {
        return this.idx < end();
    }

    @Override // java.io.Reader
    public void reset() {
        this.idx = this.mark;
    }

    @Override // java.io.Reader
    public long skip(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(okio.a.j("Number of characters to skip is less than zero: ", j));
        }
        if (this.idx >= end()) {
            return 0L;
        }
        int iMin = (int) Math.min(end(), ((long) this.idx) + j);
        int i7 = iMin - this.idx;
        this.idx = iMin;
        return i7;
    }

    public String toString() {
        return this.charSequence.subSequence(start(), end()).toString();
    }

    public CharSequenceReader(CharSequence charSequence, int i7) {
        this(charSequence, i7, Integer.MAX_VALUE);
    }

    public CharSequenceReader(String str, int i7, int i10) {
        if (i7 < 0) {
            throw new IllegalArgumentException(okio.a.f(i7, "Start index is less than zero: "));
        }
        if (i10 >= i7) {
            this.charSequence = str == null ? "" : str;
            this.start = i7;
            this.end = Integer.valueOf(i10);
            this.idx = i7;
            this.mark = i7;
            return;
        }
        throw new IllegalArgumentException(okio.a.i("End index is less than start ", i7, i10, ": "));
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i7, int i10) {
        if (this.idx >= end()) {
            return -1;
        }
        Objects.requireNonNull(cArr, "array");
        if (i10 >= 0 && i7 >= 0 && i7 + i10 <= cArr.length) {
            CharSequence charSequence = this.charSequence;
            if (charSequence instanceof String) {
                int iMin = Math.min(i10, end() - this.idx);
                String str = (String) this.charSequence;
                int i11 = this.idx;
                str.getChars(i11, i11 + iMin, cArr, i7);
                this.idx += iMin;
                return iMin;
            }
            if (charSequence instanceof StringBuilder) {
                int iMin2 = Math.min(i10, end() - this.idx);
                StringBuilder sb = (StringBuilder) this.charSequence;
                int i12 = this.idx;
                sb.getChars(i12, i12 + iMin2, cArr, i7);
                this.idx += iMin2;
                return iMin2;
            }
            if (charSequence instanceof StringBuffer) {
                int iMin3 = Math.min(i10, end() - this.idx);
                StringBuffer stringBuffer = (StringBuffer) this.charSequence;
                int i13 = this.idx;
                stringBuffer.getChars(i13, i13 + iMin3, cArr, i7);
                this.idx += iMin3;
                return iMin3;
            }
            int i14 = 0;
            for (int i15 = 0; i15 < i10; i15++) {
                int i16 = read();
                if (i16 == -1) {
                    break;
                }
                cArr[i7 + i15] = (char) i16;
                i14++;
            }
            return i14;
        }
        StringBuilder sb2 = new StringBuilder("Array Size=");
        okio.a.t(sb2, cArr.length, ", offset=", i7, ", length=");
        sb2.append(i10);
        throw new IndexOutOfBoundsException(sb2.toString());
    }
}
