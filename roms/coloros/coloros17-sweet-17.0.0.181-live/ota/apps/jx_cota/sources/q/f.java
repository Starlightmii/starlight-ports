package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    public final o d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8333g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f8328a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8329b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8330c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8331e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8334h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f8335i = null;
    public boolean j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f8336k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f8337l = new ArrayList();

    public f(o oVar) {
        this.d = oVar;
    }

    @Override // q.d
    public final void a(d dVar) {
        ArrayList arrayList = this.f8337l;
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (!((f) obj).j) {
                return;
            }
        }
        this.f8330c = true;
        o oVar = this.f8328a;
        if (oVar != null) {
            oVar.a(this);
        }
        if (this.f8329b) {
            this.d.a(this);
            return;
        }
        int size2 = arrayList.size();
        f fVar = null;
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList.get(i11);
            i11++;
            f fVar2 = (f) obj2;
            if (!(fVar2 instanceof g)) {
                i7++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i7 == 1 && fVar.j) {
            g gVar = this.f8335i;
            if (gVar != null) {
                if (!gVar.j) {
                    return;
                } else {
                    this.f8332f = this.f8334h * gVar.f8333g;
                }
            }
            d(fVar.f8333g + this.f8332f);
        }
        o oVar2 = this.f8328a;
        if (oVar2 != null) {
            oVar2.a(this);
        }
    }

    public final void b(o oVar) {
        this.f8336k.add(oVar);
        if (this.j) {
            oVar.a(oVar);
        }
    }

    public final void c() {
        this.f8337l.clear();
        this.f8336k.clear();
        this.j = false;
        this.f8333g = 0;
        this.f8330c = false;
        this.f8329b = false;
    }

    public void d(int i7) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f8333g = i7;
        ArrayList arrayList = this.f8336k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            d dVar = (d) obj;
            dVar.a(dVar);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.f8351b.f8039k0);
        sb.append(":");
        switch (this.f8331e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.f8333g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f8337l.size());
        sb.append(":d=");
        sb.append(this.f8336k.size());
        sb.append(">");
        return sb.toString();
    }
}
