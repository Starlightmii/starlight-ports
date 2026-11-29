package d8;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.google.android.managementapi.device.model.ApplicationReport$ApplicationSource;
import com.google.common.collect.ImmutableList;
import h5.u;
import h5.y;
import java.io.Serializable;
import java.time.Instant;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8527a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8528b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f8529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f8532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f8533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f8534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f8535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f8536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f8537m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f8538n;

    /* JADX WARN: Type inference failed for: r0v30, types: [float[], java.io.Serializable] */
    public q(g8.d dVar) {
        j8.b bVar = dVar.f9158a;
        this.f8530f = bVar == null ? null : bVar.c();
        g8.e eVar = dVar.f9159b;
        this.f8531g = eVar == null ? null : eVar.c();
        g8.a aVar = dVar.c;
        this.f8532h = aVar == null ? null : aVar.c();
        g8.b bVar2 = dVar.d;
        this.f8533i = bVar2 == null ? null : bVar2.c();
        g8.b bVar3 = dVar.f9161f;
        i iVar = bVar3 == null ? null : (i) bVar3.c();
        this.f8537m = iVar;
        if (iVar != null) {
            this.f8528b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.f8529e = new float[9];
        } else {
            this.f8528b = null;
            this.c = null;
            this.d = null;
            this.f8529e = null;
        }
        g8.b bVar4 = dVar.f9162g;
        this.f8538n = bVar4 == null ? null : (i) bVar4.c();
        g8.a aVar2 = dVar.f9160e;
        if (aVar2 != null) {
            this.f8534j = aVar2.c();
        }
        g8.b bVar5 = dVar.f9163h;
        if (bVar5 != null) {
            this.f8535k = bVar5.c();
        } else {
            this.f8535k = null;
        }
        g8.b bVar6 = dVar.f9164i;
        if (bVar6 != null) {
            this.f8536l = bVar6.c();
        } else {
            this.f8536l = null;
        }
    }

    public void A(String str) {
        if (str == null) {
            throw new NullPointerException("Null product");
        }
        this.f8535k = str;
    }

    public void B(h5.b bVar) {
        this.f8536l = bVar;
    }

    public void C(ImmutableList immutableList) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) immutableList);
        if (immutableListCopyOf == null) {
            throw new NullPointerException("Null signingKeyCertSha256Fingerprints");
        }
        this.f8531g = immutableListCopyOf;
    }

    public void D(h5.b bVar) {
        this.f8532h = bVar;
    }

    public void E(String str) {
        if (str == null) {
            throw new NullPointerException("Null versionName");
        }
        this.c = str;
    }

    public void F(h5.b bVar) {
        this.d = bVar;
    }

    public void G(String str) {
        if (str == null) {
            throw new NullPointerException("Null enterpriseSpecificId");
        }
        this.f8537m = str;
    }

    public void H(h5.b bVar) {
        this.f8538n = bVar;
    }

    public void a(i8.c cVar) {
        cVar.d((e) this.f8534j);
        cVar.d((e) this.f8535k);
        cVar.d((e) this.f8536l);
        cVar.d((e) this.f8530f);
        cVar.d((e) this.f8531g);
        cVar.d((e) this.f8532h);
        cVar.d((e) this.f8533i);
        cVar.d((i) this.f8537m);
        cVar.d((i) this.f8538n);
    }

    public void b(a aVar) {
        e eVar = (e) this.f8534j;
        if (eVar != null) {
            eVar.a(aVar);
        }
        e eVar2 = (e) this.f8535k;
        if (eVar2 != null) {
            eVar2.a(aVar);
        }
        e eVar3 = (e) this.f8536l;
        if (eVar3 != null) {
            eVar3.a(aVar);
        }
        e eVar4 = (e) this.f8530f;
        if (eVar4 != null) {
            eVar4.a(aVar);
        }
        e eVar5 = (e) this.f8531g;
        if (eVar5 != null) {
            eVar5.a(aVar);
        }
        e eVar6 = (e) this.f8532h;
        if (eVar6 != null) {
            eVar6.a(aVar);
        }
        e eVar7 = (e) this.f8533i;
        if (eVar7 != null) {
            eVar7.a(aVar);
        }
        i iVar = (i) this.f8537m;
        if (iVar != null) {
            iVar.a(aVar);
        }
        i iVar2 = (i) this.f8538n;
        if (iVar2 != null) {
            iVar2.a(aVar);
        }
    }

    public boolean c(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        if (colorFilter == com.oplus.anim.k.f7282a) {
            e eVar = (e) this.f8530f;
            if (eVar == null) {
                this.f8530f = new r(cVar, new PointF());
                return true;
            }
            eVar.k(cVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f7283b) {
            e eVar2 = (e) this.f8531g;
            if (eVar2 == null) {
                this.f8531g = new r(cVar, new PointF());
                return true;
            }
            eVar2.k(cVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.c) {
            e eVar3 = (e) this.f8531g;
            if (eVar3 instanceof o) {
                o oVar = (o) eVar3;
                com.oplus.drs.core.rt.c cVar2 = oVar.f8522m;
                oVar.f8522m = cVar;
                return true;
            }
        }
        if (colorFilter == com.oplus.anim.k.d) {
            e eVar4 = (e) this.f8531g;
            if (eVar4 instanceof o) {
                o oVar2 = (o) eVar4;
                com.oplus.drs.core.rt.c cVar3 = oVar2.f8523n;
                oVar2.f8523n = cVar;
                return true;
            }
        }
        if (colorFilter == com.oplus.anim.k.f7289j) {
            e eVar5 = (e) this.f8532h;
            if (eVar5 == null) {
                this.f8532h = new r(cVar, new m8.c());
                return true;
            }
            eVar5.k(cVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f7290k) {
            e eVar6 = (e) this.f8533i;
            if (eVar6 == null) {
                this.f8533i = new r(cVar, Float.valueOf(0.0f));
                return true;
            }
            eVar6.k(cVar);
            return true;
        }
        if (colorFilter == 3) {
            e eVar7 = (e) this.f8534j;
            if (eVar7 == null) {
                this.f8534j = new r(cVar, 100);
                return true;
            }
            eVar7.k(cVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.x) {
            e eVar8 = (e) this.f8535k;
            if (eVar8 == null) {
                this.f8535k = new r(cVar, Float.valueOf(100.0f));
                return true;
            }
            eVar8.k(cVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f7303y) {
            e eVar9 = (e) this.f8536l;
            if (eVar9 == null) {
                this.f8536l = new r(cVar, Float.valueOf(100.0f));
                return true;
            }
            eVar9.k(cVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f7291l) {
            if (((i) this.f8537m) == null) {
                this.f8537m = new i(Collections.singletonList(new m8.b(Float.valueOf(0.0f))));
            }
            ((i) this.f8537m).k(cVar);
            return true;
        }
        if (colorFilter != com.oplus.anim.k.f7292m) {
            return false;
        }
        if (((i) this.f8538n) == null) {
            this.f8538n = new i(Collections.singletonList(new m8.b(Float.valueOf(0.0f))));
        }
        ((i) this.f8538n).k(cVar);
        return true;
    }

    public u d() {
        String str;
        Long l4;
        ImmutableList immutableList;
        Instant instant;
        String str2;
        ApplicationReport$ApplicationSource applicationReport$ApplicationSource;
        String str3 = (String) this.f8527a;
        if (str3 != null && (str = (String) this.c) != null && (l4 = (Long) this.f8529e) != null && (immutableList = (ImmutableList) this.f8531g) != null && (instant = (Instant) this.f8533i) != null && (str2 = (String) this.f8535k) != null && (applicationReport$ApplicationSource = (ApplicationReport$ApplicationSource) this.f8537m) != null) {
            return new u(str3, (h5.b) this.f8528b, str, (h5.b) this.d, l4, (h5.b) this.f8530f, immutableList, (h5.b) this.f8532h, instant, (h5.b) this.f8534j, str2, (h5.b) this.f8536l, applicationReport$ApplicationSource, (h5.b) this.f8538n);
        }
        StringBuilder sb2 = new StringBuilder();
        if (((String) this.f8527a) == null) {
            sb2.append(" packageName");
        }
        if (((String) this.c) == null) {
            sb2.append(" versionName");
        }
        if (((Long) this.f8529e) == null) {
            sb2.append(" longVersionCode");
        }
        if (((ImmutableList) this.f8531g) == null) {
            sb2.append(" signingKeyCertSha256Fingerprints");
        }
        if (((Instant) this.f8533i) == null) {
            sb2.append(" lastUpdateTime");
        }
        if (((String) this.f8535k) == null) {
            sb2.append(" installerPackageName");
        }
        if (((ApplicationReport$ApplicationSource) this.f8537m) == null) {
            sb2.append(" applicationSource");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public y e() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = (String) this.f8527a;
        if (str7 != null && (str = (String) this.c) != null && (str2 = (String) this.f8529e) != null && (str3 = (String) this.f8531g) != null && (str4 = (String) this.f8533i) != null && (str5 = (String) this.f8535k) != null && (str6 = (String) this.f8537m) != null) {
            return new y(str7, (h5.b) this.f8528b, str, (h5.b) this.d, str2, (h5.b) this.f8530f, str3, (h5.b) this.f8532h, str4, (h5.b) this.f8534j, str5, (h5.b) this.f8536l, str6, (h5.b) this.f8538n);
        }
        StringBuilder sb2 = new StringBuilder();
        if (((String) this.f8527a) == null) {
            sb2.append(" brand");
        }
        if (((String) this.c) == null) {
            sb2.append(" hardware");
        }
        if (((String) this.f8529e) == null) {
            sb2.append(" manufacturer");
        }
        if (((String) this.f8531g) == null) {
            sb2.append(" model");
        }
        if (((String) this.f8533i) == null) {
            sb2.append(" device");
        }
        if (((String) this.f8535k) == null) {
            sb2.append(" product");
        }
        if (((String) this.f8537m) == null) {
            sb2.append(" enterpriseSpecificId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public void f() {
        for (int i9 = 0; i9 < 9; i9++) {
            ((float[]) this.f8529e)[i9] = 0.0f;
        }
    }

    public Matrix g() {
        PointF pointF;
        PointF pointF2;
        Matrix matrix = (Matrix) this.f8527a;
        matrix.reset();
        e eVar = (e) this.f8531g;
        if (eVar != null && (pointF2 = (PointF) eVar.f()) != null) {
            float f3 = pointF2.x;
            if (f3 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f3, pointF2.y);
            }
        }
        e eVar2 = (e) this.f8533i;
        if (eVar2 != null) {
            float fFloatValue = eVar2 instanceof r ? ((Float) eVar2.f()).floatValue() : ((i) eVar2).l();
            if (fFloatValue != 0.0f) {
                matrix.preRotate(fFloatValue);
            }
        }
        i iVar = (i) this.f8537m;
        if (iVar != null) {
            i iVar2 = (i) this.f8538n;
            float fCos = iVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-iVar2.l()) + 90.0f));
            i iVar3 = (i) this.f8538n;
            float fSin = iVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-iVar3.l()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(iVar.l()));
            f();
            float[] fArr = (float[]) this.f8529e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f10 = -fSin;
            fArr[3] = f10;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = (Matrix) this.f8528b;
            matrix2.setValues(fArr);
            f();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = (Matrix) this.c;
            matrix3.setValues(fArr);
            f();
            fArr[0] = fCos;
            fArr[1] = f10;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = (Matrix) this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        e eVar3 = (e) this.f8532h;
        if (eVar3 != null) {
            m8.c cVar = (m8.c) eVar3.f();
            float f11 = cVar.f11558a;
            if (f11 != 1.0f || cVar.f11559b != 1.0f) {
                matrix.preScale(f11, cVar.f11559b);
            }
        }
        e eVar4 = (e) this.f8530f;
        if (eVar4 != null && (pointF = (PointF) eVar4.f()) != null) {
            float f12 = pointF.x;
            if (f12 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f12, -pointF.y);
            }
        }
        return matrix;
    }

    public Matrix h(float f3) {
        e eVar = (e) this.f8531g;
        PointF pointF = eVar == null ? null : (PointF) eVar.f();
        e eVar2 = (e) this.f8532h;
        m8.c cVar = eVar2 == null ? null : (m8.c) eVar2.f();
        Matrix matrix = (Matrix) this.f8527a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f3, pointF.y * f3);
        }
        if (cVar != null) {
            double d = f3;
            matrix.preScale((float) Math.pow(cVar.f11558a, d), (float) Math.pow(cVar.f11559b, d));
        }
        e eVar3 = (e) this.f8533i;
        if (eVar3 != null) {
            float fFloatValue = ((Float) eVar3.f()).floatValue();
            e eVar4 = (e) this.f8530f;
            PointF pointF2 = eVar4 != null ? (PointF) eVar4.f() : null;
            matrix.preRotate(fFloatValue * f3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return matrix;
    }

    public void i(h5.b bVar) {
        this.f8538n = bVar;
    }

    public void j(String str) {
        if (str == null) {
            throw new NullPointerException("Null brand");
        }
        this.f8527a = str;
    }

    public void k(h5.b bVar) {
        this.f8528b = bVar;
    }

    public void l(String str) {
        if (str == null) {
            throw new NullPointerException("Null device");
        }
        this.f8533i = str;
    }

    public void m(h5.b bVar) {
        this.f8534j = bVar;
    }

    public void n(String str) {
        if (str == null) {
            throw new NullPointerException("Null hardware");
        }
        this.c = str;
    }

    public void o(h5.b bVar) {
        this.d = bVar;
    }

    public void p(String str) {
        if (str == null) {
            throw new NullPointerException("Null installerPackageName");
        }
        this.f8535k = str;
    }

    public void q(h5.b bVar) {
        this.f8536l = bVar;
    }

    public void r(h5.b bVar) {
        this.f8534j = bVar;
    }

    public void s(Long l4) {
        this.f8529e = l4;
    }

    public void t(h5.b bVar) {
        this.f8530f = bVar;
    }

    public void u(String str) {
        if (str == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f8529e = str;
    }

    public void v(h5.b bVar) {
        this.f8530f = bVar;
    }

    public void w(String str) {
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f8531g = str;
    }

    public void x(h5.b bVar) {
        this.f8532h = bVar;
    }

    public void y(String str) {
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f8527a = str;
    }

    public void z(h5.b bVar) {
        this.f8528b = bVar;
    }
}
