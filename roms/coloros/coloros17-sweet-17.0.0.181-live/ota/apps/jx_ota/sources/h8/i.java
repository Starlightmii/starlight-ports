package h8;

import c8.q;
import c8.r;
import c8.v;
import com.oplus.anim.model.content.ShapeTrimPath$Type;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9543a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9544b;
    public final g8.b c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g8.e f9545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9546f;

    public i(String str, g8.b bVar, g8.b bVar2, g8.d dVar, boolean z10) {
        this.f9544b = str;
        this.c = bVar;
        this.f9545e = bVar2;
        this.f9546f = dVar;
        this.d = z10;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        switch (this.f9543a) {
            case 0:
                return new q(iVar, cVar, this);
            case 1:
                return new r(iVar, cVar, this);
            default:
                return new v(cVar, this);
        }
    }

    public String toString() {
        switch (this.f9543a) {
            case 0:
                return "RectangleShape{position=" + this.f9545e + ", size=" + ((g8.a) this.f9546f) + '}';
            case 1:
            default:
                return super.toString();
            case 2:
                return "Trim Path: {start: " + this.c + ", end: " + ((g8.b) this.f9545e) + ", offset: " + ((g8.b) this.f9546f) + "}";
        }
    }

    public i(String str, g8.e eVar, g8.a aVar, g8.b bVar, boolean z10) {
        this.f9544b = str;
        this.f9545e = eVar;
        this.f9546f = aVar;
        this.c = bVar;
        this.d = z10;
    }

    public i(String str, ShapeTrimPath$Type shapeTrimPath$Type, g8.b bVar, g8.b bVar2, g8.b bVar3, boolean z10) {
        this.f9544b = shapeTrimPath$Type;
        this.c = bVar;
        this.f9545e = bVar2;
        this.f9546f = bVar3;
        this.d = z10;
    }
}
