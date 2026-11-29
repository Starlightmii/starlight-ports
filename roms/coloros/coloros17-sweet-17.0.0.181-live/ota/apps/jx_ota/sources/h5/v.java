package h5;

import com.google.android.managementapi.device.model.Device$ManagementMode;
import com.google.android.managementapi.device.model.Device$Ownership;
import com.google.android.managementapi.device.model.Device$WorkProfileState;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f9438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f9439b;
    public y c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImmutableList f9440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f9441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f9442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f9443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x f9444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f9445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Device$Ownership f9446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f9447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Device$ManagementMode f9448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f9449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f9450o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f9451p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Device$WorkProfileState f9452q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f9453r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d f9454s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f9455t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f9456u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public b f9457v;

    public final w a() {
        Device$Ownership device$Ownership;
        Device$ManagementMode device$ManagementMode;
        String str;
        Device$WorkProfileState device$WorkProfileState;
        String str2;
        ImmutableList immutableList = this.f9440e;
        if (immutableList != null && (device$Ownership = this.f9446k) != null && (device$ManagementMode = this.f9448m) != null && (str = this.f9450o) != null && (device$WorkProfileState = this.f9452q) != null && (str2 = this.f9456u) != null) {
            return new w(this.f9438a, this.f9439b, this.c, this.d, immutableList, this.f9441f, this.f9442g, this.f9443h, this.f9444i, this.f9445j, device$Ownership, this.f9447l, device$ManagementMode, this.f9449n, str, this.f9451p, device$WorkProfileState, this.f9453r, this.f9454s, this.f9455t, str2, this.f9457v);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f9440e == null) {
            sb2.append(" applicationReports");
        }
        if (this.f9446k == null) {
            sb2.append(" ownership");
        }
        if (this.f9448m == null) {
            sb2.append(" managementMode");
        }
        if (this.f9450o == null) {
            sb2.append(" managementAppPackageName");
        }
        if (this.f9452q == null) {
            sb2.append(" workProfileState");
        }
        if (this.f9456u == null) {
            sb2.append(" volatileDeviceId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final void b(ImmutableList immutableList) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) immutableList);
        if (immutableListCopyOf == null) {
            throw new NullPointerException("Null applicationReports");
        }
        this.f9440e = immutableListCopyOf;
    }

    public final void c(b bVar) {
        this.f9441f = bVar;
    }

    public final void d(x xVar) {
        this.f9444i = xVar;
    }

    public final void e(b bVar) {
        this.f9445j = bVar;
    }

    public final void f(y yVar) {
        this.c = yVar;
    }

    public final void g(b bVar) {
        this.d = bVar;
    }

    public final void h(String str) {
        if (str == null) {
            throw new NullPointerException("Null managementAppPackageName");
        }
        this.f9450o = str;
    }

    public final void i(b bVar) {
        this.f9451p = bVar;
    }

    public final void j(b bVar) {
        this.f9449n = bVar;
    }

    public final void k(d dVar) {
        this.f9454s = dVar;
    }

    public final void l(b bVar) {
        this.f9455t = bVar;
    }

    public final void m(h hVar) {
        this.f9442g = hVar;
    }

    public final void n(b bVar) {
        this.f9443h = bVar;
    }

    public final void o(b bVar) {
        this.f9447l = bVar;
    }

    public final void p(k kVar) {
        this.f9438a = kVar;
    }

    public final void q(b bVar) {
        this.f9439b = bVar;
    }

    public final void r(b bVar) {
        this.f9453r = bVar;
    }

    public final void s(String str) {
        if (str == null) {
            throw new NullPointerException("Null volatileDeviceId");
        }
        this.f9456u = str;
    }

    public final void t(b bVar) {
        this.f9457v = bVar;
    }
}
