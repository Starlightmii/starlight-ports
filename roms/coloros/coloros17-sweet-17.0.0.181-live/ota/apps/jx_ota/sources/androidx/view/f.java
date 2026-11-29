package androidx.view;

import android.content.Intent;
import android.content.IntentSender;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.l0;
import androidx.view.result.d;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.oplus.ota.service.OTAService;
import com.support.appcompat.R$styleable;
import hd.b;
import java.lang.ref.WeakReference;
import n8.l;
import w9.a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f336b;
    public final Object c;
    public final Object d;

    public /* synthetic */ f(Object obj, int i9, Object obj2, int i10) {
        this.f335a = i10;
        this.c = obj;
        this.f336b = i9;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f335a) {
            case 0:
                Object obj = ((a) this.d).f13533a;
                g gVar = (g) this.c;
                String str = (String) gVar.f362b.get(Integer.valueOf(this.f336b));
                if (str != null) {
                    d dVar = (d) gVar.f364f.get(str);
                    if (dVar == null) {
                        gVar.f366h.remove(str);
                        gVar.f365g.put(str, obj);
                    } else {
                        androidx.view.result.a aVar = dVar.f357a;
                        if (gVar.f363e.remove(str)) {
                            aVar.onActivityResult(obj);
                        }
                    }
                    break;
                }
                break;
            case 1:
                ((g) this.c).a(this.f336b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.d));
                break;
            case 2:
                ((TextView) this.d).setTypeface((Typeface) this.c, this.f336b);
                break;
            case 3:
                COUICheckBox cOUICheckBox = (COUICheckBox) ((WeakReference) this.d).get();
                if (cOUICheckBox != null && cOUICheckBox.f3413i.compareAndSet(false, true)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z10 = COUICheckBox.f3406u;
                    if (z10) {
                        Log.d("COUICheckBox", "runnable run, current thread = " + Thread.currentThread() + " start time = " + jCurrentTimeMillis);
                    }
                    TypedArray typedArrayObtainStyledAttributes = cOUICheckBox.getContext().obtainStyledAttributes((AttributeSet) this.c, R$styleable.COUICheckBox, this.f336b, 0);
                    Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUICheckBox_couiButton);
                    if (drawable != null) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            COUICheckBox.a(cOUICheckBox, drawable);
                        } else {
                            cOUICheckBox.postOnAnimation(new l0(8, cOUICheckBox, drawable));
                        }
                    }
                    if (z10) {
                        Log.d("COUICheckBox", "end time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                    typedArrayObtainStyledAttributes.recycle();
                }
                break;
            case 4:
                ((OTAService) this.c).x.h();
                ed.a.u(((OTAService) this.c).f8096i);
                ((OTAService) this.c).f8106z = System.currentTimeMillis();
                int i9 = this.f336b;
                if (i9 == -200) {
                    OTAService oTAService = (OTAService) this.c;
                    oTAService.x.m((String) this.d, oTAService.J, new String[0]);
                } else if (i9 == -149) {
                    String str2 = "grant_ota_local_update=" + ((String) ic.f.f9938f.l("", "local_update_grant_header"));
                    String strP = e.p(new StringBuilder("timestamp_server_url="), b.f9625a, "/ts");
                    OTAService oTAService2 = (OTAService) this.c;
                    oTAService2.x.m((String) this.d, oTAService2.J, str2, strP);
                } else {
                    l.d("OTAService", "skip apply payload for grant type:" + this.f336b);
                }
                break;
            default:
                int i10 = BottomSheetBehavior.f5358b0;
                ((BottomSheetBehavior) this.c).l((View) this.d, this.f336b, false);
                break;
        }
    }

    public f(COUICheckBox cOUICheckBox, AttributeSet attributeSet, int i9) {
        this.f335a = 3;
        this.d = new WeakReference(cOUICheckBox);
        this.c = attributeSet;
        this.f336b = i9;
    }

    public f(TextView textView, Typeface typeface, int i9) {
        this.f335a = 2;
        this.d = textView;
        this.c = typeface;
        this.f336b = i9;
    }

    public f(BottomSheetBehavior bottomSheetBehavior, View view, int i9) {
        this.f335a = 5;
        this.c = bottomSheetBehavior;
        this.d = view;
        this.f336b = i9;
    }
}
