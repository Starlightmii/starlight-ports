package org.apache.commons.compress.harmony.pack200;

import java.util.function.IntUnaryOperator;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements IntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7666b;

    public /* synthetic */ h(int i7, Object obj) {
        this.f7665a = i7;
        this.f7666b = obj;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i7) {
        int i10 = this.f7665a;
        Object obj = this.f7666b;
        switch (i10) {
            case 0:
                return BandSet.lambda$encodeFlags$0((long[]) obj, i7);
            default:
                return ((AbstractStreamBuilder) obj).lambda$new$0(i7);
        }
    }
}
