package kotlin.text;

import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements kotlin.sequences.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10972b;
    public final int c;
    public final Lambda d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(String input, int i9, int i10, sf.c cVar) {
        kotlin.jvm.internal.j.g(input, "input");
        this.f10971a = input;
        this.f10972b = i9;
        this.c = i10;
        this.d = (Lambda) cVar;
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new d(this);
    }
}
