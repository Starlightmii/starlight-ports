package androidx.window.embedding;

import ja.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka.i;
import ka.j;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
final class EmbeddingCompat$setEmbeddingCallback$1 extends j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExtensionEmbeddingBackend.EmbeddingCallbackImpl f2348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmbeddingCompat f2349b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddingCompat$setEmbeddingCallback$1(ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl, EmbeddingCompat embeddingCompat) {
        super(1);
        this.f2348a = embeddingCallbackImpl;
        this.f2349b = embeddingCompat;
    }

    public final void a(List list) {
        i.e(list, "values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof androidx.window.extensions.embedding.SplitInfo) {
                arrayList.add(obj);
            }
        }
        EmbeddingAdapter embeddingAdapter = this.f2349b.f2346b;
        ArrayList arrayListB = EmbeddingAdapter.b(arrayList);
        for (ExtensionEmbeddingBackend.SplitListenerWrapper splitListenerWrapper : ExtensionEmbeddingBackend.this.f2352a) {
            splitListenerWrapper.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayListB.iterator();
            if (it.hasNext()) {
                SplitInfo splitInfo = (SplitInfo) it.next();
                splitInfo.getClass();
                i.e(null, "activity");
                ActivityStack activityStack = splitInfo.f2355a;
                i.e(null, "activity");
                activityStack.f2343a.contains(null);
                throw null;
            }
            if (!arrayList2.equals(splitListenerWrapper.f2354a)) {
                splitListenerWrapper.f2354a = arrayList2;
                throw null;
            }
        }
    }

    @Override // ja.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return k.f10214a;
    }
}
