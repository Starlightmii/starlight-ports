package defpackage;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class zf extends z {
    @Override // defpackage.a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ag get() {
        int bufferSize = getBufferSize();
        ag agVar = new ag();
        if (bufferSize >= 0) {
            agVar.x(bufferSize);
            return agVar;
        }
        k3.w(a9.a(bufferSize, "Negative initial size: "));
        return null;
    }
}
