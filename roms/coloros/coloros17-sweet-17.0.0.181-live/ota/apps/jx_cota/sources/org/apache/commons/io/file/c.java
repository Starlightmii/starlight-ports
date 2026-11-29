package org.apache.commons.io.file;

import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFileAttributes;
import org.apache.commons.io.filefilter.PathVisitorFileFilter;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.function.FailableBiPredicate;
import org.apache.commons.lang3.function.FailableBooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements IOFunction, IOSupplier, Functions.FailableRunnable, Functions.FailableSupplier, FailableBooleanSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7719c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i7) {
        this.f7717a = i7;
        this.f7719c = obj;
        this.d = obj2;
        this.f7718b = obj3;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return PathUtils.lambda$deleteDirectory$0((LinkOption[]) this.f7719c, (DeleteOption[]) this.d, (Path) this.f7718b, (PosixFileAttributes) obj);
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        switch (this.f7717a) {
            case 1:
                return ((PathVisitorFileFilter) this.f7719c).lambda$accept$0((Path) this.f7718b, (BasicFileAttributes) this.d);
            default:
                return ((Functions.FailableBiFunction) this.f7719c).apply(this.d, this.f7718b);
        }
    }

    @Override // org.apache.commons.lang3.function.FailableBooleanSupplier
    public boolean getAsBoolean() {
        switch (this.f7717a) {
            case 4:
                return ((Functions.FailableBiPredicate) this.f7719c).test(this.d, this.f7718b);
            default:
                return ((FailableBiPredicate) this.f7719c).test(this.d, this.f7718b);
        }
    }

    @Override // org.apache.commons.lang3.Functions.FailableRunnable
    public void run() {
        ((Functions.FailableBiConsumer) this.f7719c).accept(this.d, this.f7718b);
    }

    public /* synthetic */ c(PathVisitorFileFilter pathVisitorFileFilter, Path path, BasicFileAttributes basicFileAttributes) {
        this.f7717a = 1;
        this.f7719c = pathVisitorFileFilter;
        this.f7718b = path;
        this.d = basicFileAttributes;
    }
}
