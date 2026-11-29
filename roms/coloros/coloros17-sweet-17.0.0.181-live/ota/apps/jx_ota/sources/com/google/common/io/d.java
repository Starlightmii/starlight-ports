package com.google.common.io;

import com.google.common.base.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d extends e {
    public final a c;
    public final Character d;

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public d(a aVar, Character ch2) {
        boolean z10;
        aVar.getClass();
        this.c = aVar;
        if (ch2 != null) {
            char cCharValue = ch2.charValue();
            byte[] bArr = aVar.f6635g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        y.i(z10, "Padding character %s was already in alphabet", ch2);
        this.d = ch2;
    }

    @Override // com.google.common.io.e
    public int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        int i9;
        int i10;
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        a aVar = this.c;
        if (!aVar.f6636h[length % aVar.f6633e]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceD.length());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequenceD.length()) {
            long jA = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                i9 = aVar.d;
                i10 = aVar.f6633e;
                if (i13 >= i10) {
                    break;
                }
                jA <<= i9;
                if (i11 + i13 < charSequenceD.length()) {
                    jA |= (long) aVar.a(charSequenceD.charAt(i14 + i11));
                    i14++;
                }
                i13++;
            }
            int i15 = aVar.f6634f;
            int i16 = (i15 * 8) - (i14 * i9);
            int i17 = (i15 - 1) * 8;
            while (i17 >= i16) {
                bArr[i12] = (byte) ((jA >>> i17) & 255);
                i17 -= 8;
                i12++;
            }
            i11 += i10;
        }
        return i12;
    }

    @Override // com.google.common.io.e
    public void c(StringBuilder sb2, byte[] bArr, int i9) {
        int i10 = 0;
        y.n(0, i9, bArr.length);
        while (i10 < i9) {
            a aVar = this.c;
            e(sb2, bArr, i10, Math.min(aVar.f6634f, i9 - i10));
            i10 += aVar.f6634f;
        }
    }

    @Override // com.google.common.io.e
    public final CharSequence d(CharSequence charSequence) {
        charSequence.getClass();
        Character ch2 = this.d;
        if (ch2 == null) {
            return charSequence;
        }
        char cCharValue = ch2.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final void e(StringBuilder sb2, byte[] bArr, int i9, int i10) {
        y.n(i9, i9 + i10, bArr.length);
        a aVar = this.c;
        int i11 = 0;
        y.g(i10 <= aVar.f6634f);
        long j2 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            j2 = (j2 | ((long) (bArr[i9 + i12] & 255))) << 8;
        }
        int i13 = aVar.d;
        int i14 = ((i10 + 1) * 8) - i13;
        while (i11 < i10 * 8) {
            sb2.append(aVar.f6632b[((int) (j2 >>> (i14 - i11))) & aVar.c]);
            i11 += i13;
        }
        Character ch2 = this.d;
        if (ch2 != null) {
            while (i11 < aVar.f6634f * 8) {
                sb2.append(ch2.charValue());
                i11 += i13;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.c.equals(dVar.c) && Objects.equals(this.d, dVar.d);
    }

    public e f(a aVar) {
        return new d(aVar, (Character) null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) ^ this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        a aVar = this.c;
        sb2.append(aVar);
        if (8 % aVar.d != 0) {
            Character ch2 = this.d;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public d(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }
}
