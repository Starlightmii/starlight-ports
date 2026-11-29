package l8;

import android.content.Intent;
import android.os.Bundle;
import android.os.OplusUsageManager;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.cota.R;
import com.oplus.cota.querysn.QuerySnActivity;
import ka.i;
import r8.g0;
import r8.n0;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends COUIBottomSheetDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f7053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f7054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final COUIButton f7055c;
    public n0 d;

    public b(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, R.style.DefaultBottomSheetDialog, Float.MIN_VALUE, Float.MIN_VALUE);
        View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(R.layout.coui_component_full_page_function_privacy, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.txt_statement);
        this.f7054b = textView;
        COUIButton cOUIButton = (COUIButton) viewInflate.findViewById(R.id.btn_confirm);
        this.f7055c = cOUIButton;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_exit);
        this.f7053a = (TextView) viewInflate.findViewById(R.id.txt_title);
        setContentView(viewInflate);
        super.setCanceledOnTouchOutside(false);
        getBehavior().setDraggable(false);
        getDragableLinearLayout().getDragView().setVisibility(4);
        if (textView != null) {
            textView.setForceDarkAllowed(false);
            textView.setTextColor(j.d(textView.getContext(), R.attr.couiColorSecondNeutral));
            q5.a.b(textView, 2);
            textView.setMovementMethod(n5.c.f7239a);
        }
        if (textView2 != null) {
            q5.a.b(textView2, 4);
            final int i7 = 0;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: l8.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f7052b;

                {
                    this.f7052b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i7) {
                        case 0:
                            b bVar = this.f7052b;
                            i.e(bVar, "this$0");
                            n0 n0Var = bVar.d;
                            if (n0Var != null) {
                                g0.a("QuerySerialNumber", "exit: refuse to use component check service");
                                Bundle bundle = new Bundle();
                                bundle.putInt("result", -6);
                                OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle);
                                QuerySnActivity querySnActivity = (QuerySnActivity) n0Var.f8585a;
                                querySnActivity.finishAndRemoveTask();
                                b bVar2 = querySnActivity.f5282a;
                                if (bVar2 != null) {
                                    bVar2.dismiss();
                                }
                            }
                            break;
                        default:
                            b bVar3 = this.f7052b;
                            i.e(bVar3, "this$0");
                            n0 n0Var2 = bVar3.d;
                            if (n0Var2 != null) {
                                g0.a("QuerySerialNumber", "agree and continue to use component check service");
                                boolean z10 = ra.i.f8717f;
                                QuerySnActivity querySnActivity2 = (QuerySnActivity) n0Var2.f8585a;
                                if (z10) {
                                    ra.i.f8717f = false;
                                    Intent intent = new Intent();
                                    intent.setClassName(querySnActivity2.getPackageName(), "com.oplus.cota.querysn.QuerySnService");
                                    intent.setAction("oplus.intent.action.QUERY_SN_SERVICE");
                                    intent.putExtra("pcba", querySnActivity2.f5283b);
                                    intent.putExtra("token", querySnActivity2.f5284c);
                                    querySnActivity2.startService(intent);
                                }
                                querySnActivity2.finishAndRemoveTask();
                                b bVar4 = querySnActivity2.f5282a;
                                if (bVar4 != null) {
                                    bVar4.dismiss();
                                }
                            }
                            break;
                    }
                }
            });
            j.n(textView2);
        }
        if (cOUIButton != null) {
            cOUIButton.getLayoutParams().width = cOUIButton.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_component_statement_button_width);
            final int i10 = 1;
            cOUIButton.setOnClickListener(new View.OnClickListener(this) { // from class: l8.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f7052b;

                {
                    this.f7052b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            b bVar = this.f7052b;
                            i.e(bVar, "this$0");
                            n0 n0Var = bVar.d;
                            if (n0Var != null) {
                                g0.a("QuerySerialNumber", "exit: refuse to use component check service");
                                Bundle bundle = new Bundle();
                                bundle.putInt("result", -6);
                                OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle);
                                QuerySnActivity querySnActivity = (QuerySnActivity) n0Var.f8585a;
                                querySnActivity.finishAndRemoveTask();
                                b bVar2 = querySnActivity.f5282a;
                                if (bVar2 != null) {
                                    bVar2.dismiss();
                                }
                            }
                            break;
                        default:
                            b bVar3 = this.f7052b;
                            i.e(bVar3, "this$0");
                            n0 n0Var2 = bVar3.d;
                            if (n0Var2 != null) {
                                g0.a("QuerySerialNumber", "agree and continue to use component check service");
                                boolean z10 = ra.i.f8717f;
                                QuerySnActivity querySnActivity2 = (QuerySnActivity) n0Var2.f8585a;
                                if (z10) {
                                    ra.i.f8717f = false;
                                    Intent intent = new Intent();
                                    intent.setClassName(querySnActivity2.getPackageName(), "com.oplus.cota.querysn.QuerySnService");
                                    intent.setAction("oplus.intent.action.QUERY_SN_SERVICE");
                                    intent.putExtra("pcba", querySnActivity2.f5283b);
                                    intent.putExtra("token", querySnActivity2.f5284c);
                                    querySnActivity2.startService(intent);
                                }
                                querySnActivity2.finishAndRemoveTask();
                                b bVar4 = querySnActivity2.f5282a;
                                if (bVar4 != null) {
                                    bVar4.dismiss();
                                }
                            }
                            break;
                    }
                }
            });
        }
    }
}
