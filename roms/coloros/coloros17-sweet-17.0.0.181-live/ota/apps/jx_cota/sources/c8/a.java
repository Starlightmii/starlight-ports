package c8;

import a8.r;
import a8.y;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.appcompat.app.m;
import androidx.fragment.app.FragmentActivity;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.cota.R;
import com.oplus.cota.main.service.CotaService;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import java.util.LinkedHashSet;
import ka.i;
import p4.d;
import p4.e;
import r8.g0;
import r8.i0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f2717a;

    public a(c cVar) {
        this.f2717a = cVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i7 = 1;
        Object obj = i0.f8561b;
        i0 i0VarK = r8.a.K();
        c cVar = this.f2717a;
        r rVar = cVar.f2731m;
        i0VarK.getClass();
        i.e(rVar, "observer");
        LinkedHashSet linkedHashSet = i0VarK.f8562a;
        if (linkedHashSet.contains(rVar)) {
            g0.a("ResumeDownManager", "subscribe: already subscribe");
        } else {
            linkedHashSet.add(rVar);
        }
        m mVar = cVar.j;
        if (mVar != null && mVar.isShowing()) {
            cVar.j.dismiss();
        }
        FragmentActivity fragmentActivity = cVar.f2733o;
        String string = cVar.getString(R.string.loading);
        j2.c cVar2 = new j2.c();
        cVar2.f6443a = 0;
        fragmentActivity.getResources().getDimensionPixelSize(R$dimen.coui_spinner_loading_height);
        if (((e) cVar2.f6445c) == null) {
            if (cVar2.f6443a == 0) {
                cVar2.f6443a = R$style.COUIAlertDialog_Rotating;
            }
            e eVar = new e(new ContextThemeWrapper(fragmentActivity, cVar2.f6443a));
            eVar.f8145m = false;
            eVar.f8146n = false;
            eVar.f8147o = false;
            eVar.f8148p = false;
            eVar.f8149q = false;
            eVar.f8150r = false;
            eVar.f8151s = 0;
            eVar.f8152t = false;
            eVar.f8153u = true;
            eVar.f8154v = false;
            eVar.f8155w = true;
            eVar.f8157y = false;
            eVar.A = -1;
            eVar.D = true;
            eVar.F = new d(eVar);
            eVar.c();
            eVar.d(fragmentActivity);
            eVar.d = (AccessibilityManager) fragmentActivity.getSystemService("accessibility");
            cVar2.f6445c = eVar;
            eVar.e(false);
            m mVarCreate = ((e) cVar2.f6445c).create();
            cVar2.d = mVarCreate;
            mVarCreate.setOnShowListener(new p4.m(cVar2));
            ((m) cVar2.d).setOnDismissListener(new y(i7, cVar2));
        }
        m mVar2 = (m) cVar2.d;
        mVar2.show();
        ((e) cVar2.f6445c).s();
        View decorView = mVar2.getWindow().getDecorView();
        cVar2.f6446e = (EffectiveAnimationView) decorView.findViewById(R$id.progress);
        TextView textView = (TextView) decorView.findViewById(R$id.progress_tips);
        cVar2.f6444b = textView;
        if (string != null) {
            textView.setText(string);
            q5.a.b((TextView) cVar2.f6444b, 4);
        }
        cVar.j = mVar2;
        mVar2.setCancelable(false);
        Intent intent = new Intent(cVar.f2733o, (Class<?>) CotaService.class);
        intent.setAction("oplus.intent.action.COTA_FROM_NETWORKING_TIPS");
        cVar.f2733o.startService(intent);
        return true;
    }
}
