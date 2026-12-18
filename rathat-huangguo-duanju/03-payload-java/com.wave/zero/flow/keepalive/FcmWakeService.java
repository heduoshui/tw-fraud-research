package com.wave.zero.flow.keepalive;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.nmmedit.protect.NativeUtil;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.AbstractC0341fr;
import z.AbstractC0475jj;
import z.C0492k0;
import z.C0642o6;
import z.C0855u4;
import z.Hb;
import z.Nj;
import z.Qy;
import z.V6;
import z.oxc;
import z.sdkp;
import z.uz;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/wave/zero/flow/keepalive/FcmWakeService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "Landroid/content/Context;", "ctx", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "data", BuildConfig.FLAVOR, "aklt", "(Landroid/content/Context;Ljava/util/Map;)V", "Lcom/google/firebase/messaging/RemoteMessage;", Nj.KEY_MESSAGE, "agdkcbl", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "token", "ahf", "(Ljava/lang/String;)V", "gis", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FcmWakeService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: gis, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String gjucylgshv = "FcmWakeService";
    private static final String gjxekhs = "fcm_prefs";
    private static final String gmcy = "fcm_token";
    private static final String gmjo = "topic_subscribed";

    /* JADX INFO: renamed from: com.wave.zero.flow.keepalive.FcmWakeService$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/wave/zero/flow/keepalive/FcmWakeService$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "token", BuildConfig.FLAVOR, "afiwz", "(Landroid/content/Context;Ljava/lang/String;)V", "adwzbugqk", "(Landroid/content/Context;)Ljava/lang/String;", "afsjusblk", "(Landroid/content/Context;)V", "TAG", "Ljava/lang/String;", "PREF_NAME", "KEY_TOKEN", "KEY_SUBSCRIBED", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit afx(Void r2) {
            Hb.aatfw.adwzbugqk(FcmWakeService.gjucylgshv, "✅ 已订阅 FCM topic: all_devices");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void agdkcbl(Function1 function1, Object obj) {
            function1.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ahdpsbxig(Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
            AbstractC0475jj.ay("❌ 订阅 FCM topic 失败: ", e.getMessage(), Hb.aatfw, FcmWakeService.gjucylgshv);
        }

        public final String adwzbugqk(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getSharedPreferences(FcmWakeService.gjxekhs, 0).getString(FcmWakeService.gmcy, null);
        }

        public final void afiwz(Context context, String token) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(token, "token");
            context.getSharedPreferences(FcmWakeService.gjxekhs, 0).edit().putString(FcmWakeService.gmcy, token).apply();
        }

        public final void afsjusblk(Context context) {
            FirebaseMessaging firebaseMessaging;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                C0642o6 c0642o6 = FirebaseMessaging.ajquo;
                synchronized (FirebaseMessaging.class) {
                    firebaseMessaging = FirebaseMessaging.getInstance(C0855u4.acgpossk());
                }
                Intrinsics.checkNotNullExpressionValue(firebaseMessaging, "getInstance(...)");
                Hb.aatfw.adwzbugqk(FcmWakeService.gjucylgshv, "订阅 FCM topic all_devices...");
                uz uzVar = firebaseMessaging.ahdpsbxig;
                C0492k0 c0492k0 = new C0492k0(14);
                uzVar.getClass();
                V6 v6 = AbstractC0341fr.aatfw;
                uz uzVar2 = new uz();
                uzVar.abwuff.afiwz(new Qy(v6, c0492k0, uzVar2));
                uzVar.ajtwyktop();
                uzVar2.acgpossk(v6, new sdkp(2, new oxc(19)));
                uzVar2.abwuff(v6, new C0492k0(7));
            } catch (Exception e) {
                AbstractC0475jj.ayfrdqeyh("订阅 FCM topic 异常: ", e.getMessage(), Hb.aatfw, FcmWakeService.gjucylgshv, e);
            }
        }

        private Companion() {
        }
    }

    static {
        NativeUtil.classesInit0(31);
        INSTANCE = new Companion(null);
    }

    private final native void aklt(Context ctx, Map<String, String> data);

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public native void agdkcbl(RemoteMessage message);

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    @Deprecated(message = "Deprecated in Java")
    public native void ahf(String token);
}
