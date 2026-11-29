package org.apache.commons.lang3;

import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12352a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12352a) {
            case 0:
                int i9 = AnnotationUtils$1.f12342b;
                return "@".concat(((Class) obj).getName());
            case 1:
                return (String) ((Map.Entry) obj).getValue();
            default:
                return (String) ((Map.Entry) obj).getKey();
        }
    }
}
