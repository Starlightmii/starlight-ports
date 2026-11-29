package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.text.e f10958a;

    public m(kotlin.text.e eVar) {
        this.f10958a = eVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new kotlin.text.d(this.f10958a);
    }
}
