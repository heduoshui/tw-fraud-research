package com.wave.zero.flow.features.credential;

import android.R;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import com.nmmedit.protect.NativeUtil;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.AbstractC0227ck;
import z.AbstractC0475jj;
import z.AbstractC0824t9;
import z.Hb;
import z.Nj;
import z.cgokpq;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0017¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0014¢\u0006\u0004\b%\u0010\u0003R\u0016\u0010(\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010/\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/wave/zero/flow/features/credential/CredentialPromptActivity;", "Landroid/app/Activity;", "<init>", "()V", BuildConfig.FLAVOR, "apnge", "aqgh", "Lkotlin/Triple;", BuildConfig.FLAVOR, "ajtwyktop", "()Lkotlin/Triple;", BuildConfig.FLAVOR, Nj.KEY_SUCCESS, "anhzavru", "(Z)V", "ajquo", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", BuildConfig.FLAVOR, "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onBackPressed", "onDestroy", "ffxhxfettt", "I", "credentialType", "fgxivodr", "Z", "hasTriggeredAuth", "fpekqu", "biometricFailed", "fpistwzdj", "retryCount", "Landroid/os/CancellationSignal;", "frw", "Landroid/os/CancellationSignal;", "cancellationSignal", "Landroid/os/Handler;", "ftrwp", "Landroid/os/Handler;", "handler", "aklt", "()Z", "isServiceProcess", "fubqnfu", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CredentialPromptActivity extends Activity {

    /* JADX INFO: renamed from: fubqnfu, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String futhmnkn = "密码验证页";
    public static final int fxjvw = 0;
    public static final int fxwdeqg = 1;
    private static final String gb = "credential_type";
    private static final int gbvwwj = 1001;
    private static final String gcgoe;
    private static final int gel = 19999;
    private static final String gfwbnhvti = "Google Services";
    private static final Object ggoctv;
    private static volatile Function1<? super Boolean, Unit> gi;
    private static final AtomicBoolean gis;
    private static volatile boolean gjucylgshv;
    private static volatile boolean gjxekhs;
    private static volatile long gmcy;

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private int credentialType;

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private boolean hasTriggeredAuth;

    /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
    private boolean biometricFailed;

    /* JADX INFO: renamed from: fpistwzdj, reason: from kotlin metadata */
    private int retryCount;

    /* JADX INFO: renamed from: frw, reason: from kotlin metadata */
    private CancellationSignal cancellationSignal;

    /* JADX INFO: renamed from: ftrwp, reason: from kotlin metadata */
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.wave.zero.flow.features.credential.CredentialPromptActivity$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R?\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R$\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0014R\u0014\u0010-\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u00100\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\u0014R\u0014\u00101\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010.R\u0014\u00102\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00103\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010\u0014R\u0014\u00104\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/wave/zero/flow/features/credential/CredentialPromptActivity$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, Nj.KEY_TYPE, BuildConfig.FLAVOR, "afx", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Lkotlin/Function1;", BuildConfig.FLAVOR, "callback", "ahf", "(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)Z", BuildConfig.FLAVOR, "ACTION_BIOMETRIC_PROMPT_SHOWN", "Ljava/lang/String;", "abwuff", "()Ljava/lang/String;", "Lkotlin/ParameterName;", Nj.KEY_NAME, Nj.KEY_SUCCESS, "onCredentialVerified", "Lkotlin/jvm/functions/Function1;", "afiwz", "()Lkotlin/jvm/functions/Function1;", "ahdpsbxig", "(Lkotlin/jvm/functions/Function1;)V", "value", "noPasswordSet", "Z", "adwzbugqk", "()Z", "promptActuallyShown", "afsjusblk", BuildConfig.FLAVOR, "launchTime", "J", "acgpossk", "()J", "TAG", "TYPE_APP", "I", "TYPE_UPDATE", "EXTRA_TYPE", "REQUEST_CODE_CONFIRM", "NOTIFICATION_ID", "CHANNEL_NAME", Nj.ACT_LOCK, "Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasNotifiedResult", "Ljava/util/concurrent/atomic/AtomicBoolean;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void afx(Context context, Intent intent, int type) {
            try {
                Object systemService = context.getSystemService("notification");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationManager notificationManager = (NotificationManager) systemService;
                int i = Build.VERSION.SDK_INT;
                if (i >= 26) {
                    AbstractC0824t9.anhzavru();
                    NotificationChannel notificationChannelAfiwz = AbstractC0227ck.afiwz();
                    notificationChannelAfiwz.setDescription(BuildConfig.FLAVOR);
                    notificationChannelAfiwz.setSound(null, null);
                    notificationChannelAfiwz.enableVibration(false);
                    notificationChannelAfiwz.setShowBadge(false);
                    notificationChannelAfiwz.setLockscreenVisibility(-1);
                    if (i >= 29) {
                        notificationChannelAfiwz.setAllowBubbles(false);
                    }
                    notificationManager.createNotificationChannel(notificationChannelAfiwz);
                }
                Notification notificationBuild = AbstractC0227ck.adwzbugqk(context).setSmallIcon(R.drawable.ic_lock_lock).setContentTitle("Google Play services").setContentText("                    ").setAutoCancel(true).setVisibility(-1).setFullScreenIntent(PendingIntent.getActivity(context, type + 7000, intent, 201326592), true).build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                notificationManager.notify(CredentialPromptActivity.gel, notificationBuild);
                new Handler(Looper.getMainLooper()).postDelayed(new cgokpq(8, notificationManager), 3000L);
            } catch (Exception e) {
                AbstractC0475jj.ay("所有启动方式均失败: ", e.getMessage(), Hb.aatfw, CredentialPromptActivity.futhmnkn);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void agdkcbl(NotificationManager notificationManager) {
            try {
                notificationManager.cancel(CredentialPromptActivity.gel);
            } catch (Exception unused) {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean aitdjevuve(Companion companion, Context context, int i, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            if ((i2 & 4) != 0) {
                function1 = null;
            }
            return companion.ahf(context, i, function1);
        }

        public final String abwuff() {
            return CredentialPromptActivity.gcgoe;
        }

        public final long acgpossk() {
            return CredentialPromptActivity.gmcy;
        }

        public final boolean adwzbugqk() {
            return CredentialPromptActivity.gjucylgshv;
        }

        public final Function1<Boolean, Unit> afiwz() {
            return CredentialPromptActivity.gi;
        }

        public final boolean afsjusblk() {
            return CredentialPromptActivity.gjxekhs;
        }

        public final void ahdpsbxig(Function1<? super Boolean, Unit> function1) {
            CredentialPromptActivity.gi = function1;
        }

        public final boolean ahf(Context context, int type, Function1<? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Hb hb = Hb.aatfw;
            String simpleName = context.getClass().getSimpleName();
            int i = Build.VERSION.SDK_INT;
            hb.adwzbugqk(CredentialPromptActivity.futhmnkn, "启动验证 上下文=" + simpleName + " 类型=" + type + " API=" + i);
            synchronized (CredentialPromptActivity.ggoctv) {
                CredentialPromptActivity.gjucylgshv = false;
                CredentialPromptActivity.gis.set(false);
                CredentialPromptActivity.gjxekhs = false;
                CredentialPromptActivity.gmcy = System.currentTimeMillis();
                CredentialPromptActivity.INSTANCE.ahdpsbxig(callback);
                Unit unit = Unit.INSTANCE;
            }
            try {
                Intent intent = new Intent(context, (Class<?>) CredentialPromptActivity.class);
                intent.putExtra(CredentialPromptActivity.gb, type);
                intent.addFlags(268435456);
                if (i >= 31) {
                    PendingIntent.getActivity(context, type + 8000, intent, 201326592).send();
                    return true;
                }
                context.startActivity(intent);
                return true;
            } catch (Exception e) {
                Hb.aatfw.afsjusblk(CredentialPromptActivity.futhmnkn, "启动异常: " + e.getMessage());
                synchronized (CredentialPromptActivity.ggoctv) {
                    CredentialPromptActivity.INSTANCE.ahdpsbxig(null);
                    Unit unit2 = Unit.INSTANCE;
                    if (callback != null) {
                        callback.invoke(Boolean.FALSE);
                    }
                    return false;
                }
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/wave/zero/flow/features/credential/CredentialPromptActivity$abwuff", "Landroid/hardware/biometrics/BiometricPrompt$AuthenticationCallback;", "Landroid/hardware/biometrics/BiometricPrompt$AuthenticationResult;", "result", BuildConfig.FLAVOR, "onAuthenticationSucceeded", "(Landroid/hardware/biometrics/BiometricPrompt$AuthenticationResult;)V", "onAuthenticationFailed", "()V", BuildConfig.FLAVOR, "errorCode", BuildConfig.FLAVOR, "errString", "onAuthenticationError", "(ILjava/lang/CharSequence;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class abwuff extends BiometricPrompt$AuthenticationCallback {
        public abwuff() {
        }

        public void onAuthenticationError(int errorCode, CharSequence errString) {
            Hb.aatfw.afsjusblk(CredentialPromptActivity.futhmnkn, "生物识别验证错误 错误码=" + errorCode + " 信息=" + ((Object) errString));
            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
            if (platformAssistDaemonAfiwz != null) {
                platformAssistDaemonAfiwz.oqmrsct();
            }
            if (errorCode == 14) {
                CredentialPromptActivity.gjucylgshv = true;
            }
            CredentialPromptActivity.this.ajquo(false);
        }

        public void onAuthenticationFailed() {
            try {
                aatfw.aatfw.iok();
            } catch (Exception unused) {
            }
        }

        public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
            int authenticationType = -1;
            if (Build.VERSION.SDK_INT >= 30 && result != null) {
                authenticationType = result.getAuthenticationType();
            }
            Hb.aatfw.adwzbugqk(CredentialPromptActivity.futhmnkn, "生物识别验证成功 认证类型=" + authenticationType);
            PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
            if (platformAssistDaemonAfiwz != null) {
                platformAssistDaemonAfiwz.oqmrsct();
            }
            try {
                aatfw.aatfw.jomdsqhrr();
            } catch (Exception unused) {
            }
            if (authenticationType == 2) {
                Hb.aatfw.afsjusblk(CredentialPromptActivity.futhmnkn, "用户通过生物识别验证 未输入密码");
                try {
                    aatfw.aatfw.imrdzzeq(CredentialPromptActivity.this);
                } catch (Exception unused2) {
                }
            }
            CredentialPromptActivity.this.ajquo(true);
        }
    }

    static {
        NativeUtil.classesInit0(7);
        INSTANCE = new Companion(null);
        gcgoe = "com.wave.zero.flow.BIOMETRIC_PROMPT_SHOWN";
        ggoctv = new Object();
        gis = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void ajquo(boolean success);

    private final native Triple<String, String, String> ajtwyktop();

    private final native boolean aklt();

    private final native void anhzavru(boolean success);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void ap(CredentialPromptActivity credentialPromptActivity);

    private final native void apnge();

    private final native void aqgh();

    @Override // android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, Intent data);

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "onBackPressedDispatcher", imports = {}))
    public native void onBackPressed();

    @Override // android.app.Activity
    public native void onCreate(Bundle savedInstanceState);

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int keyCode, KeyEvent event);

    @Override // android.app.Activity
    public native void onNewIntent(Intent intent);

    @Override // android.app.Activity
    public native void onResume();
}
