package com.aydinfatoglu.xciptvtabletuimode;

import android.app.UiModeManager;
import android.content.res.Configuration;

import java.lang.reflect.Method;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class XCIPTVTabletMode implements IXposedHookLoadPackage {
    private static final String TARGET_PACKAGE = "com.nathnetwork.xciptv";

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        if (!TARGET_PACKAGE.equals(loadPackageParam.packageName)) {
            return;
        }

        try {
            Method method = UiModeManager.class.getDeclaredMethod("getCurrentModeType");
            XposedBridge.hookMethod(method, new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) {
                        param.setResult(Configuration.UI_MODE_TYPE_NORMAL);
                    }
                });
            XposedBridge.log("XCIPTVTabletMode: UI_MODE_TYPE_NORMAL active for " + TARGET_PACKAGE);
        } catch (ReflectiveOperationException error) {
            XposedBridge.log("XCIPTVTabletMode: hook failed: " + error);
        }
    }
}
