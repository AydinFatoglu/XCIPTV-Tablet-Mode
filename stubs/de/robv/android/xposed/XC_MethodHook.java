package de.robv.android.xposed;

public abstract class XC_MethodHook {
    public final class Unhook {}
    protected void afterHookedMethod(MethodHookParam param) throws Throwable {}

    public static class MethodHookParam {
        public void setResult(Object result) {}
    }
}
