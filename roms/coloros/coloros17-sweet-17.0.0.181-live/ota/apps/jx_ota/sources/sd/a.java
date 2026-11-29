package sd;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.f;
import c7.l;
import com.heytap.msp.okipc.Constants;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import n.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.google.android.datatransport.runtime.dagger.internal.b {
    public static volatile a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f13067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13068b;
    public Object c;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3) {
        this.f13067a = obj;
        this.f13068b = obj2;
        this.c = obj3;
    }

    public List a(byte[] bArr) {
        List list = (List) ((ConcurrentHashMap) this.f13067a).get(new l(bArr));
        return list != null ? list : Collections.emptyList();
    }

    public boolean b(f fVar, n.f fVar2, boolean z10) {
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar2.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        androidx.constraintlayout.solver.widgets.analyzer.b bVar = (androidx.constraintlayout.solver.widgets.analyzer.b) this.f13068b;
        bVar.f1140a = constraintWidget$DimensionBehaviour;
        bVar.f1141b = constraintWidget$DimensionBehaviourArr[1];
        bVar.c = fVar2.m();
        bVar.d = fVar2.j();
        bVar.f1146i = false;
        bVar.f1147j = z10;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = bVar.f1140a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z11 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3;
        boolean z12 = bVar.f1141b == constraintWidget$DimensionBehaviour3;
        boolean z13 = z11 && fVar2.N > 0.0f;
        boolean z14 = z12 && fVar2.N > 0.0f;
        int[] iArr = fVar2.f11706l;
        if (z13 && iArr[0] == 4) {
            bVar.f1140a = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (z14 && iArr[1] == 4) {
            bVar.f1141b = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        fVar.a(fVar2, bVar);
        fVar2.z(bVar.f1142e);
        fVar2.w(bVar.f1143f);
        fVar2.f11717w = bVar.f1145h;
        int i9 = bVar.f1144g;
        fVar2.R = i9;
        fVar2.f11717w = i9 > 0;
        bVar.f1147j = false;
        return bVar.f1146i;
    }

    public void c(g gVar, int i9, int i10) {
        int i11 = gVar.S;
        int i12 = gVar.T;
        gVar.S = 0;
        gVar.T = 0;
        gVar.z(i9);
        gVar.w(i10);
        if (i11 < 0) {
            gVar.S = 0;
        } else {
            gVar.S = i11;
        }
        if (i12 < 0) {
            gVar.T = 0;
        } else {
            gVar.T = i12;
        }
        ((g) this.c).F();
    }

    public String d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.ID, (String) this.f13067a);
            jSONObject.put("ts", (String) this.f13068b);
            jSONObject.put(Constants.URI, (String) this.c);
        } catch (Exception e3) {
            s4.a.k("SignVerifyUtils", "toJson exception:" + e3.getMessage());
        }
        return jSONObject.toString();
    }

    @Override // lf.a
    public Object get() {
        return new u3.c((Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.f13067a).f4939a, (v3.c) ((lf.a) this.f13068b).get(), (u3.a) ((k9.a) this.c).get());
    }

    public a() {
        this.c = Executors.newFixedThreadPool(5);
        new ArrayDeque();
        if (((Handler) this.f13067a) == null) {
            this.f13067a = new Handler(Looper.getMainLooper());
        }
        if (((HandlerThread) this.f13068b) == null) {
            HandlerThread handlerThread = new HandlerThread("FamilyGuard_Thread_Manager");
            this.f13068b = handlerThread;
            handlerThread.start();
            if (((HandlerThread) this.f13068b).getLooper() != null) {
                new Handler(((HandlerThread) this.f13068b).getLooper());
            }
        }
    }
}
