package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.AbstractC0613v3;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class ArrayByteIterator extends AbstractC0613v3 {
    private final byte[] array;
    private int index;

    public ArrayByteIterator(byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0613v3
    public byte nextByte() {
        try {
            byte[] bArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return bArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
