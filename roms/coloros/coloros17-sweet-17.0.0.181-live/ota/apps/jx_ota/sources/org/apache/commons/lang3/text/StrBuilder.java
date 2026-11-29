package org.apache.commons.lang3.text;

import com.google.common.math.o;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Supplier;
import org.apache.commons.lang3.ObjectUtils$Null;
import org.apache.commons.lang3.n;
import org.apache.commons.lang3.r;
import org.apache.commons.lang3.s;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class StrBuilder implements CharSequence, Appendable, Serializable {
    static final int CAPACITY = 32;
    private static final long serialVersionUID = 7628716375283629643L;
    protected char[] buffer;
    private String newLine;
    private String nullText;
    protected int size;

    public StrBuilder() {
        this(32);
    }

    public final void a(int i9, int i10, int i11) {
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i10, cArr, i9, this.size - i10);
        this.size -= i11;
    }

    public StrBuilder appendAll(Iterable<?> iterable) {
        if (iterable != null) {
            iterable.forEach(new com.oplus.ota.opex.b(this, 3));
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadLeft(int i9, int i10, char c) {
        return appendFixedWidthPadLeft(String.valueOf(i9), i10, c);
    }

    public StrBuilder appendFixedWidthPadRight(int i9, int i10, char c) {
        return appendFixedWidthPadRight(String.valueOf(i9), i10, c);
    }

    public StrBuilder appendNewLine() {
        String str = this.newLine;
        if (str != null) {
            return append(str);
        }
        append(System.lineSeparator());
        return this;
    }

    public StrBuilder appendNull() {
        String str = this.nullText;
        return str == null ? this : append(str);
    }

    public StrBuilder appendPadding(int i9, char c) {
        if (i9 >= 0) {
            ensureCapacity(this.size + i9);
            for (int i10 = 0; i10 < i9; i10++) {
                char[] cArr = this.buffer;
                int i11 = this.size;
                this.size = i11 + 1;
                cArr[i11] = c;
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(char c) {
        if (isNotEmpty()) {
            append(c);
        }
        return this;
    }

    public void appendTo(Appendable appendable) throws IOException {
        if (appendable instanceof Writer) {
            ((Writer) appendable).write(this.buffer, 0, this.size);
            return;
        }
        if (appendable instanceof StringBuilder) {
            ((StringBuilder) appendable).append(this.buffer, 0, this.size);
            return;
        }
        if (appendable instanceof StringBuffer) {
            ((StringBuffer) appendable).append(this.buffer, 0, this.size);
        } else if (appendable instanceof CharBuffer) {
            ((CharBuffer) appendable).put(this.buffer, 0, this.size);
        } else {
            appendable.append(this);
        }
    }

    public StrBuilder appendWithSeparators(Iterable<?> iterable, String str) {
        if (iterable != null) {
            String string = Objects.toString(str, "");
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                append(it.next());
                if (it.hasNext()) {
                    append(string);
                }
            }
        }
        return this;
    }

    public StrBuilder appendln(boolean z10) {
        return append(z10).appendNewLine();
    }

    public Reader asReader() {
        return new b(this);
    }

    public i asTokenizer() {
        return new c(this);
    }

    public Writer asWriter() {
        return new d(this);
    }

    public final void b(String str, int i9, int i10, int i11, int i12) {
        int i13 = (this.size - i11) + i12;
        if (i12 != i11) {
            ensureCapacity(i13);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i10, cArr, i9 + i12, this.size - i10);
            this.size = i13;
        }
        if (i12 > 0) {
            str.getChars(0, i12, this.buffer, i9);
        }
    }

    public int capacity() {
        return this.buffer.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i9) {
        if (i9 < 0 || i9 >= length()) {
            throw new StringIndexOutOfBoundsException(i9);
        }
        return this.buffer[i9];
    }

    public StrBuilder clear() {
        this.size = 0;
        return this;
    }

    public boolean contains(char c) {
        char[] cArr = this.buffer;
        for (int i9 = 0; i9 < this.size; i9++) {
            if (cArr[i9] == c) {
                return true;
            }
        }
        return false;
    }

    public StrBuilder delete(int i9, int i10) {
        int iValidateRange = validateRange(i9, i10);
        int i11 = iValidateRange - i9;
        if (i11 > 0) {
            a(i9, iValidateRange, i11);
        }
        return this;
    }

    public StrBuilder deleteAll(char c) {
        int i9 = 0;
        while (i9 < this.size) {
            if (this.buffer[i9] == c) {
                int i10 = i9;
                do {
                    i10++;
                    if (i10 >= this.size) {
                        break;
                    }
                } while (this.buffer[i10] == c);
                int i11 = i10 - i9;
                a(i9, i10, i11);
                i9 = i10 - i11;
            }
            i9++;
        }
        return this;
    }

    public StrBuilder deleteCharAt(int i9) {
        if (i9 < 0 || i9 >= this.size) {
            throw new StringIndexOutOfBoundsException(i9);
        }
        a(i9, i9 + 1, 1);
        return this;
    }

    public StrBuilder deleteFirst(char c) {
        for (int i9 = 0; i9 < this.size; i9++) {
            if (this.buffer[i9] == c) {
                a(i9, i9 + 1, 1);
                break;
            }
        }
        return this;
    }

    public boolean endsWith(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        int i9 = this.size;
        if (length > i9) {
            return false;
        }
        int i10 = i9 - length;
        int i11 = 0;
        while (i11 < length) {
            if (this.buffer[i10] != str.charAt(i11)) {
                return false;
            }
            i11++;
            i10++;
        }
        return true;
    }

    public StrBuilder ensureCapacity(final int i9) {
        char[] cArr = this.buffer;
        if (i9 > cArr.length) {
            int i10 = this.size;
            Object obj = new Supplier() { // from class: org.apache.commons.lang3.text.a
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new char[i9 * 2];
                }
            }.get();
            System.arraycopy(cArr, 0, obj, 0, i10);
            this.buffer = (char[]) obj;
        }
        return this;
    }

    public boolean equals(Object obj) {
        return (obj instanceof StrBuilder) && equals((StrBuilder) obj);
    }

    public boolean equalsIgnoreCase(StrBuilder strBuilder) {
        if (this == strBuilder) {
            return true;
        }
        int i9 = this.size;
        if (i9 != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            char c = cArr[i10];
            char c4 = cArr2[i10];
            if (c != c4 && Character.toUpperCase(c) != Character.toUpperCase(c4)) {
                return false;
            }
        }
        return true;
    }

    public char[] getChars(char[] cArr) {
        int length = length();
        if (cArr == null || cArr.length < length) {
            cArr = new char[length];
        }
        System.arraycopy(this.buffer, 0, cArr, 0, length);
        return cArr;
    }

    public String getNewLineText() {
        return this.newLine;
    }

    public String getNullText() {
        return this.nullText;
    }

    public int hashCode() {
        char[] cArr = this.buffer;
        int i9 = 0;
        for (int i10 = this.size - 1; i10 >= 0; i10--) {
            i9 = (i9 * 31) + cArr[i10];
        }
        return i9;
    }

    public int indexOf(char c) {
        return indexOf(c, 0);
    }

    public StrBuilder insert(int i9, boolean z10) {
        validateIndex(i9);
        if (z10) {
            ensureCapacity(this.size + 4);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i9, cArr, i9 + 4, this.size - i9);
            char[] cArr2 = this.buffer;
            cArr2[i9] = 't';
            cArr2[i9 + 1] = 'r';
            cArr2[i9 + 2] = 'u';
            cArr2[i9 + 3] = 'e';
            this.size += 4;
        } else {
            ensureCapacity(this.size + 5);
            char[] cArr3 = this.buffer;
            System.arraycopy(cArr3, i9, cArr3, i9 + 5, this.size - i9);
            char[] cArr4 = this.buffer;
            cArr4[i9] = 'f';
            cArr4[i9 + 1] = 'a';
            cArr4[i9 + 2] = 'l';
            cArr4[i9 + 3] = 's';
            cArr4[i9 + 4] = 'e';
            this.size += 5;
        }
        return this;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isNotEmpty() {
        return this.size > 0;
    }

    public int lastIndexOf(String str, int i9) {
        if (str == null) {
            return -1;
        }
        int length = length();
        int length2 = str.length();
        if (i9 > length) {
            i9 = length;
        }
        if (i9 < 0 || length2 > length) {
            return -1;
        }
        if (length2 != 0) {
            if (i9 + length2 > length) {
                i9 = length - length2;
            }
            char cCharAt = str.charAt(0);
            while (true) {
                if (charAt(i9) != cCharAt) {
                    i9--;
                    if (i9 < 0) {
                        return -1;
                    }
                } else {
                    int i10 = 1;
                    int i11 = length2 - 1;
                    while (true) {
                        if (i10 <= i11) {
                            if (charAt(i9 + i10) != str.charAt(i10) || charAt(i9 + i11) != str.charAt(i11)) {
                                break;
                            }
                            i10++;
                            i11--;
                        }
                    }
                    i9--;
                    if (i9 < 0) {
                        return -1;
                    }
                }
            }
        }
        return i9;
    }

    public String leftString(int i9) {
        if (i9 <= 0) {
            return "";
        }
        int i10 = this.size;
        return i9 >= i10 ? new String(this.buffer, 0, i10) : new String(this.buffer, 0, i9);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.size;
    }

    public String midString(int i9, int i10) {
        int i11;
        if (i9 < 0) {
            i9 = 0;
        }
        if (i10 <= 0 || i9 >= (i11 = this.size)) {
            return "";
        }
        return i11 <= i9 + i10 ? new String(this.buffer, i9, i11 - i9) : new String(this.buffer, i9, i10);
    }

    public StrBuilder minimizeCapacity() {
        if (this.buffer.length > length()) {
            char[] cArr = this.buffer;
            int i9 = this.size;
            Object obj = new og.f(this, 1).get();
            System.arraycopy(cArr, 0, obj, 0, i9);
            this.buffer = (char[]) obj;
        }
        return this;
    }

    public int readFrom(Readable readable) throws IOException {
        int i9 = this.size;
        if (readable instanceof Reader) {
            Reader reader = (Reader) readable;
            ensureCapacity(i9 + 1);
            while (true) {
                char[] cArr = this.buffer;
                int i10 = this.size;
                int i11 = reader.read(cArr, i10, cArr.length - i10);
                if (i11 == -1) {
                    break;
                }
                int i12 = this.size + i11;
                this.size = i12;
                ensureCapacity(i12 + 1);
            }
        } else if (readable instanceof CharBuffer) {
            CharBuffer charBuffer = (CharBuffer) readable;
            int iRemaining = charBuffer.remaining();
            ensureCapacity(this.size + iRemaining);
            charBuffer.get(this.buffer, this.size, iRemaining);
            this.size += iRemaining;
        } else {
            while (true) {
                ensureCapacity(this.size + 1);
                char[] cArr2 = this.buffer;
                int i13 = this.size;
                int i14 = readable.read(CharBuffer.wrap(cArr2, i13, cArr2.length - i13));
                if (i14 == -1) {
                    break;
                }
                this.size += i14;
            }
        }
        return this.size - i9;
    }

    public StrBuilder replace(int i9, int i10, String str) {
        int iValidateRange = validateRange(i9, i10);
        b(str, i9, iValidateRange, iValidateRange - i9, r.b(str));
        return this;
    }

    public StrBuilder replaceAll(char c, char c4) {
        if (c != c4) {
            for (int i9 = 0; i9 < this.size; i9++) {
                char[] cArr = this.buffer;
                if (cArr[i9] == c) {
                    cArr[i9] = c4;
                }
            }
        }
        return this;
    }

    public StrBuilder replaceFirst(char c, char c4) {
        if (c != c4) {
            for (int i9 = 0; i9 < this.size; i9++) {
                char[] cArr = this.buffer;
                if (cArr[i9] == c) {
                    cArr[i9] = c4;
                    break;
                }
            }
        }
        return this;
    }

    public StrBuilder reverse() {
        int i9 = this.size;
        if (i9 == 0) {
            return this;
        }
        int i10 = i9 / 2;
        char[] cArr = this.buffer;
        int i11 = i9 - 1;
        int i12 = 0;
        while (i12 < i10) {
            char c = cArr[i12];
            cArr[i12] = cArr[i11];
            cArr[i11] = c;
            i12++;
            i11--;
        }
        return this;
    }

    public String rightString(int i9) {
        if (i9 <= 0) {
            return "";
        }
        int i10 = this.size;
        return i9 >= i10 ? new String(this.buffer, 0, i10) : new String(this.buffer, i10 - i9, i9);
    }

    public StrBuilder setCharAt(int i9, char c) {
        if (i9 < 0 || i9 >= length()) {
            throw new StringIndexOutOfBoundsException(i9);
        }
        this.buffer[i9] = c;
        return this;
    }

    public StrBuilder setLength(int i9) {
        if (i9 < 0) {
            throw new StringIndexOutOfBoundsException(i9);
        }
        int i10 = this.size;
        if (i9 < i10) {
            this.size = i9;
        } else if (i9 > i10) {
            ensureCapacity(i9);
            Arrays.fill(this.buffer, this.size, i9, (char) 0);
            this.size = i9;
        }
        return this;
    }

    public StrBuilder setNewLineText(String str) {
        this.newLine = str;
        return this;
    }

    public StrBuilder setNullText(String str) {
        if (r.a(str)) {
            str = null;
        }
        this.nullText = str;
        return this;
    }

    public int size() {
        return this.size;
    }

    public boolean startsWith(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0) {
            return true;
        }
        if (length > this.size) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            if (this.buffer[i9] != str.charAt(i9)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i9, int i10) {
        if (i9 < 0) {
            throw new StringIndexOutOfBoundsException(i9);
        }
        if (i10 > this.size) {
            throw new StringIndexOutOfBoundsException(i10);
        }
        if (i9 <= i10) {
            return substring(i9, i10);
        }
        throw new StringIndexOutOfBoundsException(i10 - i9);
    }

    public String substring(int i9) {
        return substring(i9, this.size);
    }

    public char[] toCharArray() {
        int i9 = this.size;
        if (i9 == 0) {
            return org.apache.commons.lang3.e.f12358a;
        }
        char[] cArr = this.buffer;
        Object objApply = new o(5).apply(Integer.valueOf(i9));
        System.arraycopy(cArr, 0, objApply, 0, i9);
        return (char[]) objApply;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.buffer, 0, this.size);
    }

    public StringBuffer toStringBuffer() {
        StringBuffer stringBuffer = new StringBuffer(this.size);
        stringBuffer.append(this.buffer, 0, this.size);
        return stringBuffer;
    }

    public StringBuilder toStringBuilder() {
        StringBuilder sb2 = new StringBuilder(this.size);
        sb2.append(this.buffer, 0, this.size);
        return sb2;
    }

    public StrBuilder trim() {
        int i9 = this.size;
        if (i9 == 0) {
            return this;
        }
        char[] cArr = this.buffer;
        int i10 = 0;
        while (i10 < i9 && cArr[i10] <= ' ') {
            i10++;
        }
        while (i10 < i9 && cArr[i9 - 1] <= ' ') {
            i9--;
        }
        int i11 = this.size;
        if (i9 < i11) {
            delete(i9, i11);
        }
        if (i10 > 0) {
            delete(0, i10);
        }
        return this;
    }

    public void validateIndex(int i9) {
        if (i9 < 0 || i9 > this.size) {
            throw new StringIndexOutOfBoundsException(i9);
        }
    }

    public int validateRange(int i9, int i10) {
        if (i9 < 0) {
            throw new StringIndexOutOfBoundsException(i9);
        }
        int i11 = this.size;
        if (i10 > i11) {
            i10 = i11;
        }
        if (i9 <= i10) {
            return i10;
        }
        throw new StringIndexOutOfBoundsException("end < start");
    }

    public StrBuilder(int i9) {
        this.buffer = new char[i9 <= 0 ? 32 : i9];
    }

    public StrBuilder appendAll(Iterator<?> it) {
        if (it != null) {
            it.forEachRemaining(new com.oplus.ota.opex.b(this, 3));
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadLeft(Object obj, int i9, char c) {
        if (i9 > 0) {
            ensureCapacity(this.size + i9);
            ObjectUtils$Null objectUtils$Null = n.f12371a;
            String nullText = obj == null ? getNullText() : obj.toString();
            if (nullText == null) {
                nullText = "";
            }
            int length = nullText.length();
            if (length >= i9) {
                nullText.getChars(length - i9, length, this.buffer, this.size);
            } else {
                int i10 = this.size;
                int i11 = (i9 - length) + i10;
                Arrays.fill(this.buffer, i10, i11, c);
                nullText.getChars(0, length, this.buffer, i11);
            }
            this.size += i9;
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadRight(Object obj, int i9, char c) {
        if (i9 > 0) {
            ensureCapacity(this.size + i9);
            ObjectUtils$Null objectUtils$Null = n.f12371a;
            String nullText = obj == null ? getNullText() : obj.toString();
            if (nullText == null) {
                nullText = "";
            }
            int length = nullText.length();
            if (length >= i9) {
                nullText.getChars(0, i9, this.buffer, this.size);
            } else {
                nullText.getChars(0, length, this.buffer, this.size);
                int i10 = this.size + length;
                Arrays.fill(this.buffer, i10, (i10 + i9) - length, c);
            }
            this.size += i9;
        }
        return this;
    }

    public StrBuilder appendln(char c) {
        return append(c).appendNewLine();
    }

    public String build() {
        return toString();
    }

    public boolean equals(StrBuilder strBuilder) {
        int i9;
        if (this == strBuilder) {
            return true;
        }
        if (strBuilder == null || (i9 = this.size) != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            if (cArr[i10] != cArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public int indexOf(char c, int i9) {
        int iMax = Math.max(i9, 0);
        if (iMax >= this.size) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (iMax < this.size) {
            if (cArr[iMax] == c) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    public String substring(int i9, int i10) {
        return new String(this.buffer, i9, validateRange(i9, i10) - i9);
    }

    public <T> StrBuilder appendAll(T... tArr) {
        if (!org.apache.commons.lang3.e.c(tArr)) {
            for (T t4 : tArr) {
                append(t4);
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(char c, char c4) {
        if (isNotEmpty()) {
            append(c);
        } else {
            append(c4);
        }
        return this;
    }

    public StrBuilder appendln(char[] cArr) {
        return append(cArr).appendNewLine();
    }

    public StrBuilder(String str) {
        if (str == null) {
            this.buffer = new char[32];
        } else {
            this.buffer = new char[str.length() + 32];
            append(str);
        }
    }

    public StrBuilder append(boolean z10) {
        if (z10) {
            ensureCapacity(this.size + 4);
            char[] cArr = this.buffer;
            int i9 = this.size;
            int i10 = i9 + 1;
            this.size = i10;
            cArr[i9] = 't';
            int i11 = i9 + 2;
            this.size = i11;
            cArr[i10] = 'r';
            this.size = i9 + 3;
            cArr[i11] = 'u';
        } else {
            ensureCapacity(this.size + 5);
            char[] cArr2 = this.buffer;
            int i12 = this.size;
            int i13 = i12 + 1;
            this.size = i13;
            cArr2[i12] = 'f';
            int i14 = i12 + 2;
            this.size = i14;
            cArr2[i13] = 'a';
            int i15 = i12 + 3;
            this.size = i15;
            cArr2[i14] = 'l';
            this.size = i12 + 4;
            cArr2[i15] = 's';
        }
        char[] cArr3 = this.buffer;
        int i16 = this.size;
        this.size = i16 + 1;
        cArr3[i16] = 'e';
        return this;
    }

    public StrBuilder appendln(char[] cArr, int i9, int i10) {
        return append(cArr, i9, i10).appendNewLine();
    }

    public boolean contains(String str) {
        return indexOf(str, 0) >= 0;
    }

    public StrBuilder deleteFirst(String str) {
        int iIndexOf;
        int iB = r.b(str);
        if (iB > 0 && (iIndexOf = indexOf(str, 0)) >= 0) {
            a(iIndexOf, iIndexOf + iB, iB);
        }
        return this;
    }

    public StrBuilder replace(h hVar, String str, int i9, int i10, int i11) {
        int iValidateRange = validateRange(i9, i10);
        if (hVar != null && this.size != 0) {
            int iB = r.b(str);
            while (i9 < iValidateRange && i11 != 0) {
                int iA = hVar.a(i9, this.buffer);
                if (iA > 0) {
                    b(str, i9, i9 + iA, iA, iB);
                    iValidateRange = (iValidateRange - iA) + iB;
                    i9 = (i9 + iB) - 1;
                    if (i11 > 0) {
                        i11--;
                    }
                }
                i9++;
            }
        }
        return this;
    }

    public StrBuilder replaceAll(String str, String str2) {
        int iB = r.b(str);
        if (iB > 0) {
            int iB2 = r.b(str2);
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                b(str2, iIndexOf, iIndexOf + iB, iB, iB2);
                iIndexOf = indexOf(str, iIndexOf + iB2);
            }
        }
        return this;
    }

    public StrBuilder replaceFirst(String str, String str2) {
        int iIndexOf;
        int iB = r.b(str);
        if (iB > 0 && (iIndexOf = indexOf(str, 0)) >= 0) {
            b(str2, iIndexOf, iIndexOf + iB, iB, r.b(str2));
        }
        return this;
    }

    public StrBuilder appendln(double d) {
        return append(d).appendNewLine();
    }

    public boolean contains(h hVar) {
        return indexOf(hVar, 0) >= 0;
    }

    public StrBuilder appendSeparator(char c, int i9) {
        if (i9 > 0) {
            append(c);
        }
        return this;
    }

    public StrBuilder appendln(float f3) {
        return append(f3).appendNewLine();
    }

    public StrBuilder deleteAll(String str) {
        int iB = r.b(str);
        if (iB > 0) {
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                a(iIndexOf, iIndexOf + iB, iB);
                iIndexOf = indexOf(str, iIndexOf);
            }
        }
        return this;
    }

    public void getChars(int i9, int i10, char[] cArr, int i11) {
        if (i9 >= 0) {
            if (i10 < 0 || i10 > length()) {
                throw new StringIndexOutOfBoundsException(i10);
            }
            if (i9 <= i10) {
                System.arraycopy(this.buffer, i9, cArr, i11, i10 - i9);
                return;
            }
            throw new StringIndexOutOfBoundsException("end < start");
        }
        throw new StringIndexOutOfBoundsException(i9);
    }

    public int lastIndexOf(char c) {
        return lastIndexOf(c, this.size - 1);
    }

    public StrBuilder appendSeparator(String str) {
        return appendSeparator(str, (String) null);
    }

    public StrBuilder appendWithSeparators(Iterator<?> it, String str) {
        if (it != null) {
            String string = Objects.toString(str, "");
            while (it.hasNext()) {
                append(it.next());
                if (it.hasNext()) {
                    append(string);
                }
            }
        }
        return this;
    }

    public StrBuilder appendln(int i9) {
        return append(i9).appendNewLine();
    }

    public StrBuilder deleteFirst(h hVar) {
        return replace(hVar, null, 0, this.size, 1);
    }

    public int indexOf(String str) {
        return indexOf(str, 0);
    }

    public int lastIndexOf(char c, int i9) {
        int i10 = this.size;
        if (i9 >= i10) {
            i9 = i10 - 1;
        }
        if (i9 < 0) {
            return -1;
        }
        while (i9 >= 0) {
            if (this.buffer[i9] == c) {
                return i9;
            }
            i9--;
        }
        return -1;
    }

    public char[] toCharArray(int i9, int i10) {
        int iValidateRange = validateRange(i9, i10) - i9;
        if (iValidateRange == 0) {
            return org.apache.commons.lang3.e.f12358a;
        }
        char[] cArr = this.buffer;
        Object objApply = new o(4).apply(Integer.valueOf(iValidateRange));
        System.arraycopy(cArr, i9, objApply, 0, iValidateRange);
        return (char[]) objApply;
    }

    public StrBuilder appendSeparator(String str, int i9) {
        if (str != null && i9 > 0) {
            append(str);
        }
        return this;
    }

    public StrBuilder appendln(long j2) {
        return append(j2).appendNewLine();
    }

    public int indexOf(String str, int i9) {
        return s.f12376b.a(str, this, i9);
    }

    public StrBuilder replaceFirst(h hVar, String str) {
        return replace(hVar, str, 0, this.size, 1);
    }

    public StrBuilder appendSeparator(String str, String str2) {
        if (isEmpty()) {
            str = str2;
        }
        if (str != null) {
            append(str);
        }
        return this;
    }

    public StrBuilder appendln(Object obj) {
        return append(obj).appendNewLine();
    }

    public int indexOf(h hVar) {
        return indexOf(hVar, 0);
    }

    public int lastIndexOf(String str) {
        return lastIndexOf(str, this.size - 1);
    }

    public StrBuilder replaceAll(h hVar, String str) {
        return replace(hVar, str, 0, this.size, -1);
    }

    public StrBuilder appendln(StrBuilder strBuilder) {
        return append(strBuilder).appendNewLine();
    }

    public StrBuilder deleteAll(h hVar) {
        return replace(hVar, null, 0, this.size, -1);
    }

    public int indexOf(h hVar, int i9) {
        int i10;
        int iMax = Math.max(i9, 0);
        if (hVar != null && iMax < (i10 = this.size)) {
            char[] cArr = this.buffer;
            while (iMax < i10) {
                if (hVar.a(iMax, cArr) > 0) {
                    return iMax;
                }
                iMax++;
            }
        }
        return -1;
    }

    public int lastIndexOf(h hVar) {
        return lastIndexOf(hVar, this.size);
    }

    public StrBuilder appendln(StrBuilder strBuilder, int i9, int i10) {
        return append(strBuilder, i9, i10).appendNewLine();
    }

    public int lastIndexOf(h hVar, int i9) {
        int i10 = this.size;
        if (i9 >= i10) {
            i9 = i10 - 1;
        }
        if (hVar != null && i9 >= 0) {
            char[] cArr = this.buffer;
            while (i9 >= 0) {
                if (hVar.a(i9, cArr) > 0) {
                    return i9;
                }
                i9--;
            }
        }
        return -1;
    }

    public StrBuilder appendWithSeparators(Object[] objArr, String str) {
        if (objArr != null && objArr.length > 0) {
            String string = Objects.toString(str, "");
            append(objArr[0]);
            for (int i9 = 1; i9 < objArr.length; i9++) {
                append(string);
                append(objArr[i9]);
            }
        }
        return this;
    }

    public StrBuilder appendln(String str) {
        return append(str).appendNewLine();
    }

    public StrBuilder appendln(String str, int i9, int i10) {
        return append(str, i9, i10).appendNewLine();
    }

    @Override // java.lang.Appendable
    public StrBuilder append(char c) {
        ensureCapacity(length() + 1);
        char[] cArr = this.buffer;
        int i9 = this.size;
        this.size = i9 + 1;
        cArr[i9] = c;
        return this;
    }

    public StrBuilder appendln(String str, Object... objArr) {
        return append(str, objArr).appendNewLine();
    }

    public StrBuilder appendln(StringBuffer stringBuffer) {
        return append(stringBuffer).appendNewLine();
    }

    public StrBuilder appendln(StringBuffer stringBuffer, int i9, int i10) {
        return append(stringBuffer, i9, i10).appendNewLine();
    }

    public StrBuilder append(char[] cArr) {
        if (cArr == null) {
            return appendNull();
        }
        int length = cArr.length;
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            System.arraycopy(cArr, 0, this.buffer, length2, length);
            this.size += length;
        }
        return this;
    }

    public StrBuilder appendln(StringBuilder sb2) {
        return append(sb2).appendNewLine();
    }

    public StrBuilder insert(int i9, char c) {
        validateIndex(i9);
        ensureCapacity(this.size + 1);
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i9, cArr, i9 + 1, this.size - i9);
        this.buffer[i9] = c;
        this.size++;
        return this;
    }

    public StrBuilder appendln(StringBuilder sb2, int i9, int i10) {
        return append(sb2, i9, i10).appendNewLine();
    }

    public StrBuilder insert(int i9, char[] cArr) {
        validateIndex(i9);
        if (cArr == null) {
            return insert(i9, this.nullText);
        }
        int length = cArr.length;
        if (length > 0) {
            ensureCapacity(this.size + length);
            char[] cArr2 = this.buffer;
            System.arraycopy(cArr2, i9, cArr2, i9 + length, this.size - i9);
            System.arraycopy(cArr, 0, this.buffer, i9, length);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(char[] cArr, int i9, int i10) {
        if (cArr == null) {
            return appendNull();
        }
        if (i9 >= 0 && i9 <= cArr.length) {
            if (i10 < 0 || i9 + i10 > cArr.length) {
                throw new StringIndexOutOfBoundsException(androidx.view.e.f(i10, "Invalid length: "));
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                System.arraycopy(cArr, i9, this.buffer, length, i10);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException(androidx.view.e.f(i10, "Invalid startIndex: "));
    }

    public StrBuilder insert(int i9, char[] cArr, int i10, int i11) {
        validateIndex(i9);
        if (cArr == null) {
            return insert(i9, this.nullText);
        }
        if (i10 >= 0 && i10 <= cArr.length) {
            if (i11 < 0 || i10 + i11 > cArr.length) {
                throw new StringIndexOutOfBoundsException(androidx.view.e.f(i11, "Invalid length: "));
            }
            if (i11 > 0) {
                ensureCapacity(this.size + i11);
                char[] cArr2 = this.buffer;
                System.arraycopy(cArr2, i9, cArr2, i9 + i11, this.size - i9);
                System.arraycopy(cArr, i10, this.buffer, i9, i11);
                this.size += i11;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException(androidx.view.e.f(i10, "Invalid offset: "));
    }

    public StrBuilder append(CharBuffer charBuffer) {
        if (charBuffer == null) {
            return appendNull();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            int length = length();
            ensureCapacity(length + iRemaining);
            System.arraycopy(charBuffer.array(), charBuffer.position() + charBuffer.arrayOffset(), this.buffer, length, iRemaining);
            this.size += iRemaining;
        } else {
            append(charBuffer.toString());
        }
        return this;
    }

    public StrBuilder insert(int i9, double d) {
        return insert(i9, String.valueOf(d));
    }

    public StrBuilder append(CharBuffer charBuffer, int i9, int i10) {
        if (charBuffer == null) {
            return appendNull();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            if (i9 < 0 || i9 > iRemaining) {
                throw new StringIndexOutOfBoundsException("startIndex must be valid");
            }
            if (i10 >= 0 && i9 + i10 <= iRemaining) {
                int length = length();
                ensureCapacity(length + i10);
                System.arraycopy(charBuffer.array(), charBuffer.position() + charBuffer.arrayOffset() + i9, this.buffer, length, i10);
                this.size += i10;
            } else {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
        } else {
            append(charBuffer.toString(), i9, i10);
        }
        return this;
    }

    public StrBuilder insert(int i9, float f3) {
        return insert(i9, String.valueOf(f3));
    }

    public StrBuilder insert(int i9, int i10) {
        return insert(i9, String.valueOf(i10));
    }

    public StrBuilder insert(int i9, long j2) {
        return insert(i9, String.valueOf(j2));
    }

    public StrBuilder insert(int i9, Object obj) {
        if (obj == null) {
            return insert(i9, this.nullText);
        }
        return insert(i9, obj.toString());
    }

    public StrBuilder insert(int i9, String str) {
        int length;
        validateIndex(i9);
        if (str == null) {
            str = this.nullText;
        }
        if (str != null && (length = str.length()) > 0) {
            int i10 = this.size + length;
            ensureCapacity(i10);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i9, cArr, i9 + length, this.size - i9);
            this.size = i10;
            str.getChars(0, length, this.buffer, i9);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence charSequence) {
        if (charSequence == null) {
            return appendNull();
        }
        if (charSequence instanceof StrBuilder) {
            return append((StrBuilder) charSequence);
        }
        if (charSequence instanceof StringBuilder) {
            return append((StringBuilder) charSequence);
        }
        if (charSequence instanceof StringBuffer) {
            return append((StringBuffer) charSequence);
        }
        if (charSequence instanceof CharBuffer) {
            return append((CharBuffer) charSequence);
        }
        return append(charSequence.toString());
    }

    @Override // java.lang.Appendable
    public StrBuilder append(CharSequence charSequence, int i9, int i10) {
        if (charSequence == null) {
            return appendNull();
        }
        return append(charSequence.toString(), i9, i10);
    }

    public StrBuilder append(double d) {
        return append(String.valueOf(d));
    }

    public StrBuilder append(float f3) {
        return append(String.valueOf(f3));
    }

    public StrBuilder append(int i9) {
        return append(String.valueOf(i9));
    }

    public StrBuilder append(long j2) {
        return append(String.valueOf(j2));
    }

    public StrBuilder append(Object obj) {
        if (obj == null) {
            return appendNull();
        }
        if (obj instanceof CharSequence) {
            return append((CharSequence) obj);
        }
        return append(obj.toString());
    }

    public StrBuilder append(StrBuilder strBuilder) {
        if (strBuilder == null) {
            return appendNull();
        }
        int length = strBuilder.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            System.arraycopy(strBuilder.buffer, 0, this.buffer, length2, length);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StrBuilder strBuilder, int i9, int i10) {
        int i11;
        if (strBuilder == null) {
            return appendNull();
        }
        if (i9 >= 0 && i9 <= strBuilder.length()) {
            if (i10 < 0 || (i11 = i9 + i10) > strBuilder.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                strBuilder.getChars(i9, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(String str) {
        if (str == null) {
            return appendNull();
        }
        int length = str.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            str.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(String str, int i9, int i10) {
        int i11;
        if (str == null) {
            return appendNull();
        }
        if (i9 >= 0 && i9 <= str.length()) {
            if (i10 < 0 || (i11 = i9 + i10) > str.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                str.getChars(i9, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(String str, Object... objArr) {
        return append(String.format(str, objArr));
    }

    public StrBuilder append(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return appendNull();
        }
        int length = stringBuffer.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            stringBuffer.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StringBuffer stringBuffer, int i9, int i10) {
        int i11;
        if (stringBuffer == null) {
            return appendNull();
        }
        if (i9 >= 0 && i9 <= stringBuffer.length()) {
            if (i10 < 0 || (i11 = i9 + i10) > stringBuffer.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                stringBuffer.getChars(i9, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(StringBuilder sb2) {
        if (sb2 == null) {
            return appendNull();
        }
        int length = sb2.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            sb2.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StringBuilder sb2, int i9, int i10) {
        int i11;
        if (sb2 == null) {
            return appendNull();
        }
        if (i9 >= 0 && i9 <= sb2.length()) {
            if (i10 < 0 || (i11 = i9 + i10) > sb2.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                sb2.getChars(i9, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }
}
