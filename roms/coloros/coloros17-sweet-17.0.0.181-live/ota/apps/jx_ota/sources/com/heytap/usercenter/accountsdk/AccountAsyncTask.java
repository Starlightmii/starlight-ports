package com.heytap.usercenter.accountsdk;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Deprecated
public abstract class AccountAsyncTask {
    private final Context mContext;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IAsyncTaskExecutor f7168b;

        /* JADX INFO: renamed from: com.heytap.usercenter.accountsdk.AccountAsyncTask$a$a, reason: collision with other inner class name */
        public class RunnableC0012a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AccountEntity f7169a;

            public RunnableC0012a(AccountEntity accountEntity) {
                this.f7169a = accountEntity;
            }

            @Override // java.lang.Runnable
            public void run() {
                AccountAsyncTask.this.onPostExecute(this.f7169a);
            }
        }

        public a(String str, IAsyncTaskExecutor iAsyncTaskExecutor) {
            this.f7167a = str;
            this.f7168b = iAsyncTaskExecutor;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            AccountEntity accountEntityDoInBackground = AccountAsyncTask.this.doInBackground(this.f7167a);
            StringBuilder sb2 = new StringBuilder("AccountAsyncTask ");
            if (accountEntityDoInBackground == null) {
                str = "entity is null";
            } else {
                str = "token is null ? = " + TextUtils.isEmpty(accountEntityDoInBackground.authToken);
            }
            sb2.append(str);
            UCLogUtil.e(sb2.toString());
            this.f7168b.runOnMainThread(new RunnableC0012a(accountEntityDoInBackground));
        }
    }

    public AccountAsyncTask(Context context, String str) {
        this.mContext = context.getApplicationContext();
        onPreExecute();
        IAsyncTaskExecutor asyncTaskExecutor = UCDispatcherManager.getInstance().getAsyncTaskExecutor();
        asyncTaskExecutor.runOnAsyncExecutor(new a(str, asyncTaskExecutor));
    }

    public AccountEntity doInBackground(String str) {
        return AccountAgent.getAccountEntity(this.mContext, str);
    }

    public abstract void onPostExecute(AccountEntity accountEntity);

    public void onPreExecute() {
    }
}
