/*
 * AppErrorTracker - Track app errors in the system.
 * Copyright (C) 2017 Fankes Studio(qzmmcn@163.com)
 * https://github.com/KitsunePie/AppErrorTracker
 *
 * This software is non-free but opensource software: you can redistribute it
 * and/or modify it under the terms of the GNU Affero General Public License
 * as published by the Free Software Foundation; either
 * version 3 of the License, or any later version.
 *
 * This software is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * and eula along with this software.  If not, see
 * <https://www.gnu.org/licenses/>
 *
 * This file is created by fankes on 2026/12/24.
 */
package com.fankes.apperrortracker.utils.factory

import android.widget.TextView
import androidx.core.text.PrecomputedTextCompat
import androidx.core.widget.TextViewCompat
import com.highcapable.betterandroid.system.extension.utils.AndroidVersion

/**
 * 提交可选择的预计算文本，并避开系统字符位置测量错误
 * @param text 预计算文本
 */
fun TextView.setSelectablePrecomputedText(text: PrecomputedTextCompat) {
    // Android 15 起 TextLine 的预计算分支忽略行内 offset，导致选区命中和高亮退化到整行
    if (AndroidVersion.isAtLeast(AndroidVersion.V))
        this.text = text.toString()
    else TextViewCompat.setPrecomputedText(this, text)
}