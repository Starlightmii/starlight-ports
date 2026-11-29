package org.apache.commons.compress.archivers.zip;

import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.apache.commons.io.ByteOrderMark;
import org.apache.commons.io.file.PathFilter;
import org.apache.commons.io.file.PathUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.WildcardFilter;
import org.apache.commons.io.input.BOMInputStream;
import org.apache.commons.io.monitor.FileAlterationListener;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.ThreadUtils;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailablePredicate;
import org.apache.commons.lang3.reflect.MethodUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7630b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f7629a = i7;
        this.f7630b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i7 = this.f7629a;
        Object obj2 = this.f7630b;
        switch (i7) {
            case 0:
                return ZipArchiveEntry.lambda$findMatching$0((ZipShort) obj2, (ZipExtraField) obj);
            case 1:
                return ZipSplitReadOnlySeekableByteChannel.lambda$buildFromLastSplitSegment$1((Pattern) obj2, (Path) obj);
            case 2:
                return PathUtils.lambda$filterPaths$1((PathFilter) obj2, (Path) obj);
            case 3:
                return ((IOFileFilter) obj2).accept((File) obj);
            case 4:
                return WildcardFilter.lambda$accept$2((Path) obj2, (String) obj);
            case 5:
                return ((BOMInputStream) obj2).matches((ByteOrderMark) obj);
            case 6:
                return ((FileAlterationObserver) obj2).equals((FileAlterationObserver) obj);
            case 7:
                return ((FileAlterationListener) obj2).equals((FileAlterationListener) obj);
            case 8:
                return ArrayUtils.contains((Object[]) obj2, obj);
            case 9:
                return Functions.test((Functions.FailablePredicate) obj2, obj);
            case 10:
                return ((ThreadUtils.ThreadGroupPredicate) obj2).test((ThreadGroup) obj);
            case 11:
                return ((ThreadUtils.ThreadPredicate) obj2).test((Thread) obj);
            case 12:
                return Failable.test((FailablePredicate) obj2, obj);
            default:
                return MethodUtils.lambda$getMatchingMethod$3((Class[]) obj2, (Method) obj);
        }
    }
}
