package androidx.constraintlayout.widget;

import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f1252b;
    public final l c;
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f1253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f1254f;

    public j() {
        m mVar = new m();
        mVar.f1294a = false;
        mVar.f1295b = 0;
        mVar.c = 0;
        mVar.d = 1.0f;
        mVar.f1296e = Float.NaN;
        this.f1252b = mVar;
        l lVar = new l();
        lVar.f1289a = false;
        lVar.f1290b = -1;
        lVar.c = null;
        lVar.d = -1;
        lVar.f1291e = 0;
        lVar.f1292f = Float.NaN;
        lVar.f1293g = Float.NaN;
        this.c = lVar;
        k kVar = new k();
        kVar.f1256a = false;
        kVar.f1258b = false;
        kVar.f1261e = -1;
        kVar.f1263f = -1;
        kVar.f1265g = -1.0f;
        kVar.f1267h = -1;
        kVar.f1269i = -1;
        kVar.f1271j = -1;
        kVar.f1273k = -1;
        kVar.f1274l = -1;
        kVar.f1275m = -1;
        kVar.f1276n = -1;
        kVar.f1277o = -1;
        kVar.f1278p = -1;
        kVar.f1279q = -1;
        kVar.f1280r = -1;
        kVar.f1281s = -1;
        kVar.f1282t = -1;
        kVar.f1283u = 0.5f;
        kVar.f1284v = 0.5f;
        kVar.f1285w = null;
        kVar.x = -1;
        kVar.f1286y = 0;
        kVar.f1287z = 0.0f;
        kVar.A = -1;
        kVar.B = -1;
        kVar.C = -1;
        kVar.D = -1;
        kVar.E = -1;
        kVar.F = -1;
        kVar.G = -1;
        kVar.H = -1;
        kVar.I = -1;
        kVar.J = -1;
        kVar.K = -1;
        kVar.L = -1;
        kVar.M = -1;
        kVar.N = -1;
        kVar.O = -1;
        kVar.P = -1.0f;
        kVar.Q = -1.0f;
        kVar.R = 0;
        kVar.S = 0;
        kVar.T = 0;
        kVar.U = 0;
        kVar.V = -1;
        kVar.W = -1;
        kVar.X = -1;
        kVar.Y = -1;
        kVar.Z = 1.0f;
        kVar.f1257a0 = 1.0f;
        kVar.f1259b0 = -1;
        kVar.f1260c0 = 0;
        kVar.d0 = -1;
        kVar.f1268h0 = false;
        kVar.f1270i0 = false;
        kVar.f1272j0 = true;
        this.d = kVar;
        n nVar = new n();
        nVar.f1298a = false;
        nVar.f1299b = 0.0f;
        nVar.c = 0.0f;
        nVar.d = 0.0f;
        nVar.f1300e = 1.0f;
        nVar.f1301f = 1.0f;
        nVar.f1302g = Float.NaN;
        nVar.f1303h = Float.NaN;
        nVar.f1304i = 0.0f;
        nVar.f1305j = 0.0f;
        nVar.f1306k = 0.0f;
        nVar.f1307l = false;
        nVar.f1308m = 0.0f;
        this.f1253e = nVar;
        this.f1254f = new HashMap();
    }

    public final void a(e eVar) {
        k kVar = this.d;
        eVar.leftToLeft = kVar.f1267h;
        eVar.leftToRight = kVar.f1269i;
        eVar.rightToLeft = kVar.f1271j;
        eVar.rightToRight = kVar.f1273k;
        eVar.topToTop = kVar.f1274l;
        eVar.topToBottom = kVar.f1275m;
        eVar.bottomToTop = kVar.f1276n;
        eVar.bottomToBottom = kVar.f1277o;
        eVar.baselineToBaseline = kVar.f1278p;
        eVar.startToEnd = kVar.f1279q;
        eVar.startToStart = kVar.f1280r;
        eVar.endToStart = kVar.f1281s;
        eVar.endToEnd = kVar.f1282t;
        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = kVar.D;
        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = kVar.E;
        ((ViewGroup.MarginLayoutParams) eVar).topMargin = kVar.F;
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = kVar.G;
        eVar.goneStartMargin = kVar.O;
        eVar.goneEndMargin = kVar.N;
        eVar.goneTopMargin = kVar.K;
        eVar.goneBottomMargin = kVar.M;
        eVar.horizontalBias = kVar.f1283u;
        eVar.verticalBias = kVar.f1284v;
        eVar.circleConstraint = kVar.x;
        eVar.circleRadius = kVar.f1286y;
        eVar.circleAngle = kVar.f1287z;
        eVar.dimensionRatio = kVar.f1285w;
        eVar.editorAbsoluteX = kVar.A;
        eVar.editorAbsoluteY = kVar.B;
        eVar.verticalWeight = kVar.P;
        eVar.horizontalWeight = kVar.Q;
        eVar.verticalChainStyle = kVar.S;
        eVar.horizontalChainStyle = kVar.R;
        eVar.constrainedWidth = kVar.f1268h0;
        eVar.constrainedHeight = kVar.f1270i0;
        eVar.matchConstraintDefaultWidth = kVar.T;
        eVar.matchConstraintDefaultHeight = kVar.U;
        eVar.matchConstraintMaxWidth = kVar.V;
        eVar.matchConstraintMaxHeight = kVar.W;
        eVar.matchConstraintMinWidth = kVar.X;
        eVar.matchConstraintMinHeight = kVar.Y;
        eVar.matchConstraintPercentWidth = kVar.Z;
        eVar.matchConstraintPercentHeight = kVar.f1257a0;
        eVar.orientation = kVar.C;
        eVar.guidePercent = kVar.f1265g;
        eVar.guideBegin = kVar.f1261e;
        eVar.guideEnd = kVar.f1263f;
        ((ViewGroup.MarginLayoutParams) eVar).width = kVar.c;
        ((ViewGroup.MarginLayoutParams) eVar).height = kVar.d;
        String str = kVar.f1266g0;
        if (str != null) {
            eVar.constraintTag = str;
        }
        eVar.setMarginStart(kVar.I);
        eVar.setMarginEnd(kVar.H);
        eVar.validate();
    }

    public final void b(int i9, e eVar) {
        this.f1251a = i9;
        int i10 = eVar.leftToLeft;
        k kVar = this.d;
        kVar.f1267h = i10;
        kVar.f1269i = eVar.leftToRight;
        kVar.f1271j = eVar.rightToLeft;
        kVar.f1273k = eVar.rightToRight;
        kVar.f1274l = eVar.topToTop;
        kVar.f1275m = eVar.topToBottom;
        kVar.f1276n = eVar.bottomToTop;
        kVar.f1277o = eVar.bottomToBottom;
        kVar.f1278p = eVar.baselineToBaseline;
        kVar.f1279q = eVar.startToEnd;
        kVar.f1280r = eVar.startToStart;
        kVar.f1281s = eVar.endToStart;
        kVar.f1282t = eVar.endToEnd;
        kVar.f1283u = eVar.horizontalBias;
        kVar.f1284v = eVar.verticalBias;
        kVar.f1285w = eVar.dimensionRatio;
        kVar.x = eVar.circleConstraint;
        kVar.f1286y = eVar.circleRadius;
        kVar.f1287z = eVar.circleAngle;
        kVar.A = eVar.editorAbsoluteX;
        kVar.B = eVar.editorAbsoluteY;
        kVar.C = eVar.orientation;
        kVar.f1265g = eVar.guidePercent;
        kVar.f1261e = eVar.guideBegin;
        kVar.f1263f = eVar.guideEnd;
        kVar.c = ((ViewGroup.MarginLayoutParams) eVar).width;
        kVar.d = ((ViewGroup.MarginLayoutParams) eVar).height;
        kVar.D = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        kVar.E = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        kVar.F = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        kVar.G = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
        kVar.P = eVar.verticalWeight;
        kVar.Q = eVar.horizontalWeight;
        kVar.S = eVar.verticalChainStyle;
        kVar.R = eVar.horizontalChainStyle;
        kVar.f1268h0 = eVar.constrainedWidth;
        kVar.f1270i0 = eVar.constrainedHeight;
        kVar.T = eVar.matchConstraintDefaultWidth;
        kVar.U = eVar.matchConstraintDefaultHeight;
        kVar.V = eVar.matchConstraintMaxWidth;
        kVar.W = eVar.matchConstraintMaxHeight;
        kVar.X = eVar.matchConstraintMinWidth;
        kVar.Y = eVar.matchConstraintMinHeight;
        kVar.Z = eVar.matchConstraintPercentWidth;
        kVar.f1257a0 = eVar.matchConstraintPercentHeight;
        kVar.f1266g0 = eVar.constraintTag;
        kVar.K = eVar.goneTopMargin;
        kVar.M = eVar.goneBottomMargin;
        kVar.J = eVar.goneLeftMargin;
        kVar.L = eVar.goneRightMargin;
        kVar.O = eVar.goneStartMargin;
        kVar.N = eVar.goneEndMargin;
        kVar.H = eVar.getMarginEnd();
        kVar.I = eVar.getMarginStart();
    }

    public final void c(int i9, p pVar) {
        b(i9, pVar);
        this.f1252b.d = pVar.f1312a;
        float f3 = pVar.d;
        n nVar = this.f1253e;
        nVar.f1299b = f3;
        nVar.c = pVar.f1314e;
        nVar.d = pVar.f1315f;
        nVar.f1300e = pVar.f1316g;
        nVar.f1301f = pVar.f1317h;
        nVar.f1302g = pVar.f1318i;
        nVar.f1303h = pVar.f1319j;
        nVar.f1304i = pVar.f1320k;
        nVar.f1305j = pVar.f1321l;
        nVar.f1306k = pVar.f1322m;
        nVar.f1308m = pVar.c;
        nVar.f1307l = pVar.f1313b;
    }

    public final Object clone() {
        j jVar = new j();
        jVar.d.a(this.d);
        jVar.c.a(this.c);
        m mVar = jVar.f1252b;
        m mVar2 = this.f1252b;
        mVar.f1294a = mVar2.f1294a;
        mVar.f1295b = mVar2.f1295b;
        mVar.d = mVar2.d;
        mVar.f1296e = mVar2.f1296e;
        mVar.c = mVar2.c;
        jVar.f1253e.a(this.f1253e);
        jVar.f1251a = this.f1251a;
        return jVar;
    }
}
