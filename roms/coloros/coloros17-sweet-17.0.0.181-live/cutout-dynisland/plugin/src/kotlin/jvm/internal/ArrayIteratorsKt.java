package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.AbstractC0034a9;
import com.oplus.systemui.plugins.r8.AbstractC0096cf;
import com.oplus.systemui.plugins.r8.AbstractC0365m6;
import com.oplus.systemui.plugins.r8.AbstractC0418o3;
import com.oplus.systemui.plugins.r8.AbstractC0613v3;
import com.oplus.systemui.plugins.r8.La;
import com.oplus.systemui.plugins.r8.Oc;
import com.oplus.systemui.plugins.r8.Vl;

/* JADX INFO: loaded from: classes2.dex */
public final class ArrayIteratorsKt {
    public static final AbstractC0613v3 iterator(byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayByteIterator(array);
    }

    public static final AbstractC0365m6 iterator(char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayCharIterator(array);
    }

    public static final Vl iterator(short[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayShortIterator(array);
    }

    public static final Oc iterator(int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayIntIterator(array);
    }

    public static final AbstractC0096cf iterator(long[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayLongIterator(array);
    }

    public static final La iterator(float[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayFloatIterator(array);
    }

    public static final AbstractC0034a9 iterator(double[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayDoubleIterator(array);
    }

    public static final AbstractC0418o3 iterator(boolean[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayBooleanIterator(array);
    }
}
