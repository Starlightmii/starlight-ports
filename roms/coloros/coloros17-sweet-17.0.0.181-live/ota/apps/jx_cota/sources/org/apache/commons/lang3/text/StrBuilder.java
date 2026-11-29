package org.apache.commons.lang3.text;

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okio.a;
import org.apache.commons.compress.archivers.d;
import org.apache.commons.io.l;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.Builder;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class StrBuilder implements CharSequence, Appendable, Serializable, Builder<String> {
    static final int CAPACITY = 32;
    private static final long serialVersionUID = 7628716375283629643L;
    protected char[] buffer;
    private String newLine;
    private String nullText;
    protected int size;

    public final class StrBuilderTokenizer extends StrTokenizer {
        public StrBuilderTokenizer() {
        }

        @Override // org.apache.commons.lang3.text.StrTokenizer
        public String getContent() {
            String content = super.getContent();
            return content == null ? StrBuilder.this.toString() : content;
        }

        @Override // org.apache.commons.lang3.text.StrTokenizer
        public List<String> tokenize(char[] cArr, int i7, int i10) {
            if (cArr != null) {
                return super.tokenize(cArr, i7, i10);
            }
            StrBuilder strBuilder = StrBuilder.this;
            return super.tokenize(strBuilder.buffer, 0, strBuilder.size());
        }
    }

    public final class StrBuilderWriter extends Writer {
        public StrBuilderWriter() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            StrBuilder.this.append(cArr);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i7, int i10) {
            StrBuilder.this.append(cArr, i7, i10);
        }

        @Override // java.io.Writer
        public void write(int i7) {
            StrBuilder.this.append((char) i7);
        }

        @Override // java.io.Writer
        public void write(String str) {
            StrBuilder.this.append(str);
        }

        @Override // java.io.Writer
        public void write(String str, int i7, int i10) {
            StrBuilder.this.append(str, i7, i10);
        }
    }

    public StrBuilder() {
        this(32);
    }

    private void deleteImpl(int i7, int i10, int i11) {
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i10, cArr, i7, this.size - i10);
        this.size -= i11;
    }

    private void replaceImpl(int i7, int i10, int i11, String str, int i12) {
        int i13 = (this.size - i11) + i12;
        if (i12 != i11) {
            ensureCapacity(i13);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i10, cArr, i7 + i12, this.size - i10);
            this.size = i13;
        }
        if (i12 > 0) {
            str.getChars(0, i12, this.buffer, i7);
        }
    }

    public StrBuilder appendAll(Iterable<?> iterable) {
        if (iterable != null) {
            iterable.forEach(new d(19, this));
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadLeft(int i7, int i10, char c5) {
        return appendFixedWidthPadLeft(String.valueOf(i7), i10, c5);
    }

    public StrBuilder appendFixedWidthPadRight(int i7, int i10, char c5) {
        return appendFixedWidthPadRight(String.valueOf(i7), i10, c5);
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

    public StrBuilder appendPadding(int i7, char c5) {
        if (i7 >= 0) {
            ensureCapacity(this.size + i7);
            for (int i10 = 0; i10 < i7; i10++) {
                char[] cArr = this.buffer;
                int i11 = this.size;
                this.size = i11 + 1;
                cArr[i11] = c5;
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(char c5) {
        if (isNotEmpty()) {
            append(c5);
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
        return new StrBuilderReader();
    }

    public StrTokenizer asTokenizer() {
        return new StrBuilderTokenizer();
    }

    public Writer asWriter() {
        return new StrBuilderWriter();
    }

    public int capacity() {
        return this.buffer.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i7) {
        if (i7 < 0 || i7 >= length()) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        return this.buffer[i7];
    }

    public StrBuilder clear() {
        this.size = 0;
        return this;
    }

    public boolean contains(char c5) {
        char[] cArr = this.buffer;
        for (int i7 = 0; i7 < this.size; i7++) {
            if (cArr[i7] == c5) {
                return true;
            }
        }
        return false;
    }

    public StrBuilder delete(int i7, int i10) {
        int iValidateRange = validateRange(i7, i10);
        int i11 = iValidateRange - i7;
        if (i11 > 0) {
            deleteImpl(i7, iValidateRange, i11);
        }
        return this;
    }

    public StrBuilder deleteAll(char c5) {
        int i7 = 0;
        while (i7 < this.size) {
            if (this.buffer[i7] == c5) {
                int i10 = i7;
                do {
                    i10++;
                    if (i10 >= this.size) {
                        break;
                    }
                } while (this.buffer[i10] == c5);
                int i11 = i10 - i7;
                deleteImpl(i7, i10, i11);
                i7 = i10 - i11;
            }
            i7++;
        }
        return this;
    }

    public StrBuilder deleteCharAt(int i7) {
        if (i7 < 0 || i7 >= this.size) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        deleteImpl(i7, i7 + 1, 1);
        return this;
    }

    public StrBuilder deleteFirst(char c5) {
        for (int i7 = 0; i7 < this.size; i7++) {
            if (this.buffer[i7] == c5) {
                deleteImpl(i7, i7 + 1, 1);
                return this;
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
        int i7 = this.size;
        if (length > i7) {
            return false;
        }
        int i10 = i7 - length;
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

    public StrBuilder ensureCapacity(int i7) {
        char[] cArr = this.buffer;
        if (i7 > cArr.length) {
            char[] cArr2 = new char[i7 * 2];
            this.buffer = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.size);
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
        int i7 = this.size;
        if (i7 != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i10 = i7 - 1; i10 >= 0; i10--) {
            char c5 = cArr[i10];
            char c10 = cArr2[i10];
            if (c5 != c10 && Character.toUpperCase(c5) != Character.toUpperCase(c10)) {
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
        int i7 = 0;
        for (int i10 = this.size - 1; i10 >= 0; i10--) {
            i7 = (i7 * 31) + cArr[i10];
        }
        return i7;
    }

    public int indexOf(char c5) {
        return indexOf(c5, 0);
    }

    public StrBuilder insert(int i7, boolean z10) {
        validateIndex(i7);
        if (z10) {
            ensureCapacity(this.size + 4);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i7, cArr, i7 + 4, this.size - i7);
            char[] cArr2 = this.buffer;
            cArr2[i7] = 't';
            cArr2[i7 + 1] = 'r';
            cArr2[i7 + 2] = 'u';
            cArr2[i7 + 3] = 'e';
            this.size += 4;
            return this;
        }
        ensureCapacity(this.size + 5);
        char[] cArr3 = this.buffer;
        System.arraycopy(cArr3, i7, cArr3, i7 + 5, this.size - i7);
        char[] cArr4 = this.buffer;
        cArr4[i7] = 'f';
        cArr4[i7 + 1] = 'a';
        cArr4[i7 + 2] = 'l';
        cArr4[i7 + 3] = 's';
        cArr4[i7 + 4] = 'e';
        this.size += 5;
        return this;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isNotEmpty() {
        return this.size > 0;
    }

    public int lastIndexOf(char c5) {
        return lastIndexOf(c5, this.size - 1);
    }

    public String leftString(int i7) {
        if (i7 <= 0) {
            return "";
        }
        int i10 = this.size;
        return i7 >= i10 ? new String(this.buffer, 0, i10) : new String(this.buffer, 0, i7);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.size;
    }

    public String midString(int i7, int i10) {
        int i11;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 <= 0 || i7 >= (i11 = this.size)) {
            return "";
        }
        return i11 <= i7 + i10 ? new String(this.buffer, i7, i11 - i7) : new String(this.buffer, i7, i10);
    }

    public StrBuilder minimizeCapacity() {
        if (this.buffer.length > length()) {
            char[] cArr = this.buffer;
            char[] cArr2 = new char[length()];
            this.buffer = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.size);
        }
        return this;
    }

    public int readFrom(Readable readable) throws IOException {
        int i7 = this.size;
        if (readable instanceof Reader) {
            Reader reader = (Reader) readable;
            ensureCapacity(i7 + 1);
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
        return this.size - i7;
    }

    public StrBuilder replace(int i7, int i10, String str) {
        int iValidateRange = validateRange(i7, i10);
        replaceImpl(i7, iValidateRange, iValidateRange - i7, str, StringUtils.length(str));
        return this;
    }

    public StrBuilder replaceAll(char c5, char c10) {
        if (c5 != c10) {
            for (int i7 = 0; i7 < this.size; i7++) {
                char[] cArr = this.buffer;
                if (cArr[i7] == c5) {
                    cArr[i7] = c10;
                }
            }
        }
        return this;
    }

    public StrBuilder replaceFirst(char c5, char c10) {
        if (c5 != c10) {
            for (int i7 = 0; i7 < this.size; i7++) {
                char[] cArr = this.buffer;
                if (cArr[i7] == c5) {
                    cArr[i7] = c10;
                    return this;
                }
            }
        }
        return this;
    }

    public StrBuilder reverse() {
        int i7 = this.size;
        if (i7 != 0) {
            int i10 = i7 / 2;
            char[] cArr = this.buffer;
            int i11 = i7 - 1;
            int i12 = 0;
            while (i12 < i10) {
                char c5 = cArr[i12];
                cArr[i12] = cArr[i11];
                cArr[i11] = c5;
                i12++;
                i11--;
            }
        }
        return this;
    }

    public String rightString(int i7) {
        if (i7 <= 0) {
            return "";
        }
        int i10 = this.size;
        return i7 >= i10 ? new String(this.buffer, 0, i10) : new String(this.buffer, i10 - i7, i7);
    }

    public StrBuilder setCharAt(int i7, char c5) {
        if (i7 < 0 || i7 >= length()) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        this.buffer[i7] = c5;
        return this;
    }

    public StrBuilder setLength(int i7) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        int i10 = this.size;
        if (i7 < i10) {
            this.size = i7;
            return this;
        }
        if (i7 > i10) {
            ensureCapacity(i7);
            this.size = i7;
            for (int i11 = this.size; i11 < i7; i11++) {
                this.buffer[i11] = 0;
            }
        }
        return this;
    }

    public StrBuilder setNewLineText(String str) {
        this.newLine = str;
        return this;
    }

    public StrBuilder setNullText(String str) {
        if (StringUtils.isEmpty(str)) {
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
        for (int i7 = 0; i7 < length; i7++) {
            if (this.buffer[i7] != str.charAt(i7)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i7, int i10) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        if (i10 > this.size) {
            throw new StringIndexOutOfBoundsException(i10);
        }
        if (i7 <= i10) {
            return substring(i7, i10);
        }
        throw new StringIndexOutOfBoundsException(i10 - i7);
    }

    public String substring(int i7) {
        return substring(i7, this.size);
    }

    public char[] toCharArray() {
        int i7 = this.size;
        if (i7 == 0) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        char[] cArr = new char[i7];
        System.arraycopy(this.buffer, 0, cArr, 0, i7);
        return cArr;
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
        StringBuilder sb = new StringBuilder(this.size);
        sb.append(this.buffer, 0, this.size);
        return sb;
    }

    public StrBuilder trim() {
        int i7 = this.size;
        if (i7 != 0) {
            char[] cArr = this.buffer;
            int i10 = 0;
            while (i10 < i7 && cArr[i10] <= ' ') {
                i10++;
            }
            while (i10 < i7 && cArr[i7 - 1] <= ' ') {
                i7--;
            }
            int i11 = this.size;
            if (i7 < i11) {
                delete(i7, i11);
            }
            if (i10 > 0) {
                delete(0, i10);
            }
        }
        return this;
    }

    public void validateIndex(int i7) {
        if (i7 < 0 || i7 > this.size) {
            throw new StringIndexOutOfBoundsException(i7);
        }
    }

    public int validateRange(int i7, int i10) {
        if (i7 < 0) {
            throw new StringIndexOutOfBoundsException(i7);
        }
        int i11 = this.size;
        if (i10 > i11) {
            i10 = i11;
        }
        if (i7 <= i10) {
            return i10;
        }
        throw new StringIndexOutOfBoundsException("end < start");
    }

    public final class StrBuilderReader extends Reader {
        private int mark;
        private int pos;

        public StrBuilderReader() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Reader
        public void mark(int i7) {
            this.mark = this.pos;
        }

        @Override // java.io.Reader
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.Reader
        public int read() {
            if (!ready()) {
                return -1;
            }
            StrBuilder strBuilder = StrBuilder.this;
            int i7 = this.pos;
            this.pos = i7 + 1;
            return strBuilder.charAt(i7);
        }

        @Override // java.io.Reader
        public boolean ready() {
            return this.pos < StrBuilder.this.size();
        }

        @Override // java.io.Reader
        public void reset() {
            this.pos = this.mark;
        }

        @Override // java.io.Reader
        public long skip(long j) {
            if (((long) this.pos) + j > StrBuilder.this.size()) {
                j = StrBuilder.this.size() - this.pos;
            }
            if (j < 0) {
                return 0L;
            }
            this.pos = Math.addExact(this.pos, Math.toIntExact(j));
            return j;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i7, int i10) {
            int i11;
            if (i7 < 0 || i10 < 0 || i7 > cArr.length || (i11 = i7 + i10) > cArr.length || i11 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i10 == 0) {
                return 0;
            }
            if (this.pos >= StrBuilder.this.size()) {
                return -1;
            }
            if (this.pos + i10 > StrBuilder.this.size()) {
                i10 = StrBuilder.this.size() - this.pos;
            }
            StrBuilder strBuilder = StrBuilder.this;
            int i12 = this.pos;
            strBuilder.getChars(i12, i12 + i10, cArr, i7);
            this.pos += i10;
            return i10;
        }
    }

    public StrBuilder(int i7) {
        this.buffer = new char[i7 <= 0 ? 32 : i7];
    }

    public StrBuilder appendAll(Iterator<?> it) {
        if (it != null) {
            it.forEachRemaining(new d(19, this));
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadLeft(Object obj, int i7, char c5) {
        if (i7 > 0) {
            ensureCapacity(this.size + i7);
            String string = ObjectUtils.toString(obj, new l(5, this));
            if (string == null) {
                string = "";
            }
            int length = string.length();
            if (length >= i7) {
                string.getChars(length - i7, length, this.buffer, this.size);
            } else {
                int i10 = i7 - length;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.buffer[this.size + i11] = c5;
                }
                string.getChars(0, length, this.buffer, this.size + i10);
            }
            this.size += i7;
        }
        return this;
    }

    public StrBuilder appendFixedWidthPadRight(Object obj, int i7, char c5) {
        if (i7 > 0) {
            ensureCapacity(this.size + i7);
            String string = ObjectUtils.toString(obj, new l(5, this));
            if (string == null) {
                string = "";
            }
            int length = string.length();
            if (length >= i7) {
                string.getChars(0, i7, this.buffer, this.size);
            } else {
                int i10 = i7 - length;
                string.getChars(0, length, this.buffer, this.size);
                for (int i11 = 0; i11 < i10; i11++) {
                    this.buffer[this.size + length + i11] = c5;
                }
            }
            this.size += i7;
        }
        return this;
    }

    public StrBuilder appendln(char c5) {
        return append(c5).appendNewLine();
    }

    @Override // org.apache.commons.lang3.builder.Builder
    public String build() {
        return toString();
    }

    public boolean equals(StrBuilder strBuilder) {
        int i7;
        if (this == strBuilder) {
            return true;
        }
        if (strBuilder == null || (i7 = this.size) != strBuilder.size) {
            return false;
        }
        char[] cArr = this.buffer;
        char[] cArr2 = strBuilder.buffer;
        for (int i10 = i7 - 1; i10 >= 0; i10--) {
            if (cArr[i10] != cArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public int indexOf(char c5, int i7) {
        int iMax = Math.max(i7, 0);
        if (iMax >= this.size) {
            return -1;
        }
        char[] cArr = this.buffer;
        while (iMax < this.size) {
            if (cArr[iMax] == c5) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    public int lastIndexOf(char c5, int i7) {
        int i10 = this.size;
        if (i7 >= i10) {
            i7 = i10 - 1;
        }
        if (i7 < 0) {
            return -1;
        }
        while (i7 >= 0) {
            if (this.buffer[i7] == c5) {
                return i7;
            }
            i7--;
        }
        return -1;
    }

    public String substring(int i7, int i10) {
        return new String(this.buffer, i7, validateRange(i7, i10) - i7);
    }

    public <T> StrBuilder appendAll(T... tArr) {
        if (ArrayUtils.isNotEmpty(tArr)) {
            for (T t9 : tArr) {
                append(t9);
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(char c5, char c10) {
        if (isNotEmpty()) {
            append(c5);
            return this;
        }
        append(c10);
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
            int i7 = this.size;
            int i10 = i7 + 1;
            this.size = i10;
            cArr[i7] = 't';
            int i11 = i7 + 2;
            this.size = i11;
            cArr[i10] = 'r';
            this.size = i7 + 3;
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

    public StrBuilder appendln(char[] cArr, int i7, int i10) {
        return append(cArr, i7, i10).appendNewLine();
    }

    public boolean contains(String str) {
        return indexOf(str, 0) >= 0;
    }

    public StrBuilder deleteFirst(String str) {
        int iIndexOf;
        int length = StringUtils.length(str);
        if (length > 0 && (iIndexOf = indexOf(str, 0)) >= 0) {
            deleteImpl(iIndexOf, iIndexOf + length, length);
        }
        return this;
    }

    public int lastIndexOf(String str) {
        return lastIndexOf(str, this.size - 1);
    }

    public StrBuilder replace(StrMatcher strMatcher, String str, int i7, int i10, int i11) {
        return replaceImpl(strMatcher, str, i7, validateRange(i7, i10), i11);
    }

    public StrBuilder replaceAll(String str, String str2) {
        int length = StringUtils.length(str);
        if (length > 0) {
            int length2 = StringUtils.length(str2);
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                replaceImpl(iIndexOf, iIndexOf + length, length, str2, length2);
                iIndexOf = indexOf(str, iIndexOf + length2);
            }
        }
        return this;
    }

    public StrBuilder replaceFirst(String str, String str2) {
        int iIndexOf;
        int length = StringUtils.length(str);
        if (length <= 0 || (iIndexOf = indexOf(str, 0)) < 0) {
            return this;
        }
        replaceImpl(iIndexOf, iIndexOf + length, length, str2, StringUtils.length(str2));
        return this;
    }

    public StrBuilder appendln(double d) {
        return append(d).appendNewLine();
    }

    public boolean contains(StrMatcher strMatcher) {
        return indexOf(strMatcher, 0) >= 0;
    }

    public void getChars(int i7, int i10, char[] cArr, int i11) {
        if (i7 >= 0) {
            if (i10 < 0 || i10 > length()) {
                throw new StringIndexOutOfBoundsException(i10);
            }
            if (i7 <= i10) {
                System.arraycopy(this.buffer, i7, cArr, i11, i10 - i7);
                return;
            }
            throw new StringIndexOutOfBoundsException("end < start");
        }
        throw new StringIndexOutOfBoundsException(i7);
    }

    public int lastIndexOf(String str, int i7) {
        return StringUtils.lastIndexOf(this, str, i7);
    }

    public char[] toCharArray(int i7, int i10) {
        int iValidateRange = validateRange(i7, i10) - i7;
        if (iValidateRange == 0) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        char[] cArr = new char[iValidateRange];
        System.arraycopy(this.buffer, i7, cArr, 0, iValidateRange);
        return cArr;
    }

    private StrBuilder replaceImpl(StrMatcher strMatcher, String str, int i7, int i10, int i11) {
        StrBuilder strBuilder;
        String str2;
        if (strMatcher != null && this.size != 0) {
            int length = StringUtils.length(str);
            int i12 = i7;
            while (i12 < i10 && i11 != 0) {
                int iIsMatch = strMatcher.isMatch(this.buffer, i12, i7, i10);
                if (iIsMatch > 0) {
                    strBuilder = this;
                    str2 = str;
                    strBuilder.replaceImpl(i12, i12 + iIsMatch, iIsMatch, str2, length);
                    i10 = (i10 - iIsMatch) + length;
                    i12 = (i12 + length) - 1;
                    if (i11 > 0) {
                        i11--;
                    }
                } else {
                    strBuilder = this;
                    str2 = str;
                }
                i12++;
                this = strBuilder;
                str = str2;
            }
        }
        return this;
    }

    public StrBuilder appendSeparator(char c5, int i7) {
        if (i7 > 0) {
            append(c5);
        }
        return this;
    }

    public StrBuilder appendln(float f2) {
        return append(f2).appendNewLine();
    }

    public StrBuilder deleteAll(String str) {
        int length = StringUtils.length(str);
        if (length > 0) {
            int iIndexOf = indexOf(str, 0);
            while (iIndexOf >= 0) {
                deleteImpl(iIndexOf, iIndexOf + length, length);
                iIndexOf = indexOf(str, iIndexOf);
            }
        }
        return this;
    }

    public int lastIndexOf(StrMatcher strMatcher) {
        return lastIndexOf(strMatcher, this.size);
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

    public StrBuilder appendln(int i7) {
        return append(i7).appendNewLine();
    }

    public StrBuilder deleteFirst(StrMatcher strMatcher) {
        return replace(strMatcher, null, 0, this.size, 1);
    }

    public int indexOf(String str) {
        return indexOf(str, 0);
    }

    public int lastIndexOf(StrMatcher strMatcher, int i7) {
        int i10 = this.size;
        if (i7 >= i10) {
            i7 = i10 - 1;
        }
        if (strMatcher != null && i7 >= 0) {
            char[] cArr = this.buffer;
            int i11 = i7 + 1;
            while (i7 >= 0) {
                if (strMatcher.isMatch(cArr, i7, 0, i11) > 0) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public StrBuilder appendSeparator(String str, int i7) {
        if (str != null && i7 > 0) {
            append(str);
        }
        return this;
    }

    public StrBuilder appendln(long j) {
        return append(j).appendNewLine();
    }

    public int indexOf(String str, int i7) {
        return StringUtils.indexOf(this, str, i7);
    }

    public StrBuilder replaceFirst(StrMatcher strMatcher, String str) {
        return replace(strMatcher, str, 0, this.size, 1);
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

    public int indexOf(StrMatcher strMatcher) {
        return indexOf(strMatcher, 0);
    }

    public StrBuilder replaceAll(StrMatcher strMatcher, String str) {
        return replace(strMatcher, str, 0, this.size, -1);
    }

    public StrBuilder appendln(StrBuilder strBuilder) {
        return append(strBuilder).appendNewLine();
    }

    public StrBuilder deleteAll(StrMatcher strMatcher) {
        return replace(strMatcher, null, 0, this.size, -1);
    }

    public int indexOf(StrMatcher strMatcher, int i7) {
        int i10;
        int iMax = Math.max(i7, 0);
        if (strMatcher != null && iMax < (i10 = this.size)) {
            char[] cArr = this.buffer;
            for (int i11 = iMax; i11 < i10; i11++) {
                if (strMatcher.isMatch(cArr, i11, iMax, i10) > 0) {
                    return i11;
                }
            }
        }
        return -1;
    }

    public StrBuilder appendln(StrBuilder strBuilder, int i7, int i10) {
        return append(strBuilder, i7, i10).appendNewLine();
    }

    public StrBuilder appendWithSeparators(Object[] objArr, String str) {
        if (objArr != null && objArr.length > 0) {
            String string = Objects.toString(str, "");
            append(objArr[0]);
            for (int i7 = 1; i7 < objArr.length; i7++) {
                append(string);
                append(objArr[i7]);
            }
        }
        return this;
    }

    public StrBuilder appendln(String str) {
        return append(str).appendNewLine();
    }

    public StrBuilder appendln(String str, int i7, int i10) {
        return append(str, i7, i10).appendNewLine();
    }

    @Override // java.lang.Appendable
    public StrBuilder append(char c5) {
        ensureCapacity(length() + 1);
        char[] cArr = this.buffer;
        int i7 = this.size;
        this.size = i7 + 1;
        cArr[i7] = c5;
        return this;
    }

    public StrBuilder appendln(String str, Object... objArr) {
        return append(str, objArr).appendNewLine();
    }

    public StrBuilder appendln(StringBuffer stringBuffer) {
        return append(stringBuffer).appendNewLine();
    }

    public StrBuilder appendln(StringBuffer stringBuffer, int i7, int i10) {
        return append(stringBuffer, i7, i10).appendNewLine();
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

    public StrBuilder appendln(StringBuilder sb) {
        return append(sb).appendNewLine();
    }

    public StrBuilder insert(int i7, char c5) {
        validateIndex(i7);
        ensureCapacity(this.size + 1);
        char[] cArr = this.buffer;
        System.arraycopy(cArr, i7, cArr, i7 + 1, this.size - i7);
        this.buffer[i7] = c5;
        this.size++;
        return this;
    }

    public StrBuilder appendln(StringBuilder sb, int i7, int i10) {
        return append(sb, i7, i10).appendNewLine();
    }

    public StrBuilder insert(int i7, char[] cArr) {
        validateIndex(i7);
        if (cArr == null) {
            return insert(i7, this.nullText);
        }
        int length = cArr.length;
        if (length > 0) {
            ensureCapacity(this.size + length);
            char[] cArr2 = this.buffer;
            System.arraycopy(cArr2, i7, cArr2, i7 + length, this.size - i7);
            System.arraycopy(cArr, 0, this.buffer, i7, length);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(char[] cArr, int i7, int i10) {
        if (cArr == null) {
            return appendNull();
        }
        if (i7 >= 0 && i7 <= cArr.length) {
            if (i10 < 0 || i7 + i10 > cArr.length) {
                throw new StringIndexOutOfBoundsException(a.f(i10, "Invalid length: "));
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                System.arraycopy(cArr, i7, this.buffer, length, i10);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException(a.f(i10, "Invalid startIndex: "));
    }

    public StrBuilder insert(int i7, char[] cArr, int i10, int i11) {
        validateIndex(i7);
        if (cArr == null) {
            return insert(i7, this.nullText);
        }
        if (i10 >= 0 && i10 <= cArr.length) {
            if (i11 < 0 || i10 + i11 > cArr.length) {
                throw new StringIndexOutOfBoundsException(a.f(i11, "Invalid length: "));
            }
            if (i11 > 0) {
                ensureCapacity(this.size + i11);
                char[] cArr2 = this.buffer;
                System.arraycopy(cArr2, i7, cArr2, i7 + i11, this.size - i7);
                System.arraycopy(cArr, i10, this.buffer, i7, i11);
                this.size += i11;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException(a.f(i10, "Invalid offset: "));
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
            return this;
        }
        append(charBuffer.toString());
        return this;
    }

    public StrBuilder insert(int i7, double d) {
        return insert(i7, String.valueOf(d));
    }

    public StrBuilder append(CharBuffer charBuffer, int i7, int i10) {
        if (charBuffer == null) {
            return appendNull();
        }
        if (charBuffer.hasArray()) {
            int iRemaining = charBuffer.remaining();
            if (i7 < 0 || i7 > iRemaining) {
                throw new StringIndexOutOfBoundsException("startIndex must be valid");
            }
            if (i10 >= 0 && i7 + i10 <= iRemaining) {
                int length = length();
                ensureCapacity(length + i10);
                System.arraycopy(charBuffer.array(), charBuffer.position() + charBuffer.arrayOffset() + i7, this.buffer, length, i10);
                this.size += i10;
                return this;
            }
            throw new StringIndexOutOfBoundsException("length must be valid");
        }
        append(charBuffer.toString(), i7, i10);
        return this;
    }

    public StrBuilder insert(int i7, float f2) {
        return insert(i7, String.valueOf(f2));
    }

    public StrBuilder insert(int i7, int i10) {
        return insert(i7, String.valueOf(i10));
    }

    public StrBuilder insert(int i7, long j) {
        return insert(i7, String.valueOf(j));
    }

    public StrBuilder insert(int i7, Object obj) {
        if (obj == null) {
            return insert(i7, this.nullText);
        }
        return insert(i7, obj.toString());
    }

    public StrBuilder insert(int i7, String str) {
        int length;
        validateIndex(i7);
        if (str == null) {
            str = this.nullText;
        }
        if (str != null && (length = str.length()) > 0) {
            int i10 = this.size + length;
            ensureCapacity(i10);
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i7, cArr, i7 + length, this.size - i7);
            this.size = i10;
            str.getChars(0, length, this.buffer, i7);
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
    public StrBuilder append(CharSequence charSequence, int i7, int i10) {
        if (charSequence == null) {
            return appendNull();
        }
        return append(charSequence.toString(), i7, i10);
    }

    public StrBuilder append(double d) {
        return append(String.valueOf(d));
    }

    public StrBuilder append(float f2) {
        return append(String.valueOf(f2));
    }

    public StrBuilder append(int i7) {
        return append(String.valueOf(i7));
    }

    public StrBuilder append(long j) {
        return append(String.valueOf(j));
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

    public StrBuilder append(StrBuilder strBuilder, int i7, int i10) {
        int i11;
        if (strBuilder == null) {
            return appendNull();
        }
        if (i7 >= 0 && i7 <= strBuilder.length()) {
            if (i10 < 0 || (i11 = i7 + i10) > strBuilder.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                strBuilder.getChars(i7, i11, this.buffer, length);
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

    public StrBuilder append(String str, int i7, int i10) {
        int i11;
        if (str == null) {
            return appendNull();
        }
        if (i7 >= 0 && i7 <= str.length()) {
            if (i10 < 0 || (i11 = i7 + i10) > str.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                str.getChars(i7, i11, this.buffer, length);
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

    public StrBuilder append(StringBuffer stringBuffer, int i7, int i10) {
        int i11;
        if (stringBuffer == null) {
            return appendNull();
        }
        if (i7 >= 0 && i7 <= stringBuffer.length()) {
            if (i10 < 0 || (i11 = i7 + i10) > stringBuffer.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                stringBuffer.getChars(i7, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }

    public StrBuilder append(StringBuilder sb) {
        if (sb == null) {
            return appendNull();
        }
        int length = sb.length();
        if (length > 0) {
            int length2 = length();
            ensureCapacity(length2 + length);
            sb.getChars(0, length, this.buffer, length2);
            this.size += length;
        }
        return this;
    }

    public StrBuilder append(StringBuilder sb, int i7, int i10) {
        int i11;
        if (sb == null) {
            return appendNull();
        }
        if (i7 >= 0 && i7 <= sb.length()) {
            if (i10 < 0 || (i11 = i7 + i10) > sb.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i10 > 0) {
                int length = length();
                ensureCapacity(length + i10);
                sb.getChars(i7, i11, this.buffer, length);
                this.size += i10;
            }
            return this;
        }
        throw new StringIndexOutOfBoundsException("startIndex must be valid");
    }
}
