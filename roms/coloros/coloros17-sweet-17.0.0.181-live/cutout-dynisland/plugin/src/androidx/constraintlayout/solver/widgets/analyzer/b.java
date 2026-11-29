package androidx.constraintlayout.solver.widgets.analyzer;

import com.oplus.systemui.plugins.r8.I8;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    public int m;

    public b(f fVar) {
        super(fVar);
        if (fVar instanceof d) {
            this.e = DependencyNode$Type.c;
        } else {
            this.e = DependencyNode$Type.d;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.a
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            I8 i8 = (I8) obj;
            i8.a(i8);
        }
    }
}
