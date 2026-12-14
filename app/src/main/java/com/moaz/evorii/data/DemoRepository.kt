package com.moaz.evorii.data

import com.moaz.evorii.domain.Profile

/** Local demo data only. Replace with Firebase/API repository in the next phase. */
object DemoRepository {
    val allInterests = listOf("قراءة", "سفر", "رياضة", "طبخ", "موسيقى", "تقنية", "طبيعة", "فن", "أعمال", "لغات")
    val allValues = listOf("الأسرة", "الصدق", "الطموح", "الهدوء", "الكرم", "الالتزام")
    val countries = listOf("الكل", "السودان", "مصر", "السعودية", "الإمارات", "الأردن", "المغرب", "تركيا", "بريطانيا")

    val profiles = listOf(
        Profile(1, "سارة", 26, "السودان", "Sudan", "الخرطوم", "Khartoum", "طبيبة", "Doctor",
            "أبحث عن شريك جاد يقدّر الأسرة والطموح.", "Looking for a serious partner who values family and ambition.",
            listOf("قراءة", "سفر", "طبيعة"), listOf("الأسرة", "الصدق", "الطموح"), true, true),
        Profile(2, "ليلى", 24, "مصر", "Egypt", "القاهرة", "Cairo", "مهندسة", "Engineer",
            "هادئة، أحب التقنية والسفر.", "Calm, I love technology and travel.",
            listOf("تقنية", "سفر", "لغات"), listOf("الهدوء", "الصدق"), true, false),
        Profile(3, "نور", 28, "الأردن", "Jordan", "عمّان", "Amman", "معلمة", "Teacher",
            "الأسرة أولاً، وأحب القراءة والفن.", "Family first; I love reading and art.",
            listOf("قراءة", "فن", "طبخ"), listOf("الأسرة", "الكرم", "الالتزام"), true, true),
        Profile(4, "ريم", 25, "السعودية", "Saudi Arabia", "الرياض", "Riyadh", "مصممة", "Designer",
            "طموحة وأحب الأعمال والتصميم.", "Ambitious; I love business and design.",
            listOf("فن", "أعمال", "تقنية"), listOf("الطموح", "الصدق"), false, false),
        Profile(5, "هبة", 27, "المغرب", "Morocco", "الدار البيضاء", "Casablanca", "صيدلانية", "Pharmacist",
            "أحب الطبيعة والرياضة والحياة الهادئة.", "I love nature, sport and a calm life.",
            listOf("طبيعة", "رياضة", "طبخ"), listOf("الهدوء", "الأسرة"), true, false),
        Profile(6, "دانة", 23, "الإمارات", "UAE", "دبي", "Dubai", "رائدة أعمال", "Entrepreneur",
            "أبني مشروعي وأبحث عن شريك داعم.", "Building my business, looking for a supportive partner.",
            listOf("أعمال", "سفر", "لغات"), listOf("الطموح", "الكرم"), true, true),
        Profile(7, "مريم", 29, "تركيا", "Türkiye", "إسطنبول", "Istanbul", "مترجمة", "Translator",
            "أحب اللغات والثقافات والقراءة.", "I love languages, cultures and reading.",
            listOf("لغات", "قراءة", "سفر"), listOf("الصدق", "الالتزام", "الأسرة"), true, false),
        Profile(8, "آية", 22, "بريطانيا", "United Kingdom", "لندن", "London", "باحثة", "Researcher",
            "جادّة في خطوة الزواج، أحب العلم والطبيعة.", "Serious about marriage; I love science and nature.",
            listOf("قراءة", "طبيعة", "رياضة"), listOf("الالتزام", "الصدق", "الهدوء"), false, false)
    )
}
