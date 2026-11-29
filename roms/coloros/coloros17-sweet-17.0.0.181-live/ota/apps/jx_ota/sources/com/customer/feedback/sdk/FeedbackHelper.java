package com.customer.feedback.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.window.area.c;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.model.RequestData;
import com.customer.feedback.sdk.provider.UrlProvider;
import com.customer.feedback.sdk.util.H5Callback;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.Constants;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import ef.a;
import h3.b;
import h3.d;
import hg.k;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.n;
import o9.e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 92\u00020\u0001:\u000b9:;<=>?@ABCB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u0018\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0018\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b#\u0010!J\u0017\u0010&\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010(¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b0\u0010.J\u0017\u00101\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b1\u0010.J\u0017\u00102\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b2\u0010.R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006D"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "", CommandMessage.CODE, "openFeedbackWithCode", "(Landroid/app/Activity;Ljava/lang/String;)Lcom/customer/feedback/sdk/FeedbackHelper;", "openFeedback", "(Landroid/app/Activity;)Lcom/customer/feedback/sdk/FeedbackHelper;", "Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "uploadListener", "openFeedBackUpLog", "(Landroid/content/Context;Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;)Lcom/customer/feedback/sdk/FeedbackHelper;", "productCode", "openFeedBackUpLogWithCode", "(Landroid/content/Context;Ljava/lang/String;Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;)Lcom/customer/feedback/sdk/FeedbackHelper;", "", "redirect", "upgrade_product_code", "openFeedbackRedirect", "(Landroid/app/Activity;ZLjava/lang/String;)Lcom/customer/feedback/sdk/FeedbackHelper;", "page", "(Landroid/app/Activity;ZLjava/lang/String;Ljava/lang/String;)Lcom/customer/feedback/sdk/FeedbackHelper;", "", Message.TYPE, "setCommonOrientationType", "(I)Lcom/customer/feedback/sdk/FeedbackHelper;", "getCommonOrientationType", "()Ljava/lang/Integer;", "setLargeScreenOrientation", "getLargeScreenOrientation", "Lcom/customer/feedback/sdk/FeedbackHelper$NetworkStatusListener;", "listener", "setNetworkStatusListener", "(Lcom/customer/feedback/sdk/FeedbackHelper$NetworkStatusListener;)Lcom/customer/feedback/sdk/FeedbackHelper;", "Lcom/customer/feedback/sdk/FeedbackHelper$ImageAccessAgreeStatusListener;", "setImageAccessAgreeStatusListener", "(Lcom/customer/feedback/sdk/FeedbackHelper$ImageAccessAgreeStatusListener;)Lcom/customer/feedback/sdk/FeedbackHelper;", RequestData.TYPE_LOG, "Lkotlin/n;", "fbLogD", "(Ljava/lang/String;)V", "fbLogI", "fbLogW", "fbLogE", "fbLogV", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/customer/feedback/sdk/feedbacka;", "feedbackApi", "Lcom/customer/feedback/sdk/feedbacka;", "Companion", "CustomerLogCallback", "DataCallBack", "ENV", "FBuiMode", "FbAreaCode", "ImageAccessAgreeStatusListener", "NetworkStatusListener", "RequestMadeCallback", "UploadListener", "WebViewManager", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0})
public final class FeedbackHelper {
    public static final int CODE_ONLINE_SERVICE = 5;
    public static final int CODE_READ_MESSAGE = 3;
    public static final int CODE_SELF_SERVICE = 4;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ONLINE_CODE_CHANNELID_ERROR = 2;
    public static final int ONLINE_CODE_SUCCESS = 0;
    public static final int ONLINE_CODE_TOKEN_ERROR = 1;
    private static final String TAG = "FeedbackHelper";
    private static FeedbackHelper instance;
    private final Context context;
    private feedbacka feedbackApi;

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001e\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001f\u0010\rJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\tH\u0007¢\u0006\u0004\b!\u0010\rJ\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\tH\u0007¢\u0006\u0004\b#\u0010\rJ\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\tH\u0007¢\u0006\u0004\b%\u0010\rJ\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0010H\u0007¢\u0006\u0004\b'\u0010\u0013J\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\tH\u0007¢\u0006\u0004\b)\u0010\rJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0014H\u0007¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0010H\u0007¢\u0006\u0004\b-\u0010\u0013J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0010H\u0007¢\u0006\u0004\b.\u0010\u0013J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0010H\u0007¢\u0006\u0004\b0\u0010\u0013J\u0019\u00102\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b2\u0010\rJ\u000f\u00103\u001a\u00020\tH\u0007¢\u0006\u0004\b3\u0010\u000fJ\u0019\u00106\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u000104H\u0007¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u000108H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\tH\u0007¢\u0006\u0004\b<\u0010\rJ\u0017\u0010>\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u0014H\u0007¢\u0006\u0004\b>\u0010\u0017J\u0017\u0010@\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u0014H\u0007¢\u0006\u0004\b@\u0010\u0017J\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u0014H\u0007¢\u0006\u0004\bB\u0010\u0017J\u0017\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0014H\u0007¢\u0006\u0004\bD\u0010\u0017J'\u0010I\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\u0006\u0010H\u001a\u00020EH\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u0014H\u0007¢\u0006\u0004\bL\u0010\u0017J\u0017\u0010M\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u0014H\u0007¢\u0006\u0004\bM\u0010\u0017J\u0019\u0010P\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010NH\u0007¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\tH\u0007¢\u0006\u0004\bS\u0010\rJ\u0017\u0010U\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\tH\u0007¢\u0006\u0004\bU\u0010\rJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\u0010H\u0007¢\u0006\u0004\bW\u0010\u0013J)\u0010Z\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010XH\u0007¢\u0006\u0004\bZ\u0010[Je\u0010a\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\\\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010`\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010_2\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010XH\u0007¢\u0006\u0004\ba\u0010bJ\u0019\u0010c\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bc\u0010\u001cJ\u000f\u0010d\u001a\u00020\u0010H\u0007¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\u000b2\u0006\u0010f\u001a\u00020\u0014H\u0007¢\u0006\u0004\bg\u0010\u0017J#\u0010j\u001a\u00020\u000b2\b\u0010h\u001a\u0004\u0018\u00010\t2\b\u0010i\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\u000bH\u0007¢\u0006\u0004\bl\u0010\u0003J\u0017\u0010n\u001a\u00020\u000b2\u0006\u0010m\u001a\u00020\u0014H\u0007¢\u0006\u0004\bn\u0010\u0017J\u0019\u0010p\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010oH\u0007¢\u0006\u0004\bp\u0010qR\u0014\u0010r\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010t\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\bt\u0010sR\u0014\u0010u\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\bu\u0010sR\u0014\u0010v\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\bv\u0010sR\u0014\u0010w\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\bw\u0010sR\u0014\u0010x\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\bx\u0010sR\u0014\u0010y\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010{\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006}"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/customer/feedback/sdk/FeedbackHelper;", "getInstance", "(Landroid/content/Context;)Lcom/customer/feedback/sdk/FeedbackHelper;", "", Constants.ID, "Lkotlin/n;", "setId", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "", "uiMode", "setUiMode", "(I)V", "", "isNetworkUserAgree", "setNetworkUserAgree", "(Z)V", "isImageAccessUserAgree", "setUserPrivacyBehaviorAgree", "(ZZ)V", "clearPrivacyBehaviorAgree", "(Landroid/content/Context;)V", "forceCheck", "setCheckPrivacyBehaviorAgreeInExp", "setUserAccountID", "userAccountName", "setUserAccountName", DcsCompatEventConverter.KEY_APP_VERSION, "setAppVersion", DcsCompatEventConverter.KEY_APP_NAME, "setAppName", "resId", "setAppNameResId", "flag", "setAppFlag", "debugging", "setLogDebugging", "color", "setThemeColor", "setDarkThemeColor", "country", "setDataSavedCountry", "token", "setAccountToken", "getFeedbackVersion", "Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "listener", "setUploadListener", "(Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;)V", "Lcom/customer/feedback/sdk/FeedbackHelper$CustomerLogCallback;", "setCustomerLogCallback", "(Lcom/customer/feedback/sdk/FeedbackHelper$CustomerLogCallback;)V", com.heytap.backup.sdk.common.utils.Constants.MessagerConstants.PATH_KEY, "setCustomerLogPathAndUpload", "reminder", "setLogReminder", "enable", "setThirdWebDomStorageEnabled", "needJump", "setIsNeedJumpCenterPage", "needCollect", "setIPCollection", "", "red", "green", "blue", "setDarkBackgroundColor", "(FFF)V", "intercept", "setInterceptSelfService", "setInterceptOnlineService", "Lcom/customer/feedback/sdk/util/H5Callback;", "callback", "setH5Callback", "(Lcom/customer/feedback/sdk/util/H5Callback;)V", "url", "setTestUrl", "cVersion", "setCVersion", "env", "setEnv", "Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;", "Ljava/lang/Integer;", "getUnreadCount", "(Landroid/content/Context;Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;)V", "feedbackContent", "productCode", RequestData.TYPE_CONTACT, "", "extraParam", "uploadFeedbackToFms", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;)V", "setCredentialProtectedStorageContext", "getDarkBackgroundColor", "()I", "isSupport", "setSupportLogKit", "key", ClientDataEntity.COL_DATA, "setExtraData", "(Ljava/lang/String;Ljava/lang/String;)V", "clearExtraData", "isDebug", "setWebViewDebugMode", "Lcom/customer/feedback/sdk/FeedbackHelper$RequestMadeCallback;", "setRequestMadeListener", "(Lcom/customer/feedback/sdk/FeedbackHelper$RequestMadeCallback;)V", "CODE_ONLINE_SERVICE", "I", "CODE_READ_MESSAGE", "CODE_SELF_SERVICE", "ONLINE_CODE_CHANNELID_ERROR", "ONLINE_CODE_SUCCESS", "ONLINE_CODE_TOKEN_ERROR", "TAG", "Ljava/lang/String;", "instance", "Lcom/customer/feedback/sdk/FeedbackHelper;", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getUnreadCount$lambda$4$lambda$3(DataCallBack dataCallBack, boolean z10, String str, Integer num) {
            if (dataCallBack != null) {
                dataCallBack.onResult(z10, str, Integer.valueOf(num == null ? 0 : num.intValue()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setCustomerLogCallback$lambda$1(CustomerLogCallback customerLogCallback) {
            if (customerLogCallback != null) {
                customerLogCallback.startUploadCustomerLog();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setH5Callback$lambda$2(H5Callback h5Callback, int i9, String str, String str2) {
            if (h5Callback != null) {
                h5Callback.callback(i9, str, str2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUploadListener$lambda$0(UploadListener uploadListener, boolean z10) {
            if (uploadListener != null) {
                uploadListener.onUploaded(z10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void uploadFeedbackToFms$lambda$7(DataCallBack dataCallBack, boolean z10, String str, String data) {
            if (dataCallBack != null) {
                j.f(data, "data");
                dataCallBack.onResult(z10, str, data);
            }
            LogUtil.d(FeedbackHelper.TAG, "success: " + z10 + " msg: " + str + "  data: " + data);
        }

        public final void clearExtraData() {
            feedbacka.f4905f.clear();
        }

        public final void clearPrivacyBehaviorAgree(Context context) {
            SharedPreferences.Editor editorEdit;
            SharedPreferences.Editor editorRemove;
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            if (context == null) {
                return;
            }
            LogUtil.d(FeedbackHelper.TAG, "clearPrivacyBehaviorAgree: " + context.getPackageName());
            SharedPreferences sharedPreferences = context.getSharedPreferences("feedback_sp", 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorRemove = editorEdit.remove("key_privacy_behavior_agree")) == null) {
                return;
            }
            editorRemove.apply();
        }

        public final int getDarkBackgroundColor() {
            return feedbacka.feedbackb();
        }

        public final String getFeedbackVersion() {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            return "17.10.0";
        }

        public final String getId() {
            String str = feedbacka.feedbacks;
            return str == null ? "" : str;
        }

        public final synchronized FeedbackHelper getInstance(Context context) {
            if (FeedbackHelper.instance == null) {
                return new FeedbackHelper(context);
            }
            return FeedbackHelper.instance;
        }

        public final void getUnreadCount(Context context, DataCallBack<Integer> callback) {
            n nVar;
            if (context != null) {
                d dVar = new d(callback, 0);
                CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
                p000if.j.f9969a.execute(new feedbackb(context, dVar));
                nVar = n.f10928a;
            } else {
                nVar = null;
            }
            if (nVar == null) {
                LogUtil.e(FeedbackHelper.TAG, "[getUnreadCount] context must not be null");
            }
        }

        public final void setAccountToken(String token) {
            feedbacka.feedbackt = token;
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((feedbacka.feedbacke) it.next()).feedbacka(token);
            }
        }

        public final void setAppFlag(String flag) {
            j.g(flag, "flag");
            feedbacka.feedbackr = flag;
        }

        public final void setAppName(String appName) {
            j.g(appName, "appName");
            feedbacka.d = appName;
        }

        public final void setAppNameResId(int resId) {
            feedbacka.feedbackq = resId;
        }

        public final void setAppVersion(String appVersion) {
            j.g(appVersion, "appVersion");
            feedbacka.feedbackm = appVersion;
        }

        public final void setCVersion(String cVersion) {
            j.g(cVersion, "cVersion");
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            e.d = cVersion;
        }

        public final void setCheckPrivacyBehaviorAgreeInExp(boolean forceCheck) {
            feedbacka.feedbackp = forceCheck;
        }

        public final void setCredentialProtectedStorageContext(Context context) {
            feedbacka.feedbacku = context;
        }

        public final void setCustomerLogCallback(CustomerLogCallback listener) {
            feedbacka.feedbackv = new c(listener, 6);
        }

        public final void setCustomerLogPathAndUpload(String path) {
            j.g(path, "path");
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            if (path.equals("")) {
                return;
            }
            new Thread(new a(new sc.c(feedbacka.feedbackg), path, 0)).start();
        }

        public final void setDarkBackgroundColor(float red, float green, float blue) {
            float[] fArr = feedbacka.feedbackw;
            fArr[0] = red;
            fArr[1] = green;
            fArr[2] = blue;
        }

        public final void setDarkThemeColor(int color) {
            feedbacka.f4902a = color;
        }

        public final void setDataSavedCountry(int country) {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            k.f9728g = country;
            UrlProvider.updateUrls();
        }

        public final void setEnv(int env) {
            k.f9727f = env;
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            UrlProvider.updateUrls();
        }

        public final void setExtraData(String key, String data) {
            if (key == null || key.length() == 0 || data == null || data.length() == 0) {
                return;
            }
            feedbacka.f4905f.put(key, data);
        }

        public final void setH5Callback(H5Callback callback) {
            c cVar = new c(callback, 7);
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            p000if.e.d = cVar;
        }

        public final void setIPCollection(boolean needCollect) {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
        }

        public final void setId(String id2) {
            feedbacka.feedbacks = id2;
        }

        public final void setInterceptOnlineService(boolean intercept) {
            feedbacka.c = intercept;
        }

        public final void setInterceptSelfService(boolean intercept) {
            feedbacka.f4903b = intercept;
        }

        @Deprecated
        public final void setIsNeedJumpCenterPage(boolean needJump) {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
        }

        public final void setLogDebugging(boolean debugging) {
            LogUtil.setIsDebugMode(debugging);
        }

        public final void setLogReminder(boolean reminder) {
            feedbacka.feedbackx = reminder;
        }

        public final void setNetworkUserAgree(boolean isNetworkUserAgree) {
            feedbacka.feedbackn = isNetworkUserAgree;
        }

        public final void setRequestMadeListener(RequestMadeCallback callback) {
            feedbacka.f4909h = callback;
        }

        public final void setSupportLogKit(boolean isSupport) {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            LogUtil.d(FeedbackHelper.TAG, "setSupportLogKit = " + isSupport);
            feedbacka.f4904e = isSupport;
        }

        public final void setTestUrl(String url) {
            j.g(url, "url");
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
        }

        public final void setThemeColor(int color) {
            feedbacka.feedbackz = color;
        }

        public final void setThirdWebDomStorageEnabled(boolean enable) {
            feedbacka.feedbacky = enable;
        }

        public final void setUiMode(int uiMode) {
            feedbacka.feedbackk = uiMode;
        }

        public final void setUploadListener(UploadListener listener) {
            b bVar = new b(listener, 2);
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            LogUtil.d("HeaderInterface", "setUploadListener");
            p000if.e.c = bVar;
        }

        public final void setUserAccountID(String id2) {
            j.g(id2, "id");
            feedbacka.feedbackj = id2;
        }

        public final void setUserAccountName(String userAccountName) {
            j.g(userAccountName, "userAccountName");
            feedbacka.feedbacki = userAccountName;
        }

        public final void setUserPrivacyBehaviorAgree(boolean isNetworkUserAgree, boolean isImageAccessUserAgree) {
            feedbacka.feedbackn = isNetworkUserAgree;
            feedbacka.feedbacko = isImageAccessUserAgree;
        }

        public final void setWebViewDebugMode(boolean isDebug) {
            feedbacka.f4908g = isDebug;
        }

        public final void uploadFeedbackToFms(Context context, String feedbackContent, String productCode, String contact, Map<String, String> extraParam, DataCallBack<String> callback) throws JSONException {
            if (context == null) {
                LogUtil.e(FeedbackHelper.TAG, "[uploadFeedbackToFms] context must not be null");
                if (callback != null) {
                    callback.onResult(false, "context must not be null", "");
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(feedbackContent)) {
                LogUtil.e(FeedbackHelper.TAG, "[uploadFeedbackToFms] feedbackContent must not be null");
                if (callback != null) {
                    callback.onResult(false, "feedbackContent must not be null", "");
                    return;
                }
                return;
            }
            JSONObject jSONObject = (extraParam == null || extraParam.isEmpty()) ? new JSONObject() : new JSONObject(extraParam);
            String appVersion = feedbacka.feedbackm;
            if (TextUtils.isEmpty(appVersion)) {
                appVersion = HeaderInfoHelper.getAppVersion(context);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(productCode)) {
                productCode = HeaderInfoHelper.getAppCode(context);
            }
            jSONObject2.put("productCode", productCode);
            jSONObject2.put(RequestData.TYPE_CONTACT, e9.a.m(contact));
            jSONObject2.put("feedbackContent", feedbackContent);
            jSONObject2.put("region", HeaderInfoHelper.getRegion(context));
            jSONObject2.put("androidVersion", e9.a.m(HeaderInfoHelper.getRomVersion()));
            jSONObject2.put(DcsCompatEventConverter.KEY_APP_VERSION, e9.a.m(appVersion));
            jSONObject2.put("model", e9.a.m(HeaderInfoHelper.getModel()));
            jSONObject2.put("osVersion", e9.a.m(HeaderInfoHelper.getVersion()));
            jSONObject2.put(RequestData.TYPE_BRAND, e9.a.m(HeaderInfoHelper.getBrand()));
            jSONObject2.put("extra", jSONObject);
            feedbacka.feedbackb(context, jSONObject2.toString(), new d(callback, 1));
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$CustomerLogCallback;", "", "Lkotlin/n;", "startUploadCustomerLog", "()V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CustomerLogCallback {
        void startUploadCustomerLog();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;", "T", "", "", BaseAppError.CODE_SUCCESS_INFO, "", "msg", "t", "Lkotlin/n;", "onResult", "(ZLjava/lang/String;Ljava/lang/Object;)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface DataCallBack<T> {
        void onResult(boolean success, String msg, T t4);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$ENV;", "", "()V", "DEV", "", "RELEASE", "TEST", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ENV {
        public static final int DEV = 2;
        public static final ENV INSTANCE = new ENV();
        public static final int RELEASE = 0;
        public static final int TEST = 1;

        private ENV() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$FBuiMode;", "", "()V", "AUTO", "", "DARK", "LIGHT", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FBuiMode {
        public static final int AUTO = 2;
        public static final int DARK = 0;
        public static final FBuiMode INSTANCE = new FBuiMode();
        public static final int LIGHT = 1;

        private FBuiMode() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$FbAreaCode;", "", "()V", "CN", "", "IN", "RU", "SG", "VN", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FbAreaCode {
        public static final int CN = 0;
        public static final int IN = 1;
        public static final FbAreaCode INSTANCE = new FbAreaCode();
        public static final int RU = 4;
        public static final int SG = 3;
        public static final int VN = 2;

        private FbAreaCode() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$ImageAccessAgreeStatusListener;", "", "", "isUserAgree", "Lkotlin/n;", "returnImageAccessAgreeStatus", "(Z)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ImageAccessAgreeStatusListener {
        void returnImageAccessAgreeStatus(boolean isUserAgree);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$NetworkStatusListener;", "", "", "isNetworkUserAgree", "Lkotlin/n;", "returnNetworkStatus", "(Z)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface NetworkStatusListener {
        void returnNetworkStatus(boolean isNetworkUserAgree);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$RequestMadeCallback;", "", "", "Lcom/customer/feedback/sdk/model/RequestData;", "list", "Lkotlin/n;", "onRequestMade", "(Ljava/util/List;)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface RequestMadeCallback {
        void onRequestMade(List<? extends RequestData> list);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "", "", "checked", "Lkotlin/n;", "onUploaded", "(Z)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface UploadListener {
        void onUploaded(boolean checked);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0017¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$WebViewManager;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "clazz", "Lkotlin/n;", "setProxyClass", "(Ljava/lang/Class;)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class WebViewManager {
        public static final WebViewManager INSTANCE = new WebViewManager();

        private WebViewManager() {
        }

        public static <T> void setProxyClass(Class<T> clazz) {
            j.g(clazz, "clazz");
            FeedbackThirdWebManager.getInstance().setTargetClass(clazz);
        }
    }

    public FeedbackHelper(Context context) {
        this.context = context;
        this.feedbackApi = feedbacka.feedbackb(context);
    }

    public static final void clearExtraData() {
        INSTANCE.clearExtraData();
    }

    public static final void clearPrivacyBehaviorAgree(Context context) {
        INSTANCE.clearPrivacyBehaviorAgree(context);
    }

    public static final int getDarkBackgroundColor() {
        return INSTANCE.getDarkBackgroundColor();
    }

    public static final String getFeedbackVersion() {
        return INSTANCE.getFeedbackVersion();
    }

    public static final String getId() {
        return INSTANCE.getId();
    }

    public static final synchronized FeedbackHelper getInstance(Context context) {
        return INSTANCE.getInstance(context);
    }

    public static final void getUnreadCount(Context context, DataCallBack<Integer> dataCallBack) {
        INSTANCE.getUnreadCount(context, dataCallBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openFeedBackUpLog$lambda$5$lambda$4(UploadListener uploadListener, boolean z10) {
        if (uploadListener != null) {
            uploadListener.onUploaded(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openFeedBackUpLogWithCode$lambda$8$lambda$7(UploadListener uploadListener, boolean z10) {
        if (uploadListener != null) {
            uploadListener.onUploaded(z10);
        }
    }

    public static final void setAccountToken(String str) {
        INSTANCE.setAccountToken(str);
    }

    public static final void setAppFlag(String str) {
        INSTANCE.setAppFlag(str);
    }

    public static final void setAppName(String str) {
        INSTANCE.setAppName(str);
    }

    public static final void setAppNameResId(int i9) {
        INSTANCE.setAppNameResId(i9);
    }

    public static final void setAppVersion(String str) {
        INSTANCE.setAppVersion(str);
    }

    public static final void setCVersion(String str) {
        INSTANCE.setCVersion(str);
    }

    public static final void setCheckPrivacyBehaviorAgreeInExp(boolean z10) {
        INSTANCE.setCheckPrivacyBehaviorAgreeInExp(z10);
    }

    public static final void setCredentialProtectedStorageContext(Context context) {
        INSTANCE.setCredentialProtectedStorageContext(context);
    }

    public static final void setCustomerLogCallback(CustomerLogCallback customerLogCallback) {
        INSTANCE.setCustomerLogCallback(customerLogCallback);
    }

    public static final void setCustomerLogPathAndUpload(String str) {
        INSTANCE.setCustomerLogPathAndUpload(str);
    }

    public static final void setDarkBackgroundColor(float f3, float f10, float f11) {
        INSTANCE.setDarkBackgroundColor(f3, f10, f11);
    }

    public static final void setDarkThemeColor(int i9) {
        INSTANCE.setDarkThemeColor(i9);
    }

    public static final void setDataSavedCountry(int i9) {
        INSTANCE.setDataSavedCountry(i9);
    }

    public static final void setEnv(int i9) {
        INSTANCE.setEnv(i9);
    }

    public static final void setExtraData(String str, String str2) {
        INSTANCE.setExtraData(str, str2);
    }

    public static final void setH5Callback(H5Callback h5Callback) {
        INSTANCE.setH5Callback(h5Callback);
    }

    public static final void setIPCollection(boolean z10) {
        INSTANCE.setIPCollection(z10);
    }

    public static final void setId(String str) {
        INSTANCE.setId(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setImageAccessAgreeStatusListener$lambda$15(ImageAccessAgreeStatusListener imageAccessAgreeStatusListener, boolean z10) {
        if (imageAccessAgreeStatusListener != null) {
            imageAccessAgreeStatusListener.returnImageAccessAgreeStatus(z10);
        }
    }

    public static final void setInterceptOnlineService(boolean z10) {
        INSTANCE.setInterceptOnlineService(z10);
    }

    public static final void setInterceptSelfService(boolean z10) {
        INSTANCE.setInterceptSelfService(z10);
    }

    @Deprecated
    public static final void setIsNeedJumpCenterPage(boolean z10) {
        INSTANCE.setIsNeedJumpCenterPage(z10);
    }

    public static final void setLogDebugging(boolean z10) {
        INSTANCE.setLogDebugging(z10);
    }

    public static final void setLogReminder(boolean z10) {
        INSTANCE.setLogReminder(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setNetworkStatusListener$lambda$14(NetworkStatusListener networkStatusListener, boolean z10) {
        if (networkStatusListener != null) {
            networkStatusListener.returnNetworkStatus(z10);
        }
    }

    public static final void setNetworkUserAgree(boolean z10) {
        INSTANCE.setNetworkUserAgree(z10);
    }

    public static final void setRequestMadeListener(RequestMadeCallback requestMadeCallback) {
        INSTANCE.setRequestMadeListener(requestMadeCallback);
    }

    public static final void setSupportLogKit(boolean z10) {
        INSTANCE.setSupportLogKit(z10);
    }

    public static final void setTestUrl(String str) {
        INSTANCE.setTestUrl(str);
    }

    public static final void setThemeColor(int i9) {
        INSTANCE.setThemeColor(i9);
    }

    public static final void setThirdWebDomStorageEnabled(boolean z10) {
        INSTANCE.setThirdWebDomStorageEnabled(z10);
    }

    public static final void setUiMode(int i9) {
        INSTANCE.setUiMode(i9);
    }

    public static final void setUploadListener(UploadListener uploadListener) {
        INSTANCE.setUploadListener(uploadListener);
    }

    public static final void setUserAccountID(String str) {
        INSTANCE.setUserAccountID(str);
    }

    public static final void setUserAccountName(String str) {
        INSTANCE.setUserAccountName(str);
    }

    public static final void setUserPrivacyBehaviorAgree(boolean z10, boolean z11) {
        INSTANCE.setUserPrivacyBehaviorAgree(z10, z11);
    }

    public static final void setWebViewDebugMode(boolean z10) {
        INSTANCE.setWebViewDebugMode(z10);
    }

    public static final void uploadFeedbackToFms(Context context, String str, String str2, String str3, Map<String, String> map, DataCallBack<String> dataCallBack) throws JSONException {
        INSTANCE.uploadFeedbackToFms(context, str, str2, str3, map, dataCallBack);
    }

    public final void fbLogD(String log) {
        e9.a.p(3, log);
    }

    public final void fbLogE(String log) {
        e9.a.p(6, log);
    }

    public final void fbLogI(String log) {
        e9.a.p(4, log);
    }

    public final void fbLogV(String log) {
        e9.a.p(2, log);
    }

    public final void fbLogW(String log) {
        e9.a.p(5, log);
    }

    public final Integer getCommonOrientationType() {
        feedbacka feedbackaVar = this.feedbackApi;
        if (feedbackaVar != null) {
            return Integer.valueOf(feedbackaVar.feedbackd);
        }
        return null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Integer getLargeScreenOrientation() {
        feedbacka feedbackaVar = this.feedbackApi;
        if (feedbackaVar != null) {
            return Integer.valueOf(feedbackaVar.f4910feedbacke);
        }
        return null;
    }

    public final FeedbackHelper openFeedBackUpLog(Context context, UploadListener uploadListener) {
        int i9 = 0;
        n nVar = null;
        if (context != null && this.feedbackApi != null) {
            b bVar = new b(uploadListener, i9);
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            feedbacka.feedbacka(context, false, null, UrlProvider.FEEDBACK_URL);
            LogUtil.d("HeaderInterface", "setUploadListener");
            p000if.e.c = bVar;
            nVar = n.f10928a;
        }
        if (nVar == null) {
            LogUtil.e(TAG, "[openFeedBackUpLog] context must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedBackUpLogWithCode(Context context, String productCode, UploadListener uploadListener) {
        n nVar;
        if (context == null || this.feedbackApi == null) {
            nVar = null;
        } else {
            b bVar = new b(uploadListener, 1);
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            feedbacka.feedbacka(context, false, productCode, UrlProvider.FEEDBACK_URL);
            LogUtil.d("HeaderInterface", "setUploadListener");
            p000if.e.c = bVar;
            nVar = n.f10928a;
        }
        if (nVar == null) {
            LogUtil.e(TAG, "[openFeedBackUpLogWithCode] context must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedback(Activity activity) {
        n nVar = null;
        if (activity != null && this.feedbackApi != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            feedbacka.feedbacka(activity, false, null, UrlProvider.FEEDBACK_URL);
            nVar = n.f10928a;
        }
        if (nVar == null) {
            LogUtil.e(TAG, "[openFeedback] activity must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedbackRedirect(Activity activity, boolean redirect, String upgrade_product_code) {
        n nVar;
        if (activity == null || this.feedbackApi == null) {
            nVar = null;
        } else {
            feedbacka.feedbacka(activity, redirect, upgrade_product_code, UrlProvider.FEEDBACK_URL);
            nVar = n.f10928a;
        }
        if (nVar == null) {
            LogUtil.e(TAG, "[openFeedbackRedirect] context must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedbackWithCode(Activity activity, String code) {
        n nVar;
        if (activity == null || this.feedbackApi == null) {
            nVar = null;
        } else {
            CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
            feedbacka.feedbacka(activity, false, code, UrlProvider.FEEDBACK_URL);
            nVar = n.f10928a;
        }
        if (nVar == null) {
            LogUtil.e(TAG, "[openFeedbackWithCode] activity must not be null");
        }
        return this;
    }

    public final FeedbackHelper setCommonOrientationType(int type) {
        feedbacka feedbackaVar = this.feedbackApi;
        if (feedbackaVar != null) {
            feedbackaVar.feedbackd = type;
        }
        return this;
    }

    public final FeedbackHelper setImageAccessAgreeStatusListener(final ImageAccessAgreeStatusListener listener) {
        feedbacka feedbackaVar = this.feedbackApi;
        if (feedbackaVar != null) {
            feedbackaVar.feedbackc = new SoftReference<>(new feedbacka.feedbackc() { // from class: h3.a
                @Override // com.customer.feedback.sdk.feedbacka.feedbackc
                public final void feedbacka(boolean z10) {
                    FeedbackHelper.setImageAccessAgreeStatusListener$lambda$15(listener, z10);
                }
            });
        }
        return this;
    }

    public final FeedbackHelper setLargeScreenOrientation(int type) {
        feedbacka feedbackaVar = this.feedbackApi;
        if (feedbackaVar != null) {
            feedbackaVar.f4910feedbacke = type;
        }
        return this;
    }

    public final FeedbackHelper setNetworkStatusListener(final NetworkStatusListener listener) {
        feedbacka feedbackaVar = this.feedbackApi;
        if (feedbackaVar != null) {
            feedbackaVar.feedbackb = new SoftReference<>(new feedbacka.feedbackd() { // from class: h3.c
                @Override // com.customer.feedback.sdk.feedbacka.feedbackd
                public final void returnNetworkStatus(boolean z10) {
                    FeedbackHelper.setNetworkStatusListener$lambda$14(listener, z10);
                }
            });
        }
        return this;
    }

    public final FeedbackHelper openFeedbackRedirect(Activity activity, boolean redirect, String upgrade_product_code, String page) {
        n nVar;
        if (activity == null || this.feedbackApi == null) {
            nVar = null;
        } else {
            feedbacka.feedbacka(activity, redirect, upgrade_product_code, page);
            nVar = n.f10928a;
        }
        if (nVar == null) {
            LogUtil.e(TAG, "[openFeedbackRedirect] context must not be null");
        }
        return this;
    }
}
