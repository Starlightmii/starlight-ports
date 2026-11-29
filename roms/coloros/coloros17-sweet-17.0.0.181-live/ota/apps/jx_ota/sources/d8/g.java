package d8;

import com.oplus.anim.d0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.oplus.drs.core.rt.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.oplus.drs.core.rt.c f8501e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.oplus.drs.core.rt.c cVar) {
        super(12);
        this.f8501e = cVar;
    }

    @Override // com.oplus.drs.core.rt.c
    public final Object g(m8.a aVar) {
        Float f3 = (Float) ((d0) this.f8501e.c);
        if (f3 == null) {
            return null;
        }
        return Float.valueOf(f3.floatValue() * 2.55f);
    }
}
