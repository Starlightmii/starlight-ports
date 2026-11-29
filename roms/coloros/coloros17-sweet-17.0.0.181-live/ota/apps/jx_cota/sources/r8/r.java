package r8;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public boolean A;
    public int B;
    public long C;
    public boolean F;
    public v I;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8615i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f8616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8618m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f8622q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8625t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8626u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8627v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8628w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8629x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8630y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f8631z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8608a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8609b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8610c = "";
    public String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8611e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8612f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8613g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8614h = "";
    public String j = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f8619n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f8620o = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f8623r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f8624s = "";
    public String D = "";
    public final HashMap E = new HashMap();
    public final ArrayList G = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList J = new ArrayList();

    public r() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{cota info{");
        StringBuilder sbO = okio.a.o(okio.a.o(okio.a.o(okio.a.o(okio.a.o(okio.a.o(okio.a.o(new StringBuilder("url="), this.f8608a, ";", sb, "allMd5="), this.f8610c, ";", sb, "patchMd5="), this.d, ";", sb, "size="), this.f8611e, ";", sb, "new_version="), this.f8612f, ";", sb, "version_type="), this.f8613g, ";", sb, "version_operator="), this.f8614h, ";", sb, "oneclick_revert=");
        sbO.append(this.f8615i);
        sbO.append(";");
        sb.append(sbO.toString());
        StringBuilder sbO2 = okio.a.o(new StringBuilder("upgrade_string="), this.j, ";", sb, "request_time=");
        sbO2.append(this.f8616k);
        sbO2.append(";");
        sb.append(sbO2.toString());
        sb.append("force_upgrade=" + this.f8617l + ";");
        sb.append("force_reboot=" + this.f8618m + ";");
        StringBuilder sbO3 = okio.a.o(okio.a.o(new StringBuilder("resorder_name="), this.f8619n, ";", sb, "user_nickname="), this.f8620o, ";", sb, "isEnterprise=");
        sbO3.append(this.f8621p);
        sbO3.append(";");
        sb.append(sbO3.toString());
        sb.append("checkCycleOffset=" + this.f8622q + ";");
        StringBuilder sbO4 = okio.a.o(okio.a.o(new StringBuilder("cotaPackageName="), this.f8623r, ";", sb, "cotaVersionName="), this.f8624s, ";", sb, "clickTimes=");
        sbO4.append(this.f8625t);
        sbO4.append(";");
        sb.append(sbO4.toString());
        sb.append("checkCycle=" + this.f8626u + ";");
        sb.append("popupCycle=" + this.f8627v + ";");
        sb.append("refuseDownload=" + this.f8628w + ";");
        sb.append("clickTime=" + this.f8629x + ";");
        sb.append("forceDownload=" + this.f8630y + ";");
        sb.append("silentDownload=" + this.A + ";");
        sb.append("waitingForWifi=" + this.B + ";");
        sb.append("randomOffset=" + this.C + ";");
        sb.append("channel=" + this.D + ";");
        sb.append("{channel info{");
        HashMap map = this.E;
        for (String str : map.keySet()) {
            StringBuilder sbB = n.f.b(str, ":");
            sbB.append((String) map.get(str));
            sb.append(sbB.toString());
        }
        sb.append("} ");
        sb.append("preConfigClientId=" + this.F + ";");
        sb.append("{client id info{");
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            sb.append(((String) obj) + ";");
        }
        sb.append("} {pipeline key{");
        ArrayList arrayList2 = this.H;
        int size2 = arrayList2.size();
        while (i7 < size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            sb.append(((String) obj2) + ";");
        }
        sb.append("} } ");
        sb.append(this.I.toString());
        return sb.toString();
    }

    public r(int i7) {
        this.I = new v(i7);
    }
}
