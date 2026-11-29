package com.cos.sweetextras;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class SweetExtrasActivity extends Activity {
    private static final String KEY_REMOTE_KB_URL = "remote_keybox_url";
    private static final String KEY_REMOTE_PIF_URL = "remote_pif_url";
    private static final String PREFS_NAME = "cos_sweet_extras";
    private static final int REQ_IMPORT_KEYBOX = 101;
    private static final int REQ_IMPORT_PIF = 102;
    private static final String TAG = "CosSweetExtras";
    private TextView mBlurActiveChip;
    private TextView mDeviceChip;
    private TextView mExtraDimChip;
    private M3E.SwitchView mExtraDimPersistSwitch;
    private SeekBar mExtraDimSeek;
    private M3E.SwitchView mExtraDimSwitch;
    private TextView mKbBadge;
    private TextView mKbMeta;
    private TextView mKbRevokeChip;
    private c mLastKbSummary;
    private TextView mPatchSub;
    private TextView mPifBadge;
    private TextView mPifSub;
    private LinearLayout mRebootBanner;
    private boolean mSuppressExtraDim;
    private M3E.Tokens mT;
    private TextView mTargetsSub;
    private static final String[] BLUR_TITLES = {"Off · Performance", "Light · LightOS Blur", "Medium · Standard Blur", "High · Liquid Glass"};
    private static final String[] BLUR_TAGS = {"Default", "Live", "Reboot", "Reboot"};
    private static final String[] BLUR_DESCS = {"Zero blur overhead. Locked 120Hz fluidity, lowest RAM and battery draw.", "Lightweight SystemUI & material blur (1 window). SF cross-window blur off.", "Adds SurfaceFlinger cross-window blur & material stroke (2 windows).", "Full ColorOS 17 dynamic Liquid Glass blur + flagship spring transitions."};
    private final LinearLayout[] mBlurRows = new LinearLayout[4];
    private final M3E.RadioView[] mBlurRadios = new M3E.RadioView[4];
    private final TextView[] mBlurTitleTvs = new TextView[4];
    private final TextView[] mBlurDescTvs = new TextView[4];
    private final TextView[] mBlurTagTvs = new TextView[4];
    private int mSavedBlurLevel = 0;
    private String mRamTier = "8g";

    public static /* bridge */ /* synthetic */ void q(SweetExtrasActivity sweetExtrasActivity, int i) {
        sweetExtrasActivity.openFilePicker(i, "*/*");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        this.mT = new M3E.Tokens(this);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(this.mT.surface);
            window.setNavigationBarColor(this.mT.surface);
        }
        setContentView(buildM3Root());
        refreshAllAsync();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        refreshExtraDimControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dp(float f) {
        return M3E.dp(this, f);
    }

    private View buildM3Root() {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setBackgroundColor(this.mT.surface);
        scrollView.setFillViewport(true);
        scrollView.setFitsSystemWindows(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(16.0f), dp(12.0f), dp(16.0f), dp(36.0f));
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, dp(4.0f), 0, dp(8.0f));
        FrameLayout frameLayout = new FrameLayout(this);
        M3E.Tokens tokens = this.mT;
        frameLayout.setBackground(M3E.pillBg(this, tokens.surfaceContainerHigh, tokens.ripple, 0, 0.0f));
        frameLayout.setClickable(true);
        frameLayout.setOnClickListener(new d(this, 3));
        M3E.IconView iconView = new M3E.IconView(this, 1, this.mT.onSurface);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(22.0f), dp(22.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(iconView, layoutParams);
        linearLayout2.addView(frameLayout, new LinearLayout.LayoutParams(dp(44.0f), dp(44.0f)));
        linearLayout2.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1.0f));
        M3E.Tokens tokens2 = this.mT;
        TextView textViewMakeChip = makeChip("SM6150 · ColorOS 17", tokens2.surfaceContainerHigh, tokens2.onSurfaceVariant);
        this.mDeviceChip = textViewMakeChip;
        linearLayout2.addView(textViewMakeChip);
        linearLayout.addView(linearLayout2);
        TextView textView = new TextView(this);
        textView.setText("Sweet Extras");
        textView.setTextSize(30.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setLetterSpacing(-0.02f);
        textView.setTextColor(this.mT.onSurface);
        textView.setPadding(dp(4.0f), dp(6.0f), dp(4.0f), dp(2.0f));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("Attestation keybox, Play Integrity, blur engine & display dimming");
        textView2.setTextSize(13.5f);
        textView2.setTextColor(this.mT.onSurfaceVariant);
        textView2.setPadding(dp(4.0f), 0, dp(4.0f), dp(16.0f));
        linearLayout.addView(textView2);
        addSectionHeader(linearLayout, "Attestation & Keybox");
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayout3.setBackground(M3E.roundedBg(this, this.mT.surfaceContainerHigh, 28.0f, 0, 0, 0.0f));
        linearLayout3.setPadding(dp(18.0f), dp(18.0f), dp(18.0f), dp(18.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, dp(3.0f));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        M3E.Tokens tokens3 = this.mT;
        linearLayout4.addView(makeIconBadge(2, tokens3.primaryContainer, tokens3.onPrimaryContainer));
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayout5.setPadding(dp(14.0f), 0, dp(8.0f), 0);
        TextView textView3 = new TextView(this);
        textView3.setText("Hardware Keybox");
        textView3.setTextSize(17.5f);
        textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView3.setTextColor(this.mT.onSurface);
        linearLayout5.addView(textView3);
        M3E.Tokens tokens4 = this.mT;
        this.mKbBadge = makeChip("Checking…", tokens4.secondaryContainer, tokens4.onSecondaryContainer);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(0, dp(4.0f), 0, 0);
        linearLayout5.addView(this.mKbBadge, layoutParams3);
        linearLayout4.addView(linearLayout5, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout3.addView(linearLayout4);
        TextView textView4 = new TextView(this);
        this.mKbMeta = textView4;
        textView4.setText("Reading active keybox metadata…");
        this.mKbMeta.setTextSize(13.0f);
        this.mKbMeta.setTextColor(this.mT.onSurfaceVariant);
        this.mKbMeta.setLineSpacing(dp(3.0f), 1.0f);
        this.mKbMeta.setPadding(dp(2.0f), dp(12.0f), dp(2.0f), dp(4.0f));
        linearLayout3.addView(this.mKbMeta);
        M3E.Tokens tokens5 = this.mT;
        TextView textViewMakeChip2 = makeChip("", tokens5.surfaceContainer, tokens5.onSurfaceVariant);
        this.mKbRevokeChip = textViewMakeChip2;
        textViewMakeChip2.setVisibility(8);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(0, dp(6.0f), 0, dp(2.0f));
        linearLayout3.addView(this.mKbRevokeChip, layoutParams4);
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(0, dp(14.0f), 0, 0);
        M3E.Tokens tokens6 = this.mT;
        TextView textViewMakeM3PillButton = makeM3PillButton("Import keybox.xml", tokens6.primary, tokens6.onPrimary, false);
        textViewMakeM3PillButton.setOnClickListener(new d(this, 4));
        M3E.Tokens tokens7 = this.mT;
        TextView textViewMakeM3PillButton2 = makeM3PillButton("Check Status", tokens7.secondaryContainer, tokens7.onSecondaryContainer, false);
        textViewMakeM3PillButton2.setOnClickListener(new d(this, 5));
        linearLayout6.addView(textViewMakeM3PillButton, weightedLp(0, 5));
        linearLayout6.addView(textViewMakeM3PillButton2, weightedLp(5, 0));
        linearLayout3.addView(linearLayout6, layoutParams5);
        linearLayout.addView(linearLayout3, layoutParams2);
        M3E.Tokens tokens8 = this.mT;
        int i = 16;
        linearLayout.addView(makeActionRow(0, 2, 3, tokens8.secondaryContainer, tokens8.onSecondaryContainer, "Fetch remote keybox", "Download keybox.xml from an HTTPS URL", null, new d(this, 6)));
        M3E.Tokens tokens9 = this.mT;
        linearLayout.addView(makeActionRow(1, 2, 4, tokens9.errorContainer, tokens9.onErrorContainer, "Reset to built-in keybox", "Remove custom override and restore ROM default", null, new d(this, 7)));
        addSectionHeader(linearLayout, "Play Integrity & Targets");
        M3E.Tokens tokens10 = this.mT;
        TextView textViewMakeChip3 = makeChip("ROM Default", tokens10.secondaryContainer, tokens10.onSecondaryContainer);
        this.mPifBadge = textViewMakeChip3;
        M3E.Tokens tokens11 = this.mT;
        View viewMakeActionRow = makeActionRow(0, 4, 5, tokens11.primaryContainer, tokens11.onPrimaryContainer, "Play Integrity profile (PIF)", "Loading profile…", textViewMakeChip3, new d(this, 8));
        this.mPifSub = (TextView) viewMakeActionRow.findViewWithTag("sub");
        linearLayout.addView(viewMakeActionRow);
        M3E.Tokens tokens12 = this.mT;
        View viewMakeActionRow2 = makeActionRow(1, 4, 6, tokens12.secondaryContainer, tokens12.onSecondaryContainer, "Attestation security patch", "Synced with active PIF SECURITY_PATCH", null, new d(this, 9));
        this.mPatchSub = (TextView) viewMakeActionRow2.findViewWithTag("sub");
        linearLayout.addView(viewMakeActionRow2);
        M3E.Tokens tokens13 = this.mT;
        View viewMakeActionRow3 = makeActionRow(2, 4, 7, tokens13.secondaryContainer, tokens13.onSecondaryContainer, "Target apps (targets.txt)", "GMS DroidGuard, Play Store & defaults", null, new d(this, 10));
        this.mTargetsSub = (TextView) viewMakeActionRow3.findViewWithTag("sub");
        linearLayout.addView(viewMakeActionRow3);
        M3E.Tokens tokens14 = this.mT;
        linearLayout.addView(makeActionRow(3, 4, 8, tokens14.okContainer, tokens14.onOkContainer, "Restart GMS & Play Store", "Apply keybox and PIF changes immediately", null, new d(this, 11)));
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(0);
        linearLayout7.setGravity(16);
        linearLayout7.setPadding(dp(6.0f), dp(22.0f), dp(4.0f), dp(10.0f));
        TextView textView5 = new TextView(this);
        textView5.setText("System-Wide Blur Levels");
        textView5.setTextSize(13.5f);
        textView5.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView5.setLetterSpacing(0.02f);
        textView5.setTextColor(this.mT.primary);
        linearLayout7.addView(textView5, new LinearLayout.LayoutParams(0, -2, 1.0f));
        M3E.Tokens tokens15 = this.mT;
        TextView textViewMakeChip4 = makeChip("SF Blur: OFF", tokens15.surfaceContainerHigh, tokens15.onSurfaceVariant);
        this.mBlurActiveChip = textViewMakeChip4;
        linearLayout7.addView(textViewMakeChip4);
        linearLayout.addView(linearLayout7);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(0);
        linearLayout8.setGravity(16);
        linearLayout8.setBackground(M3E.roundedBg(this, this.mT.tertiaryContainer, 22.0f, 0, 0, 0.0f));
        float f = 14.0f;
        linearLayout8.setPadding(dp(14.0f), dp(13.0f), dp(16.0f), dp(13.0f));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.setMargins(0, 0, 0, dp(10.0f));
        M3E.IconView iconView2 = new M3E.IconView(this, 9, this.mT.onTertiaryContainer);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(dp(22.0f), dp(22.0f));
        layoutParams7.setMargins(0, 0, dp(12.0f), 0);
        linearLayout8.addView(iconView2, layoutParams7);
        TextView textView6 = new TextView(this);
        textView6.setText("Raising blur increases Adreno 618 GPU load, RAM pressure, and battery draw. Higher tiers may reduce 120Hz fluidity or affect system stability.");
        textView6.setTextSize(12.3f);
        textView6.setTextColor(this.mT.onTertiaryContainer);
        textView6.setLineSpacing(dp(2.0f), 1.0f);
        linearLayout8.addView(textView6, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(linearLayout8, layoutParams6);
        LinearLayout linearLayout9 = new LinearLayout(this);
        this.mRebootBanner = linearLayout9;
        linearLayout9.setOrientation(0);
        this.mRebootBanner.setGravity(16);
        this.mRebootBanner.setBackground(M3E.roundedBg(this, this.mT.errorContainer, 22.0f, 0, 0, 0.0f));
        this.mRebootBanner.setPadding(dp(16.0f), dp(12.0f), dp(12.0f), dp(12.0f));
        this.mRebootBanner.setVisibility(8);
        TextView textView7 = new TextView(this);
        textView7.setText("Reboot required to activate boot-time SurfaceFlinger blur tier.");
        textView7.setTextSize(12.8f);
        textView7.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView7.setTextColor(this.mT.onErrorContainer);
        this.mRebootBanner.addView(textView7, new LinearLayout.LayoutParams(0, -2, 1.0f));
        M3E.Tokens tokens16 = this.mT;
        TextView textViewMakeM3PillButton3 = makeM3PillButton("Reboot", tokens16.error, tokens16.dark ? -9895931 : -1, true);
        textViewMakeM3PillButton3.setOnClickListener(new d(this, 0));
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.setMargins(dp(10.0f), 0, 0, 0);
        this.mRebootBanner.addView(textViewMakeM3PillButton3, layoutParams8);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.setMargins(0, 0, 0, dp(10.0f));
        linearLayout.addView(this.mRebootBanner, layoutParams9);
        int i2 = 0;
        while (i2 < 4) {
            LinearLayout linearLayout10 = new LinearLayout(this);
            linearLayout10.setOrientation(0);
            linearLayout10.setGravity(i);
            linearLayout10.setPadding(dp(16.0f), dp(15.0f), dp(16.0f), dp(15.0f));
            M3E.Tokens tokens17 = this.mT;
            linearLayout10.setBackground(M3E.segmentedBg(this, i2, 4, tokens17.surfaceContainer, tokens17.ripple));
            linearLayout10.setClickable(true);
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams10.setMargins(0, 0, 0, dp(i2 < 3 ? 3.0f : 0.0f));
            View radioView = new M3E.RadioView(this, this.mT);
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(dp(22.0f), dp(22.0f));
            layoutParams11.setMargins(0, 0, dp(f), 0);
            linearLayout10.addView(radioView, layoutParams11);
            LinearLayout linearLayout11 = new LinearLayout(this);
            linearLayout11.setOrientation(1);
            LinearLayout linearLayout12 = new LinearLayout(this);
            linearLayout12.setOrientation(0);
            linearLayout12.setGravity(i);
            TextView textView8 = new TextView(this);
            textView8.setText(BLUR_TITLES[i2]);
            textView8.setTextSize(15.0f);
            textView8.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView8.setTextColor(this.mT.onSurface);
            linearLayout12.addView(textView8, new LinearLayout.LayoutParams(0, -2, 1.0f));
            String str = BLUR_TAGS[i2];
            M3E.Tokens tokens18 = this.mT;
            TextView textViewMakeChip5 = makeChip(str, tokens18.surfaceContainerHigh, tokens18.onSurfaceVariant);
            linearLayout12.addView(textViewMakeChip5);
            linearLayout11.addView(linearLayout12);
            TextView textView9 = new TextView(this);
            textView9.setText(BLUR_DESCS[i2]);
            textView9.setTextSize(12.5f);
            textView9.setTextColor(this.mT.onSurfaceVariant);
            textView9.setLineSpacing(dp(2.0f), 1.0f);
            textView9.setPadding(0, dp(3.0f), 0, 0);
            linearLayout11.addView(textView9);
            linearLayout10.addView(linearLayout11, new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout10.setOnClickListener(new e(this, i2));
            this.mBlurRows[i2] = linearLayout10;
            this.mBlurRadios[i2] = radioView;
            this.mBlurTitleTvs[i2] = textView8;
            this.mBlurDescTvs[i2] = textView9;
            this.mBlurTagTvs[i2] = textViewMakeChip5;
            linearLayout.addView(linearLayout10, layoutParams10);
            i2++;
            i = 16;
            f = 14.0f;
        }
        addSectionHeader(linearLayout, "Night Brightness & Extra Dim");
        LinearLayout linearLayout13 = new LinearLayout(this);
        linearLayout13.setOrientation(0);
        linearLayout13.setGravity(16);
        M3E.Tokens tokens19 = this.mT;
        linearLayout13.setBackground(M3E.segmentedBg(this, 0, 3, tokens19.surfaceContainer, tokens19.ripple));
        linearLayout13.setPadding(dp(16.0f), dp(14.0f), dp(16.0f), dp(14.0f));
        linearLayout13.setClickable(true);
        M3E.Tokens tokens20 = this.mT;
        linearLayout13.addView(makeIconBadge(11, tokens20.primaryContainer, tokens20.onPrimaryContainer));
        LinearLayout linearLayout14 = new LinearLayout(this);
        linearLayout14.setOrientation(1);
        linearLayout14.setPadding(dp(14.0f), 0, dp(10.0f), 0);
        TextView textView10 = new TextView(this);
        textView10.setText("Extra Dim");
        textView10.setTextSize(15.5f);
        textView10.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView10.setTextColor(this.mT.onSurface);
        linearLayout14.addView(textView10);
        TextView textView11 = new TextView(this);
        textView11.setText("Dim below 2-nit AMOLED minimum via HWC");
        textView11.setTextSize(12.5f);
        textView11.setTextColor(this.mT.onSurfaceVariant);
        linearLayout14.addView(textView11);
        linearLayout13.addView(linearLayout14, new LinearLayout.LayoutParams(0, -2, 1.0f));
        M3E.SwitchView switchView = new M3E.SwitchView(this, this.mT);
        this.mExtraDimSwitch = switchView;
        switchView.setOnToggleListener(new f(this, 0));
        linearLayout13.addView(this.mExtraDimSwitch, new LinearLayout.LayoutParams(dp(52.0f), dp(32.0f)));
        linearLayout13.setOnClickListener(new d(this, 1));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams12.setMargins(0, 0, 0, dp(3.0f));
        linearLayout.addView(linearLayout13, layoutParams12);
        LinearLayout linearLayout15 = new LinearLayout(this);
        linearLayout15.setOrientation(1);
        linearLayout15.setBackground(M3E.segmentedBg(this, 1, 3, this.mT.surfaceContainer, 0));
        linearLayout15.setPadding(dp(18.0f), dp(14.0f), dp(18.0f), dp(14.0f));
        LinearLayout linearLayout16 = new LinearLayout(this);
        linearLayout16.setOrientation(0);
        linearLayout16.setGravity(16);
        TextView textView12 = new TextView(this);
        textView12.setText("Dimming intensity");
        textView12.setTextSize(14.5f);
        textView12.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView12.setTextColor(this.mT.onSurface);
        linearLayout16.addView(textView12, new LinearLayout.LayoutParams(0, -2, 1.0f));
        M3E.Tokens tokens21 = this.mT;
        TextView textViewMakeChip6 = makeChip("55%", tokens21.primaryContainer, tokens21.onPrimaryContainer);
        this.mExtraDimChip = textViewMakeChip6;
        linearLayout16.addView(textViewMakeChip6);
        linearLayout15.addView(linearLayout16);
        SeekBar seekBar = new SeekBar(this);
        this.mExtraDimSeek = seekBar;
        seekBar.setMax(80);
        this.mExtraDimSeek.setProgressTintList(ColorStateList.valueOf(this.mT.primary));
        this.mExtraDimSeek.setProgressBackgroundTintList(ColorStateList.valueOf(this.mT.surfaceContainerHighest));
        this.mExtraDimSeek.setThumbTintList(ColorStateList.valueOf(this.mT.primary));
        this.mExtraDimSeek.setPadding(dp(4.0f), dp(10.0f), dp(4.0f), dp(4.0f));
        this.mExtraDimSeek.setOnSeekBarChangeListener(new g(this));
        linearLayout15.addView(this.mExtraDimSeek);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams13.setMargins(0, 0, 0, dp(3.0f));
        linearLayout.addView(linearLayout15, layoutParams13);
        LinearLayout linearLayout17 = new LinearLayout(this);
        linearLayout17.setOrientation(0);
        linearLayout17.setGravity(16);
        M3E.Tokens tokens22 = this.mT;
        linearLayout17.setBackground(M3E.segmentedBg(this, 2, 3, tokens22.surfaceContainer, tokens22.ripple));
        linearLayout17.setPadding(dp(18.0f), dp(14.0f), dp(16.0f), dp(14.0f));
        linearLayout17.setClickable(true);
        LinearLayout linearLayout18 = new LinearLayout(this);
        linearLayout18.setOrientation(1);
        TextView textView13 = new TextView(this);
        textView13.setText("Keep after device restart");
        textView13.setTextSize(15.0f);
        textView13.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView13.setTextColor(this.mT.onSurface);
        linearLayout18.addView(textView13);
        TextView textView14 = new TextView(this);
        textView14.setText("Automatically re-apply Extra Dim on boot");
        textView14.setTextSize(12.5f);
        textView14.setTextColor(this.mT.onSurfaceVariant);
        linearLayout18.addView(textView14);
        linearLayout17.addView(linearLayout18, new LinearLayout.LayoutParams(0, -2, 1.0f));
        M3E.SwitchView switchView2 = new M3E.SwitchView(this, this.mT);
        this.mExtraDimPersistSwitch = switchView2;
        switchView2.setOnToggleListener(new f(this, 1));
        linearLayout17.addView(this.mExtraDimPersistSwitch, new LinearLayout.LayoutParams(dp(52.0f), dp(32.0f)));
        linearLayout17.setOnClickListener(new d(this, 2));
        linearLayout.addView(linearLayout17);
        refreshExtraDimControls();
        return scrollView;
    }

    private void addSectionHeader(LinearLayout linearLayout, String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(13.5f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setLetterSpacing(0.02f);
        textView.setTextColor(this.mT.primary);
        textView.setPadding(dp(6.0f), dp(20.0f), dp(6.0f), dp(10.0f));
        linearLayout.addView(textView);
    }

    private FrameLayout makeIconBadge(int i, int i2, int i3) {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackground(M3E.roundedBg(this, i2, 14.0f, 0, 0, 0.0f));
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(dp(42.0f), dp(42.0f)));
        M3E.IconView iconView = new M3E.IconView(this, i, i3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(22.0f), dp(22.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(iconView, layoutParams);
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView makeChip(String str, int i, int i2) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.5f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setTextColor(i2);
        textView.setBackground(M3E.pillBg(this, i, 0, 0, 0.0f));
        textView.setPadding(dp(10.0f), dp(4.0f), dp(10.0f), dp(4.0f));
        textView.setSingleLine(true);
        return textView;
    }

    private TextView makeM3PillButton(String str, int i, int i2, boolean z) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setTextSize(z ? 13.0f : 14.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setTextColor(i2);
        textView.setBackground(M3E.pillBg(this, i, this.mT.ripple, 0, 0.0f));
        textView.setPadding(dp(z ? 16.0f : 14.0f), dp(z ? 9.0f : 13.0f), dp(z ? 16.0f : 14.0f), dp(z ? 9.0f : 13.0f));
        textView.setClickable(true);
        return textView;
    }

    private LinearLayout makeActionRow(int i, int i2, int i3, int i4, int i5, String str, String str2, View view, View.OnClickListener onClickListener) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        M3E.Tokens tokens = this.mT;
        linearLayout.setBackground(M3E.segmentedBg(this, i, i2, tokens.surfaceContainer, tokens.ripple));
        linearLayout.setPadding(dp(16.0f), dp(14.0f), dp(14.0f), dp(14.0f));
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(onClickListener);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, dp(i < i2 - 1 ? 3.0f : 0.0f));
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.addView(makeIconBadge(i3, i4, i5));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(dp(14.0f), 0, dp(8.0f), 0);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(15.5f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView.setTextColor(this.mT.onSurface);
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setTag("sub");
        textView2.setText(str2);
        textView2.setTextSize(12.5f);
        textView2.setTextColor(this.mT.onSurfaceVariant);
        textView2.setPadding(0, dp(2.0f), 0, 0);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (view != null) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, 0, dp(6.0f), 0);
            linearLayout.addView(view, layoutParams2);
        }
        linearLayout.addView(new M3E.IconView(this, 12, this.mT.onSurfaceVariant), new LinearLayout.LayoutParams(dp(18.0f), dp(18.0f)));
        return linearLayout;
    }

    private LinearLayout.LayoutParams weightedLp(int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(dp(i), 0, dp(i2), 0);
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toast(String str) {
        runOnUiThread(new h(this, str, 0));
    }

    private void refreshExtraDimControls() {
        boolean z = true;
        this.mSuppressExtraDim = true;
        try {
            ContentResolver contentResolver = getContentResolver();
            boolean z2 = Settings.Secure.getInt(contentResolver, "reduce_bright_colors_activated", 0) == 1;
            int i = Settings.Secure.getInt(contentResolver, "reduce_bright_colors_level", 55);
            if (i < 10) {
                i = 10;
            }
            if (i > 90) {
                i = 90;
            }
            if (Settings.Secure.getInt(contentResolver, "reduce_bright_colors_persist_across_reboots", 0) != 1) {
                z = false;
            }
            M3E.SwitchView switchView = this.mExtraDimSwitch;
            if (switchView != null) {
                switchView.setChecked(z2, false);
            }
            SeekBar seekBar = this.mExtraDimSeek;
            if (seekBar != null) {
                seekBar.setProgress(i - 10);
            }
            TextView textView = this.mExtraDimChip;
            if (textView != null) {
                textView.setText(i + "%");
            }
            M3E.SwitchView switchView2 = this.mExtraDimPersistSwitch;
            if (switchView2 != null) {
                switchView2.setChecked(z, false);
            }
            this.mSuppressExtraDim = false;
        } catch (Throwable unused) {
            this.mSuppressExtraDim = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAllAsync() {
        new Thread(new j(this, 0)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyStatusToUi(Map map, c cVar, a aVar, a aVar2, a aVar3) {
        int i;
        String strConcat;
        this.mLastKbSummary = cVar;
        if (map.containsKey("_error")) {
            this.mDeviceChip.setText("Service: " + ((String) map.get("_error")));
            this.mDeviceChip.setBackground(M3E.pillBg(this, this.mT.errorContainer, 0, 0, 0.0f));
            this.mDeviceChip.setTextColor(this.mT.onErrorContainer);
            return;
        }
        String str = (String) map.getOrDefault("ram_tier", "8g");
        this.mRamTier = str;
        this.mDeviceChip.setText("SM6150 · " + str.toUpperCase(Locale.US) + " · Enforcing");
        this.mDeviceChip.setBackground(M3E.pillBg(this, this.mT.surfaceContainerHigh, 0, 0, 0.0f));
        this.mDeviceChip.setTextColor(this.mT.onSurfaceVariant);
        String str2 = (String) map.getOrDefault("keybox_source", "none");
        if ("user".equals(str2)) {
            this.mKbBadge.setText("User Keybox Active");
            this.mKbBadge.setTextColor(this.mT.onOkContainer);
            this.mKbBadge.setBackground(M3E.pillBg(this, this.mT.okContainer, 0, 0, 0.0f));
        } else if ("builtin".equals(str2)) {
            this.mKbBadge.setText("ROM Built-in");
            this.mKbBadge.setTextColor(this.mT.onPrimaryContainer);
            this.mKbBadge.setBackground(M3E.pillBg(this, this.mT.primaryContainer, 0, 0, 0.0f));
        } else {
            this.mKbBadge.setText("No Keybox");
            this.mKbBadge.setTextColor(this.mT.onErrorContainer);
            this.mKbBadge.setBackground(M3E.pillBg(this, this.mT.errorContainer, 0, 0, 0.0f));
        }
        if (cVar != null && cVar.a) {
            String strJoin = String.join(" + ", cVar.d);
            String str3 = cVar.i ? "Google Root" : "Custom Root";
            String str4 = cVar.h ? "Chain Valid" : "Chain Broken";
            TextView textView = this.mKbMeta;
            String strA = cVar.a();
            String str5 = cVar.e;
            if (str5 == null || str5.isEmpty()) {
                strConcat = "Unknown";
            } else {
                String[] strArrSplit = cVar.e.split(",");
                int length = strArrSplit.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        strConcat = strArrSplit[i2].trim();
                        if (strConcat.startsWith("CN=") || strConcat.startsWith("SERIALNUMBER=")) {
                            break;
                        } else {
                            i2++;
                        }
                    } else if (cVar.e.length() > 38) {
                        strConcat = cVar.e.substring(0, 38).concat("…");
                        break;
                    } else {
                        strConcat = cVar.e;
                        break;
                    }
                }
            }
            textView.setText("Keys: " + strJoin + "  ·  " + str3 + "  ·  " + str4 + "\nExpiry: " + strA + "\nLeaf: " + strConcat);
        } else if (cVar != null) {
            this.mKbMeta.setText("Parse error: " + cVar.b);
        } else {
            this.mKbMeta.setText("No active keybox loaded. Tap Import keybox.xml to install one.");
        }
        if ("user".equals((String) map.getOrDefault("pif_source", "builtin"))) {
            this.mPifBadge.setText("Custom");
            this.mPifBadge.setTextColor(this.mT.onOkContainer);
            this.mPifBadge.setBackground(M3E.pillBg(this, this.mT.okContainer, 0, 0, 0.0f));
        } else {
            this.mPifBadge.setText("ROM Default");
            this.mPifBadge.setTextColor(this.mT.onSecondaryContainer);
            this.mPifBadge.setBackground(M3E.pillBg(this, this.mT.secondaryContainer, 0, 0, 0.0f));
        }
        boolean zA = aVar.a();
        String str6 = aVar.b;
        if (zA && !str6.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str6);
                this.mPifSub.setText(jSONObject.optString("MODEL", "Custom") + " · Patch " + jSONObject.optString("SECURITY_PATCH", "?"));
            } catch (Throwable unused) {
                this.mPifSub.setText("Custom pif.json (" + str6.length() + " B)");
            }
        } else {
            this.mPifSub.setText("Using ROM's sealed Play Integrity profile · Tap to import or edit");
        }
        boolean zA2 = aVar2.a();
        String str7 = aVar2.b;
        if (zA2 && !str7.trim().isEmpty()) {
            this.mPatchSub.setText("Override: " + str7.trim().replace("\n", ", "));
        } else {
            this.mPatchSub.setText("Synced with active PIF SECURITY_PATCH");
        }
        boolean zA3 = aVar3.a();
        String str8 = aVar3.b;
        if (zA3 && !str8.trim().isEmpty()) {
            int i3 = 0;
            for (String str9 : str8.split("\\r?\\n")) {
                String strTrim = str9.trim();
                if (!strTrim.isEmpty() && !strTrim.startsWith("#")) {
                    i3++;
                }
            }
            this.mTargetsSub.setText(i3 + " custom app rule(s) active · Tap to manage");
        } else {
            this.mTargetsSub.setText("GMS DroidGuard, Play Store, KeyAttestation & banking defaults");
        }
        try {
            i = Integer.parseInt((String) map.getOrDefault("blur_level", "0"));
        } catch (NumberFormatException unused2) {
            i = 0;
        }
        int i4 = (i < 0 || i > 3) ? 0 : i;
        this.mSavedBlurLevel = i4;
        this.mRebootBanner.setVisibility("1".equals(map.getOrDefault("blur_reboot_needed", "0")) ? 0 : 8);
        this.mBlurActiveChip.setText("Level " + i4 + " · SF " + ("1".equals(map.getOrDefault("sf_blur", "0")) ? "ON" : "OFF"));
        TextView textView2 = this.mBlurActiveChip;
        M3E.Tokens tokens = this.mT;
        textView2.setBackground(M3E.pillBg(this, i4 == 0 ? tokens.surfaceContainerHigh : tokens.primaryContainer, 0, 0, 0.0f));
        TextView textView3 = this.mBlurActiveChip;
        M3E.Tokens tokens2 = this.mT;
        textView3.setTextColor(i4 == 0 ? tokens2.onSurfaceVariant : tokens2.onPrimaryContainer);
        int i5 = 0;
        while (i5 < 4) {
            boolean z = i5 == i4;
            this.mBlurRadios[i5].setSelectedState(z);
            if (z) {
                LinearLayout linearLayout = this.mBlurRows[i5];
                M3E.Tokens tokens3 = this.mT;
                linearLayout.setBackground(M3E.roundedBg(this, tokens3.primaryContainer, 28.0f, tokens3.ripple, 0, 0.0f));
                this.mBlurTitleTvs[i5].setTextColor(this.mT.onPrimaryContainer);
                this.mBlurDescTvs[i5].setTextColor(M3E.Tokens.withAlpha(this.mT.onPrimaryContainer, 210));
                this.mBlurTagTvs[i5].setBackground(M3E.pillBg(this, this.mT.primary, 0, 0, 0.0f));
                this.mBlurTagTvs[i5].setTextColor(this.mT.onPrimary);
            } else {
                LinearLayout linearLayout2 = this.mBlurRows[i5];
                M3E.Tokens tokens4 = this.mT;
                linearLayout2.setBackground(M3E.segmentedBg(this, i5, 4, tokens4.surfaceContainer, tokens4.ripple));
                this.mBlurTitleTvs[i5].setTextColor(this.mT.onSurface);
                this.mBlurDescTvs[i5].setTextColor(this.mT.onSurfaceVariant);
                this.mBlurTagTvs[i5].setBackground(M3E.pillBg(this, this.mT.surfaceContainerHigh, 0, 0, 0.0f));
                this.mBlurTagTvs[i5].setTextColor(this.mT.onSurfaceVariant);
            }
            i5++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPifMenuDialog() {
        new AlertDialog.Builder(this).setTitle("Play Integrity Profile (PIF)").setSingleChoiceItems(new CharSequence[]{"Import pif.json from storage", "Edit PIF JSON directly", "Fetch PIF JSON from HTTPS URL", "Reset to ROM built-in profile"}, -1, new k(this, 0)).setNegativeButton("Close", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTargetsMenuDialog() {
        new AlertDialog.Builder(this).setTitle("Attestation Target Apps").setSingleChoiceItems(new CharSequence[]{"Choose apps (Auto / Leaf Hack / Skip)", "Edit raw targets.txt", "Reset to ROM defaults"}, -1, new k(this, 1)).setNegativeButton("Close", (DialogInterface.OnClickListener) null).show();
    }

    private void openFilePicker(int i, String str) {
        try {
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(str);
            startActivityForResult(intent, i);
        } catch (Throwable th) {
            toast("Unable to open file picker: " + th.getMessage());
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || intent == null || intent.getData() == null) {
            return;
        }
        Uri data = intent.getData();
        if (i == REQ_IMPORT_KEYBOX) {
            new Thread(new m(this, data, 0)).start();
        } else if (i == REQ_IMPORT_PIF) {
            new Thread(new m(this, data, 1)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String readUriText(Uri uri, int i) throws IOException {
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (inputStreamOpenInputStream == null) {
                    throw new IllegalStateException("Cannot open selected file");
                }
                byte[] bArr = new byte[4096];
                while (true) {
                    int i2 = inputStreamOpenInputStream.read(bArr);
                    if (i2 > 0) {
                        if (byteArrayOutputStream.size() + i2 > i) {
                            throw new IllegalStateException("File exceeds maximum size (" + (i / 1024) + " KB)");
                        }
                        byteArrayOutputStream.write(bArr, 0, i2);
                    } else {
                        String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                        byteArrayOutputStream.close();
                        inputStreamOpenInputStream.close();
                        return str;
                    }
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validateAndInstallKeybox(String str) {
        c andValidate = KeyboxValidator.parseAndValidate(str);
        if (!andValidate.a) {
            runOnUiThread(new n(this, andValidate, 0));
        } else if (andValidate.g || !andValidate.h) {
            runOnUiThread(new n(this, andValidate, 1));
        } else {
            commitKeyboxAsync(andValidate.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitKeyboxAsync(String str) {
        new Thread(new h(this, str, 1)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runRevocationCheck() {
        c cVar = this.mLastKbSummary;
        if (cVar == null || !cVar.a) {
            toast("No valid keybox loaded");
            return;
        }
        this.mKbRevokeChip.setVisibility(0);
        this.mKbRevokeChip.setText("Checking Google attestation status…");
        this.mKbRevokeChip.setBackground(M3E.pillBg(this, this.mT.surfaceContainer, 0, 0, 0.0f));
        this.mKbRevokeChip.setTextColor(this.mT.onSurfaceVariant);
        new Thread(new n(this, cVar, 2)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void confirmClearKeybox() {
        new AlertDialog.Builder(this).setTitle("Reset Keybox").setMessage("Remove your custom keybox and fall back to the ROM's built-in attestation keybox?").setPositiveButton("Reset", new k(this, 2)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemoteFetchDialog(boolean z) {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
        String str = z ? KEY_REMOTE_KB_URL : KEY_REMOTE_PIF_URL;
        EditText editText = new EditText(this);
        editText.setHint(z ? "https://example.com/keybox.xml" : "https://example.com/pif.json");
        editText.setText(sharedPreferences.getString(str, ""));
        editText.setSingleLine(true);
        editText.setPadding(dp(18.0f), dp(14.0f), dp(18.0f), dp(14.0f));
        new AlertDialog.Builder(this).setTitle(z ? "Fetch Remote Keybox XML" : "Fetch Remote PIF JSON").setMessage("Enter an HTTPS URL returning raw " + (z ? "keybox.xml" : "pif.json") + ":").setView(editText).setPositiveButton("Fetch & Apply", new q(this, editText, sharedPreferences, str, z)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validateAndInstallPif(String str) {
        try {
            a pif = ExtrasClient.setPif(new JSONObject(str.trim()).toString(2) + "\n");
            if (pif.a()) {
                recycleIntegrityApps(false);
                toast("PIF profile saved & GMS restarted");
                refreshAllAsync();
            } else {
                toast("Failed to save PIF: " + pif.b);
            }
        } catch (Throwable th) {
            toast("Invalid PIF JSON: " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEditPifDialog() {
        new Thread(new j(this, 1)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void confirmClearPif() {
        new AlertDialog.Builder(this).setTitle("Reset PIF Profile").setMessage("Delete your custom pif.json and restore the ROM's built-in Play Integrity profile?").setPositiveButton("Reset", new k(this, 3)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPatchLevelDialog() {
        new Thread(new j(this, 2)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recycleIntegrityApps(boolean z) {
        try {
            ActivityManager activityManager = (ActivityManager) getSystemService("activity");
            if (activityManager != null) {
                activityManager.forceStopPackage("com.google.android.gms");
                activityManager.forceStopPackage("com.android.vending");
            }
            if (z) {
                toast("Restarted Google Play Services & Play Store");
            }
        } catch (Throwable th) {
            Log.e(TAG, "recycleIntegrityApps failed", th);
            if (z) {
                toast("Restart failed: " + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map parseTargetsText(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            for (String str2 : str.split("\\r?\\n")) {
                String strTrim = str2.trim();
                int iIndexOf = strTrim.indexOf(35);
                if (iIndexOf >= 0) {
                    strTrim = strTrim.substring(0, iIndexOf).trim();
                }
                if (!strTrim.isEmpty()) {
                    int i = 2;
                    if (strTrim.startsWith("!") || strTrim.startsWith("-")) {
                        strTrim = strTrim.substring(1).trim();
                    } else if (strTrim.endsWith("?")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1).trim();
                        i = 1;
                    } else if (strTrim.endsWith("-")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1).trim();
                    } else {
                        i = 0;
                    }
                    if (!strTrim.isEmpty()) {
                        linkedHashMap.put(strTrim, Integer.valueOf(i));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String serializeTargetsMap(Map map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getValue()).intValue();
            if (iIntValue == 0) {
                sb.append((String) entry.getKey());
                sb.append('\n');
            } else if (iIntValue == 1) {
                sb.append((String) entry.getKey());
                sb.append("?\n");
            } else if (iIntValue == 2) {
                sb.append((String) entry.getKey());
                sb.append("-\n");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTargetAppsDialog() {
        new Thread(new j(this, 3)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRawTargetsDialog() {
        new Thread(new j(this, 4)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBlurLevelSelected(int i) {
        if (i == this.mSavedBlurLevel) {
            toast(BLUR_TITLES[i] + " is already active");
            return;
        }
        if (i == 0) {
            new AlertDialog.Builder(this).setTitle("Switch to Off · Performance?").setMessage("Disables system-wide Gaussian, material, and cross-window blur for maximum 120Hz fluidity and battery life.").setPositiveButton("Apply", new k(this, 4)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
            return;
        }
        StringBuilder sb = new StringBuilder("Enabling ");
        sb.append(BLUR_TITLES[i]);
        sb.append(":\n\n");
        if (i == 1) {
            sb.append("• Enables ColorOS BlurService & lightweight material blur.\n• Adds ~15–25 MB graphics RAM usage and minor GPU load.\n• SystemUI restarts immediately to apply.");
        } else if (i == 2) {
            sb.append("• Enables SurfaceFlinger cross-window blur, material stroke, and up to 2 active blur surfaces.\n• Moderate Adreno 618 GPU & memory bandwidth load; may reduce 120Hz consistency or affect UI stability.\n• Requires a reboot for SurfaceFlinger blur to activate.");
        } else {
            sb.append("• Enables full ColorOS 17 Liquid Glass dynamic blur + flagship spring & continuous animations.\n• Highest GPU, thermal, and battery draw on SM6150 (Adreno 618).\n");
            if ("6g".equals(this.mRamTier)) {
                sb.append("• 6GB RAM detected: expect higher RAM pressure and possible frame drops under multitasking.\n");
            } else {
                sb.append("• May cause 120Hz frame drops or SystemUI instability under heavy load.\n");
            }
            sb.append("• Requires a reboot to activate all Liquid Glass & animation tiers.");
        }
        new AlertDialog.Builder(this).setTitle("Stability & Performance Warning").setMessage(sb.toString()).setPositiveButton("Apply", new v(this, i)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyBlurLevelAsync(int i) {
        new Thread(new w(this, i)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void confirmReboot() {
        new AlertDialog.Builder(this).setTitle("Reboot Device?").setMessage("Reboot now to finish activating your selected System Blur level?").setPositiveButton("Reboot", new k(this, 5)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doReboot() {
        try {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            if (powerManager != null) {
                powerManager.reboot(null);
            }
        } catch (Throwable th) {
            toast("Reboot failed: " + th.getMessage());
        }
    }
}
