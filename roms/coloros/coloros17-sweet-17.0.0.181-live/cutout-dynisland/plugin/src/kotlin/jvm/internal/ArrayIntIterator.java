package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.Oc;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class ArrayIntIterator extends Oc {
    private final int[] array;
    private int index;

    public ArrayIntIterator(int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.array.length;
    }

    @Override // com.oplus.systemui.plugins.r8.Oc
    public int nextInt() {
        try {
            int[] iArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return iArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
