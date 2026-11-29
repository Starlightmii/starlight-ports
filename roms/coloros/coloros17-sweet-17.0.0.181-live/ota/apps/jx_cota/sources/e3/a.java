package e3;

import com.bumptech.glide.load.data.l;
import d3.p;
import d3.q;
import d3.r;
import d3.s;
import java.util.ArrayDeque;
import x2.h;
import x2.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f5559b = h.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y8.c f5560a;

    public a(y8.c cVar) {
        this.f5560a = cVar;
    }

    @Override // d3.s
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // d3.s
    public final r b(Object obj, int i7, int i10, i iVar) {
        d3.i iVar2 = (d3.i) obj;
        y8.c cVar = this.f5560a;
        if (cVar != null) {
            q qVarA = q.a(iVar2);
            p pVar = (p) cVar.f10811b;
            Object objA = pVar.a(qVarA);
            ArrayDeque arrayDeque = q.f5394b;
            synchronized (arrayDeque) {
                arrayDeque.offer(qVarA);
            }
            d3.i iVar3 = (d3.i) objA;
            if (iVar3 == null) {
                pVar.d(q.a(iVar2), iVar2);
            } else {
                iVar2 = iVar3;
            }
        }
        return new r(iVar2, new l(iVar2, ((Integer) iVar.c(f5559b)).intValue()));
    }
}
