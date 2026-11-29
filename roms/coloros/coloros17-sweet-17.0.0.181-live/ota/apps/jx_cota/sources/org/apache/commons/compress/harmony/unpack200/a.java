package org.apache.commons.compress.harmony.unpack200;

import java.util.List;
import java.util.function.IntUnaryOperator;
import org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements IntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7678c;

    public /* synthetic */ a(int i7, Object obj, Object obj2) {
        this.f7676a = i7;
        this.f7677b = obj;
        this.f7678c = obj2;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i7) {
        switch (this.f7676a) {
            case 0:
                return ((ClassBands) this.f7677b).lambda$parseMethodMetadataBands$2((AttributeLayout[]) this.f7678c, i7);
            default:
                return BCIRenumberedAttribute.lambda$renumber$0((List) this.f7677b, (int[]) this.f7678c, i7);
        }
    }
}
