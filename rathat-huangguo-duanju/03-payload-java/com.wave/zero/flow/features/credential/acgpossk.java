package com.wave.zero.flow.features.credential;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.conscrypt.BuildConfig;
import z.C0205bx;
import z.C0439ii;
import z.C0466ja;
import z.C0502ka;
import z.Eb;
import z.J0;
import z.Jb;
import z.K0;
import z.Nj;
import z.Vo;
import z.rdhgeljl;
import z.udbzp;
import z.wsyqfqhirz;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0010\u0007\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00122\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0011J\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J%\u0010 \u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012H\u0002¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012H\u0002¢\u0006\u0004\b\"\u0010!J'\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\n\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0012H\u0002¢\u0006\u0004\b&\u0010'J'\u0010+\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002000/H\u0002¢\u0006\u0004\b1\u00102JC\u00107\u001a\b\u0012\u0004\u0012\u0002000\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00182\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u0018H\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020#2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0013H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010G\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020#2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020#H\u0002¢\u0006\u0004\bL\u0010MJ\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010K\u001a\u00020#H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00062\u0006\u0010P\u001a\u00020#2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\u00062\u0006\u0010S\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010V\u001a\u00020\u00062\u0006\u0010P\u001a\u00020#2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010RJ\u001f\u0010W\u001a\u00020\u00062\u0006\u0010P\u001a\u00020#2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010RJ\u0019\u0010X\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\bX\u0010.J\u0019\u0010Z\u001a\u0004\u0018\u00010%2\u0006\u0010Y\u001a\u00020%H\u0002¢\u0006\u0004\bZ\u0010.J'\u0010\\\u001a\u00020\u00062\u0006\u0010P\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\\\u0010]J)\u0010`\u001a\u0004\u0018\u00010%2\u0006\u0010Y\u001a\u00020%2\u0006\u0010^\u001a\u00020#2\u0006\u0010_\u001a\u00020#H\u0002¢\u0006\u0004\b`\u0010aJ)\u0010c\u001a\u0004\u0018\u00010%2\u0006\u0010Y\u001a\u00020%2\u0006\u0010b\u001a\u00020#2\u0006\u0010_\u001a\u00020#H\u0002¢\u0006\u0004\bc\u0010aJ!\u0010e\u001a\u00020\u000b2\b\u0010d\u001a\u0004\u0018\u00010%2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bk\u0010jJ\u0017\u0010l\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bl\u0010jJ\u0017\u0010m\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020%H\u0002¢\u0006\u0004\bm\u0010nJ!\u0010o\u001a\u0004\u0018\u00010%2\u0006\u0010Y\u001a\u00020%2\u0006\u0010b\u001a\u00020#H\u0002¢\u0006\u0004\bo\u0010pJ'\u0010t\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010r\u001a\u00020q2\u0006\u0010s\u001a\u00020qH\u0002¢\u0006\u0004\bt\u0010uJ#\u0010v\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020\u0013H\u0002¢\u0006\u0004\bv\u0010wJ\u0019\u0010x\u001a\u0004\u0018\u00010%2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bx\u0010yJ\u0019\u0010z\u001a\u0004\u0018\u00010%2\u0006\u0010Y\u001a\u00020%H\u0002¢\u0006\u0004\bz\u0010.J#\u0010{\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020\u0013H\u0002¢\u0006\u0004\b{\u0010wR\u0014\u0010~\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b|\u0010}¨\u0006\u007f"}, d2 = {"Lcom/wave/zero/flow/features/credential/acgpossk;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "agdkcbl", "(Landroid/content/Context;)Z", "Lcom/wave/zero/flow/service/PlatformAssistDaemon;", NotificationCompat.CATEGORY_SERVICE, BuildConfig.FLAVOR, "cl", "(Landroid/content/Context;Lcom/wave/zero/flow/service/PlatformAssistDaemon;)V", "Lcom/wave/zero/flow/features/credential/aatfw$aatfw;", "cipher", "ahdpsbxig", "(Lcom/wave/zero/flow/features/credential/aatfw$aatfw;Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Z", BuildConfig.FLAVOR, BuildConfig.FLAVOR, com.wave.zero.flow.features.credential.aatfw.CIPHER_TYPE_PATTERN, "ck", "(Ljava/util/List;Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Z", "cio", "Landroid/graphics/Rect;", "bounds", "Landroid/graphics/PointF;", "bjszptugg", "(Landroid/graphics/Rect;Ljava/util/List;)Ljava/util/List;", "cgdldbywkz", "cfqzbizuf", "points", "bsu", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;Ljava/util/List;)Z", "btzcnjle", BuildConfig.FLAVOR, "patternIds", "Landroid/view/accessibility/AccessibilityNodeInfo;", "aklt", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;Ljava/util/List;)Landroid/view/accessibility/AccessibilityNodeInfo;", "node", "depth", "maxDepth", "ajdxikfuw", "(Landroid/view/accessibility/AccessibilityNodeInfo;II)V", "avhryddcoh", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;", "Ljava/util/LinkedList;", "Landroid/graphics/Point;", "ahf", "(Ljava/util/LinkedList;)V", "origScreen", "origParent", "currWindow", "currParent", "bfg", "(Ljava/util/LinkedList;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;)Ljava/util/List;", "bcllp", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/graphics/Rect;", "rect", "bbsaicu", "(Landroid/graphics/Rect;)V", "bypu", "(Ljava/util/List;)Ljava/lang/String;", "n", "bidzel", "(I)V", "Landroid/graphics/Path;", Nj.KEY_PATH, BuildConfig.FLAVOR, "durationMs", "bqyxran", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;Landroid/graphics/Path;J)Z", "coo", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Ljava/lang/String;", "value", "bfbyn", "(Ljava/lang/String;)Z", "bjbfx", "(Ljava/lang/String;)Ljava/util/List;", "password", "ces", "(Ljava/lang/String;Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Z", "ctx", "chkr", "(Landroid/content/Context;Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Z", "cgokpq", "cgr", "ajlywc", "root", "atann", "gradeCode", "cffijftn", "(Ljava/lang/String;Ljava/lang/String;Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Z", "desc", "className", "anhzavru", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Ljava/lang/String;)Landroid/view/accessibility/AccessibilityNodeInfo;", Nj.KEY_ID, "aqgh", "editNode", "bolzggiu", "(Landroid/view/accessibility/AccessibilityNodeInfo;Lcom/wave/zero/flow/service/PlatformAssistDaemon;)V", "ccuvjvbsoz", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;)V", "aitdjevuve", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Z", "ckyvpul", "bej", "bd", "(Landroid/view/accessibility/AccessibilityNodeInfo;)Z", "apnge", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Landroid/view/accessibility/AccessibilityNodeInfo;", BuildConfig.FLAVOR, "x", "y", "ccffgn", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;FF)V", "ajquo", "(Landroid/view/accessibility/AccessibilityNodeInfo;I)Landroid/view/accessibility/AccessibilityNodeInfo;", "awabjxeyau", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;)Landroid/view/accessibility/AccessibilityNodeInfo;", "ayvgesiiaw", "ay", "abwuff", "Ljava/lang/String;", "TAG", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class acgpossk {
    public static final acgpossk aatfw = new acgpossk();

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "自动解锁";

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/wave/zero/flow/features/credential/acgpossk$aatfw", "Landroid/accessibilityservice/AccessibilityService$GestureResultCallback;", "Landroid/accessibilityservice/GestureDescription;", "gestureDescription", BuildConfig.FLAVOR, "onCompleted", "(Landroid/accessibilityservice/GestureDescription;)V", "onCancelled", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class aatfw extends AccessibilityService.GestureResultCallback {
        final /* synthetic */ Ref.BooleanRef aatfw;
        final /* synthetic */ CountDownLatch abwuff;

        public aatfw(Ref.BooleanRef booleanRef, CountDownLatch countDownLatch) {
            this.aatfw = booleanRef;
            this.abwuff = countDownLatch;
        }

        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
        public void onCancelled(GestureDescription gestureDescription) {
            this.aatfw.element = false;
            this.abwuff.countDown();
        }

        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
        public void onCompleted(GestureDescription gestureDescription) {
            this.aatfw.element = true;
            this.abwuff.countDown();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/wave/zero/flow/features/credential/acgpossk$abwuff", "Landroid/accessibilityservice/AccessibilityService$GestureResultCallback;", "Landroid/accessibilityservice/GestureDescription;", "g", BuildConfig.FLAVOR, "onCompleted", "(Landroid/accessibilityservice/GestureDescription;)V", "onCancelled", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class abwuff extends AccessibilityService.GestureResultCallback {
        final /* synthetic */ CountDownLatch aatfw;

        public abwuff(CountDownLatch countDownLatch) {
            this.aatfw = countDownLatch;
        }

        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
        public void onCancelled(GestureDescription g) {
            this.aatfw.countDown();
        }

        @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
        public void onCompleted(GestureDescription g) {
            this.aatfw.countDown();
        }
    }

    private acgpossk() {
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0064 A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:3:0x0005, B:11:0x001b, B:30:0x0050, B:32:0x0056, B:36:0x005e, B:38:0x0064, B:43:0x0073, B:46:0x0080, B:49:0x0087, B:52:0x008e, B:41:0x006f, B:21:0x0036, B:23:0x003e, B:25:0x0044, B:28:0x004b, B:16:0x0025, B:19:0x002e), top: B:56:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x006f A[Catch: Exception -> 0x0022, LOOP:0: B:36:0x005e->B:41:0x006f, LOOP_END, TryCatch #0 {Exception -> 0x0022, blocks: (B:3:0x0005, B:11:0x001b, B:30:0x0050, B:32:0x0056, B:36:0x005e, B:38:0x0064, B:43:0x0073, B:46:0x0080, B:49:0x0087, B:52:0x008e, B:41:0x006f, B:21:0x0036, B:23:0x003e, B:25:0x0044, B:28:0x004b, B:16:0x0025, B:19:0x002e), top: B:56:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (r0.equals(com.wave.zero.flow.features.credential.aatfw.QUALITY_NUMERIC_COMPLEX) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean ahdpsbxig(com.wave.zero.flow.features.credential.aatfw.C0001aatfw r6, com.wave.zero.flow.service.PlatformAssistDaemon r7) {
        /*
            r5 = this;
            java.lang.String r0 = r6.ajtwyktop()
            r1 = 0
            int r2 = r0.hashCode()     // Catch: java.lang.Exception -> L22
            r3 = -2086054854(0xffffffff83a9543a, float:-9.952265E-37)
            java.lang.String r4 = "PASSWORD_QUALITY_NUMERIC"
            if (r2 == r3) goto L2e
            r3 = -1504077197(0xffffffffa6599a73, float:-7.5496317E-16)
            if (r2 == r3) goto L25
            r3 = 1088599529(0x40e2b5e9, float:7.084706)
            if (r2 == r3) goto L1b
            goto L36
        L1b:
            boolean r2 = r0.equals(r4)     // Catch: java.lang.Exception -> L22
            if (r2 == 0) goto L36
            goto L50
        L22:
            r6 = move-exception
            goto L96
        L25:
            java.lang.String r2 = "PASSWORD_QUALITY_ALPHANUMERIC"
            boolean r2 = r0.equals(r2)     // Catch: java.lang.Exception -> L22
            if (r2 != 0) goto L50
            goto L36
        L2e:
            java.lang.String r2 = "PASSWORD_QUALITY_NUMERIC_COMPLEX"
            boolean r2 = r0.equals(r2)     // Catch: java.lang.Exception -> L22
            if (r2 != 0) goto L50
        L36:
            java.lang.String r2 = "PASSWORD_QUALITY_PATTERN"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)     // Catch: java.lang.Exception -> L22
            if (r0 != 0) goto L4b
            java.util.List r0 = r6.aklt()     // Catch: java.lang.Exception -> L22
            if (r0 == 0) goto L99
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L22
            if (r0 == 0) goto L4b
            goto L99
        L4b:
            boolean r6 = r5.cio(r6, r7)     // Catch: java.lang.Exception -> L22
            return r6
        L50:
            java.lang.String r6 = r6.ap()     // Catch: java.lang.Exception -> L22
            if (r6 == 0) goto L95
            int r2 = r6.length()     // Catch: java.lang.Exception -> L22
            if (r2 != 0) goto L5d
            goto L95
        L5d:
            r2 = r1
        L5e:
            int r3 = r6.length()     // Catch: java.lang.Exception -> L22
            if (r2 >= r3) goto L72
            char r3 = r6.charAt(r2)     // Catch: java.lang.Exception -> L22
            boolean r3 = java.lang.Character.isDigit(r3)     // Catch: java.lang.Exception -> L22
            if (r3 != 0) goto L6f
            goto L73
        L6f:
            int r2 = r2 + 1
            goto L5e
        L72:
            r0 = r4
        L73:
            r2 = 500(0x1f4, double:2.47E-321)
            android.os.SystemClock.sleep(r2)     // Catch: java.lang.Exception -> L22
            boolean r2 = r5.cgokpq(r6, r7)     // Catch: java.lang.Exception -> L22
            r3 = 1
            if (r2 == 0) goto L80
            return r3
        L80:
            boolean r0 = r5.cffijftn(r6, r0, r7)     // Catch: java.lang.Exception -> L22
            if (r0 == 0) goto L87
            return r3
        L87:
            boolean r6 = r5.ces(r6, r7)     // Catch: java.lang.Exception -> L22
            if (r6 == 0) goto L8e
            return r3
        L8e:
            z.Jb r6 = z.Jb.aatfw     // Catch: java.lang.Exception -> L22
            java.lang.String r7 = "凭证解锁-三种输入方式均失败"
            r6.ayfrdqeyh(r7)     // Catch: java.lang.Exception -> L22
        L95:
            return r1
        L96:
            r6.getMessage()
        L99:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.credential.acgpossk.ahdpsbxig(com.wave.zero.flow.features.credential.aatfw$aatfw, com.wave.zero.flow.service.PlatformAssistDaemon):boolean");
    }

    private final void ahf(LinkedList<Point> points) {
        int i;
        if (points.isEmpty()) {
            return;
        }
        ListIterator<Point> listIterator = points.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        Point point = null;
        while (listIterator.hasNext()) {
            Point next = listIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Point point2 = next;
            int i2 = point2.x;
            if (i2 < 0 || (i = point2.y) < 0) {
                listIterator.remove();
            } else if (point != null && i2 == point.x && i == point.y) {
                listIterator.remove();
            } else {
                point = point2;
            }
        }
    }

    private final boolean aitdjevuve(PlatformAssistDaemon service) {
        String string;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str = "com.android.systemui";
        try {
            AccessibilityNodeInfo rootInActiveWindow = service.getRootInActiveWindow();
            if (rootInActiveWindow == null) {
                return false;
            }
            CharSequence packageName = rootInActiveWindow.getPackageName();
            if (packageName == null || (string = packageName.toString()) == null) {
                string = "com.android.settings";
            }
            if (!Intrinsics.areEqual(string, "com.android.systemui")) {
                str = "com.android.settings";
            }
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            String lowerCase = MANUFACTURER.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.afiwz(lowerCase, "vivo")) {
                Iterator it = CollectionsKt.listOf((Object[]) new String[]{str.concat(":id/mix_confirm"), str.concat(":id/iv_complete"), str.concat(":id/vivo_pin_confirm"), str.concat(":id/mix_normal_confirm")}).iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfoApnge = apnge(rootInActiveWindow, (String) it.next());
                    if (accessibilityNodeInfoApnge != null && accessibilityNodeInfoApnge.performAction(16)) {
                        return true;
                    }
                }
            }
            if (StringsKt.afiwz(lowerCase, "samsung")) {
                Iterator it2 = CollectionsKt.listOf((Object[]) new String[]{str + ":id/headerDoneButton", str + ":id/password_confirm_btn", str + ":id/done_button", str + ":id/button_done", "com.android.settings:id/headerDoneButton", "com.android.settings:id/password_confirm_btn"}).iterator();
                while (it2.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfoApnge2 = apnge(rootInActiveWindow, (String) it2.next());
                    if (accessibilityNodeInfoApnge2 != null && accessibilityNodeInfoApnge2.performAction(16)) {
                        return true;
                    }
                }
            }
            if (StringsKt.afiwz(lowerCase, "xiaomi") || StringsKt.afiwz(lowerCase, "redmi") || StringsKt.afiwz(lowerCase, "poco")) {
                AccessibilityNodeInfo accessibilityNodeInfoApnge3 = apnge(rootInActiveWindow, str + ":id/btn_letter_ok");
                if (accessibilityNodeInfoApnge3 == null) {
                    accessibilityNodeInfoApnge3 = apnge(rootInActiveWindow, "com.android.systemui:id/btn_letter_ok");
                }
                if (accessibilityNodeInfoApnge3 != null && accessibilityNodeInfoApnge3.performAction(16)) {
                    return true;
                }
            }
            if (StringsKt.afiwz(lowerCase, "oppo") || StringsKt.afiwz(lowerCase, "realme") || StringsKt.afiwz(lowerCase, "oneplus") || StringsKt.afiwz(lowerCase, "oplus")) {
                Iterator it3 = CollectionsKt.listOf((Object[]) new String[]{"com.android.systemui:id/key_enter", "com.android.systemui:id/passwordEntry_enter", "com.android.systemui:id/btn_ok", "com.android.systemui:id/pinEntry_confirm", str + ":id/key_enter", str + ":id/btn_ok"}).iterator();
                while (it3.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfoApnge4 = apnge(rootInActiveWindow, (String) it3.next());
                    if (accessibilityNodeInfoApnge4 != null && accessibilityNodeInfoApnge4.performAction(16)) {
                        return true;
                    }
                }
            }
            Iterator it4 = CollectionsKt.listOf((Object[]) new String[]{str + ":id/key_enter", "com.android.systemui:id/key_enter", "com.android.settings:id/key_enter"}).iterator();
            while (it4.hasNext()) {
                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it4.next());
                if (listFindAccessibilityNodeInfosByViewId != null && !listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                    for (AccessibilityNodeInfo accessibilityNodeInfo2 : listFindAccessibilityNodeInfosByViewId) {
                        if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.performAction(16)) {
                            return true;
                        }
                    }
                }
            }
            Iterator it5 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/footerRightButton", str + ":id/footerRightButton", "com.android.settings:id/rightButton", str + ":id/rightButton"}).iterator();
            while (it5.hasNext()) {
                AccessibilityNodeInfo accessibilityNodeInfoApnge5 = apnge(rootInActiveWindow, (String) it5.next());
                if (accessibilityNodeInfoApnge5 != null && accessibilityNodeInfoApnge5.isEnabled() && accessibilityNodeInfoApnge5.performAction(16)) {
                    return true;
                }
            }
            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(udbzp.ajquo);
            return (listFindAccessibilityNodeInfosByViewId2 == null || (accessibilityNodeInfo = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) listFindAccessibilityNodeInfosByViewId2)) == null || !accessibilityNodeInfo.performAction(16)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final void ajdxikfuw(AccessibilityNodeInfo node, int depth, int maxDepth) {
        String string;
        if (depth > maxDepth) {
            return;
        }
        StringsKt__StringsJVMKt.repeat("  ", depth);
        CharSequence className = node.getClassName();
        if (className != null && (string = className.toString()) != null) {
            StringsKt.bsu(string, '.');
        }
        String viewIdResourceName = node.getViewIdResourceName();
        if (viewIdResourceName != null) {
            StringsKt.bsu(viewIdResourceName, '/');
        }
        node.getBoundsInScreen(new Rect());
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                ajdxikfuw(child, depth + 1, maxDepth);
            }
        }
    }

    private final AccessibilityNodeInfo ajlywc(AccessibilityNodeInfo node) {
        String string;
        AccessibilityNodeInfo accessibilityNodeInfoAjlywc;
        CharSequence className = node.getClassName();
        if (className == null || (string = className.toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        if ((StringsKt.afiwz(string, "EditText") || node.isEditable()) && node.isFocused()) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null && (accessibilityNodeInfoAjlywc = ajlywc(child)) != null) {
                return accessibilityNodeInfoAjlywc;
            }
        }
        return null;
    }

    private final AccessibilityNodeInfo ajquo(AccessibilityNodeInfo node, int depth) {
        AccessibilityNodeInfo accessibilityNodeInfoAjquo;
        String string;
        if (depth <= 10) {
            if (node.isEditable()) {
                return node;
            }
            CharSequence className = node.getClassName();
            if (className != null && (string = className.toString()) != null && StringsKt.afiwz(string, "EditText")) {
                return node;
            }
            int childCount = node.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo child = node.getChild(i);
                if (child != null && (accessibilityNodeInfoAjquo = ajquo(child, depth + 1)) != null) {
                    return accessibilityNodeInfoAjquo;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ AccessibilityNodeInfo ajtwyktop(acgpossk acgposskVar, AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return acgposskVar.ajquo(accessibilityNodeInfo, i);
    }

    private final AccessibilityNodeInfo aklt(PlatformAssistDaemon service, List<String> patternIds) {
        try {
            List<AccessibilityWindowInfo> windows = service.getWindows();
            if (windows == null) {
                return null;
            }
            Iterator<AccessibilityWindowInfo> it = windows.iterator();
            while (it.hasNext()) {
                AccessibilityNodeInfo root = it.next().getRoot();
                if (root != null) {
                    CharSequence packageName = root.getPackageName();
                    if (packageName != null) {
                        packageName.toString();
                    }
                    CharSequence className = root.getClassName();
                    if (className != null) {
                        className.toString();
                    }
                    ajdxikfuw(root, 0, 3);
                    Iterator<String> it2 = patternIds.iterator();
                    while (it2.hasNext()) {
                        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(it2.next());
                        Intrinsics.checkNotNull(listFindAccessibilityNodeInfosByViewId);
                        if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                            return listFindAccessibilityNodeInfosByViewId.get(0);
                        }
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoAvhryddcoh = avhryddcoh(root);
                    if (accessibilityNodeInfoAvhryddcoh != null) {
                        return accessibilityNodeInfoAvhryddcoh;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private final AccessibilityNodeInfo anhzavru(AccessibilityNodeInfo root, String desc, String className) {
        return ap(desc, className, root);
    }

    private static final AccessibilityNodeInfo ap(String str, String str2, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo child;
        AccessibilityNodeInfo accessibilityNodeInfoAp;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (Intrinsics.areEqual(contentDescription != null ? contentDescription.toString() : null, str)) {
            CharSequence className = accessibilityNodeInfo.getClassName();
            if (Intrinsics.areEqual(className != null ? className.toString() : null, str2) && accessibilityNodeInfo.isClickable()) {
                return accessibilityNodeInfo;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                child = accessibilityNodeInfo.getChild(i);
            } catch (Exception unused) {
                child = null;
            }
            if (child != null && (accessibilityNodeInfoAp = ap(str, str2, child)) != null) {
                return accessibilityNodeInfoAp;
            }
        }
        return null;
    }

    private final AccessibilityNodeInfo apnge(AccessibilityNodeInfo root, String id) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(id);
        if (listFindAccessibilityNodeInfosByViewId == null || listFindAccessibilityNodeInfosByViewId.isEmpty()) {
            return null;
        }
        return listFindAccessibilityNodeInfosByViewId.get(0);
    }

    private final AccessibilityNodeInfo aqgh(AccessibilityNodeInfo root, String id, String className) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(id);
        Object obj = null;
        if (listFindAccessibilityNodeInfosByViewId == null || listFindAccessibilityNodeInfosByViewId.isEmpty()) {
            return null;
        }
        for (Object obj2 : listFindAccessibilityNodeInfosByViewId) {
            CharSequence className2 = ((AccessibilityNodeInfo) obj2).getClassName();
            if (Intrinsics.areEqual(className2 != null ? className2.toString() : null, className)) {
                obj = obj2;
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    private final AccessibilityNodeInfo atann(AccessibilityNodeInfo root) {
        String string;
        CharSequence packageName = root.getPackageName();
        if (packageName == null || (string = packageName.toString()) == null) {
            string = "com.android.settings";
        }
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{string.concat(":id/passwordEntry"), string.concat(":id/password_entry"), string.concat(":id/password"), string.concat(":id/pinEntry"), string.concat(":id/pin_entry"), string.concat(":id/lockPassword"), "com.android.settings:id/passwordEntry", "com.android.settings:id/password_entry", "com.android.settings:id/pinEntry"}).iterator();
        while (it.hasNext()) {
            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId((String) it.next());
            Intrinsics.checkNotNull(listFindAccessibilityNodeInfosByViewId);
            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                return listFindAccessibilityNodeInfosByViewId.get(0);
            }
        }
        return null;
    }

    private final AccessibilityNodeInfo avhryddcoh(AccessibilityNodeInfo node) {
        String string;
        AccessibilityNodeInfo accessibilityNodeInfoAvhryddcoh;
        CharSequence className = node.getClassName();
        String str = BuildConfig.FLAVOR;
        if (className == null || (string = className.toString()) == null) {
            string = BuildConfig.FLAVOR;
        }
        String viewIdResourceName = node.getViewIdResourceName();
        if (viewIdResourceName != null) {
            str = viewIdResourceName;
        }
        if (StringsKt.acgpossk(string, "LockPattern") || StringsKt.acgpossk(string, "PatternView") || StringsKt.acgpossk(str, "lockPattern") || StringsKt.acgpossk(str, "biometric_lockPattern")) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null && (accessibilityNodeInfoAvhryddcoh = avhryddcoh(child)) != null) {
                return accessibilityNodeInfoAvhryddcoh;
            }
        }
        return null;
    }

    private final AccessibilityNodeInfo awabjxeyau(PlatformAssistDaemon service) {
        AccessibilityNodeInfo root;
        AccessibilityNodeInfo rootInActiveWindow = service.getRootInActiveWindow();
        if (rootInActiveWindow != null) {
            AccessibilityNodeInfo accessibilityNodeInfoAyvgesiiaw = ayvgesiiaw(rootInActiveWindow);
            if (accessibilityNodeInfoAyvgesiiaw != null) {
                return accessibilityNodeInfoAyvgesiiaw;
            }
            AccessibilityNodeInfo accessibilityNodeInfoAyfrdqeyh = ayfrdqeyh(this, rootInActiveWindow, 0, 2, null);
            if (accessibilityNodeInfoAyfrdqeyh != null) {
                return accessibilityNodeInfoAyfrdqeyh;
            }
        }
        try {
            List<AccessibilityWindowInfo> windows = service.getWindows();
            if (windows == null) {
                return null;
            }
            Iterator<AccessibilityWindowInfo> it = windows.iterator();
            while (it.hasNext()) {
                try {
                    root = it.next().getRoot();
                } catch (Exception unused) {
                    root = null;
                }
                if (root != null) {
                    AccessibilityNodeInfo accessibilityNodeInfoAyvgesiiaw2 = ayvgesiiaw(root);
                    if (accessibilityNodeInfoAyvgesiiaw2 != null) {
                        return accessibilityNodeInfoAyvgesiiaw2;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfoAyfrdqeyh2 = ayfrdqeyh(this, root, 0, 2, null);
                    if (accessibilityNodeInfoAyfrdqeyh2 != null) {
                        return accessibilityNodeInfoAyfrdqeyh2;
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    private final AccessibilityNodeInfo ay(AccessibilityNodeInfo node, int depth) {
        String lowerCase;
        AccessibilityNodeInfo accessibilityNodeInfoAy;
        String string;
        if (depth <= 10) {
            CharSequence className = node.getClassName();
            if (className == null || (string = className.toString()) == null) {
                lowerCase = BuildConfig.FLAVOR;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = BuildConfig.FLAVOR;
                }
            }
            if (StringsKt.afiwz(lowerCase, "lockpatternview") || StringsKt.afiwz(lowerCase, "patternview")) {
                return node;
            }
            int childCount = node.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AccessibilityNodeInfo child = node.getChild(i);
                if (child != null && (accessibilityNodeInfoAy = ay(child, depth + 1)) != null) {
                    return accessibilityNodeInfoAy;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ AccessibilityNodeInfo ayfrdqeyh(acgpossk acgposskVar, AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return acgposskVar.ay(accessibilityNodeInfo, i);
    }

    private final AccessibilityNodeInfo ayvgesiiaw(AccessibilityNodeInfo root) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        Iterator<String> it = C0466ja.aatfw.afsjusblk().iterator();
        while (true) {
            accessibilityNodeInfo = null;
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(it.next());
            } catch (Exception unused) {
                listFindAccessibilityNodeInfosByViewId = null;
            }
            if (listFindAccessibilityNodeInfosByViewId != null) {
                for (Object obj2 : listFindAccessibilityNodeInfosByViewId) {
                    if (((AccessibilityNodeInfo) obj2).isVisibleToUser()) {
                        obj = obj2;
                        break;
                    }
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo != null) {
                    break;
                }
            }
        }
        return accessibilityNodeInfo;
    }

    private final void bbsaicu(Rect rect) {
        int i;
        int i2 = Resources.getSystem().getDisplayMetrics().widthPixels;
        if (i2 <= 0 || (i = rect.left) <= 0 || i < i2) {
            return;
        }
        rect.left = i - i2;
        rect.right -= i2;
    }

    private final Rect bcllp(AccessibilityNodeInfo node) {
        Rect rect = new Rect();
        if (Build.VERSION.SDK_INT >= 34) {
            node.getBoundsInWindow(rect);
        } else {
            node.getBoundsInScreen(rect);
        }
        bbsaicu(rect);
        return rect;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private final boolean bd(AccessibilityNodeInfo root) {
        String string;
        try {
            CharSequence packageName = root.getPackageName();
            if (packageName != null && (string = packageName.toString()) != null) {
                CharSequence className = root.getClassName();
                String string2 = className != null ? className.toString() : null;
                if (string2 == null) {
                    string2 = BuildConfig.FLAVOR;
                }
                if (Intrinsics.areEqual(string, "com.android.settings") || StringsKt.afiwz(string, "oplus.settings") || StringsKt.afiwz(string, "oppo.settings") || StringsKt.afiwz(string, "coloros.settings") || StringsKt.afiwz(string, "vivo.settings") || Intrinsics.areEqual(string, "com.samsung.android.biometrics.app.setting") || Intrinsics.areEqual(string, "com.android.systemui") || StringsKt.acgpossk(string, "biometrics")) {
                    if (!StringsKt.acgpossk(string2, "ConfirmLock") && !StringsKt.acgpossk(string2, "ConfirmDeviceCredential") && !StringsKt.acgpossk(string2, "BiometricConfirmLock") && !StringsKt.acgpossk(string2, "ChooseLockGeneric")) {
                        Iterator it = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/lockPattern", "com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/pinEntry", "com.android.settings:id/passwordEntry", "com.android.settings:id/password_entry", "com.android.settings:id/keyboard_num", "com.android.settings:id/pwd_editor_container", "com.android.settings:id/pwd_keyboard_container", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/lockPattern", "com.android.systemui:id/lockPatternView", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/key0", "com.android.systemui:id/pinEntry", "com.android.systemui:id/passwordEntry", "com.samsung.android.biometrics.app.setting:id/lockPattern", "com.samsung.android.biometrics.app.setting:id/biometric_lockPattern"}), (Iterable) C0466ja.aatfw.afsjusblk()).iterator();
                        while (it.hasNext()) {
                            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId((String) it.next());
                            if (listFindAccessibilityNodeInfosByViewId == null || !(!listFindAccessibilityNodeInfosByViewId.isEmpty())) {
                            }
                        }
                        try {
                            if (ajtwyktop(this, root, 0, 2, null) == null && (!Intrinsics.areEqual(string, "com.android.systemui") || (!StringsKt.acgpossk(string2, "LinearLayout") && !StringsKt.acgpossk(string2, "FrameLayout")))) {
                            }
                        } catch (Exception unused) {
                        }
                    }
                    return true;
                }
            }
        } catch (Exception unused2) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[LOOP:2: B:84:0x0132->B:119:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0085 A[Catch: Exception -> 0x00a8, TryCatch #2 {Exception -> 0x00a8, blocks: (B:17:0x0026, B:19:0x002c, B:20:0x0030, B:22:0x0036, B:24:0x0042, B:26:0x0048, B:29:0x0050, B:30:0x0054, B:46:0x0085, B:48:0x008d, B:58:0x00a5, B:56:0x00a2, B:32:0x0058, B:35:0x0062, B:38:0x006b, B:41:0x0074, B:44:0x007d, B:50:0x0093), top: B:104:0x0026, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x008d A[Catch: Exception -> 0x00a8, TRY_LEAVE, TryCatch #2 {Exception -> 0x00a8, blocks: (B:17:0x0026, B:19:0x002c, B:20:0x0030, B:22:0x0036, B:24:0x0042, B:26:0x0048, B:29:0x0050, B:30:0x0054, B:46:0x0085, B:48:0x008d, B:58:0x00a5, B:56:0x00a2, B:32:0x0058, B:35:0x0062, B:38:0x006b, B:41:0x0074, B:44:0x007d, B:50:0x0093), top: B:104:0x0026, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5 A[Catch: Exception -> 0x00a8, TRY_LEAVE, TryCatch #2 {Exception -> 0x00a8, blocks: (B:17:0x0026, B:19:0x002c, B:20:0x0030, B:22:0x0036, B:24:0x0042, B:26:0x0048, B:29:0x0050, B:30:0x0054, B:46:0x0085, B:48:0x008d, B:58:0x00a5, B:56:0x00a2, B:32:0x0058, B:35:0x0062, B:38:0x006b, B:41:0x0074, B:44:0x007d, B:50:0x0093), top: B:104:0x0026, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8 A[Catch: Exception -> 0x015b, TRY_ENTER, TryCatch #0 {Exception -> 0x015b, blocks: (B:9:0x000f, B:12:0x0018, B:14:0x001e, B:59:0x00a8, B:61:0x00b0, B:63:0x00b8, B:65:0x00c0, B:67:0x00c8, B:69:0x00d0, B:71:0x00d8, B:73:0x00e0, B:76:0x00ea, B:77:0x00f4, B:80:0x00fc, B:83:0x0110, B:84:0x0132, B:86:0x0138, B:89:0x014c, B:92:0x0153), top: B:100:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0 A[Catch: Exception -> 0x015b, TryCatch #0 {Exception -> 0x015b, blocks: (B:9:0x000f, B:12:0x0018, B:14:0x001e, B:59:0x00a8, B:61:0x00b0, B:63:0x00b8, B:65:0x00c0, B:67:0x00c8, B:69:0x00d0, B:71:0x00d8, B:73:0x00e0, B:76:0x00ea, B:77:0x00f4, B:80:0x00fc, B:83:0x0110, B:84:0x0132, B:86:0x0138, B:89:0x014c, B:92:0x0153), top: B:100:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc A[Catch: Exception -> 0x015b, TRY_ENTER, TryCatch #0 {Exception -> 0x015b, blocks: (B:9:0x000f, B:12:0x0018, B:14:0x001e, B:59:0x00a8, B:61:0x00b0, B:63:0x00b8, B:65:0x00c0, B:67:0x00c8, B:69:0x00d0, B:71:0x00d8, B:73:0x00e0, B:76:0x00ea, B:77:0x00f4, B:80:0x00fc, B:83:0x0110, B:84:0x0132, B:86:0x0138, B:89:0x014c, B:92:0x0153), top: B:100:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0138 A[Catch: Exception -> 0x015b, TryCatch #0 {Exception -> 0x015b, blocks: (B:9:0x000f, B:12:0x0018, B:14:0x001e, B:59:0x00a8, B:61:0x00b0, B:63:0x00b8, B:65:0x00c0, B:67:0x00c8, B:69:0x00d0, B:71:0x00d8, B:73:0x00e0, B:76:0x00ea, B:77:0x00f4, B:80:0x00fc, B:83:0x0110, B:84:0x0132, B:86:0x0138, B:89:0x014c, B:92:0x0153), top: B:100:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0153 A[Catch: Exception -> 0x015b, TRY_LEAVE, TryCatch #0 {Exception -> 0x015b, blocks: (B:9:0x000f, B:12:0x0018, B:14:0x001e, B:59:0x00a8, B:61:0x00b0, B:63:0x00b8, B:65:0x00c0, B:67:0x00c8, B:69:0x00d0, B:71:0x00d8, B:73:0x00e0, B:76:0x00ea, B:77:0x00f4, B:80:0x00fc, B:83:0x0110, B:84:0x0132, B:86:0x0138, B:89:0x014c, B:92:0x0153), top: B:100:0x000f }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean bej(PlatformAssistDaemon service) {
        AccessibilityNodeInfo rootInActiveWindow;
        String string;
        Iterator<String> it;
        Iterator it2;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId2;
        String string2;
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus;
        try {
            rootInActiveWindow = service.getRootInActiveWindow();
        } catch (Exception unused) {
            rootInActiveWindow = null;
        }
        if (rootInActiveWindow == null) {
            return false;
        }
        try {
            if (!bd(rootInActiveWindow)) {
                CharSequence packageName = rootInActiveWindow.getPackageName();
                if (packageName == null || (string = packageName.toString()) == null) {
                    return false;
                }
                try {
                    List<AccessibilityWindowInfo> windows = service.getWindows();
                    if (windows != null) {
                        for (AccessibilityWindowInfo accessibilityWindowInfo : windows) {
                            if (accessibilityWindowInfo.isActive()) {
                                CharSequence title = accessibilityWindowInfo.getTitle();
                                if (title == null || (string2 = title.toString()) == null) {
                                    string2 = BuildConfig.FLAVOR;
                                }
                                switch (string2.hashCode()) {
                                    case -1908322601:
                                        if (!string2.equals("com.android.settings.password.ConfirmLockPattern$InternalActivity")) {
                                            if (Intrinsics.areEqual(string2, "android.inputmethodservice.SoftInputWindow")) {
                                                accessibilityNodeInfoFindFocus = rootInActiveWindow.findFocus(1);
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    try {
                                                        if (accessibilityNodeInfoFindFocus.isPassword()) {
                                                            try {
                                                                accessibilityNodeInfoFindFocus.recycle();
                                                            } catch (Exception unused2) {
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        try {
                                                            accessibilityNodeInfoFindFocus.recycle();
                                                            break;
                                                        } catch (Exception unused3) {
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    accessibilityNodeInfoFindFocus.recycle();
                                                }
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            } else {
                                                if (Intrinsics.areEqual(string, "com.android.settings") && !Intrinsics.areEqual(string, "com.android.systemui") && !StringsKt.afiwz(string, "oplus.settings") && !StringsKt.afiwz(string, "oppo.settings") && !StringsKt.afiwz(string, "coloros.settings") && !StringsKt.afiwz(string, "vivo.settings") && !StringsKt.acgpossk(string, "biometrics") && !Intrinsics.areEqual(string, "com.samsung.android.biometrics.app.setting")) {
                                                    return false;
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        return (avhryddcoh(rootInActiveWindow) == null && ajtwyktop(this, rootInActiveWindow, 0, 2, null) == null) ? false : true;
                                                    }
                                                    listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                    Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            }
                                        }
                                        break;
                                    case -1689836590:
                                        if (!string2.equals("com.android.settings.password.ConfirmLockPassword")) {
                                            if (Intrinsics.areEqual(string2, "android.inputmethodservice.SoftInputWindow")) {
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            } else {
                                                accessibilityNodeInfoFindFocus = rootInActiveWindow.findFocus(1);
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    if (accessibilityNodeInfoFindFocus.isPassword()) {
                                                        accessibilityNodeInfoFindFocus.recycle();
                                                    }
                                                }
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    accessibilityNodeInfoFindFocus.recycle();
                                                }
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            }
                                        }
                                        break;
                                    case -1161953415:
                                        if (!string2.equals("com.android.settings.password.ConfirmLockPattern")) {
                                            if (Intrinsics.areEqual(string2, "android.inputmethodservice.SoftInputWindow")) {
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            } else {
                                                accessibilityNodeInfoFindFocus = rootInActiveWindow.findFocus(1);
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    if (accessibilityNodeInfoFindFocus.isPassword()) {
                                                        accessibilityNodeInfoFindFocus.recycle();
                                                    }
                                                }
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    accessibilityNodeInfoFindFocus.recycle();
                                                }
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            }
                                        }
                                        break;
                                    case 1820134954:
                                        if (!string2.equals("com.vivo.settings.password.ConfirmVivoPin$InternalActivity")) {
                                            if (Intrinsics.areEqual(string2, "android.inputmethodservice.SoftInputWindow")) {
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            } else {
                                                accessibilityNodeInfoFindFocus = rootInActiveWindow.findFocus(1);
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    if (accessibilityNodeInfoFindFocus.isPassword()) {
                                                        accessibilityNodeInfoFindFocus.recycle();
                                                    }
                                                }
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    accessibilityNodeInfoFindFocus.recycle();
                                                }
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            }
                                        }
                                        break;
                                    case 1889347233:
                                        if (!string2.equals("com.android.settings.password.ChooseLockGeneric")) {
                                            if (Intrinsics.areEqual(string2, "android.inputmethodservice.SoftInputWindow")) {
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            } else {
                                                accessibilityNodeInfoFindFocus = rootInActiveWindow.findFocus(1);
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    if (accessibilityNodeInfoFindFocus.isPassword()) {
                                                        accessibilityNodeInfoFindFocus.recycle();
                                                    }
                                                }
                                                if (accessibilityNodeInfoFindFocus != null) {
                                                    accessibilityNodeInfoFindFocus.recycle();
                                                }
                                                if (Intrinsics.areEqual(string, "com.android.settings")) {
                                                }
                                                it = C0466ja.aatfw.afsjusblk().iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                    } else {
                                                        it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                        while (it2.hasNext()) {
                                                            listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                            Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                            if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                                break;
                                                            }
                                                        }
                                                        if (avhryddcoh(rootInActiveWindow) == null) {
                                                        }
                                                    }
                                                } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                            }
                                        }
                                        break;
                                    default:
                                        if (Intrinsics.areEqual(string2, "android.inputmethodservice.SoftInputWindow")) {
                                            if (Intrinsics.areEqual(string, "com.android.settings")) {
                                            }
                                            it = C0466ja.aatfw.afsjusblk().iterator();
                                            do {
                                                if (!it.hasNext()) {
                                                    listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                    Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                } else {
                                                    it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                    while (it2.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                        if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                            break;
                                                        }
                                                    }
                                                    if (avhryddcoh(rootInActiveWindow) == null) {
                                                    }
                                                }
                                            } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                        } else {
                                            accessibilityNodeInfoFindFocus = rootInActiveWindow.findFocus(1);
                                            if (accessibilityNodeInfoFindFocus != null) {
                                                if (accessibilityNodeInfoFindFocus.isPassword()) {
                                                    accessibilityNodeInfoFindFocus.recycle();
                                                }
                                            }
                                            if (accessibilityNodeInfoFindFocus != null) {
                                                accessibilityNodeInfoFindFocus.recycle();
                                            }
                                            if (Intrinsics.areEqual(string, "com.android.settings")) {
                                            }
                                            it = C0466ja.aatfw.afsjusblk().iterator();
                                            do {
                                                if (!it.hasNext()) {
                                                    listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                                    Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                                                } else {
                                                    it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                                    while (it2.hasNext()) {
                                                        listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                                        Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                                        if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                                            break;
                                                        }
                                                    }
                                                    if (avhryddcoh(rootInActiveWindow) == null) {
                                                    }
                                                }
                                            } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                                        }
                                        break;
                                }
                            }
                        }
                        if (Intrinsics.areEqual(string, "com.android.settings")) {
                        }
                        it = C0466ja.aatfw.afsjusblk().iterator();
                        do {
                            if (!it.hasNext()) {
                                listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                            } else {
                                it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                while (it2.hasNext()) {
                                    listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                    Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                    if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                    }
                                }
                                if (avhryddcoh(rootInActiveWindow) == null) {
                                }
                            }
                        } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                    } else {
                        if (Intrinsics.areEqual(string, "com.android.settings")) {
                        }
                        it = C0466ja.aatfw.afsjusblk().iterator();
                        do {
                            if (!it.hasNext()) {
                                listFindAccessibilityNodeInfosByViewId2 = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId2, "findAccessibilityNodeInfosByViewId(...)");
                            } else {
                                it2 = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/key0", "com.android.settings:id/key1", "com.android.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.settings:id/four_to_more_key0", "com.android.settings:id/vivo_pin_confirm", "com.android.systemui:id/key0", "com.android.systemui:id/key1", "com.android.systemui:id/lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.android.systemui:id/lockPatternView"}).iterator();
                                while (it2.hasNext()) {
                                    listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId((String) it2.next());
                                    Intrinsics.checkNotNullExpressionValue(listFindAccessibilityNodeInfosByViewId, "findAccessibilityNodeInfosByViewId(...)");
                                    if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                    }
                                }
                                if (avhryddcoh(rootInActiveWindow) == null) {
                                }
                            }
                        } while (listFindAccessibilityNodeInfosByViewId2.isEmpty());
                    }
                } catch (Exception unused4) {
                }
            }
            return true;
        } catch (Exception unused5) {
            return false;
        }
    }

    private final boolean bfbyn(String value) {
        List listBcllp = StringsKt.bcllp(value, new String[]{","});
        ArrayList arrayList = new ArrayList(CollectionsKt.afsjusblk(listBcllp));
        Iterator it = listBcllp.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        if (arrayList.size() >= 4) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Integer intOrNull = StringsKt.toIntOrNull((String) obj);
                    if (intOrNull == null || !new IntRange(1, 9).contains(intOrNull.intValue())) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    private final List<Point> bfg(LinkedList<Point> points, Rect origScreen, Rect origParent, Rect currWindow, Rect currParent) {
        if (points.isEmpty()) {
            return CollectionsKt.toList(points);
        }
        LinkedList linkedList = new LinkedList();
        int i = origParent.bottom - origParent.top;
        int i2 = origScreen.right - origScreen.left;
        int i3 = origScreen.bottom - origScreen.top;
        int iMin = Math.min(i3, i2);
        int i4 = i3 < i ? i - i3 : 0;
        int i5 = Resources.getSystem().getDisplayMetrics().widthPixels;
        int i6 = i5 > 0 ? i5 / 2 : (i2 / 2) + origScreen.left;
        int i7 = (i4 / 2) + (i3 / 2) + origScreen.top;
        int i8 = currParent.bottom - currParent.top;
        int i9 = currWindow.right - currWindow.left;
        int i10 = currWindow.bottom - currWindow.top;
        int iMin2 = Math.min(i10, i9);
        int i11 = i10 < i8 ? i8 - i10 : 0;
        int i12 = i5 > 0 ? i5 / 2 : (i9 / 2) + currWindow.left;
        int i13 = (i11 / 2) + (i10 / 2) + currWindow.top;
        if (iMin == 0) {
            return CollectionsKt.toList(points);
        }
        float f = iMin2 / iMin;
        Iterator<Point> it = points.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Point next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Point point = next;
            linkedList.add(new Point((int) (((point.x - i6) * f) + i12), (int) (((point.y - i7) * f) + i13)));
        }
        return linkedList;
    }

    private final void bidzel(int n) {
        for (int i = 0; i < n; i++) {
            try {
                SystemClock.sleep(200L);
            } catch (Exception unused) {
                return;
            }
        }
    }

    private final List<Integer> bjbfx(String value) {
        List listBcllp = StringsKt.bcllp(value, new String[]{","});
        ArrayList arrayList = new ArrayList();
        Iterator it = listBcllp.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it.next()).toString());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int iIntValue = ((Number) obj).intValue();
            if (1 <= iIntValue && iIntValue < 10) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final List<PointF> bjszptugg(Rect bounds, List<Integer> pattern) {
        float f = 3;
        float fWidth = bounds.width() / f;
        float fHeight = bounds.height() / f;
        ArrayList arrayList = new ArrayList(CollectionsKt.afsjusblk(pattern));
        Iterator<T> it = pattern.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue() - 1;
            float f2 = 2;
            arrayList.add(new PointF((fWidth / f2) + ((iIntValue % 3) * fWidth) + bounds.left, (fHeight / f2) + ((iIntValue / 3) * fHeight) + bounds.top));
        }
        return arrayList;
    }

    private final void bolzggiu(AccessibilityNodeInfo editNode, PlatformAssistDaemon service) {
        if (Build.VERSION.SDK_INT >= 30) {
            if (editNode == null) {
                try {
                    editNode = service.findFocus(1);
                    if (editNode != null && editNode.performAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER.getId())) {
                        return;
                    }
                } catch (Exception unused) {
                }
            } else if (editNode != null) {
                return;
            }
        }
        if (aitdjevuve(service)) {
            return;
        }
        ccuvjvbsoz(service);
    }

    private final boolean bqyxran(final PlatformAssistDaemon service, Path path, final long durationMs) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            final GestureDescription gestureDescriptionBuild = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 10L, durationMs)).build();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            Vo.aatfw.ebvhi(durationMs, new Function0() { // from class: z.Db
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.wave.zero.flow.features.credential.acgpossk.bsocljmojg(booleanRef2, service, gestureDescriptionBuild, countDownLatch, durationMs, booleanRef);
                }
            });
            if (!booleanRef2.element) {
                return false;
            }
            SystemClock.sleep(500L);
            return booleanRef.element && ckyvpul(service);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bsocljmojg(Ref.BooleanRef booleanRef, PlatformAssistDaemon platformAssistDaemon, GestureDescription gestureDescription, CountDownLatch countDownLatch, long j, Ref.BooleanRef booleanRef2) throws InterruptedException {
        boolean zDispatchGesture = platformAssistDaemon.dispatchGesture(gestureDescription, new aatfw(booleanRef2, countDownLatch), new Handler(Looper.getMainLooper()));
        booleanRef.element = zDispatchGesture;
        if (zDispatchGesture) {
            countDownLatch.await(RangesKt.coerceAtMost(Math.max(j + ((long) 900), 300L), 6000L), TimeUnit.MILLISECONDS);
        }
        return Unit.INSTANCE;
    }

    private final boolean bsu(PlatformAssistDaemon service, List<? extends PointF> points) {
        if (points.size() < 2) {
            return false;
        }
        return btzcnjle(service, points);
    }

    private final boolean btzcnjle(PlatformAssistDaemon service, List<? extends PointF> points) {
        PlatformAssistDaemon platformAssistDaemon;
        if (points.size() < 2) {
            return false;
        }
        Iterator it = CollectionsKt.listOf((Object[]) new Long[]{600L, 800L, Long.valueOf(C0205bx.ccudb)}).iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            try {
                Path path = new Path();
                path.moveTo(points.get(0).x, points.get(0).y);
                int size = points.size();
                for (int i = 1; i < size; i++) {
                    path.lineTo(points.get(i).x, points.get(i).y);
                }
                GestureDescription gestureDescriptionBuild = new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, jLongValue)).build();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                platformAssistDaemon = service;
                try {
                    Vo.aatfw.ebvhi(jLongValue, new Eb(booleanRef, platformAssistDaemon, gestureDescriptionBuild, countDownLatch, jLongValue));
                    if (booleanRef.element) {
                        SystemClock.sleep(500L);
                        if (ckyvpul(platformAssistDaemon)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                } catch (Exception e) {
                    e = e;
                    e.getMessage();
                }
            } catch (Exception e2) {
                e = e2;
                platformAssistDaemon = service;
            }
            service = platformAssistDaemon;
        }
        return ckyvpul(service);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bvkuyawo(Ref.BooleanRef booleanRef, PlatformAssistDaemon platformAssistDaemon, GestureDescription gestureDescription, CountDownLatch countDownLatch, long j) throws InterruptedException {
        boolean zDispatchGesture = platformAssistDaemon.dispatchGesture(gestureDescription, new abwuff(countDownLatch), new Handler(Looper.getMainLooper()));
        booleanRef.element = zDispatchGesture;
        if (zDispatchGesture) {
            countDownLatch.await(RangesKt.coerceAtMost(Math.max(j + ((long) 900), 300L), 6000L), TimeUnit.MILLISECONDS);
        }
        return Unit.INSTANCE;
    }

    private final String bypu(List<? extends PointF> points) {
        return CollectionsKt.ajtwyktop(points, null, "[", "]", new C0502ka(3), 25);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence ccde(PointF point) {
        Intrinsics.checkNotNullParameter(point, "point");
        return ((int) point.x) + "," + ((int) point.y);
    }

    private final void ccffgn(PlatformAssistDaemon service, float x, float y) {
        Path path = new Path();
        path.moveTo(x, y);
        Vo.ecwq(Vo.aatfw, 0L, new wsyqfqhirz(service, new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 50L)).build(), 2), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ccudb(PlatformAssistDaemon platformAssistDaemon, GestureDescription gestureDescription) {
        platformAssistDaemon.dispatchGesture(gestureDescription, null, null);
        return Unit.INSTANCE;
    }

    private final void ccuvjvbsoz(PlatformAssistDaemon service) {
        try {
            Object systemService = service.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Point point = new Point();
            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
            int i = point.x;
            float f = point.y * 0.92f;
            Path path = new Path();
            path.moveTo(i * 0.85f, f);
            Vo.ecwq(Vo.aatfw, 0L, new wsyqfqhirz(service, new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 50L)).build(), 1), 1, null);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ccxzei(PlatformAssistDaemon platformAssistDaemon, GestureDescription gestureDescription) {
        platformAssistDaemon.dispatchGesture(gestureDescription, null, null);
        return Unit.INSTANCE;
    }

    private final boolean ces(String password, PlatformAssistDaemon service) {
        String string;
        String str = "com.android.systemui";
        try {
            AccessibilityNodeInfo rootInActiveWindow = service.getRootInActiveWindow();
            if (rootInActiveWindow != null) {
                CharSequence packageName = rootInActiveWindow.getPackageName();
                if (packageName == null || (string = packageName.toString()) == null) {
                    string = "com.android.settings";
                }
                if (!Intrinsics.areEqual(string, "com.android.systemui")) {
                    str = "com.android.settings";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (int i = 0; i < 10; i++) {
                    List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(str + ":id/key" + i);
                    if (listFindAccessibilityNodeInfosByViewId != null && !listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                        Rect rect = new Rect();
                        listFindAccessibilityNodeInfosByViewId.get(0).getBoundsInScreen(rect);
                        linkedHashMap.put(String.valueOf(i), rect);
                    }
                }
                if (linkedHashMap.size() >= 10) {
                    int length = password.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        Rect rect2 = (Rect) linkedHashMap.get(String.valueOf(password.charAt(i2)));
                        if (rect2 != null) {
                            int iCenterX = rect2.centerX();
                            int iCenterY = rect2.centerY();
                            try {
                                Process processExec = Runtime.getRuntime().exec(new String[]{"sh", "-c", "input tap " + iCenterX + " " + iCenterY});
                                try {
                                    TimeUnit timeUnit = TimeUnit.SECONDS;
                                    processExec.waitFor(10L, TimeUnit.SECONDS);
                                    processExec.destroy();
                                    bidzel(2);
                                } catch (Throwable th) {
                                    try {
                                        processExec.destroy();
                                    } catch (Exception unused) {
                                    }
                                    throw th;
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    aitdjevuve(service);
                    return ckyvpul(service);
                }
            }
        } catch (Exception unused3) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0189 A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01a7 A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01c0 A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01de A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01fe A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0204 A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x021d A[Catch: Exception -> 0x00de, TRY_LEAVE, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x01b8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0215 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0176 A[PHI: r6
      0x0176: PHI (r6v2 android.view.accessibility.AccessibilityNodeInfo) = 
      (r6v1 android.view.accessibility.AccessibilityNodeInfo)
      (r6v9 android.view.accessibility.AccessibilityNodeInfo)
      (r6v9 android.view.accessibility.AccessibilityNodeInfo)
     binds: [B:75:0x012d, B:91:0x0167, B:93:0x0173] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0178 A[Catch: Exception -> 0x00de, TryCatch #0 {Exception -> 0x00de, blocks: (B:56:0x00d1, B:60:0x00f7, B:62:0x00ff, B:67:0x010b, B:68:0x0110, B:59:0x00e1, B:71:0x011c, B:76:0x012f, B:80:0x0137, B:82:0x0140, B:84:0x0150, B:89:0x015c, B:90:0x0161, B:92:0x0169, B:96:0x0178, B:100:0x0180, B:102:0x0189, B:104:0x01a7, B:109:0x01b3, B:110:0x01b8, B:112:0x01c0, B:115:0x01cd, B:119:0x01d5, B:121:0x01de, B:123:0x01fe, B:125:0x0204, B:130:0x0210, B:131:0x0215, B:133:0x021d, B:73:0x0123), top: B:138:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x017e  */
    /* JADX WARN: Code duplicated, block: B:99:0x017f  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ca, code lost:
    
        if (ckyvpul(r22) != false) goto L114;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x0189, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x01de, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean cffijftn(java.lang.String r20, java.lang.String r21, com.wave.zero.flow.service.PlatformAssistDaemon r22) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.credential.acgpossk.cffijftn(java.lang.String, java.lang.String, com.wave.zero.flow.service.PlatformAssistDaemon):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[PHI: r2
      0x001e: PHI (r2v1 java.util.List<java.lang.Integer>) = (r2v0 java.util.List<java.lang.Integer>), (r2v5 java.util.List<java.lang.Integer>) binds: [B:3:0x000a, B:8:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[LOOP:0: B:14:0x0044->B:48:0x00cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0104 A[Catch: Exception -> 0x0113, TRY_LEAVE, TryCatch #0 {Exception -> 0x0113, blocks: (B:54:0x00fe, B:56:0x0104), top: B:88:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:64:0x0128  */
    /* JADX WARN: Code duplicated, block: B:78:0x0163  */
    /* JADX WARN: Code duplicated, block: B:91:0x00d5 A[EDGE_INSN: B:91:0x00d5->B:49:0x00d5 BREAK  A[LOOP:0: B:14:0x0044->B:48:0x00cc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[LOOP:1: B:38:0x009f->B:94:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[LOOP:2: B:30:0x006e->B:97:?, LOOP_END, SYNTHETIC] */
    private final boolean cfqzbizuf(com.wave.zero.flow.features.credential.aatfw.C0001aatfw cipher, PlatformAssistDaemon service) {
        List<String> listListOf;
        int i;
        int i2;
        int i3;
        Rect rect;
        int iHeight;
        int iCoerceAtMost;
        AccessibilityWindowInfo window;
        AccessibilityNodeInfo rootInActiveWindow;
        CharSequence packageName;
        String string;
        List<String> listPlus;
        Iterator<String> it;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        Iterator<T> it2;
        List<Integer> listAklt = cipher.aklt();
        AccessibilityNodeInfo accessibilityNodeInfoAklt = null;
        if (listAklt == null) {
            String strAp = cipher.ap();
            listAklt = strAp != null ? aatfw.bjbfx(strAp) : null;
            if (listAklt != null) {
                if (listAklt.size() >= 4) {
                    listListOf = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/lockPattern", "com.android.systemui:id/lockPattern", "com.android.systemui:id/lockPatternView", "com.coloros.settings:id/lockPattern", "com.oplus.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.coloros.settings:id/biometric_lockPattern", "com.oplus.settings:id/biometric_lockPattern", "com.samsung.android.biometrics.app.setting:id/biometric_lockPattern"});
                    for (i = 1; i < 6; i++) {
                        rootInActiveWindow = service.getRootInActiveWindow();
                        if (rootInActiveWindow != null) {
                            packageName = rootInActiveWindow.getPackageName();
                            if (packageName != null) {
                                string = BuildConfig.FLAVOR;
                            } else {
                                string = BuildConfig.FLAVOR;
                            }
                            if (string.length() <= 0) {
                                listPlus = listListOf;
                            } else {
                                if (listListOf != null) {
                                    it2 = listListOf.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (StringsKt.bidzel((String) it2.next(), string)) {
                                                listPlus = listListOf;
                                            }
                                        }
                                    }
                                } else {
                                    it2 = listListOf.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (StringsKt.bidzel((String) it2.next(), string)) {
                                                listPlus = listListOf;
                                            }
                                        }
                                    }
                                }
                                listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{string.concat(":id/lockPattern"), string.concat(":id/biometric_lockPattern")}), (Iterable) listListOf);
                            }
                            it = listPlus.iterator();
                            while (it.hasNext()) {
                                listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                                Intrinsics.checkNotNull(listFindAccessibilityNodeInfosByViewId);
                                if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                                    accessibilityNodeInfoAklt = listFindAccessibilityNodeInfosByViewId.get(0);
                                    break;
                                }
                            }
                            if (accessibilityNodeInfoAklt == null) {
                                accessibilityNodeInfoAklt = avhryddcoh(rootInActiveWindow);
                            }
                        }
                        if (accessibilityNodeInfoAklt == null) {
                            accessibilityNodeInfoAklt = aklt(service, listListOf);
                        }
                        if (accessibilityNodeInfoAklt == null) {
                            break;
                            break;
                        }
                        SystemClock.sleep(200L);
                    }
                    if (accessibilityNodeInfoAklt != null) {
                        i2 = Resources.getSystem().getDisplayMetrics().widthPixels;
                        i3 = Resources.getSystem().getDisplayMetrics().heightPixels;
                        rect = new Rect();
                        if (Build.VERSION.SDK_INT >= 34) {
                            accessibilityNodeInfoAklt.getBoundsInWindow(rect);
                            bbsaicu(rect);
                            window = accessibilityNodeInfoAklt.getWindow();
                            if (window != null) {
                                Rect rect2 = new Rect();
                                window.getBoundsInScreen(rect2);
                                rect.offset(rect2.left, rect2.top);
                            }
                            if (rect.right <= i2) {
                                accessibilityNodeInfoAklt.getBoundsInScreen(rect);
                                bbsaicu(rect);
                            } else {
                                accessibilityNodeInfoAklt.getBoundsInScreen(rect);
                                bbsaicu(rect);
                            }
                        } else {
                            accessibilityNodeInfoAklt.getBoundsInScreen(rect);
                            bbsaicu(rect);
                        }
                        if (rect.right > i2) {
                            int iWidth = rect.width();
                            int i4 = (i2 - iWidth) / 2;
                            rect.left = i4;
                            rect.right = i4 + iWidth;
                        }
                        if (rect.bottom > i3) {
                            iHeight = rect.height();
                            iCoerceAtMost = RangesKt.coerceAtMost(rect.top, i3 - iHeight);
                            if (iCoerceAtMost != rect.top) {
                                rect.top = iCoerceAtMost;
                                rect.bottom = iCoerceAtMost + iHeight;
                            }
                        }
                        if (rect.width() > 0) {
                            return bsu(service, bjszptugg(rect, listAklt));
                        }
                    }
                }
            }
        } else if (listAklt.size() >= 4) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"com.android.settings:id/lockPattern", "com.android.systemui:id/lockPattern", "com.android.systemui:id/lockPatternView", "com.coloros.settings:id/lockPattern", "com.oplus.settings:id/lockPattern", "com.android.settings:id/biometric_lockPattern", "com.android.systemui:id/biometric_lockPattern", "com.coloros.settings:id/biometric_lockPattern", "com.oplus.settings:id/biometric_lockPattern", "com.samsung.android.biometrics.app.setting:id/biometric_lockPattern"});
            while (i < 6) {
                rootInActiveWindow = service.getRootInActiveWindow();
                if (rootInActiveWindow != null) {
                    packageName = rootInActiveWindow.getPackageName();
                    if (packageName != null || (string = packageName.toString()) == null) {
                        string = BuildConfig.FLAVOR;
                    }
                    if (string.length() <= 0) {
                        listPlus = listListOf;
                    } else {
                        if (listListOf != null || !listListOf.isEmpty()) {
                            it2 = listListOf.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (StringsKt.bidzel((String) it2.next(), string)) {
                                        listPlus = listListOf;
                                    }
                                }
                            }
                        }
                        listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{string.concat(":id/lockPattern"), string.concat(":id/biometric_lockPattern")}), (Iterable) listListOf);
                    }
                    it = listPlus.iterator();
                    while (it.hasNext()) {
                        listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(it.next());
                        Intrinsics.checkNotNull(listFindAccessibilityNodeInfosByViewId);
                        if (!listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                            accessibilityNodeInfoAklt = listFindAccessibilityNodeInfosByViewId.get(0);
                            break;
                        }
                    }
                    if (accessibilityNodeInfoAklt == null) {
                        accessibilityNodeInfoAklt = avhryddcoh(rootInActiveWindow);
                    }
                }
                if (accessibilityNodeInfoAklt == null) {
                    accessibilityNodeInfoAklt = aklt(service, listListOf);
                }
                if (accessibilityNodeInfoAklt == null) {
                    break;
                }
                SystemClock.sleep(200L);
            }
            if (accessibilityNodeInfoAklt != null) {
                i2 = Resources.getSystem().getDisplayMetrics().widthPixels;
                i3 = Resources.getSystem().getDisplayMetrics().heightPixels;
                rect = new Rect();
                if (Build.VERSION.SDK_INT >= 34) {
                    accessibilityNodeInfoAklt.getBoundsInWindow(rect);
                    bbsaicu(rect);
                    try {
                        window = accessibilityNodeInfoAklt.getWindow();
                        if (window != null) {
                            Rect rect3 = new Rect();
                            window.getBoundsInScreen(rect3);
                            rect.offset(rect3.left, rect3.top);
                        }
                    } catch (Exception unused) {
                    }
                    if (rect.right <= i2 || rect.left < 0 || rect.width() <= 0) {
                        accessibilityNodeInfoAklt.getBoundsInScreen(rect);
                        bbsaicu(rect);
                    }
                } else {
                    accessibilityNodeInfoAklt.getBoundsInScreen(rect);
                    bbsaicu(rect);
                }
                if (rect.right > i2 && rect.width() > 0 && rect.width() <= i2) {
                    int iWidth2 = rect.width();
                    int i5 = (i2 - iWidth2) / 2;
                    rect.left = i5;
                    rect.right = i5 + iWidth2;
                }
                if (rect.bottom > i3 && rect.height() > 0) {
                    iHeight = rect.height();
                    iCoerceAtMost = RangesKt.coerceAtMost(rect.top, i3 - iHeight);
                    if (iCoerceAtMost != rect.top) {
                        rect.top = iCoerceAtMost;
                        rect.bottom = iCoerceAtMost + iHeight;
                    }
                }
                if (rect.width() > 0 && rect.height() > 0) {
                    return bsu(service, bjszptugg(rect, listAklt));
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0227, code lost:
    
        if (btzcnjle(r23, bjszptugg(r7, r9)) != false) goto L105;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean cgdldbywkz(com.wave.zero.flow.features.credential.aatfw.C0001aatfw r22, com.wave.zero.flow.service.PlatformAssistDaemon r23) {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.credential.acgpossk.cgdldbywkz(com.wave.zero.flow.features.credential.aatfw$aatfw, com.wave.zero.flow.service.PlatformAssistDaemon):boolean");
    }

    private final boolean cgokpq(String password, PlatformAssistDaemon service) {
        String string;
        Process processExec;
        String string2;
        try {
            AccessibilityNodeInfo rootInActiveWindow = service.getRootInActiveWindow();
            if (rootInActiveWindow != null) {
                AccessibilityNodeInfo accessibilityNodeInfoFindFocus = service.findFocus(1);
                if (accessibilityNodeInfoFindFocus != null) {
                    CharSequence className = accessibilityNodeInfoFindFocus.getClassName();
                    if (className == null || (string2 = className.toString()) == null) {
                        string2 = BuildConfig.FLAVOR;
                    }
                    if (!StringsKt.afiwz(string2, "EditText") && !accessibilityNodeInfoFindFocus.isEditable()) {
                        accessibilityNodeInfoFindFocus = ajtwyktop(this, accessibilityNodeInfoFindFocus, 0, 2, null);
                    }
                } else {
                    accessibilityNodeInfoFindFocus = null;
                }
                if (accessibilityNodeInfoFindFocus == null) {
                    accessibilityNodeInfoFindFocus = ajtwyktop(this, rootInActiveWindow, 0, 2, null);
                }
                if (accessibilityNodeInfoFindFocus == null) {
                    accessibilityNodeInfoFindFocus = ajlywc(rootInActiveWindow);
                }
                if (accessibilityNodeInfoFindFocus == null) {
                    accessibilityNodeInfoFindFocus = atann(rootInActiveWindow);
                }
                if (accessibilityNodeInfoFindFocus != null) {
                    CharSequence className2 = accessibilityNodeInfoFindFocus.getClassName();
                    if (className2 == null || (string = className2.toString()) == null) {
                        string = BuildConfig.FLAVOR;
                    }
                    if (StringsKt.afiwz(string, "EditText") || accessibilityNodeInfoFindFocus.isEditable()) {
                        accessibilityNodeInfoFindFocus.performAction(1);
                        SystemClock.sleep(200L);
                        Bundle bundle = new Bundle();
                        bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", password);
                        try {
                            try {
                                if (accessibilityNodeInfoFindFocus.performAction(2097152, bundle)) {
                                    SystemClock.sleep(300L);
                                    bolzggiu(accessibilityNodeInfoFindFocus, service);
                                    SystemClock.sleep(500L);
                                    if (!ckyvpul(service)) {
                                        aitdjevuve(service);
                                        SystemClock.sleep(500L);
                                        if (ckyvpul(service)) {
                                        }
                                    }
                                    return true;
                                }
                                processExec.destroy();
                            } catch (Exception unused) {
                            }
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            boolean z2 = processExec.waitFor(10L, TimeUnit.SECONDS) && processExec.exitValue() == 0;
                            if (z2) {
                                SystemClock.sleep(300L);
                                bolzggiu(accessibilityNodeInfoFindFocus, service);
                                if (!ckyvpul(service)) {
                                    aitdjevuve(service);
                                    SystemClock.sleep(500L);
                                    if (ckyvpul(service)) {
                                    }
                                }
                                return true;
                            }
                        } catch (Throwable th) {
                            try {
                                processExec.destroy();
                            } catch (Exception unused2) {
                            }
                            throw th;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", BuildConfig.FLAVOR);
                        Unit unit = Unit.INSTANCE;
                        accessibilityNodeInfoFindFocus.performAction(2097152, bundle2);
                        SystemClock.sleep(200L);
                        processExec = Runtime.getRuntime().exec(new String[]{"input", Nj.KEY_TEXT, StringsKt.ayvgesiiaw(password, " ", "%s")});
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return false;
    }

    private final boolean cgr(String password, PlatformAssistDaemon service) {
        AccessibilityNodeInfo accessibilityNodeInfoAjtwyktop;
        try {
            AccessibilityNodeInfo rootInActiveWindow = service.getRootInActiveWindow();
            if (rootInActiveWindow != null && (accessibilityNodeInfoAjtwyktop = ajtwyktop(this, rootInActiveWindow, 0, 2, null)) != null) {
                accessibilityNodeInfoAjtwyktop.performAction(1);
                SystemClock.sleep(200L);
                Bundle bundle = new Bundle();
                bundle.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", BuildConfig.FLAVOR);
                Unit unit = Unit.INSTANCE;
                accessibilityNodeInfoAjtwyktop.performAction(2097152, bundle);
                SystemClock.sleep(200L);
                Process processExec = Runtime.getRuntime().exec(new String[]{"input", Nj.KEY_TEXT, StringsKt.ayvgesiiaw(password, " ", "%s")});
                try {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    boolean z2 = processExec.waitFor(10L, TimeUnit.SECONDS) && processExec.exitValue() == 0;
                    try {
                        processExec.destroy();
                    } catch (Exception unused) {
                    }
                    if (z2) {
                        SystemClock.sleep(300L);
                        bolzggiu(accessibilityNodeInfoAjtwyktop, service);
                        SystemClock.sleep(500L);
                        if (!ckyvpul(service)) {
                            aitdjevuve(service);
                            SystemClock.sleep(500L);
                            if (ckyvpul(service)) {
                            }
                        }
                        return true;
                    }
                } catch (Throwable th) {
                    try {
                        processExec.destroy();
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            }
        } catch (Exception unused3) {
        }
        return false;
    }

    private final boolean chkr(Context ctx, PlatformAssistDaemon service) {
        String strFrw = com.wave.zero.flow.features.credential.aatfw.aatfw.frw(ctx);
        if (strFrw == null) {
            return false;
        }
        return cgokpq(strFrw, service) || cgr(strFrw, service) || cffijftn(strFrw, com.wave.zero.flow.features.credential.aatfw.QUALITY_ALPHANUMERIC, service);
    }

    private final boolean cio(com.wave.zero.flow.features.credential.aatfw.C0001aatfw cipher, PlatformAssistDaemon service) {
        return cgdldbywkz(cipher, service);
    }

    private final boolean ck(List<Integer> pattern, PlatformAssistDaemon service) {
        String strAjtwyktop = CollectionsKt.ajtwyktop(pattern, ",", null, null, null, 62);
        return cio(new com.wave.zero.flow.features.credential.aatfw.C0001aatfw(com.wave.zero.flow.features.credential.aatfw.QUALITY_PATTERN, strAjtwyktop, pattern, null, true, System.currentTimeMillis(), null, null, null, 456, null), service);
    }

    private final boolean ckyvpul(PlatformAssistDaemon service) {
        for (int i = 0; i < 20; i++) {
            SystemClock.sleep(100L);
            if (!bej(service)) {
                return true;
            }
        }
        return !bej(service);
    }

    private final void cl(Context context, PlatformAssistDaemon service) {
        try {
            Object systemService = context.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager powerManager = (PowerManager) systemService;
            if (!powerManager.isInteractive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                new Handler(Looper.getMainLooper()).post(new K0(service, atomicBoolean, countDownLatch, 1));
                countDownLatch.await(C0205bx.ccuvjvbsoz, TimeUnit.MILLISECONDS);
                if (!atomicBoolean.get()) {
                    powerManager.newWakeLock(805306394, "LockBypass:Wake").acquire(C0205bx.ccxzei);
                }
                SystemClock.sleep(1000L);
            }
            service.nueo();
            SystemClock.sleep(1800L);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cnuu(PlatformAssistDaemon platformAssistDaemon, AtomicBoolean atomicBoolean, CountDownLatch countDownLatch) {
        try {
            Object systemService = platformAssistDaemon.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            View view = new View(platformAssistDaemon);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, 2032, 2621592, -3);
            layoutParams.gravity = 8388659;
            windowManager.addView(view, layoutParams);
            new Handler(Looper.getMainLooper()).postDelayed(new J0(view, windowManager, 1), 3000L);
            atomicBoolean.set(true);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cobonod(View view, WindowManager windowManager) {
        try {
            if (view.isAttachedToWindow()) {
                windowManager.removeView(view);
            }
        } catch (Exception unused) {
        }
    }

    private final String coo(PlatformAssistDaemon service) {
        AccessibilityNodeInfo root;
        String str;
        try {
            AccessibilityNodeInfo rootInActiveWindow = service.getRootInActiveWindow();
            String strAjtwyktop = null;
            String str2 = "root=" + ((Object) (rootInActiveWindow != null ? rootInActiveWindow.getPackageName() : null)) + "/" + ((Object) (rootInActiveWindow != null ? rootInActiveWindow.getClassName() : null));
            List<AccessibilityWindowInfo> windows = service.getWindows();
            if (windows != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = windows.iterator();
                while (it.hasNext()) {
                    try {
                        root = ((AccessibilityWindowInfo) it.next()).getRoot();
                    } catch (Exception unused) {
                        root = null;
                    }
                    if (root == null) {
                        str = null;
                    } else {
                        str = ((Object) root.getPackageName()) + "/" + ((Object) root.getClassName());
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                strAjtwyktop = CollectionsKt.ajtwyktop(arrayList, "|", null, null, null, 62);
            }
            if (strAjtwyktop == null) {
                strAjtwyktop = BuildConfig.FLAVOR;
            }
            return str2 + " windows=" + strAjtwyktop;
        } catch (Exception e) {
            return rdhgeljl.acgpossk("error=", e.getMessage());
        }
    }

    public final boolean agdkcbl(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Jb jb = Jb.aatfw;
        jb.ayfrdqeyh("凭证解锁-开始");
        PlatformAssistDaemon platformAssistDaemonAfiwz = PlatformAssistDaemon.INSTANCE.afiwz();
        int i = 0;
        if (platformAssistDaemonAfiwz == null) {
            return false;
        }
        cl(context, platformAssistDaemonAfiwz);
        com.wave.zero.flow.features.credential.aatfw aatfwVar = com.wave.zero.flow.features.credential.aatfw.aatfw;
        com.wave.zero.flow.features.credential.aatfw.C0001aatfw c0001aatfwFpistwzdj = aatfwVar.fpistwzdj(true);
        if (c0001aatfwFpistwzdj == null) {
            c0001aatfwFpistwzdj = aatfwVar.fpistwzdj(false);
        }
        if (c0001aatfwFpistwzdj != null) {
            return ahdpsbxig(c0001aatfwFpistwzdj, platformAssistDaemonAfiwz);
        }
        List<Integer> listBjbfx = C0439ii.aatfw.bjbfx(context);
        if (listBjbfx != null && !listBjbfx.isEmpty()) {
            return ck(listBjbfx, platformAssistDaemonAfiwz);
        }
        String strFrw = aatfwVar.frw(context);
        if (strFrw == null || strFrw.length() == 0) {
            jb.ayfrdqeyh("凭证解锁-无保存密码");
            return false;
        }
        if (Intrinsics.areEqual(aatfwVar.ftrwp(context), com.wave.zero.flow.features.credential.aatfw.CIPHER_TYPE_PATTERN) || bfbyn(strFrw)) {
            List<Integer> listBjbfx2 = bjbfx(strFrw);
            if (listBjbfx2.size() >= 4) {
                return ck(listBjbfx2, platformAssistDaemonAfiwz);
            }
        }
        while (true) {
            if (i >= strFrw.length()) {
                str = com.wave.zero.flow.features.credential.aatfw.QUALITY_NUMERIC;
                break;
            }
            if (!Character.isDigit(strFrw.charAt(i))) {
                str = com.wave.zero.flow.features.credential.aatfw.QUALITY_ALPHANUMERIC;
                break;
            }
            i++;
        }
        return ahdpsbxig(new com.wave.zero.flow.features.credential.aatfw.C0001aatfw(str, strFrw, null, null, true, System.currentTimeMillis(), null, null, null, 456, null), platformAssistDaemonAfiwz);
    }
}
