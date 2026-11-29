package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f740a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f741b = -1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f742c = -1.0f;
    public float d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f743e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f744f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f746h;

    static {
        new RectF();
        new ConcurrentHashMap();
    }

    public g1(TextView textView) {
        this.f745g = textView;
        this.f746h = textView.getContext();
        new e1();
    }

    public static int[] a(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i7 : iArr) {
                if (i7 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i7)) < 0) {
                    arrayList.add(Integer.valueOf(i7));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i10 = 0; i10 < size; i10++) {
                    iArr2[i10] = ((Integer) arrayList.get(i10)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public final boolean b() {
        return !(this.f745g instanceof AppCompatEditText);
    }
}
