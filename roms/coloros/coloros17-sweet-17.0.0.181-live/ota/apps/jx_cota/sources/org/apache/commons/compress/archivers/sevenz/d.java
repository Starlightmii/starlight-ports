package org.apache.commons.compress.archivers.sevenz;

import java.util.function.IntFunction;
import org.apache.commons.compress.harmony.unpack200.ClassBands;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.comparator.CompositeFileComparator;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7619a;

    public /* synthetic */ d(int i7) {
        this.f7619a = i7;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i7) {
        switch (this.f7619a) {
            case 0:
                return SevenZFile.lambda$readFilesInfo$1(i7);
            case 1:
                return ClassBands.lambda$parseCodeBands$1(i7);
            case 2:
                return ClassBands.lambda$parseClassAttrBands$0(i7);
            case 3:
                return FileUtils.lambda$toSuffixes$18(i7);
            case 4:
                return CompositeFileComparator.lambda$new$0(i7);
            default:
                return ReflectionToStringBuilder.lambda$toNoNullStringArray$0(i7);
        }
    }
}
