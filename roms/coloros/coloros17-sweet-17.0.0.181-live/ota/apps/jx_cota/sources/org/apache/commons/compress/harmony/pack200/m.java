package org.apache.commons.compress.harmony.pack200;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7675a;

    public /* synthetic */ m(int i7) {
        this.f7675a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f7675a) {
            case 0:
                return PackingUtils.lambda$reorderPackingFiles$0((Archive.PackingFile) obj, (Archive.PackingFile) obj2);
            default:
                return ClassBands.lambda$finaliseBands$2((NewAttributeBands) obj, (NewAttributeBands) obj2);
        }
    }
}
