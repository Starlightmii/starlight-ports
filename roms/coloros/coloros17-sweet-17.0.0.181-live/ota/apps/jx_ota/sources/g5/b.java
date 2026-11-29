package g5;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9147b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f9146a = i9;
        this.f9147b = obj;
    }

    @Override // g5.d
    public Boolean a() {
        switch (this.f9146a) {
            case 0:
                return (Boolean) this.f9147b;
            default:
                return super.a();
        }
    }

    @Override // g5.d
    public final int b() {
        switch (this.f9146a) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 7;
            case 3:
                return 6;
            case 4:
                return 4;
            case 5:
                return 5;
            default:
                return 3;
        }
    }

    @Override // g5.d
    public h c() {
        switch (this.f9146a) {
            case 1:
                return (h) this.f9147b;
            default:
                return super.c();
        }
    }

    @Override // g5.d
    public Double d() {
        switch (this.f9146a) {
            case 2:
                return (Double) this.f9147b;
            default:
                return super.d();
        }
    }

    @Override // g5.d
    public Float e() {
        switch (this.f9146a) {
            case 3:
                return (Float) this.f9147b;
            default:
                return super.e();
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f9146a) {
            case 0:
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return dVar.b() == 2 && ((Boolean) this.f9147b).equals(dVar.a());
            case 1:
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar2 = (d) obj;
                return dVar2.b() == 8 && ((h) this.f9147b).equals(dVar2.c());
            case 2:
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar3 = (d) obj;
                return dVar3.b() == 7 && ((Double) this.f9147b).equals(dVar3.d());
            case 3:
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar4 = (d) obj;
                return dVar4.b() == 6 && ((Float) this.f9147b).equals(dVar4.e());
            case 4:
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar5 = (d) obj;
                return dVar5.b() == 4 && ((Integer) this.f9147b).equals(dVar5.f());
            case 5:
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar6 = (d) obj;
                return dVar6.b() == 5 && ((Long) this.f9147b).equals(dVar6.g());
            default:
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar7 = (d) obj;
                return dVar7.b() == 3 && ((String) this.f9147b).equals(dVar7.h());
        }
    }

    @Override // g5.d
    public Integer f() {
        switch (this.f9146a) {
            case 4:
                return (Integer) this.f9147b;
            default:
                return super.f();
        }
    }

    @Override // g5.d
    public Long g() {
        switch (this.f9146a) {
            case 5:
                return (Long) this.f9147b;
            default:
                return super.g();
        }
    }

    @Override // g5.d
    public String h() {
        switch (this.f9146a) {
            case 6:
                return (String) this.f9147b;
            default:
                return super.h();
        }
    }

    public final int hashCode() {
        switch (this.f9146a) {
            case 0:
                return ((Boolean) this.f9147b).hashCode();
            case 1:
                return ((h) this.f9147b).hashCode();
            case 2:
                return ((Double) this.f9147b).hashCode();
            case 3:
                return ((Float) this.f9147b).hashCode();
            case 4:
                return ((Integer) this.f9147b).hashCode();
            case 5:
                return ((Long) this.f9147b).hashCode();
            default:
                return ((String) this.f9147b).hashCode();
        }
    }

    public final String toString() {
        switch (this.f9146a) {
            case 0:
                return "ValueCase{booleanValue=" + ((Boolean) this.f9147b) + "}";
            case 1:
                return dc.a.u("ValueCase{bundleValue=", ((h) this.f9147b).toString(), "}");
            case 2:
                return "ValueCase{doubleValue=" + ((Double) this.f9147b) + "}";
            case 3:
                return "ValueCase{floatValue=" + ((Float) this.f9147b) + "}";
            case 4:
                return "ValueCase{intValue=" + ((Integer) this.f9147b) + "}";
            case 5:
                return "ValueCase{longValue=" + ((Long) this.f9147b) + "}";
            default:
                return androidx.view.e.p(new StringBuilder("ValueCase{stringValue="), (String) this.f9147b, "}");
        }
    }
}
