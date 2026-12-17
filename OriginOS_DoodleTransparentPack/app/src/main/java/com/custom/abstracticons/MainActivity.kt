package com.custom.abstracticons

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "抽象混搭图标包已安装！\n\n请前往 vivo 手机：\n设置 > 桌面、锁屏与壁纸 > 图标 > 已下载\n点击本图标包即可一键应用。"
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }
        setContentView(tv)
    }
}
