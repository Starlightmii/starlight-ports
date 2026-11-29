package l1;

import com.airbnb.lottie.x;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6930c;

    public m(String str, List list, boolean z10) {
        this.f6928a = str;
        this.f6929b = list;
        this.f6930c = z10;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        return new g1.e(xVar, bVar, this, jVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f6928a + "' Shapes: " + Arrays.toString(this.f6929b.toArray()) + '}';
    }
}
