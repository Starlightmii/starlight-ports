package org.apache.commons.compress.harmony.pack200;

import java.util.ArrayList;
import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements IntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7672b;

    public /* synthetic */ k(ArrayList arrayList, int i7) {
        this.f7671a = i7;
        this.f7672b = arrayList;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i7) {
        int i10 = this.f7671a;
        ArrayList arrayList = this.f7672b;
        switch (i10) {
            case 0:
                return CpBands.lambda$writeCpSignature$3(arrayList, i7);
            case 1:
                return CpBands.lambda$writeCpUtf8$4(arrayList, i7);
            default:
                return CpBands.lambda$writeCpUtf8$5(arrayList, i7);
        }
    }
}
