package androidx.preference;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final class n implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Preference f1946a;

    public n(Preference preference) {
        this.f1946a = preference;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Preference preference = this.f1946a;
        CharSequence charSequenceL = preference.l();
        if (!preference.I || TextUtils.isEmpty(charSequenceL)) {
            return;
        }
        contextMenu.setHeaderTitle(charSequenceL);
        contextMenu.add(0, 0, 0, R$string.copy).setOnMenuItemClickListener(this);
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Preference preference = this.f1946a;
        ClipboardManager clipboardManager = (ClipboardManager) preference.f1886a.getSystemService("clipboard");
        CharSequence charSequenceL = preference.l();
        clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceL));
        Context context = preference.f1886a;
        Toast.makeText(context, context.getString(R$string.preference_copied, charSequenceL), 0).show();
        return true;
    }
}
