package i6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9850b;
    public final /* synthetic */ Matrix c;

    public o(ArrayList arrayList, Matrix matrix) {
        this.f9850b = arrayList;
        this.c = matrix;
    }

    @Override // i6.u
    public final void a(Matrix matrix, h6.a aVar, int i9, Canvas canvas) {
        Iterator it = this.f9850b.iterator();
        while (it.hasNext()) {
            ((u) it.next()).a(this.c, aVar, i9, canvas);
        }
    }
}
