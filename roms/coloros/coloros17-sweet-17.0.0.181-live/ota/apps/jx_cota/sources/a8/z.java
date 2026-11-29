package a8;

import android.provider.Settings;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.cota.main.activity.GuideActivity;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class z implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f184b;

    public /* synthetic */ z(int i7, Object obj) {
        this.f183a = i7;
        this.f184b = obj;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, r8.a0] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, r8.a0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f183a) {
            case 0:
                GuideActivity guideActivity = (GuideActivity) this.f184b;
                if (!guideActivity.W) {
                    boolean zIsChecked = guideActivity.V.isChecked();
                    g0.a("GuideActivity", "changeMobileDataStatus:switchState=" + zIsChecked);
                    f0.c cVar = guideActivity.f5256a0;
                    Settings.Global.putInt(((FragmentActivity) cVar.f5639c).getContentResolver(), "mobile_data", zIsChecked ? 1 : 0);
                    ?? r5 = cVar.f5638b;
                    if (r5 != 0) {
                        r5.a(zIsChecked);
                    }
                }
                break;
            case 1:
                c8.c cVar2 = (c8.c) this.f184b;
                if (!cVar2.d) {
                    boolean zIsChecked2 = cVar2.f2723c.isChecked();
                    g0.a("NetWorkingTipsPanelFragment", "changeMobileDataStatus:switchState=" + zIsChecked2);
                    f0.c cVar3 = cVar2.f2728i;
                    Settings.Global.putInt(((FragmentActivity) cVar3.f5639c).getContentResolver(), "mobile_data", zIsChecked2 ? 1 : 0);
                    ?? r10 = cVar3.f5638b;
                    if (r10 != 0) {
                        r10.a(zIsChecked2);
                    }
                    cVar2.d = true;
                    cVar2.f2723c.setChecked(zIsChecked2);
                    cVar2.d = false;
                }
                break;
            default:
                COUIInputView cOUIInputView = (COUIInputView) this.f184b;
                if (!z10) {
                    int i7 = cOUIInputView.f3282e;
                    if (i7 == 1 || i7 == 2) {
                        cOUIInputView.f3283f.setInputType(18);
                    } else {
                        cOUIInputView.f3283f.setInputType(129);
                    }
                } else {
                    int i10 = cOUIInputView.f3282e;
                    if (i10 == 1 || i10 == 2) {
                        cOUIInputView.f3283f.setInputType(2);
                    } else {
                        cOUIInputView.f3283f.setInputType(145);
                    }
                }
                break;
        }
    }
}
