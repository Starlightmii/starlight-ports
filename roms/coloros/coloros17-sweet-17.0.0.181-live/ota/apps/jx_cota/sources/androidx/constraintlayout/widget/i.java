package androidx.constraintlayout.widget;

import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f1131c;
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f1132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f1133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f1134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f1135h;

    public i() {
        l lVar = new l();
        lVar.f1188a = false;
        lVar.f1189b = 0;
        lVar.f1190c = 0;
        lVar.d = 1.0f;
        lVar.f1191e = Float.NaN;
        this.f1131c = lVar;
        k kVar = new k();
        kVar.f1177a = false;
        kVar.f1178b = -1;
        kVar.f1179c = 0;
        kVar.d = null;
        kVar.f1180e = -1;
        kVar.f1181f = 0;
        kVar.f1182g = Float.NaN;
        kVar.f1183h = Float.NaN;
        kVar.f1184i = Float.NaN;
        kVar.j = -1;
        kVar.f1185k = null;
        kVar.f1186l = -3;
        kVar.f1187m = -1;
        this.d = kVar;
        j jVar = new j();
        jVar.f1137a = false;
        jVar.f1139b = false;
        jVar.f1143e = -1;
        jVar.f1145f = -1;
        jVar.f1147g = -1.0f;
        jVar.f1149h = true;
        jVar.f1151i = -1;
        jVar.j = -1;
        jVar.f1154k = -1;
        jVar.f1156l = -1;
        jVar.f1158m = -1;
        jVar.f1160n = -1;
        jVar.f1162o = -1;
        jVar.f1164p = -1;
        jVar.f1166q = -1;
        jVar.f1167r = -1;
        jVar.f1168s = -1;
        jVar.f1169t = -1;
        jVar.f1170u = -1;
        jVar.f1171v = -1;
        jVar.f1172w = -1;
        jVar.f1173x = 0.5f;
        jVar.f1174y = 0.5f;
        jVar.f1175z = null;
        jVar.A = -1;
        jVar.B = 0;
        jVar.C = 0.0f;
        jVar.D = -1;
        jVar.E = -1;
        jVar.F = -1;
        jVar.G = 0;
        jVar.H = 0;
        jVar.I = 0;
        jVar.J = 0;
        jVar.K = 0;
        jVar.L = 0;
        jVar.M = 0;
        jVar.N = Integer.MIN_VALUE;
        jVar.O = Integer.MIN_VALUE;
        jVar.P = Integer.MIN_VALUE;
        jVar.Q = Integer.MIN_VALUE;
        jVar.R = Integer.MIN_VALUE;
        jVar.S = Integer.MIN_VALUE;
        jVar.T = Integer.MIN_VALUE;
        jVar.U = -1.0f;
        jVar.V = -1.0f;
        jVar.W = 0;
        jVar.X = 0;
        jVar.Y = 0;
        jVar.Z = 0;
        jVar.f1138a0 = 0;
        jVar.f1140b0 = 0;
        jVar.f1142c0 = 0;
        jVar.d0 = 0;
        jVar.f1144e0 = 1.0f;
        jVar.f1146f0 = 1.0f;
        jVar.f1148g0 = -1;
        jVar.f1150h0 = 0;
        jVar.f1152i0 = -1;
        jVar.f1159m0 = false;
        jVar.f1161n0 = false;
        jVar.f1163o0 = true;
        jVar.f1165p0 = 0;
        this.f1132e = jVar;
        m mVar = new m();
        mVar.f1193a = false;
        mVar.f1194b = 0.0f;
        mVar.f1195c = 0.0f;
        mVar.d = 0.0f;
        mVar.f1196e = 1.0f;
        mVar.f1197f = 1.0f;
        mVar.f1198g = Float.NaN;
        mVar.f1199h = Float.NaN;
        mVar.f1200i = -1;
        mVar.j = 0.0f;
        mVar.f1201k = 0.0f;
        mVar.f1202l = 0.0f;
        mVar.f1203m = false;
        mVar.f1204n = 0.0f;
        this.f1133f = mVar;
        this.f1134g = new HashMap();
    }

    public final void a(c cVar) {
        j jVar = this.f1132e;
        cVar.leftToLeft = jVar.f1151i;
        cVar.leftToRight = jVar.j;
        cVar.rightToLeft = jVar.f1154k;
        cVar.rightToRight = jVar.f1156l;
        cVar.topToTop = jVar.f1158m;
        cVar.topToBottom = jVar.f1160n;
        cVar.bottomToTop = jVar.f1162o;
        cVar.bottomToBottom = jVar.f1164p;
        cVar.baselineToBaseline = jVar.f1166q;
        cVar.baselineToTop = jVar.f1167r;
        cVar.baselineToBottom = jVar.f1168s;
        cVar.startToEnd = jVar.f1169t;
        cVar.startToStart = jVar.f1170u;
        cVar.endToStart = jVar.f1171v;
        cVar.endToEnd = jVar.f1172w;
        ((ViewGroup.MarginLayoutParams) cVar).leftMargin = jVar.G;
        ((ViewGroup.MarginLayoutParams) cVar).rightMargin = jVar.H;
        ((ViewGroup.MarginLayoutParams) cVar).topMargin = jVar.I;
        ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = jVar.J;
        cVar.goneStartMargin = jVar.S;
        cVar.goneEndMargin = jVar.R;
        cVar.goneTopMargin = jVar.O;
        cVar.goneBottomMargin = jVar.Q;
        cVar.horizontalBias = jVar.f1173x;
        cVar.verticalBias = jVar.f1174y;
        cVar.circleConstraint = jVar.A;
        cVar.circleRadius = jVar.B;
        cVar.circleAngle = jVar.C;
        cVar.dimensionRatio = jVar.f1175z;
        cVar.editorAbsoluteX = jVar.D;
        cVar.editorAbsoluteY = jVar.E;
        cVar.verticalWeight = jVar.U;
        cVar.horizontalWeight = jVar.V;
        cVar.verticalChainStyle = jVar.X;
        cVar.horizontalChainStyle = jVar.W;
        cVar.constrainedWidth = jVar.f1159m0;
        cVar.constrainedHeight = jVar.f1161n0;
        cVar.matchConstraintDefaultWidth = jVar.Y;
        cVar.matchConstraintDefaultHeight = jVar.Z;
        cVar.matchConstraintMaxWidth = jVar.f1138a0;
        cVar.matchConstraintMaxHeight = jVar.f1140b0;
        cVar.matchConstraintMinWidth = jVar.f1142c0;
        cVar.matchConstraintMinHeight = jVar.d0;
        cVar.matchConstraintPercentWidth = jVar.f1144e0;
        cVar.matchConstraintPercentHeight = jVar.f1146f0;
        cVar.orientation = jVar.F;
        cVar.guidePercent = jVar.f1147g;
        cVar.guideBegin = jVar.f1143e;
        cVar.guideEnd = jVar.f1145f;
        ((ViewGroup.MarginLayoutParams) cVar).width = jVar.f1141c;
        ((ViewGroup.MarginLayoutParams) cVar).height = jVar.d;
        String str = jVar.f1157l0;
        if (str != null) {
            cVar.constraintTag = str;
        }
        cVar.wrapBehaviorInParent = jVar.f1165p0;
        cVar.setMarginStart(jVar.L);
        cVar.setMarginEnd(jVar.K);
        cVar.validate();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i clone() {
        i iVar = new i();
        iVar.f1132e.a(this.f1132e);
        iVar.d.a(this.d);
        l lVar = iVar.f1131c;
        l lVar2 = this.f1131c;
        lVar.f1188a = lVar2.f1188a;
        lVar.f1189b = lVar2.f1189b;
        lVar.d = lVar2.d;
        lVar.f1191e = lVar2.f1191e;
        lVar.f1190c = lVar2.f1190c;
        iVar.f1133f.a(this.f1133f);
        iVar.f1129a = this.f1129a;
        iVar.f1135h = this.f1135h;
        return iVar;
    }

    public final void c(int i7, c cVar) {
        this.f1129a = i7;
        int i10 = cVar.leftToLeft;
        j jVar = this.f1132e;
        jVar.f1151i = i10;
        jVar.j = cVar.leftToRight;
        jVar.f1154k = cVar.rightToLeft;
        jVar.f1156l = cVar.rightToRight;
        jVar.f1158m = cVar.topToTop;
        jVar.f1160n = cVar.topToBottom;
        jVar.f1162o = cVar.bottomToTop;
        jVar.f1164p = cVar.bottomToBottom;
        jVar.f1166q = cVar.baselineToBaseline;
        jVar.f1167r = cVar.baselineToTop;
        jVar.f1168s = cVar.baselineToBottom;
        jVar.f1169t = cVar.startToEnd;
        jVar.f1170u = cVar.startToStart;
        jVar.f1171v = cVar.endToStart;
        jVar.f1172w = cVar.endToEnd;
        jVar.f1173x = cVar.horizontalBias;
        jVar.f1174y = cVar.verticalBias;
        jVar.f1175z = cVar.dimensionRatio;
        jVar.A = cVar.circleConstraint;
        jVar.B = cVar.circleRadius;
        jVar.C = cVar.circleAngle;
        jVar.D = cVar.editorAbsoluteX;
        jVar.E = cVar.editorAbsoluteY;
        jVar.F = cVar.orientation;
        jVar.f1147g = cVar.guidePercent;
        jVar.f1143e = cVar.guideBegin;
        jVar.f1145f = cVar.guideEnd;
        jVar.f1141c = ((ViewGroup.MarginLayoutParams) cVar).width;
        jVar.d = ((ViewGroup.MarginLayoutParams) cVar).height;
        jVar.G = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        jVar.H = ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
        jVar.I = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        jVar.J = ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
        jVar.M = cVar.baselineMargin;
        jVar.U = cVar.verticalWeight;
        jVar.V = cVar.horizontalWeight;
        jVar.X = cVar.verticalChainStyle;
        jVar.W = cVar.horizontalChainStyle;
        jVar.f1159m0 = cVar.constrainedWidth;
        jVar.f1161n0 = cVar.constrainedHeight;
        jVar.Y = cVar.matchConstraintDefaultWidth;
        jVar.Z = cVar.matchConstraintDefaultHeight;
        jVar.f1138a0 = cVar.matchConstraintMaxWidth;
        jVar.f1140b0 = cVar.matchConstraintMaxHeight;
        jVar.f1142c0 = cVar.matchConstraintMinWidth;
        jVar.d0 = cVar.matchConstraintMinHeight;
        jVar.f1144e0 = cVar.matchConstraintPercentWidth;
        jVar.f1146f0 = cVar.matchConstraintPercentHeight;
        jVar.f1157l0 = cVar.constraintTag;
        jVar.O = cVar.goneTopMargin;
        jVar.Q = cVar.goneBottomMargin;
        jVar.N = cVar.goneLeftMargin;
        jVar.P = cVar.goneRightMargin;
        jVar.S = cVar.goneStartMargin;
        jVar.R = cVar.goneEndMargin;
        jVar.T = cVar.goneBaselineMargin;
        jVar.f1165p0 = cVar.wrapBehaviorInParent;
        jVar.K = cVar.getMarginEnd();
        jVar.L = cVar.getMarginStart();
    }

    public final void d(int i7, o oVar) {
        c(i7, oVar);
        this.f1131c.d = oVar.f1213a;
        float f2 = oVar.d;
        m mVar = this.f1133f;
        mVar.f1194b = f2;
        mVar.f1195c = oVar.f1216e;
        mVar.d = oVar.f1217f;
        mVar.f1196e = oVar.f1218g;
        mVar.f1197f = oVar.f1219h;
        mVar.f1198g = oVar.f1220i;
        mVar.f1199h = oVar.j;
        mVar.j = oVar.f1221k;
        mVar.f1201k = oVar.f1222l;
        mVar.f1202l = oVar.f1223m;
        mVar.f1204n = oVar.f1215c;
        mVar.f1203m = oVar.f1214b;
    }
}
