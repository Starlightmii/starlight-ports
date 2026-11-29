package org.apache.commons.compress.harmony.pack200;

import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ToIntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7654a;

    public /* synthetic */ a(int i7) {
        this.f7654a = i7;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.f7654a) {
            case 0:
                return Archive.SegmentUnit.lambda$new$0((Pack200ClassReader) obj);
            case 1:
                return Archive.SegmentUnit.lambda$new$1((Archive.PackingFile) obj);
            case 2:
                return ((Integer) obj).intValue();
            default:
                return MetadataBandGroup.lambda$tagListToArray$7((String) obj);
        }
    }
}
