package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Test

/** 語音記賬尾數解析：名稱唔留數字殘尾，金額成段食晒。 */
class VoiceParseTest {

    private fun check(raw: String, name: String, amount: Double) {
        val (n, a) = parseVoiceLedgerInput(raw)
        assertEquals(name, n)
        assertEquals(amount, a!!, 0.001)
    }

    @Test fun trailingArabicWithCurrency() {
        check("松屋71蚊", "松屋", 71.0)
        check("松屋71元", "松屋", 71.0)
        check("松屋71 dollars", "松屋", 71.0)
        check("松屋７１蚊", "松屋", 71.0)
    }

    @Test fun trailingChineseNumber() {
        check("松屋七十一蚊", "松屋", 71.0)
        check("松屋七十1蚊", "松屋", 71.0)
        check("松屋7十一蚊", "松屋", 71.0)
    }

    @Test fun trailingDashSplitByAsr() {
        // ASR 將「七十一蚊」寫成「7-11蚊」，唔可以解析成名稱「松屋7-」金額 11
        check("松屋7-11蚊", "松屋", 71.0)
        check("松屋7-1蚊", "松屋", 71.0)
        check("咖啡3-15蚊", "咖啡", 35.0)
    }

    @Test fun fenHeardInsteadOfMan() {
        // ASR 將「唐記包點 20 蚊」聽錯做「唐記包點20分」，分等於蚊
        check("唐記包點20分", "唐記包點", 20.0)
        check("唐記包點 20 分", "唐記包點", 20.0)
        check("唐記包點二十分", "唐記包點", 20.0)
        check("20分唐記包點", "唐記包點", 20.0)
        check("松屋7-11分", "松屋", 71.0)
    }

    @Test fun gokHeardInsteadOfGo() {
        // ASR 將「地鐵三個九」聽錯做「地鐵三角九」，角等於個，即 $3.9
        check("地鐵三角九", "地鐵", 3.9)
        check("地鐵三個九", "地鐵", 3.9)
        check("地鐵3角9", "地鐵", 3.9)
        check("三角九地鐵", "地鐵", 3.9)
        check("地鐵三角半", "地鐵", 3.5)
    }

    @Test fun shopNameWithDashKept() {
        check("7-11 71蚊", "7-11", 71.0)
    }
}
