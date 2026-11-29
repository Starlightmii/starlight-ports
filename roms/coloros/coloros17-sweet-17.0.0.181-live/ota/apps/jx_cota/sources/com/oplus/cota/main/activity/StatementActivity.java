package com.oplus.cota.main.activity;

import a8.b0;
import android.os.Bundle;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.cota.R;
import com.oplus.wrapper.os.SystemProperties;
import r8.a;

/* JADX INFO: loaded from: classes.dex */
public class StatementActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f5263z = {R.string.company_apps_statement_desc_new_1, R.string.company_apps_statement_desc_new_3, R.string.company_apps_statement_desc_new_4, R.string.company_apps_statement_desc_new_5, R.string.company_apps_statement_desc_new_6, R.string.company_apps_statement_desc_new_7, R.string.company_apps_statement_desc_new_8, R.string.company_apps_statement_desc_new_9, R.string.company_apps_statement_desc_new_10, R.string.company_apps_statement_desc_new_11, R.string.company_apps_statement_desc_new_12, R.string.company_apps_statement_desc_new_13, R.string.company_apps_statement_desc_new_14, R.string.company_apps_statement_desc_new_15};

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (a.N0() || a.B0(this)) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        setContentView(R.layout.activity_statement);
        a.l0(getWindow());
        ((ImageView) findViewById(R.id.back)).setOnClickListener(new b0(1, this));
        COUITextView cOUITextView = (COUITextView) findViewById(R.id.tv_statement_title);
        COUITextView cOUITextView2 = (COUITextView) findViewById(R.id.tv_statement);
        if (SystemProperties.getInt("ro.product.first_api_level", 0) >= 37 || "OPPO".equalsIgnoreCase(SystemProperties.get("ro.oplus.version.display_entity", ""))) {
            cOUITextView.setText(R.string.company_apps_statement_title_new);
            StringBuilder sb = new StringBuilder();
            int[] iArr = f5263z;
            for (int i7 = 0; i7 < 14; i7++) {
                int i10 = iArr[i7];
                if (sb.length() > 0) {
                    sb.append("<br/>");
                }
                sb.append(getString(i10));
            }
            cOUITextView2.setText(Html.fromHtml(sb.toString(), 63));
        }
        cOUITextView2.setMovementMethod(ScrollingMovementMethod.getInstance());
    }
}
