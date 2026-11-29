package com.cos.sweetextras;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a patch;
        a targets;
        a targets2;
        switch (this.a) {
            case 0:
                n nVar = (n) this.c;
                SweetExtrasActivity sweetExtrasActivity = nVar.c;
                sweetExtrasActivity.mKbRevokeChip.setVisibility(0);
                TextView textView = sweetExtrasActivity.mKbRevokeChip;
                b bVar = (b) this.b;
                textView.setText(bVar.d);
                if (bVar.b) {
                    sweetExtrasActivity.mKbRevokeChip.setBackground(M3E.pillBg(sweetExtrasActivity, sweetExtrasActivity.mT.errorContainer, 0, 0, 0.0f));
                    sweetExtrasActivity.mKbRevokeChip.setTextColor(sweetExtrasActivity.mT.onErrorContainer);
                } else {
                    if (bVar.a) {
                        c cVar = nVar.b;
                        if (!cVar.g && cVar.h) {
                            sweetExtrasActivity.mKbRevokeChip.setBackground(M3E.pillBg(sweetExtrasActivity, sweetExtrasActivity.mT.okContainer, 0, 0, 0.0f));
                            sweetExtrasActivity.mKbRevokeChip.setTextColor(sweetExtrasActivity.mT.onOkContainer);
                        }
                    }
                    sweetExtrasActivity.mKbRevokeChip.setBackground(M3E.pillBg(sweetExtrasActivity, sweetExtrasActivity.mT.tertiaryContainer, 0, 0, 0.0f));
                    sweetExtrasActivity.mKbRevokeChip.setTextColor(sweetExtrasActivity.mT.onTertiaryContainer);
                }
                break;
            case M3E.ICON_BACK /* 1 */:
                q qVar = (q) this.c;
                SweetExtrasActivity sweetExtrasActivity2 = qVar.e;
                try {
                    String strHttpGet = KeyboxValidator.httpGet((String) this.b, 12000);
                    if (qVar.d) {
                        sweetExtrasActivity2.validateAndInstallKeybox(strHttpGet);
                    } else {
                        sweetExtrasActivity2.validateAndInstallPif(strHttpGet);
                    }
                } catch (Throwable th) {
                    sweetExtrasActivity2.toast("Fetch failed: " + th.getMessage());
                    return;
                }
                break;
            case M3E.ICON_SHIELD /* 2 */:
                ((j) ((p) ((DialogInterfaceOnClickListenerC0000r) this.c).c).c).b.validateAndInstallPif((String) this.b);
                break;
            case M3E.ICON_CLOUD /* 3 */:
                SweetExtrasActivity sweetExtrasActivity3 = ((j) this.c).b;
                EditText editText = new EditText(sweetExtrasActivity3);
                editText.setText((String) this.b);
                editText.setTypeface(Typeface.MONOSPACE);
                editText.setTextSize(12.0f);
                editText.setMinLines(10);
                editText.setPadding(sweetExtrasActivity3.dp(14.0f), sweetExtrasActivity3.dp(12.0f), sweetExtrasActivity3.dp(14.0f), sweetExtrasActivity3.dp(12.0f));
                new AlertDialog.Builder(sweetExtrasActivity3).setTitle("Edit pif.json").setView(editText).setPositiveButton("Save", new DialogInterfaceOnClickListenerC0000r(this, editText, 0)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                break;
            case M3E.ICON_RESET /* 4 */:
                p pVar = (p) ((DialogInterfaceOnClickListenerC0000r) this.c).c;
                String str = (String) this.b;
                if (str.isEmpty()) {
                    patch = ExtrasClient.clearPatch();
                } else {
                    patch = ExtrasClient.setPatch(str.concat("\n"));
                }
                ((j) pVar.c).b.toast(patch.a() ? "Patch level saved" : "Error: ".concat(patch.b));
                ((j) pVar.c).b.refreshAllAsync();
                break;
            case M3E.ICON_ID /* 5 */:
                SweetExtrasActivity sweetExtrasActivity4 = ((j) this.c).b;
                EditText editText2 = new EditText(sweetExtrasActivity4);
                editText2.setHint("all=2026-11-05 (or 'today', system=/vendor=/boot=)");
                editText2.setText((String) this.b);
                editText2.setTypeface(Typeface.MONOSPACE);
                editText2.setTextSize(12.5f);
                editText2.setMinLines(4);
                editText2.setPadding(sweetExtrasActivity4.dp(14.0f), sweetExtrasActivity4.dp(12.0f), sweetExtrasActivity4.dp(14.0f), sweetExtrasActivity4.dp(12.0f));
                new AlertDialog.Builder(sweetExtrasActivity4).setTitle("Attestation Security Patch (patch.txt)").setMessage("Override OS / Vendor / Boot attestation patch dates. Leave empty to follow active PIF SECURITY_PATCH.").setView(editText2).setPositiveButton("Save", new DialogInterfaceOnClickListenerC0000r(this, editText2, 1)).setNeutralButton("Use Today", new o(this, 1)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                break;
            case M3E.ICON_PATCH /* 6 */:
                u uVar = (u) ((o) this.c).b;
                String str2 = (String) this.b;
                if (str2.isEmpty()) {
                    targets = ExtrasClient.clearTargets();
                } else {
                    targets = ExtrasClient.setTargets(str2);
                }
                uVar.d.b.toast(targets.a() ? "Saved target rules" : "Error: ".concat(targets.b));
                uVar.d.b.refreshAllAsync();
                break;
            case M3E.ICON_APPS /* 7 */:
                p pVar2 = (p) ((DialogInterfaceOnClickListenerC0000r) this.c).c;
                String str3 = (String) this.b;
                if (str3.isEmpty()) {
                    targets2 = ExtrasClient.clearTargets();
                } else {
                    targets2 = ExtrasClient.setTargets(str3.concat("\n"));
                }
                ((j) pVar2.c).b.toast(targets2.a() ? "Saved targets.txt" : "Error: ".concat(targets2.b));
                ((j) pVar2.c).b.refreshAllAsync();
                break;
            case M3E.ICON_REFRESH /* 8 */:
                SweetExtrasActivity sweetExtrasActivity5 = ((j) this.c).b;
                EditText editText3 = new EditText(sweetExtrasActivity5);
                editText3.setHint("com.example.app (Auto)\ncom.example.leaf? (Leaf Hack)\ncom.example.skip- (Skip)");
                editText3.setText((String) this.b);
                editText3.setTypeface(Typeface.MONOSPACE);
                editText3.setTextSize(12.0f);
                editText3.setMinLines(8);
                editText3.setPadding(sweetExtrasActivity5.dp(14.0f), sweetExtrasActivity5.dp(12.0f), sweetExtrasActivity5.dp(14.0f), sweetExtrasActivity5.dp(12.0f));
                new AlertDialog.Builder(sweetExtrasActivity5).setTitle("Edit targets.txt").setView(editText3).setPositiveButton("Save", new DialogInterfaceOnClickListenerC0000r(this, editText3, 2)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                break;
            default:
                w wVar = (w) this.c;
                int i = wVar.a;
                SweetExtrasActivity sweetExtrasActivity6 = wVar.b;
                a aVar = (a) this.b;
                boolean zA = aVar.a();
                String str4 = aVar.b;
                if (!zA) {
                    sweetExtrasActivity6.toast("Failed to apply blur level: ".concat(str4));
                } else {
                    sweetExtrasActivity6.refreshAllAsync();
                    if ("REBOOT_REQUIRED".equals(str4)) {
                        new AlertDialog.Builder(sweetExtrasActivity6).setTitle("Reboot Required").setMessage("Level " + i + " saved and runtime blur updated.\n\nReboot now to activate SurfaceFlinger & platform blur tiers?").setPositiveButton("Reboot Now", new o(this, 3)).setNegativeButton("Later", (DialogInterface.OnClickListener) null).show();
                    } else {
                        sweetExtrasActivity6.toast("Applied " + SweetExtrasActivity.BLUR_TITLES[i]);
                    }
                }
                break;
        }
    }
}
