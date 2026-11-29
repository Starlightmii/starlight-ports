package org.apache.commons.io.file;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Set;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOQuadFunction;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.output.AbstractByteArrayOutputStream;
import org.apache.commons.io.output.ThresholdingOutputStream;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;
import org.apache.commons.lang3.function.FailableDoubleFunction;
import org.apache.commons.lang3.function.FailableDoubleToIntFunction;
import org.apache.commons.lang3.function.FailableDoubleToLongFunction;
import org.apache.commons.lang3.function.FailableIntFunction;
import org.apache.commons.lang3.function.FailableIntToDoubleFunction;
import org.apache.commons.lang3.function.FailableIntToLongFunction;
import org.apache.commons.lang3.function.FailableLongFunction;
import org.apache.commons.lang3.function.FailableLongToDoubleFunction;
import org.apache.commons.lang3.function.FailableLongToIntFunction;
import org.apache.commons.lang3.function.FailableObjDoubleConsumer;
import org.apache.commons.lang3.function.FailableObjIntConsumer;
import org.apache.commons.lang3.function.FailableObjLongConsumer;
import org.apache.commons.lang3.function.FailableToDoubleBiFunction;
import org.apache.commons.lang3.function.FailableToDoubleFunction;
import org.apache.commons.lang3.function.FailableToIntBiFunction;
import org.apache.commons.lang3.function.FailableToIntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements IOTriFunction, IOFunction, IOQuadFunction, AbstractByteArrayOutputStream.InputStreamConstructor, FailableDoubleFunction, FailableDoubleToIntFunction, FailableDoubleToLongFunction, FailableIntFunction, FailableIntToDoubleFunction, FailableIntToLongFunction, FailableLongFunction, FailableLongToDoubleFunction, FailableLongToIntFunction, FailableObjDoubleConsumer, FailableObjIntConsumer, FailableObjLongConsumer, FailableToDoubleBiFunction, FailableToDoubleFunction, FailableToIntBiFunction, FailableToIntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7714a;

    public /* synthetic */ a(int i7) {
        this.f7714a = i7;
    }

    @Override // org.apache.commons.lang3.function.FailableObjDoubleConsumer
    public void accept(Object obj, double d) {
        FailableObjDoubleConsumer.lambda$static$0(obj, d);
    }

    @Override // org.apache.commons.lang3.function.FailableDoubleFunction
    public Object apply(double d) {
        return FailableDoubleFunction.lambda$static$0(d);
    }

    @Override // org.apache.commons.lang3.function.FailableIntToDoubleFunction
    public double applyAsDouble(int i7) {
        return FailableIntToDoubleFunction.lambda$static$0(i7);
    }

    @Override // org.apache.commons.lang3.function.FailableDoubleToIntFunction
    public int applyAsInt(double d) {
        return FailableDoubleToIntFunction.lambda$static$0(d);
    }

    @Override // org.apache.commons.lang3.function.FailableDoubleToLongFunction
    public int applyAsLong(double d) {
        return FailableDoubleToLongFunction.lambda$static$0(d);
    }

    @Override // org.apache.commons.io.output.AbstractByteArrayOutputStream.InputStreamConstructor
    public InputStream construct(byte[] bArr, int i7, int i10) {
        switch (this.f7714a) {
            case 11:
                return new ByteArrayInputStream(bArr, i7, i10);
            default:
                return UnsynchronizedByteArrayOutputStream.lambda$toInputStream$1(bArr, i7, i10);
        }
    }

    @Override // org.apache.commons.lang3.function.FailableObjIntConsumer
    public void accept(Object obj, int i7) {
        FailableObjIntConsumer.lambda$static$0(obj, i7);
    }

    @Override // org.apache.commons.lang3.function.FailableIntFunction
    public Object apply(int i7) {
        return FailableIntFunction.lambda$static$0(i7);
    }

    @Override // org.apache.commons.lang3.function.FailableLongToDoubleFunction
    public double applyAsDouble(long j) {
        return FailableLongToDoubleFunction.lambda$static$0(j);
    }

    @Override // org.apache.commons.lang3.function.FailableLongToIntFunction
    public int applyAsInt(long j) {
        return FailableLongToIntFunction.lambda$static$0(j);
    }

    @Override // org.apache.commons.lang3.function.FailableIntToLongFunction
    public long applyAsLong(int i7) {
        return FailableIntToLongFunction.lambda$static$0(i7);
    }

    @Override // org.apache.commons.lang3.function.FailableObjLongConsumer
    public void accept(Object obj, long j) {
        FailableObjLongConsumer.lambda$static$0(obj, j);
    }

    @Override // org.apache.commons.lang3.function.FailableLongFunction
    public Object apply(long j) {
        return FailableLongFunction.lambda$static$0(j);
    }

    @Override // org.apache.commons.lang3.function.FailableToDoubleFunction
    public double applyAsDouble(Object obj) {
        return FailableToDoubleFunction.lambda$static$0(obj);
    }

    @Override // org.apache.commons.lang3.function.FailableToIntFunction
    public int applyAsInt(Object obj) {
        return FailableToIntFunction.lambda$static$0(obj);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f7714a) {
            case 1:
                return Boolean.valueOf(Files.isHidden((Path) obj));
            case 2:
            case 4:
            default:
                return ThresholdingOutputStream.lambda$static$0((ThresholdingOutputStream) obj);
            case 3:
                return Boolean.valueOf(Files.deleteIfExists((Path) obj));
            case 5:
                return Files.getFileStore((Path) obj);
            case 6:
                return Files.lines((Path) obj);
            case 7:
                return Files.newDirectoryStream((Path) obj);
        }
    }

    @Override // org.apache.commons.lang3.function.FailableToDoubleBiFunction
    public double applyAsDouble(Object obj, Object obj2) {
        return FailableToDoubleBiFunction.lambda$static$0(obj, obj2);
    }

    @Override // org.apache.commons.lang3.function.FailableToIntBiFunction
    public int applyAsInt(Object obj, Object obj2) {
        return FailableToIntBiFunction.lambda$static$0(obj, obj2);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        switch (this.f7714a) {
            case 0:
                return Files.newByteChannel((Path) obj, (Set) obj2, (FileAttribute[]) obj3);
            case 2:
                return Files.createSymbolicLink((Path) obj, (Path) obj2, (FileAttribute[]) obj3);
            case 8:
                return Files.readAttributes((Path) obj, (String) obj2, (LinkOption[]) obj3);
            case 9:
                return Files.createTempDirectory((Path) obj, (String) obj2, (FileAttribute[]) obj3);
            default:
                return Long.valueOf(Files.copy((InputStream) obj, (Path) obj2, (CopyOption[]) obj3));
        }
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return Files.walkFileTree((Path) obj, (Set) obj2, ((Integer) obj3).intValue(), (FileVisitor) obj4);
    }
}
