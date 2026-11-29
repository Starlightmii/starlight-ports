package g4;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.c0;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class v extends z4.b implements com.google.android.gms.common.api.g, com.google.android.gms.common.api.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k4.b f9136h = y4.b.f13654a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.common.f f9138b;
    public final k4.b c = f9136h;
    public final Set d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f9139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z4.a f9140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f9141g;

    public v(Context context, com.google.android.gms.internal.common.f fVar, c0 c0Var) {
        this.f9137a = context;
        this.f9138b = fVar;
        this.f9139e = c0Var;
        this.d = (Set) c0Var.f716a;
    }

    @Override // com.google.android.gms.common.api.g
    public final void a(int i9) {
        p pVar = this.f9141g;
        n nVar = (n) ((e) pVar.f9127f).f9100j.get((a) pVar.c);
        if (nVar != null) {
            if (nVar.f9117i) {
                nVar.p(new ConnectionResult(17, null, null));
            } else {
                nVar.a(i9);
            }
        }
    }

    @Override // com.google.android.gms.common.api.g
    public final void b() {
        GoogleSignInAccount googleSignInAccountK;
        z4.a aVar = this.f9140f;
        aVar.getClass();
        try {
            aVar.f13716z.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = aVar.c;
                ReentrantLock reentrantLock = d4.a.c;
                i4.l.d(context);
                ReentrantLock reentrantLock2 = d4.a.c;
                reentrantLock2.lock();
                try {
                    if (d4.a.d == null) {
                        d4.a.d = new d4.a(context.getApplicationContext());
                    }
                    d4.a aVar2 = d4.a.d;
                    reentrantLock2.unlock();
                    String strA = aVar2.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        String strA2 = aVar2.a("googleSignInAccount:" + strA);
                        if (strA2 != null) {
                            try {
                                googleSignInAccountK = GoogleSignInAccount.k(strA2);
                            } catch (JSONException unused) {
                                googleSignInAccountK = null;
                            }
                        }
                    }
                    googleSignInAccountK = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountK = null;
            }
            Integer num = aVar.B;
            i4.l.d(num);
            zat zatVar = new zat(2, account, num.intValue(), googleSignInAccountK);
            z4.c cVar = (z4.c) aVar.q();
            zai zaiVar = new zai(1, zatVar);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(cVar.c);
            int i9 = v4.b.f13362a;
            parcelObtain.writeInt(1);
            zaiVar.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(asBinder());
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                cVar.f5205b.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e3) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                zab(new zak(1, new ConnectionResult(8, null, null), null));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e3);
            }
        }
    }

    @Override // com.google.android.gms.common.api.h
    public final void c(ConnectionResult connectionResult) {
        this.f9141g.f(connectionResult);
    }

    @Override // com.google.android.gms.signin.internal.zae
    public final void zab(zak zakVar) {
        this.f9138b.post(new a5.e(19, this, zakVar));
    }
}
