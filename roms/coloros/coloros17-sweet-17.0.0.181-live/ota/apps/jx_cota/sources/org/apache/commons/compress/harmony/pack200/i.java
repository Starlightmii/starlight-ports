package org.apache.commons.compress.harmony.pack200;

import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7667a;

    public /* synthetic */ i(int i7) {
        this.f7667a = i7;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7667a) {
            case 0:
                return Integer.valueOf(((CPMethodOrField) obj).getIndexInClass());
            case 1:
                return Integer.valueOf(((CPMethodOrField) obj).getIndexInClassForConstructor());
            default:
                return ClassBands.lambda$currentClassReferencesInnerClass$1((CPClass) obj);
        }
    }
}
