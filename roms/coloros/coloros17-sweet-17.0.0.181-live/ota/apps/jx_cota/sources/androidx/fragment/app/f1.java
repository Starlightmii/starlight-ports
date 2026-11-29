package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1515c;
    public final /* synthetic */ ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1516e;

    public f1(int i7, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f1513a = i7;
        this.f1514b = arrayList;
        this.f1515c = arrayList2;
        this.d = arrayList3;
        this.f1516e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i7 = 0; i7 < this.f1513a; i7++) {
            View view = (View) this.f1514b.get(i7);
            String str = (String) this.f1515c.get(i7);
            WeakHashMap weakHashMap = i0.o0.f6329a;
            i0.f0.v(view, str);
            i0.f0.v((View) this.d.get(i7), (String) this.f1516e.get(i7));
        }
    }
}
