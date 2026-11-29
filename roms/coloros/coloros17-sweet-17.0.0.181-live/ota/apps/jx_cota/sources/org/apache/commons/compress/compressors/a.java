package org.apache.commons.compress.compressors;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.Streams;
import org.apache.commons.lang3.concurrent.Computable;
import org.apache.commons.lang3.concurrent.Memoizer;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7640b;

    public /* synthetic */ a(int i7, Object obj) {
        this.f7639a = i7;
        this.f7640b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i7 = this.f7639a;
        Object obj2 = this.f7640b;
        switch (i7) {
            case 0:
                return FileNameUtil.lambda$new$0((Map.Entry) obj2, (String) obj);
            case 1:
                return ((Path) obj2).relativize((Path) obj);
            case 2:
                return Functions.apply((Functions.FailableFunction) obj2, obj);
            case 3:
                return ((Streams.ArrayCollector) obj2).lambda$finisher$1((List) obj);
            case 4:
                return Memoizer.lambda$new$1((Computable) obj2, obj);
            case 5:
                return ExceptionUtils.getCauseUsingMethodName((Throwable) obj2, (String) obj);
            case 6:
                return Failable.apply((FailableFunction) obj2, obj);
            default:
                return ((org.apache.commons.lang3.stream.Streams.ArrayCollector) obj2).lambda$finisher$1((List) obj);
        }
    }
}
