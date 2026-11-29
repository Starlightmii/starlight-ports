package org.apache.commons.compress.archivers.sevenz;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.stream.Stream;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.harmony.unpack200.IcBands;
import org.apache.commons.compress.harmony.unpack200.SegmentConstantPoolArrayCache;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassConstantPool;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.io.ByteOrderMark;
import org.apache.commons.io.FileSystemUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.lang3.concurrent.UncheckedFuture;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7620a;

    public /* synthetic */ e(int i7) {
        this.f7620a = i7;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7620a) {
            case 0:
                return SevenZFile.lambda$checkEntryIsInitialized$0((Integer) obj);
            case 1:
                return ZipFile.lambda$fillNameMap$1((String) obj);
            case 2:
                return new ArrayList((List) obj);
            case 3:
                return IcBands.lambda$unpack$1((String) obj);
            case 4:
                return SegmentConstantPoolArrayCache.CachedArray.lambda$cacheIndexes$0((String) obj);
            case 5:
                return ClassConstantPool.lambda$initialSort$1((ClassFileEntry) obj);
            case 6:
                return ClassConstantPool.lambda$initialSort$2((ClassFileEntry) obj);
            case 7:
                return FileSystemUtils.lambda$performCommand$0((String) obj);
            case 8:
                return FileUtils.lambda$toSuffixes$17((String) obj);
            case 9:
                return ((Path) obj).toFile();
            case 10:
                IOFileFilter iOFileFilter = (IOFileFilter) obj;
                Objects.requireNonNull(iOFileFilter);
                return iOFileFilter;
            case 11:
                return Objects.toString((Path) obj);
            case 12:
                return Integer.valueOf(((ByteOrderMark) obj).length());
            case 13:
                return ((Field) obj).getName();
            case 14:
                return Objects.toString(obj);
            case 15:
                return UncheckedFuture.on((Future) obj);
            case 16:
                return ((Pair) obj).getValue();
            case 17:
                return (String) ((Pair) obj).getKey();
            case 18:
                return MethodUtils.lambda$getMatchingMethod$4((Integer) obj);
            case 19:
                return ((Class) obj).getDeclaredMethods();
            case 20:
                return Stream.of((Object[]) obj);
            case 21:
                return String.valueOf((Class) obj);
            case 22:
                return ((Method) obj).toString();
            case 23:
                return ((StringBuilder) obj).toString();
            case 24:
                return ((StringJoiner) obj).toString();
            case 25:
                return a0.c.o("(?i)^", (String) obj, "(F)*$");
            case 26:
                return a0.c.o("^", (String) obj, "[0-9]*$");
            case 27:
                return a0.c.o("(?i)^", (String) obj, "(F)*$");
            default:
                return a0.c.o("(?i)^(?!", (String) obj, "(F)*$).*");
        }
    }
}
