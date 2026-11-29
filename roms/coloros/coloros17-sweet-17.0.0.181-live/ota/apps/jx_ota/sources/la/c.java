package la;

import androidx.view.e;
import com.oppo.obus.common.report.core.entity.v32.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11420b;
    public final List c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f11425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Message f11426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h9.a f11427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f11428l;

    public c(String str) {
        this(1, 0, str, new ArrayList());
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder("UploadContext{appId=");
        sb2.append(this.f11419a);
        sb2.append(", domainType=");
        sb2.append(this.f11420b);
        sb2.append(", batchSize=");
        sb2.append(this.c.size());
        sb2.append(", isHighPriority=");
        sb2.append(this.f11423g);
        if (this.f11423g) {
            sb2.append(", eventCode=");
            sb2.append(this.f11424h);
        }
        if (this.f11421e) {
            sb2.append(", legacy=true");
        }
        if (this.f11422f != null) {
            sb2.append(", pathSuffix=");
            sb2.append(this.f11422f);
        }
        ArrayList arrayList = this.f11425i;
        if (!arrayList.isEmpty()) {
            sb2.append(", attempts=[");
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                if (i9 > 0) {
                    sb2.append(", ");
                }
                b bVar = (b) arrayList.get(i9);
                String str = bVar.f11416a;
                if (str.length() > 20) {
                    str = str.substring(0, 20) + "...";
                }
                StringBuilder sbU = e.u(str, "→");
                sbU.append(bVar.c);
                sbU.append("(");
                sbU.append(bVar.f11417b);
                sbU.append(")");
                sb2.append(sbU.toString());
            }
            sb2.append("]");
        }
        if (this.f11428l != null) {
            sb2.append(", outcome=");
            sb2.append(this.f11428l.f11429a);
        }
        sb2.append("}");
        return sb2.toString();
    }

    public final String toString() {
        return a();
    }

    public c(int i9, int i10, String str, List list) {
        this.d = -1;
        this.f11421e = false;
        this.f11422f = null;
        this.f11425i = new ArrayList();
        this.f11419a = str;
        this.f11420b = i9;
        this.c = list;
        this.f11423g = false;
        this.f11424h = 0;
    }
}
