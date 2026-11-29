package com.google.android.gms.auth.api.signin;

import a4.a;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.msp.okipc.Constants;
import i4.l;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4988b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f4990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f4994j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f4995p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f4996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashSet f4997s = new HashSet();

    public GoogleSignInAccount(int i9, String str, String str2, String str3, String str4, Uri uri, String str5, long j2, String str6, ArrayList arrayList, String str7, String str8) {
        this.f4987a = i9;
        this.f4988b = str;
        this.c = str2;
        this.d = str3;
        this.f4989e = str4;
        this.f4990f = uri;
        this.f4991g = str5;
        this.f4992h = j2;
        this.f4993i = str6;
        this.f4994j = arrayList;
        this.f4995p = str7;
        this.f4996r = str8;
    }

    public static GoogleSignInAccount k(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j2 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            hashSet.add(new Scope(1, jSONArray.getString(i9)));
        }
        String strOptString2 = jSONObject.optString(Constants.ID);
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        l.c(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j2, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f4991g = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (googleSignInAccount.f4993i.equals(this.f4993i)) {
            HashSet hashSet = new HashSet(googleSignInAccount.f4994j);
            hashSet.addAll(googleSignInAccount.f4997s);
            HashSet hashSet2 = new HashSet(this.f4994j);
            hashSet2.addAll(this.f4997s);
            if (hashSet.equals(hashSet2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f4993i.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f4994j);
        hashSet.addAll(this.f4997s);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4987a);
        s4.a.d0(parcel, 2, this.f4988b, false);
        s4.a.d0(parcel, 3, this.c, false);
        s4.a.d0(parcel, 4, this.d, false);
        s4.a.d0(parcel, 5, this.f4989e, false);
        s4.a.c0(parcel, 6, this.f4990f, i9, false);
        s4.a.d0(parcel, 7, this.f4991g, false);
        s4.a.h0(parcel, 8, 8);
        parcel.writeLong(this.f4992h);
        s4.a.d0(parcel, 9, this.f4993i, false);
        s4.a.g0(parcel, 10, this.f4994j, false);
        s4.a.d0(parcel, 11, this.f4995p, false);
        s4.a.d0(parcel, 12, this.f4996r, false);
        s4.a.j0(parcel, iI0);
    }
}
