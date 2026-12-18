package com.wave.zero.flow.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.WindowManager;
import com.nmmedit.protect.NativeUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.Hb;
import z.cgdldbywkz;
import z.rdhgeljl;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J)\u0010\u0014\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/wave/zero/flow/service/CoreTaskAgent;", "Landroid/app/Service;", "<init>", "()V", BuildConfig.FLAVOR, "ahdpsbxig", "ajtwyktop", "ajquo", "aqgh", "anhzavru", "apnge", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onCreate", BuildConfig.FLAVOR, "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "rootIntent", "onTaskRemoved", "(Landroid/content/Intent;)V", "onDestroy", "Landroid/os/Handler;", "ffxhxfettt", "Landroid/os/Handler;", "mainHandler", "Landroid/view/SurfaceView;", "fgxivodr", "Landroid/view/SurfaceView;", "keepAliveOverlay", "Landroid/view/WindowManager;", "fpekqu", "Landroid/view/WindowManager;", "overlayWindowManager", BuildConfig.FLAVOR, "fpistwzdj", "Z", "overlayUsingAccessibility", "Landroid/database/ContentObserver;", "frw", "Landroid/database/ContentObserver;", "mediaObserver", BuildConfig.FLAVOR, "ftrwp", "J", "lastMediaTrigger", "Ljava/lang/Thread;", "fubqnfu", "Ljava/lang/Thread;", "guardianThread", "futhmnkn", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoreTaskAgent extends Service {

    /* JADX INFO: renamed from: futhmnkn, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String fxjvw = "CoreTaskAgent";
    private static volatile boolean fxwdeqg;
    private static volatile CoreTaskAgent gb;

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private SurfaceView keepAliveOverlay;

    /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
    private WindowManager overlayWindowManager;

    /* JADX INFO: renamed from: fpistwzdj, reason: from kotlin metadata */
    private volatile boolean overlayUsingAccessibility;

    /* JADX INFO: renamed from: frw, reason: from kotlin metadata */
    private ContentObserver mediaObserver;

    /* JADX INFO: renamed from: ftrwp, reason: from kotlin metadata */
    private volatile long lastMediaTrigger;

    /* JADX INFO: renamed from: fubqnfu, reason: from kotlin metadata */
    private volatile Thread guardianThread;

    /* JADX INFO: renamed from: com.wave.zero.flow.service.CoreTaskAgent$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0003R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/wave/zero/flow/service/CoreTaskAgent$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "afsjusblk", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "acgpossk", "()Z", "Lcom/wave/zero/flow/service/CoreTaskAgent;", "abwuff", "()Lcom/wave/zero/flow/service/CoreTaskAgent;", "adwzbugqk", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "running", "Z", "instance", "Lcom/wave/zero/flow/service/CoreTaskAgent;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void afiwz() {
            CoreTaskAgent coreTaskAgent = CoreTaskAgent.gb;
            if (coreTaskAgent != null) {
                coreTaskAgent.ahdpsbxig();
            }
        }

        @JvmStatic
        public final CoreTaskAgent abwuff() {
            return CoreTaskAgent.gb;
        }

        @JvmStatic
        public final boolean acgpossk() {
            return CoreTaskAgent.fxwdeqg;
        }

        @JvmStatic
        public final void adwzbugqk() {
            Handler handler;
            CoreTaskAgent coreTaskAgent = CoreTaskAgent.gb;
            if (coreTaskAgent == null || (handler = coreTaskAgent.mainHandler) == null) {
                return;
            }
            handler.post(new cgdldbywkz(6));
        }

        @JvmStatic
        public final void afsjusblk(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                context.startService(new Intent(context, (Class<?>) CoreTaskAgent.class));
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("启动CoreTaskAgent失败: ", e.getMessage(), Hb.aatfw, CoreTaskAgent.fxjvw);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/wave/zero/flow/service/CoreTaskAgent$abwuff", "Landroid/database/ContentObserver;", BuildConfig.FLAVOR, "selfChange", "Landroid/net/Uri;", "uri", BuildConfig.FLAVOR, "onChange", "(ZLandroid/net/Uri;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class abwuff extends ContentObserver {
        public abwuff(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            super.onChange(selfChange, uri);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - CoreTaskAgent.this.lastMediaTrigger < 30000) {
                return;
            }
            CoreTaskAgent.this.lastMediaTrigger = jCurrentTimeMillis;
            if (PlatformAssistDaemon.INSTANCE.afiwz() == null) {
                com.wave.zero.flow.keepalive.acgpossk acgposskVar = com.wave.zero.flow.keepalive.acgpossk.aatfw;
                Context applicationContext = CoreTaskAgent.this.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                acgposskVar.abwuff(applicationContext);
            }
        }
    }

    static {
        NativeUtil.classesInit0(46);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void ahdpsbxig();

    @JvmStatic
    public static final native CoreTaskAgent ahf();

    @JvmStatic
    public static final native boolean aitdjevuve();

    @JvmStatic
    public static final native void ajdxikfuw();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void ajlywc(CoreTaskAgent coreTaskAgent);

    private final native void ajquo();

    private final native void ajtwyktop();

    @JvmStatic
    public static final native void aklt(Context context);

    private final native void anhzavru();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void ap(CoreTaskAgent coreTaskAgent);

    private final native void apnge();

    private final native void aqgh();

    @Override // android.app.Service
    public native IBinder onBind(Intent intent);

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int flags, int startId);

    @Override // android.app.Service
    public native void onTaskRemoved(Intent rootIntent);
}
