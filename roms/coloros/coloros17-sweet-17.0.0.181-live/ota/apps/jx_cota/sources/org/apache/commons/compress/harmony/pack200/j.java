package org.apache.commons.compress.harmony.pack200;

import java.io.Serializable;
import java.util.function.IntFunction;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f7669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7670c;

    public /* synthetic */ j(ClassBands classBands, String[] strArr) {
        this.f7668a = 0;
        this.f7670c = classBands;
        this.f7669b = strArr;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i7) {
        switch (this.f7668a) {
            case 0:
                return ((ClassBands) this.f7670c).lambda$addClass$0(this.f7669b, i7);
            case 1:
                return org.apache.commons.compress.harmony.unpack200.BandSet.lambda$getReferences$0(this.f7669b, (int[]) this.f7670c, i7);
            default:
                return StringUtils.lambda$stripAll$0(this.f7669b, (String) this.f7670c, i7);
        }
    }

    public /* synthetic */ j(String[] strArr, Serializable serializable, int i7) {
        this.f7668a = i7;
        this.f7669b = strArr;
        this.f7670c = serializable;
    }
}
