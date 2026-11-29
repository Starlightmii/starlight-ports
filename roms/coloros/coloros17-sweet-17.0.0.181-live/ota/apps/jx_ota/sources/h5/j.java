package h5;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f9387b;
    public Integer c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f9389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f9390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f9391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f9392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f9393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f9395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImmutableList f9396m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f9397n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImmutableList f9398o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f9399p;

    public final k a() {
        Integer num;
        String str;
        Integer num2;
        String str2;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        String str3 = this.f9386a;
        if (str3 != null && (num = this.c) != null && (str = this.f9388e) != null && (num2 = this.f9390g) != null && (str2 = this.f9394k) != null && (immutableList = this.f9396m) != null && (immutableList2 = this.f9398o) != null) {
            return new k(str3, this.f9387b, num, this.d, str, this.f9389f, num2, this.f9391h, this.f9392i, this.f9393j, str2, this.f9395l, immutableList, this.f9397n, immutableList2, this.f9399p);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f9386a == null) {
            sb2.append(" androidVersion");
        }
        if (this.c == null) {
            sb2.append(" androidDevicePolicyVersionCode");
        }
        if (this.f9388e == null) {
            sb2.append(" androidDevicePolicyVersionName");
        }
        if (this.f9390g == null) {
            sb2.append(" androidSdkVersion");
        }
        if (this.f9394k == null) {
            sb2.append(" webviewPackage");
        }
        if (this.f9396m == null) {
            sb2.append(" publishedSecurityPatchInfos");
        }
        if (this.f9398o == null) {
            sb2.append(" deviceSecurityPatchInfos");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final void b(Integer num) {
        this.c = num;
    }

    public final void c(b bVar) {
        this.d = bVar;
    }

    public final void d(String str) {
        if (str == null) {
            throw new NullPointerException("Null androidDevicePolicyVersionName");
        }
        this.f9388e = str;
    }

    public final void e(b bVar) {
        this.f9389f = bVar;
    }

    public final void f(Integer num) {
        this.f9390g = num;
    }

    public final void g(b bVar) {
        this.f9391h = bVar;
    }

    public final void h(String str) {
        if (str == null) {
            throw new NullPointerException("Null androidVersion");
        }
        this.f9386a = str;
    }

    public final void i(b bVar) {
        this.f9387b = bVar;
    }

    public final void j(ImmutableList immutableList) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) immutableList);
        if (immutableListCopyOf == null) {
            throw new NullPointerException("Null deviceSecurityPatchInfos");
        }
        this.f9398o = immutableListCopyOf;
    }

    public final void k(b bVar) {
        this.f9399p = bVar;
    }

    public final void l(ImmutableList immutableList) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) immutableList);
        if (immutableListCopyOf == null) {
            throw new NullPointerException("Null publishedSecurityPatchInfos");
        }
        this.f9396m = immutableListCopyOf;
    }

    public final void m(b bVar) {
        this.f9397n = bVar;
    }

    public final void n(p pVar) {
        this.f9392i = pVar;
    }

    public final void o(b bVar) {
        this.f9393j = bVar;
    }

    public final void p(String str) {
        if (str == null) {
            throw new NullPointerException("Null webviewPackage");
        }
        this.f9394k = str;
    }

    public final void q(b bVar) {
        this.f9395l = bVar;
    }
}
