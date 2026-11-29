package org.apache.commons.io;

import java.io.File;
import java.nio.file.Path;
import java.time.chrono.ChronoZonedDateTime;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.commons.io.filefilter.AgeFileFilter;
import org.apache.commons.io.filefilter.EmptyFileFilter;
import org.apache.commons.io.filefilter.HiddenFileFilter;
import org.apache.commons.io.filefilter.SizeFileFilter;
import org.apache.commons.io.function.IOBiConsumer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOQuadFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.function.FailableBooleanSupplier;
import org.apache.commons.lang3.function.FailablePredicate;
import org.apache.commons.lang3.function.TriConsumer;
import org.apache.commons.lang3.function.TriFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements IOSupplier, IOBiConsumer, IOQuadFunction, IOTriConsumer, IOTriFunction, FailableBooleanSupplier, Functions.FailableSupplier, Functions.FailableRunnable, TriConsumer, TriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7790c;

    public /* synthetic */ i(int i7, Object obj, Object obj2) {
        this.f7788a = i7;
        this.f7789b = obj;
        this.f7790c = obj2;
    }

    @Override // org.apache.commons.io.function.IOBiConsumer
    public void accept(Object obj, Object obj2) {
        ((IOBiConsumer) this.f7789b).lambda$andThen$0((IOBiConsumer) this.f7790c, obj, obj2);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        switch (this.f7788a) {
            case 10:
                return ((IOTriFunction) this.f7789b).lambda$andThen$0((IOFunction) this.f7790c, obj, obj2, obj3);
            default:
                return ((TriFunction) this.f7789b).lambda$andThen$0((Function) this.f7790c, obj, obj2, obj3);
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        switch (this.f7788a) {
            case 0:
                return FileUtils.lambda$isFileNewer$0((File) this.f7789b, (ChronoZonedDateTime) this.f7790c);
            case 1:
                return ((AgeFileFilter) this.f7789b).lambda$accept$0((Path) this.f7790c);
            case 2:
                return ((EmptyFileFilter) this.f7789b).lambda$accept$0((Path) this.f7790c);
            case 3:
                return ((HiddenFileFilter) this.f7789b).lambda$accept$0((Path) this.f7790c);
            case 4:
                return ((SizeFileFilter) this.f7789b).lambda$accept$0((Path) this.f7790c);
            case 5:
            default:
                return ((Functions.FailableFunction) this.f7789b).apply(this.f7790c);
            case 6:
                return ((IOFunction) this.f7789b).lambda$compose$7((IOSupplier) this.f7790c);
            case 7:
                return ((IOFunction) this.f7789b).lambda$compose$8((Supplier) this.f7790c);
        }
    }

    @Override // org.apache.commons.lang3.function.FailableBooleanSupplier
    public boolean getAsBoolean() {
        switch (this.f7788a) {
            case 11:
                return ((Functions.FailablePredicate) this.f7789b).test(this.f7790c);
            default:
                return ((FailablePredicate) this.f7789b).test(this.f7790c);
        }
    }

    @Override // org.apache.commons.lang3.Functions.FailableRunnable
    public void run() {
        ((Functions.FailableConsumer) this.f7789b).accept(this.f7790c);
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public void accept(Object obj, Object obj2, Object obj3) {
        switch (this.f7788a) {
            case 9:
                ((IOTriConsumer) this.f7789b).lambda$andThen$0((IOTriConsumer) this.f7790c, obj, obj2, obj3);
                break;
            default:
                ((TriConsumer) this.f7789b).lambda$andThen$0((TriConsumer) this.f7790c, obj, obj2, obj3);
                break;
        }
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return ((IOQuadFunction) this.f7789b).lambda$andThen$0((IOFunction) this.f7790c, obj, obj2, obj3, obj4);
    }
}
