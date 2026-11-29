package retrofit2;

import java.util.ArrayList;
import java.util.regex.Pattern;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f12830l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f12831m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okhttp3.x f12833b;
    public String c;
    public okhttp3.w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.oplus.ota.enterprise.download.b f12834e = new com.oplus.ota.enterprise.download.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final sc.c f12835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaType f12836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f12837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final okhttp3.b0 f12838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final aa.g f12839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public okhttp3.i0 f12840k;

    public h0(String str, okhttp3.x xVar, String str2, okhttp3.v vVar, MediaType mediaType, boolean z10, boolean z11, boolean z12) {
        this.f12832a = str;
        this.f12833b = xVar;
        this.c = str2;
        this.f12836g = mediaType;
        this.f12837h = z10;
        if (vVar != null) {
            this.f12835f = vVar.i();
        } else {
            this.f12835f = new sc.c();
        }
        if (z11) {
            this.f12839j = new aa.g(13);
            return;
        }
        if (z12) {
            okhttp3.b0 b0Var = new okhttp3.b0();
            this.f12838i = b0Var;
            MediaType type = okhttp3.d0.f12096f;
            kotlin.jvm.internal.j.g(type, "type");
            if (kotlin.jvm.internal.j.b(type.type(), "multipart")) {
                b0Var.f12080b = type;
            } else {
                throw new IllegalArgumentException(("multipart != " + type).toString());
            }
        }
    }

    public final void a(String name, String str, boolean z10) {
        aa.g gVar = this.f12839j;
        if (z10) {
            gVar.getClass();
            kotlin.jvm.internal.j.g(name, "name");
            ((ArrayList) gVar.f195b).add(k9.a.g(name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, 83));
            ((ArrayList) gVar.c).add(k9.a.g(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, 83));
            return;
        }
        gVar.getClass();
        kotlin.jvm.internal.j.g(name, "name");
        ((ArrayList) gVar.f195b).add(k9.a.g(name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, 91));
        ((ArrayList) gVar.c).add(k9.a.g(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, 91));
    }

    public final void b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f12835f.b(str, str2);
            return;
        }
        try {
            this.f12836g = MediaType.get(str2);
        } catch (IllegalArgumentException e3) {
            throw new IllegalArgumentException(androidx.view.e.D("Malformed content type: ", str2), e3);
        }
    }

    public final void c(okhttp3.v vVar, okhttp3.i0 body) {
        okhttp3.b0 b0Var = this.f12838i;
        b0Var.getClass();
        kotlin.jvm.internal.j.g(body, "body");
        if (vVar.a("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (vVar.a("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        b0Var.c.add(new okhttp3.c0(vVar, body));
    }

    public final void d(String name, String str, boolean z10) {
        String str2 = this.c;
        if (str2 != null) {
            okhttp3.x xVar = this.f12833b;
            okhttp3.w wVarG = xVar.g(str2);
            this.d = wVarG;
            if (wVarG == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + xVar + ", Relative: " + this.c);
            }
            this.c = null;
        }
        if (z10) {
            okhttp3.w wVar = this.d;
            wVar.getClass();
            kotlin.jvm.internal.j.g(name, "encodedName");
            if (wVar.f12249g == null) {
                wVar.f12249g = new ArrayList();
            }
            ArrayList arrayList = wVar.f12249g;
            kotlin.jvm.internal.j.d(arrayList);
            arrayList.add(k9.a.g(name, 0, 0, " \"'<>#&=", true, false, true, false, 211));
            ArrayList arrayList2 = wVar.f12249g;
            kotlin.jvm.internal.j.d(arrayList2);
            arrayList2.add(str != null ? k9.a.g(str, 0, 0, " \"'<>#&=", true, false, true, false, 211) : null);
            return;
        }
        okhttp3.w wVar2 = this.d;
        wVar2.getClass();
        kotlin.jvm.internal.j.g(name, "name");
        if (wVar2.f12249g == null) {
            wVar2.f12249g = new ArrayList();
        }
        ArrayList arrayList3 = wVar2.f12249g;
        kotlin.jvm.internal.j.d(arrayList3);
        arrayList3.add(k9.a.g(name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, 219));
        ArrayList arrayList4 = wVar2.f12249g;
        kotlin.jvm.internal.j.d(arrayList4);
        arrayList4.add(str != null ? k9.a.g(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, 219) : null);
    }
}
