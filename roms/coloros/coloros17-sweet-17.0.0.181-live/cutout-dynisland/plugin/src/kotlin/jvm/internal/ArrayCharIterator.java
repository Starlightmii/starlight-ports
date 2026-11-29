package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.AbstractC0365m6;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class ArrayCharIterator extends AbstractC0365m6 {
    private final char[] array;
    private int index;

    public ArrayCharIterator(char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0365m6
    public char nextChar() {
        try {
            char[] cArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return cArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
