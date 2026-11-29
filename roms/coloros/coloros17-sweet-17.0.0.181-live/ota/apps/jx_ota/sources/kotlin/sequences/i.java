package kotlin.sequences;

import com.google.common.collect.h8;
import java.util.Iterator;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10954a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lambda f10955b;
    public final Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public i(j sequence, sf.b bVar) {
        kotlin.jvm.internal.j.g(sequence, "sequence");
        this.c = sequence;
        this.f10955b = (Lambda) bVar;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        switch (this.f10954a) {
            case 0:
                return new h(this);
            default:
                return new h8(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(sf.a aVar, sf.b getNextValue) {
        kotlin.jvm.internal.j.g(getNextValue, "getNextValue");
        this.f10955b = (Lambda) aVar;
        this.c = (FunctionReferenceImpl) getNextValue;
    }
}
