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
    public int f769a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f770b = -1.0f;
    public float c = -1.0f;
    public float d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f771e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f772f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f774h;

    static {
        new RectF();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public g1(TextView textView) {
        this.f773g = textView;
        this.f774h = textView.getContext();
        new e1();
    }

    public static int[] a(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i9 : iArr) {
            if (i9 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i9)) < 0) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr2[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        return iArr2;
    }

    public final boolean b() {
        return !(this.f773g instanceof AppCompatEditText);
    }
}
