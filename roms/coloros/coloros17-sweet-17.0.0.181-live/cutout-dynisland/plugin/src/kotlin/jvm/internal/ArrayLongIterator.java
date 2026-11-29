package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.AbstractC0096cf;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class ArrayLongIterator extends AbstractC0096cf {
    private final long[] array;
    private int index;

    public ArrayLongIterator(long[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0096cf
    public long nextLong() {
        try {
            long[] jArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return jArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
