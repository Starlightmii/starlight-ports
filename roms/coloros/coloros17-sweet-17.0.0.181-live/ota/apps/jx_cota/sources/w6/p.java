package w6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f10121c;

    public p(ArrayList arrayList, Matrix matrix) {
        this.f10120b = arrayList;
        this.f10121c = matrix;
    }

    @Override // w6.v
    public final void a(Matrix matrix, v6.a aVar, int i7, Canvas canvas) {
        ArrayList arrayList = this.f10120b;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((v) obj).a(this.f10121c, aVar, i7, canvas);
        }
    }
}
