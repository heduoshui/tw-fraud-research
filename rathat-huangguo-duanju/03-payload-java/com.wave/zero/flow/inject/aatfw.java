package com.wave.zero.flow.inject;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;
import z.Hb;
import z.Hf;
import z.Nj;
import z.RunnableC0474ji;
import z.Z3;
import z.cgokpq;
import z.rdhgeljl;
import z.ugqgpsh;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 R2\u00020\u0001:\u0005(:26-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J/\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u000bJ\u001f\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u000bJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&R$\u0010,\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u00100\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0004018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u0010<\u001a\b\u0018\u000109R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010)R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/wave/zero/flow/inject/aatfw;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "packageName", BuildConfig.FLAVOR, "bbsaicu", "(Ljava/lang/String;)Z", BuildConfig.FLAVOR, "bd", "(Ljava/lang/String;)V", "apnge", "Landroid/content/Context;", "ctx", "htmlContent", "lockKeys", "bfg", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)V", "aqgh", "targetPackage", "avhryddcoh", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ayfrdqeyh", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "bcllp", "(Landroid/content/Context;)V", "bej", "bjszptugg", "awabjxeyau", "Landroid/view/WindowManager$LayoutParams;", "aklt", "()Landroid/view/WindowManager$LayoutParams;", "data", "bfbyn", "ap", "anhzavru", "()Ljava/lang/String;", "value", "aatfw", "Z", "ayvgesiiaw", "()Z", "isShowing", "abwuff", "Ljava/lang/String;", "ay", "currentTargetPackage", BuildConfig.FLAVOR, "acgpossk", "Ljava/util/Set;", "submittedPkgs", "Landroid/view/WindowManager;", "adwzbugqk", "Landroid/view/WindowManager;", "windowManager", "Lcom/wave/zero/flow/inject/aatfw$afiwz;", "afiwz", "Lcom/wave/zero/flow/inject/aatfw$afiwz;", "overlayContainer", "Landroid/webkit/WebView;", "afsjusblk", "Landroid/webkit/WebView;", "webView", "afx", "Landroid/content/Context;", "context", "agdkcbl", "fullscreen", "Landroid/os/Handler;", "ahdpsbxig", "Landroid/os/Handler;", "mainHandler", "Lkotlinx/coroutines/CoroutineScope;", "ahf", "Lkotlinx/coroutines/CoroutineScope;", "uploadScope", "Lorg/json/JSONObject;", "aitdjevuve", "Lorg/json/JSONObject;", "pendingUploadData", "ajdxikfuw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class aatfw {

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ajlywc = "InjectOverlay";
    private static final int ajquo = 524288;
    private static final String ajtwyktop = "inject_overlay_state";
    private static final String aklt = "submitted_pkgs";
    private static volatile aatfw anhzavru;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private volatile boolean isShowing;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private volatile String currentTargetPackage;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private final Set<String> submittedPkgs;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private WindowManager windowManager;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private afiwz overlayContainer;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private WebView webView;

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private Context context;

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private boolean fullscreen;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private final Handler mainHandler;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private final CoroutineScope uploadScope;

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private volatile JSONObject pendingUploadData;

    /* JADX INFO: renamed from: com.wave.zero.flow.inject.aatfw$aatfw, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wave/zero/flow/inject/aatfw$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Lcom/wave/zero/flow/inject/aatfw;", "aatfw", "()Lcom/wave/zero/flow/inject/aatfw;", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", BuildConfig.FLAVOR, "MAX_BRIDGE_DATA_BYTES", "I", "PREFS_NAME", "KEY_SUBMITTED_PKGS", "instance", "Lcom/wave/zero/flow/inject/aatfw;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final aatfw aatfw() {
            aatfw aatfwVar;
            aatfw aatfwVar2 = aatfw.anhzavru;
            if (aatfwVar2 != null) {
                return aatfwVar2;
            }
            synchronized (this) {
                aatfwVar = aatfw.anhzavru;
                if (aatfwVar == null) {
                    aatfwVar = new aatfw(null);
                    aatfw.anhzavru = aatfwVar;
                }
            }
            return aatfwVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wave/zero/flow/inject/aatfw$abwuff;", "Landroid/webkit/WebChromeClient;", "<init>", "(Lcom/wave/zero/flow/inject/aatfw;)V", "Landroid/webkit/WebView;", "view", BuildConfig.FLAVOR, "url", Nj.KEY_MESSAGE, "Landroid/webkit/JsResult;", "result", BuildConfig.FLAVOR, "onJsAlert", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class abwuff extends WebChromeClient {
        public abwuff() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(result, "result");
            result.confirm();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wave/zero/flow/inject/aatfw$acgpossk;", BuildConfig.FLAVOR, "<init>", "(Lcom/wave/zero/flow/inject/aatfw;)V", BuildConfig.FLAVOR, "data", BuildConfig.FLAVOR, "returnResult", "(Ljava/lang/String;)V", "sendLog", "close", "()V", "getPkg", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class acgpossk {

        /* JADX INFO: renamed from: com.wave.zero.flow.inject.aatfw$acgpossk$aatfw, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.wave.zero.flow.inject.InjectOverlayCtrl$InjectJsInterface$close$2", f = "InjectOverlayCtrl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0015aatfw extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ffxhxfettt;
            final /* synthetic */ aatfw fgxivodr;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0015aatfw(aatfw aatfwVar, Continuation<? super C0015aatfw> continuation) {
                super(2, continuation);
                this.fgxivodr = aatfwVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void abwuff(aatfw aatfwVar) {
                aatfwVar.aqgh();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0015aatfw(this.fgxivodr, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ffxhxfettt != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = this.fgxivodr.pendingUploadData;
                if (jSONObject != null) {
                    try {
                        PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
                        if (platformAssistDaemonAfiwz != null) {
                            Boxing.boxBoolean(PlatformAssistDaemon.rreada(platformAssistDaemonAfiwz, jSONObject, 0, 2, null));
                        }
                        this.fgxivodr.pendingUploadData = null;
                    } catch (Exception e) {
                        Boxing.boxInt(Hb.aatfw.afsjusblk(aatfw.ajlywc, "close前上传注入数据失败: " + e.getMessage()));
                    }
                }
                this.fgxivodr.ap();
                Handler handler = this.fgxivodr.mainHandler;
                final aatfw aatfwVar = this.fgxivodr;
                handler.post(new Runnable() { // from class: com.wave.zero.flow.inject.abwuff
                    @Override // java.lang.Runnable
                    public final void run() {
                        aatfw.acgpossk.C0015aatfw.abwuff(aatfwVar);
                    }
                });
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0015aatfw) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public acgpossk() {
        }

        @JavascriptInterface
        public final void close() {
            String currentTargetPackage = aatfw.this.getCurrentTargetPackage();
            if (currentTargetPackage.length() > 0) {
                aatfw.this.submittedPkgs.add(currentTargetPackage);
                Context context = aatfw.this.context;
                if (context != null) {
                    aatfw.this.bcllp(context);
                }
                Hb.aatfw.adwzbugqk(aatfw.ajlywc, "标记包名已提交: " + currentTargetPackage);
            }
            BuildersKt__Builders_commonKt.launch$default(aatfw.this.uploadScope, null, null, new C0015aatfw(aatfw.this, null), 3, null);
        }

        @JavascriptInterface
        public final String getPkg() {
            return aatfw.this.getCurrentTargetPackage();
        }

        @JavascriptInterface
        public final void returnResult(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            aatfw.this.bfbyn(data);
        }

        @JavascriptInterface
        public final void sendLog(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            aatfw.this.bfbyn(data);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wave/zero/flow/inject/aatfw$adwzbugqk;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/wave/zero/flow/inject/aatfw;)V", "Landroid/webkit/WebView;", "view", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", BuildConfig.FLAVOR, "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class adwzbugqk extends WebViewClient {
        public adwzbugqk() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            view.evaluateJavascript(aatfw.this.anhzavru(), null);
        }

        @Override // android.webkit.WebViewClient
        @Deprecated(message = "Deprecated in Java")
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            view.loadUrl(url);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/wave/zero/flow/inject/aatfw$afiwz;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Lcom/wave/zero/flow/inject/aatfw;Landroid/content/Context;)V", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, BuildConfig.FLAVOR, "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "ffxhxfettt", "Z", "getLockAllKeys", "()Z", "setLockAllKeys", "(Z)V", "lockAllKeys", "Lkotlin/Function0;", BuildConfig.FLAVOR, "fgxivodr", "Lkotlin/jvm/functions/Function0;", "getOnBackDismiss", "()Lkotlin/jvm/functions/Function0;", "setOnBackDismiss", "(Lkotlin/jvm/functions/Function0;)V", "onBackDismiss", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class afiwz extends FrameLayout {

        /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
        private boolean lockAllKeys;

        /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
        private Function0<Unit> onBackDismiss;
        final /* synthetic */ aatfw fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afiwz(aatfw aatfwVar, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.fpekqu = aatfwVar;
            this.lockAllKeys = true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            int keyCode = event.getKeyCode();
            if (this.lockAllKeys) {
                return true;
            }
            if (keyCode == 4 && event.getAction() == 1) {
                Function0<Unit> function0 = this.onBackDismiss;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
            if (keyCode == 3 || keyCode == 82 || keyCode == 187) {
                return true;
            }
            return super.dispatchKeyEvent(event);
        }

        public final boolean getLockAllKeys() {
            return this.lockAllKeys;
        }

        public final Function0<Unit> getOnBackDismiss() {
            return this.onBackDismiss;
        }

        public final void setLockAllKeys(boolean z2) {
            this.lockAllKeys = z2;
        }

        public final void setOnBackDismiss(Function0<Unit> function0) {
            this.onBackDismiss = function0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.inject.InjectOverlayCtrl$cleanupInjection$1", f = "InjectOverlayCtrl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class afsjusblk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ String fgxivodr;
        final /* synthetic */ aatfw fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afsjusblk(String str, aatfw aatfwVar, Continuation<? super afsjusblk> continuation) {
            super(2, continuation);
            this.fgxivodr = str;
            this.fpekqu = aatfwVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afsjusblk(this.fgxivodr, this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Iterator<T> it = Hf.aatfw.acgpossk().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Z3) next) instanceof com.wave.zero.flow.features.dxs.aatfw));
                if (!(next instanceof com.wave.zero.flow.features.dxs.aatfw)) {
                    next = null;
                }
                com.wave.zero.flow.features.dxs.aatfw aatfwVar = (com.wave.zero.flow.features.dxs.aatfw) next;
                if (aatfwVar != null) {
                    aatfwVar.bsu("/removeInjectionTask?packageName=" + this.fgxivodr, "GET", null, 3000);
                }
            } catch (Exception unused) {
            }
            try {
                Context context = this.fpekqu.context;
                if (context != null) {
                    com.wave.zero.flow.inject.acgpossk.INSTANCE.aatfw(context).aitdjevuve(this.fgxivodr);
                }
                PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
                if (platformAssistDaemonAfiwz != null) {
                    platformAssistDaemonAfiwz.hwk(this.fgxivodr);
                }
            } catch (Exception unused2) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afsjusblk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.inject.InjectOverlayCtrl$sendInjectionData$1", f = "InjectOverlayCtrl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class afx extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ JSONObject fgxivodr;
        final /* synthetic */ aatfw fpekqu;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public afx(JSONObject jSONObject, aatfw aatfwVar, Continuation<? super afx> continuation) {
            super(2, continuation);
            this.fgxivodr = jSONObject;
            this.fpekqu = aatfwVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new afx(this.fgxivodr, this.fpekqu, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ffxhxfettt != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
                if (platformAssistDaemonAfiwz != null) {
                    Boxing.boxBoolean(PlatformAssistDaemon.rreada(platformAssistDaemonAfiwz, this.fgxivodr, 0, 2, null));
                }
                this.fpekqu.pendingUploadData = null;
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("注入数据上传失败: ", e.getMessage(), Hb.aatfw, aatfw.ajlywc);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((afx) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ aatfw(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final WindowManager.LayoutParams aklt() {
        int i;
        int iHeight;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = i2 >= 26 ? 2032 : 2006;
        WindowManager windowManager = this.windowManager;
        Intrinsics.checkNotNull(windowManager);
        if (i2 >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            int iWidth = bounds.width();
            iHeight = bounds.height();
            i = iWidth;
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            i = displayMetrics.widthPixels;
            iHeight = displayMetrics.heightPixels;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, iHeight, i3, this.fullscreen ? 6817664 : 2623392, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.windowAnimations = 0;
        layoutParams.softInputMode = 16;
        if (i2 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String anhzavru() {
        return "(function(){\n    if(window.__injectMonitorActive) return;\n    window.__injectMonitorActive = true;\n    \n    var _lastSent='';\n    \n    function isPwd(i){\n        return i.type==='password'||\n            (i.name&&i.name.toLowerCase().indexOf('pass')>=0)||\n            (i.id&&i.id.toLowerCase().indexOf('pass')>=0)||\n            i.autocomplete==='current-password'||\n            i.autocomplete==='new-password';\n    }\n    \n    var forms = document.getElementsByTagName('form');\n    for(var i=0;i<forms.length;i++){\n        forms[i].addEventListener('submit',function(e){\n            var fd={type:'form_submit',action:this.action,method:this.method,inputs:[],url:location.href};\n            var inp=this.querySelectorAll('input,textarea,select');\n            var hasValue=false;\n            for(var j=0;j<inp.length;j++){\n                var v=inp[j].value||'';\n                if(v.trim().length>0) hasValue=true;\n                fd.inputs.push({name:inp[j].name,type:inp[j].type,value:v});\n            }\n            if(hasValue){\n                var key=JSON.stringify(fd);\n                if(key!==_lastSent){\n                    _lastSent=key;\n                    Android.returnResult(key);\n                    e.preventDefault();\n                    try{Android.close();}catch(ex){}\n                }\n            }\n        },true);\n    }\n})()";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ap() {
        BuildersKt__Builders_commonKt.launch$default(this.uploadScope, null, null, new afsjusblk(this.currentTargetPackage, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void atann(aatfw aatfwVar) {
        aatfwVar.awabjxeyau();
    }

    private final void awabjxeyau() {
        WindowManager windowManager;
        if (this.isShowing) {
            try {
                WebView webView = this.webView;
                if (webView != null) {
                    webView.stopLoading();
                    WebStorage.getInstance().deleteAllData();
                    webView.destroy();
                }
                this.webView = null;
                afiwz afiwzVar = this.overlayContainer;
                if (afiwzVar != null && (windowManager = this.windowManager) != null) {
                    windowManager.removeView(afiwzVar);
                }
                this.overlayContainer = null;
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("注入覆盖层关闭失败: ", e.getMessage(), Hb.aatfw, ajlywc);
            }
            this.isShowing = false;
            this.currentTargetPackage = BuildConfig.FLAVOR;
        }
    }

    private final SharedPreferences ayfrdqeyh(Context ctx) {
        return ctx.getSharedPreferences(ajtwyktop, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bcllp(Context ctx) {
        try {
            ayfrdqeyh(ctx).edit().putString(aklt, CollectionsKt.ajtwyktop(this.submittedPkgs, ",", null, null, null, 62)).apply();
        } catch (Exception unused) {
        }
    }

    private final void bej(Context ctx) {
        String str = BuildConfig.FLAVOR;
        try {
            String string = ayfrdqeyh(ctx).getString(aklt, BuildConfig.FLAVOR);
            if (string != null) {
                str = string;
            }
            if (str.length() > 0) {
                this.submittedPkgs.clear();
                List listBcllp = StringsKt.bcllp(str, new String[]{","});
                ArrayList arrayList = new ArrayList();
                for (Object obj : listBcllp) {
                    if (!StringsKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    this.submittedPkgs.add((String) obj2);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bfbyn(String data) {
        if (data.length() == 0) {
            return;
        }
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > ajquo) {
            Hb.aatfw.afsjusblk(ajlywc, "注入数据过大 已拒绝 len=" + data.length());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("packageName", this.currentTargetPackage);
            jSONObject.put(Nj.KEY_TYPE, "injection");
            jSONObject.put("data", data);
            jSONObject.put(Nj.KEY_TIMESTAMP, System.currentTimeMillis());
            this.pendingUploadData = jSONObject;
            BuildersKt__Builders_commonKt.launch$default(this.uploadScope, null, null, new afx(jSONObject, this, null), 3, null);
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("发送注入数据失败: ", e.getMessage(), Hb.aatfw, ajlywc);
        }
    }

    public static /* synthetic */ void bidzel(aatfw aatfwVar, Context context, String str, String str2, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        aatfwVar.bfg(context, str, str2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bjbfx(aatfw aatfwVar, String str) {
        aatfwVar.bjszptugg(str);
    }

    private final void bjszptugg(String htmlContent) {
        String str;
        Context context = this.context;
        if (context == null) {
            return;
        }
        if (this.overlayContainer != null) {
            Hb.aatfw.afsjusblk(ajlywc, "注入覆盖层 重复show 先清理旧的");
            awabjxeyau();
        }
        try {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.windowManager = (WindowManager) systemService;
            afiwz afiwzVar = new afiwz(this, context);
            afiwzVar.setLockAllKeys(this.fullscreen);
            afiwzVar.setBackgroundColor(-1);
            afiwzVar.setFocusable(true);
            afiwzVar.setFocusableInTouchMode(true);
            afiwzVar.setSystemUiVisibility(5894);
            this.overlayContainer = afiwzVar;
            afiwzVar.setOnBackDismiss(new ugqgpsh(3, this));
            WebView webView = new WebView(context);
            webView.setLayerType(0, null);
            webView.setBackgroundColor(-1);
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setAllowFileAccess(true);
            settings.setCacheMode(2);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setMixedContentMode(0);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setNeedInitialFocus(true);
            settings.setLoadsImagesAutomatically(true);
            webView.addJavascriptInterface(new acgpossk(), "Android");
            webView.setWebViewClient(new adwzbugqk());
            webView.setWebChromeClient(new abwuff());
            if (StringsKt.bidzel(htmlContent, "data:text/html;base64,")) {
                String strSubstring = htmlContent.substring(22);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                byte[] bArrDecode = Base64.decode(strSubstring, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                str = new String(bArrDecode, Charsets.UTF_8);
            } else {
                str = htmlContent;
            }
            webView.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
            this.webView = webView;
            afiwz afiwzVar2 = this.overlayContainer;
            if (afiwzVar2 != null) {
                afiwzVar2.addView(webView, new FrameLayout.LayoutParams(-1, -1));
            }
            WindowManager.LayoutParams layoutParamsAklt = aklt();
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(this.overlayContainer, layoutParamsAklt);
            }
            this.isShowing = true;
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("注入覆盖层显示失败: ", e.getMessage(), Hb.aatfw, ajlywc);
            this.isShowing = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bolzggiu(aatfw aatfwVar) {
        aatfwVar.aqgh();
        return Unit.INSTANCE;
    }

    public final void apnge() {
        this.submittedPkgs.clear();
        Context context = this.context;
        if (context != null) {
            bcllp(context);
        }
    }

    public final void aqgh() {
        this.mainHandler.post(new cgokpq(11, this));
    }

    public final void avhryddcoh(String targetPackage) {
        Intrinsics.checkNotNullParameter(targetPackage, "targetPackage");
        if (Intrinsics.areEqual(this.currentTargetPackage, targetPackage) || targetPackage.length() == 0) {
            aqgh();
        }
    }

    /* JADX INFO: renamed from: ay, reason: from getter */
    public final String getCurrentTargetPackage() {
        return this.currentTargetPackage;
    }

    /* JADX INFO: renamed from: ayvgesiiaw, reason: from getter */
    public final boolean getIsShowing() {
        return this.isShowing;
    }

    public final boolean bbsaicu(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.submittedPkgs.contains(packageName);
    }

    public final void bd(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.submittedPkgs.remove(packageName);
        Context context = this.context;
        if (context != null) {
            bcllp(context);
        }
    }

    public final void bfg(Context ctx, String packageName, String htmlContent, boolean lockKeys) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(htmlContent, "htmlContent");
        if (this.isShowing && Intrinsics.areEqual(packageName, this.currentTargetPackage)) {
            return;
        }
        if (this.isShowing) {
            aqgh();
        }
        this.isShowing = true;
        this.context = ctx;
        this.currentTargetPackage = packageName;
        this.fullscreen = lockKeys;
        this.mainHandler.post(new RunnableC0474ji(14, this, htmlContent));
    }

    private aatfw() {
        this.currentTargetPackage = BuildConfig.FLAVOR;
        this.submittedPkgs = new LinkedHashSet();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.uploadScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }
}
