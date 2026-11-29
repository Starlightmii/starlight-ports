package org.apache.commons.io.input;

import androidx.view.e;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.Reader;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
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

    public final int a() {
        int length = this.charSequence.length();
        Integer num = this.end;
        return Math.min(length, num == null ? CborTagType.MAX_VALUE : num.intValue());
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i9 = this.start;
        this.idx = i9;
        this.mark = i9;
    }

    @Override // java.io.Reader
    public void mark(int i9) {
        this.mark = this.idx;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public int read() {
        if (this.idx >= a()) {
            return -1;
        }
        CharSequence charSequence = this.charSequence;
        int i9 = this.idx;
        this.idx = i9 + 1;
        return charSequence.charAt(i9);
    }

    @Override // java.io.Reader
    public boolean ready() {
        return this.idx < a();
    }

    @Override // java.io.Reader
    public void reset() {
        this.idx = this.mark;
    }

    @Override // java.io.Reader
    public long skip(long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException(e.k("Number of characters to skip is less than zero: ", j2));
        }
        if (this.idx >= a()) {
            return 0L;
        }
        int iMin = (int) Math.min(a(), ((long) this.idx) + j2);
        int i9 = iMin - this.idx;
        this.idx = iMin;
        return i9;
    }

    public String toString() {
        CharSequence charSequence = this.charSequence;
        return charSequence.subSequence(Math.min(charSequence.length(), this.start), a()).toString();
    }

    public CharSequenceReader(CharSequence charSequence, int i9) {
        this(charSequence, i9, CborTagType.MAX_VALUE);
    }

    public CharSequenceReader(String str, int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException(e.f(i9, "Start index is less than zero: "));
        }
        if (i10 >= i9) {
            this.charSequence = str == null ? "" : str;
            this.start = i9;
            this.end = Integer.valueOf(i10);
            this.idx = i9;
            this.mark = i9;
            return;
        }
        throw new IllegalArgumentException(e.g(i9, "End index is less than start ", i10, ": "));
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i9, int i10) {
        if (this.idx >= a()) {
            return -1;
        }
        Objects.requireNonNull(cArr, "array");
        if (i10 >= 0 && i9 >= 0 && i9 + i10 <= cArr.length) {
            CharSequence charSequence = this.charSequence;
            if (charSequence instanceof String) {
                int iMin = Math.min(i10, a() - this.idx);
                String str = (String) this.charSequence;
                int i11 = this.idx;
                str.getChars(i11, i11 + iMin, cArr, i9);
                this.idx += iMin;
                return iMin;
            }
            if (charSequence instanceof StringBuilder) {
                int iMin2 = Math.min(i10, a() - this.idx);
                StringBuilder sb2 = (StringBuilder) this.charSequence;
                int i12 = this.idx;
                sb2.getChars(i12, i12 + iMin2, cArr, i9);
                this.idx += iMin2;
                return iMin2;
            }
            if (charSequence instanceof StringBuffer) {
                int iMin3 = Math.min(i10, a() - this.idx);
                StringBuffer stringBuffer = (StringBuffer) this.charSequence;
                int i13 = this.idx;
                stringBuffer.getChars(i13, i13 + iMin3, cArr, i9);
                this.idx += iMin3;
                return iMin3;
            }
            int i14 = 0;
            for (int i15 = 0; i15 < i10; i15++) {
                int i16 = read();
                if (i16 == -1) {
                    return i14;
                }
                cArr[i9 + i15] = (char) i16;
                i14++;
            }
            return i14;
        }
        StringBuilder sb3 = new StringBuilder("Array Size=");
        e.A(sb3, cArr.length, ", offset=", i9, ", length=");
        sb3.append(i10);
        throw new IndexOutOfBoundsException(sb3.toString());
    }
}
