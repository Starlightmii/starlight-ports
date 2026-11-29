package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Vl;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class ArrayShortIterator extends Vl {
    private final short[] array;
    private int index;

    public ArrayShortIterator(short[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // com.oplus.systemui.plugins.r8.Vl
    public short nextShort() {
        try {
            short[] sArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return sArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
