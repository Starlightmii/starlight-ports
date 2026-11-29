package kotlin.random;

import com.oplus.systemui.plugins.r8.AbstractC0266ij;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class Random$Default extends AbstractC0266ij implements Serializable {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Serialized implements Serializable {
        public static final Serialized b = new Serialized();
        private static final long serialVersionUID = 0;

        private Serialized() {
        }

        private final Object readResolve() {
            return AbstractC0266ij.b;
        }
    }

    public /* synthetic */ Random$Default(int i) {
        this();
    }

    private final Object writeReplace() {
        return Serialized.b;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int a(int i) {
        return AbstractC0266ij.c.a(i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int b() {
        return AbstractC0266ij.c.b();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int c(int i) {
        return AbstractC0266ij.c.c(i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final int d() {
        throw null;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final long e() {
        return AbstractC0266ij.c.e();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0266ij
    public final long f(long j, long j2) {
        return AbstractC0266ij.c.f(j, j2);
    }

    private Random$Default() {
    }
}
