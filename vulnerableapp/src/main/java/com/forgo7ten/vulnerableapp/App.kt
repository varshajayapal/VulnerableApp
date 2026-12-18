package com.forgo7ten.vulnerableapp

import android.app.Application

/**
 * @ClassName App
 * @Description // 全局App
 * @Author Forgo7ten
 **/
class App() : Application() {
    override fun onCreate() {
        super.onCreate()
        if (HookingDetector.isHooked(this)) {
            throw SecurityException("Dynamic instrumentation detected")
        }
        // 保存全局Context
        ConstValue.appContext = this
        ConstValue.initVulnerabilities()
    }
}