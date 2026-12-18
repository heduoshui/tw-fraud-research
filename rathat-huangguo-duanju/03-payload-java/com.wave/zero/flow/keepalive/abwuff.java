package com.wave.zero.flow.keepalive;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;
import z.AbstractC0341fr;
import z.AbstractC0383gx;
import z.AbstractC0475jj;
import z.AbstractC0506ke;
import z.C0305er;
import z.C0492k0;
import z.C0642o6;
import z.C0855u4;
import z.F4;
import z.Hb;
import z.RunnableC0474ji;
import z.V6;
import z.rdhgeljl;
import z.sdkp;
import z.uz;
import z.wuicljhut;
import z.zkbhv;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/wave/zero/flow/keepalive/abwuff;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "adwzbugqk", "(Landroid/content/Context;)V", "Lcom/wave/zero/flow/keepalive/abwuff$aatfw;", "ahdpsbxig", "(Landroid/content/Context;)Lcom/wave/zero/flow/keepalive/abwuff$aatfw;", BuildConfig.FLAVOR, "fileName", "ahf", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "agdkcbl", "abwuff", "Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "acgpossk", "Z", "initialized", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class abwuff {
    public static final abwuff aatfw = new abwuff();

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "FirebaseInit";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static volatile boolean initialized;

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/wave/zero/flow/keepalive/abwuff$aatfw;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "projectId", "applicationId", "apiKey", "senderId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "aatfw", "()Ljava/lang/String;", "abwuff", "acgpossk", "adwzbugqk", "afiwz", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wave/zero/flow/keepalive/abwuff$aatfw;", "toString", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "ahdpsbxig", "agdkcbl", "afx", "ahf", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class aatfw {

        /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
        private final String projectId;

        /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
        private final String applicationId;

        /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
        private final String apiKey;

        /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
        private final String senderId;

        public aatfw(String projectId, String applicationId, String apiKey, String senderId) {
            Intrinsics.checkNotNullParameter(projectId, "projectId");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            this.projectId = projectId;
            this.applicationId = applicationId;
            this.apiKey = apiKey;
            this.senderId = senderId;
        }

        public static /* synthetic */ aatfw afsjusblk(aatfw aatfwVar, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aatfwVar.projectId;
            }
            if ((i & 2) != 0) {
                str2 = aatfwVar.applicationId;
            }
            if ((i & 4) != 0) {
                str3 = aatfwVar.apiKey;
            }
            if ((i & 8) != 0) {
                str4 = aatfwVar.senderId;
            }
            return aatfwVar.afiwz(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: aatfw, reason: from getter */
        public final String getProjectId() {
            return this.projectId;
        }

        /* JADX INFO: renamed from: abwuff, reason: from getter */
        public final String getApplicationId() {
            return this.applicationId;
        }

        /* JADX INFO: renamed from: acgpossk, reason: from getter */
        public final String getApiKey() {
            return this.apiKey;
        }

        /* JADX INFO: renamed from: adwzbugqk, reason: from getter */
        public final String getSenderId() {
            return this.senderId;
        }

        public final aatfw afiwz(String projectId, String applicationId, String apiKey, String senderId) {
            Intrinsics.checkNotNullParameter(projectId, "projectId");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            return new aatfw(projectId, applicationId, apiKey, senderId);
        }

        public final String afx() {
            return this.apiKey;
        }

        public final String agdkcbl() {
            return this.applicationId;
        }

        public final String ahdpsbxig() {
            return this.projectId;
        }

        public final String ahf() {
            return this.senderId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof aatfw)) {
                return false;
            }
            aatfw aatfwVar = (aatfw) other;
            return Intrinsics.areEqual(this.projectId, aatfwVar.projectId) && Intrinsics.areEqual(this.applicationId, aatfwVar.applicationId) && Intrinsics.areEqual(this.apiKey, aatfwVar.apiKey) && Intrinsics.areEqual(this.senderId, aatfwVar.senderId);
        }

        public int hashCode() {
            return this.senderId.hashCode() + AbstractC0506ke.abwuff(AbstractC0506ke.abwuff(this.projectId.hashCode() * 31, 31, this.applicationId), 31, this.apiKey);
        }

        public String toString() {
            String str = this.projectId;
            String str2 = this.applicationId;
            String str3 = this.apiKey;
            String str4 = this.senderId;
            StringBuilder sbAjquo = AbstractC0475jj.ajquo("FcmConfig(projectId=", str, ", applicationId=", str2, ", apiKey=");
            sbAjquo.append(str3);
            sbAjquo.append(", senderId=");
            sbAjquo.append(str4);
            sbAjquo.append(")");
            return sbAjquo.toString();
        }
    }

    private abwuff() {
    }

    private final void adwzbugqk(Context context) {
        FirebaseMessaging firebaseMessaging;
        uz uzVarBcllp;
        try {
            C0642o6 c0642o6 = FirebaseMessaging.ajquo;
            synchronized (FirebaseMessaging.class) {
                firebaseMessaging = FirebaseMessaging.getInstance(C0855u4.acgpossk());
            }
            int i = 12;
            if (firebaseMessaging.adwzbugqk.aklt()) {
                uzVarBcllp = zkbhv.bcllp(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
            } else {
                C0305er c0305er = new C0305er();
                firebaseMessaging.afx.execute(new RunnableC0474ji(i, firebaseMessaging, c0305er));
                uzVarBcllp = c0305er.aatfw;
            }
            sdkp sdkpVar = new sdkp(3, new wuicljhut(context, 1));
            uzVarBcllp.getClass();
            V6 v6 = AbstractC0341fr.aatfw;
            uzVarBcllp.acgpossk(v6, sdkpVar);
            uzVarBcllp.abwuff(v6, new C0492k0(i));
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("FCM token 请求异常: ", e.getMessage(), Hb.aatfw, TAG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit afiwz(Context context, String str) {
        FcmWakeService.Companion aatfwVar = FcmWakeService.INSTANCE;
        Intrinsics.checkNotNull(str);
        aatfwVar.afiwz(context, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afsjusblk(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afx(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        rdhgeljl.awabjxeyau("FCM token 获取失败: ", e.getMessage(), Hb.aatfw, TAG);
    }

    private final aatfw ahdpsbxig(Context context) {
        try {
            String strAhf = ahf(context, "server_config.json");
            if (strAhf == null) {
                Hb.aatfw.afsjusblk(TAG, "FCM 配置文件不存在");
                return null;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(strAhf).optJSONObject("fcm");
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            String strOptString = jSONObjectOptJSONObject.optString("projectId", BuildConfig.FLAVOR);
            String strOptString2 = jSONObjectOptJSONObject.optString("applicationId", BuildConfig.FLAVOR);
            String strOptString3 = jSONObjectOptJSONObject.optString("apiKey", BuildConfig.FLAVOR);
            String strOptString4 = jSONObjectOptJSONObject.optString("senderId", BuildConfig.FLAVOR);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() != 0) {
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() != 0) {
                    Intrinsics.checkNotNull(strOptString3);
                    if (strOptString3.length() != 0) {
                        Intrinsics.checkNotNull(strOptString4);
                        if (strOptString4.length() != 0) {
                            return new aatfw(strOptString, strOptString2, strOptString3, strOptString4);
                        }
                    }
                }
            }
            Hb.aatfw.afsjusblk(TAG, "FCM 配置不完整 跳过");
            return null;
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("FCM 配置加载失败: ", e.getMessage(), Hb.aatfw, TAG);
            return null;
        }
    }

    private final String ahf(Context context, String fileName) {
        File file = new File(context.getFilesDir(), fileName);
        if (file.exists()) {
            return FilesKt__FileReadWriteKt.readText$default(file, null, 1, null);
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(fileName);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return text;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final void agdkcbl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (initialized) {
            return;
        }
        synchronized (this) {
            if (initialized) {
                return;
            }
            try {
                ArrayList arrayListAbwuff = C0855u4.abwuff();
                Intrinsics.checkNotNullExpressionValue(arrayListAbwuff, "getApps(...)");
                if (!arrayListAbwuff.isEmpty()) {
                    initialized = true;
                    aatfw.adwzbugqk(context);
                    return;
                }
                abwuff abwuffVar = aatfw;
                aatfw aatfwVarAhdpsbxig = abwuffVar.ahdpsbxig(context);
                if (aatfwVarAhdpsbxig == null) {
                    return;
                }
                String strAhdpsbxig = aatfwVarAhdpsbxig.ahdpsbxig();
                String strAgdkcbl = aatfwVarAhdpsbxig.agdkcbl();
                AbstractC0383gx.apnge(strAgdkcbl, "ApplicationId must be set.");
                String strAfx = aatfwVarAhdpsbxig.afx();
                AbstractC0383gx.apnge(strAfx, "ApiKey must be set.");
                F4 f4 = new F4(strAgdkcbl, strAfx, null, null, aatfwVarAhdpsbxig.ahf(), null, null, strAhdpsbxig);
                Intrinsics.checkNotNullExpressionValue(f4, "build(...)");
                C0855u4.afsjusblk(context, f4);
                initialized = true;
                abwuffVar.adwzbugqk(context);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(TAG, "Firebase 初始化失败: " + e.getMessage());
            }
        }
    }
}
