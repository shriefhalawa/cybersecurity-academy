

package com.example.cybersecurityacademy

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 20, 35)
    private val card = Color.rgb(25, 39, 59)
    private val cyan = Color.rgb(0, 210, 220)
    private val white = Color.WHITE

    private val stages = listOf(
        "المرحلة الأولى: أساسيات الحاسوب",
        "المرحلة الثانية: أنظمة التشغيل",
        "المرحلة الثالثة: الشبكات والإنترنت",
        "المرحلة الرابعة: أساسيات الأمن السيبراني",
        "المرحلة الخامسة: أمن الشبكات",
        "المرحلة السادسة: اختبار الاختراق الأخلاقي",
        "المرحلة السابعة: البرمجة والأتمتة الأمنية",
        "المرحلة الثامنة: الاحتراف والتخصص"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun createLayout(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 18)
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setBackgroundColor(bg)
        }
    }

    private fun addText(
        parent: LinearLayout,
        text: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) {
        val tv = TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            gravity = Gravity.RIGHT
            setPadding(8, 12, 8, 12)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
        parent.addView(tv)
    }

    private fun addButton(
        parent: LinearLayout,
        text: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            this.text = text
            setTextColor(white)
            setBackgroundColor(card)
            textSize = 16f
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 7, 0, 7)
        parent.addView(button, params)
    }

    private fun showHome() {
        val root = createLayout()

        addText(root, "🛡 أكاديمية الأمن السيبراني", 25f, cyan, true)
        addText(root, "رحلتك من الصفر إلى الاحتراف", 17f, white)

        addText(root, "مرحباً بك في عالم الأمن السيبراني", 19f, cyan, true)

        addText(
            root,
            "منصة تعليمية متكاملة لدراسة الحماية الرقمية، " +
            "أنظمة التشغيل، الشبكات، البرمجة، واختبار الاختراق الأخلاقي.",
            16f,
            white
        )

        addButton(root, "📚 المناهج والمراحل التعليمية") {
            showStages()
        }

        addButton(root, "🧪 الاختبارات والتقييم") {
            showQuiz()
        }

        addButton(root, "🔐 مختبر التدريب الأمني") {
            showLab()
        }

        addButton(root, "📊 تقدمي في التعلم") {
            showProgress()
        }

        addButton(root, "ℹ️ عن الأكاديمية") {
            showAbout()
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun showStages() {
        val root = createLayout()

        addText(root, "المراحل التعليمية", 25f, cyan, true)

        stages.forEachIndexed { index, stage ->
            addButton(root, stage) {
                showLessons(index)
            }
        }

        addButton(root, "العودة للرئيسية") {
            showHome()
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun showLessons(stage: Int) {
        val root = createLayout()

        addText(root, stages[stage], 23f, cyan, true)

        val lessons = when (stage) {
            0 -> listOf(
                "مقدمة في الحاسوب",
                "مكونات الكمبيوتر",
                "المعالج والذاكرة",
                "أنظمة الملفات",
                "مبادئ البرمجيات"
            )

            1 -> listOf(
                "مقدمة في أنظمة التشغيل",
                "نظام Windows",
                "نظام Linux",
                "سطر الأوامر",
                "إدارة المستخدمين والصلاحيات"
            )

            2 -> listOf(
                "مقدمة في الشبكات",
                "عناوين IP",
                "بروتوكولات TCP و UDP",
                "DNS و DHCP",
                "الإنترنت وأجهزة الشبكات"
            )

            3 -> listOf(
                "مفهوم الأمن السيبراني",
                "أنواع التهديدات",
                "التشفير",
                "كلمات المرور والمصادقة",
                "الهندسة الاجتماعية"
            )

            4 -> listOf(
                "أساسيات أمن الشبكات",
                "الجدران النارية",
                "أنظمة كشف التسلل",
                "مراقبة حركة الشبكة",
                "تأمين أجهزة الشبكات"
            )

            5 -> listOf(
                "مفهوم اختبار الاختراق",
                "جمع المعلومات المصرح به",
                "فحص الثغرات",
                "تحليل المخاطر",
                "كتابة التقارير الأمنية"
            )

            6 -> listOf(
                "مقدمة في Python",
                "الأتمتة الأمنية",
                "تحليل السجلات",
                "معالجة البيانات",
                "أدوات الأمن البرمجية"
            )

            else -> listOf(
                "الاستجابة للحوادث",
                "التحليل الجنائي الرقمي",
                "أمن التطبيقات",
                "أمن الأنظمة المتقدم",
                "المشروع النهائي"
            )
        }

        lessons.forEachIndexed { index, lesson ->
            addButton(root, "الدرس ${index + 1}: $lesson") {
                showLesson(lesson)
            }
        }

        addButton(root, "العودة للمراحل") {
            showStages()
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun showLesson(lesson: String) {
        val root = createLayout()

        addText(root, lesson, 24f, cyan, true)

        addText(
            root,
            "أهلاً بك في هذا الدرس.\n\n" +
            "ستتعلم في هذا الجزء المفاهيم الأساسية المتعلقة بالموضوع، " +
            "وكيفية فهمه وتطبيقه في مجال الأمن السيبراني.\n\n" +
            "هدفنا هو بناء معرفة قوية خطوة بخطوة، " +
            "مع الالتزام بالتدريب القانوني والأخلاقي.\n\n" +
            "هذا القسم هو الهيكل الأول للدرس، وسيتم استكمال المحتوى " +
            "التعليمي التفصيلي والشرح والأمثلة والتمارين.",
            17f,
            white
        )

        addButton(root, "العودة للدروس") {
            showStages()
        }

        addButton(root, "الرئيسية") {
            showHome()
        }

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun showQuiz() {
        val root = createLayout()

        addText(root, "اختبار المعلومات", 25f, cyan, true)

        addText(
            root,
            "ما المقصود بالأمن السيبراني؟",
            19f,
            white,
            true
        )

        val options = listOf(
            "حماية الأنظمة والشبكات والبيانات",
            "تصميم الصور فقط",
            "صيانة الطابعات",
            "كتابة المستندات"
        )

        val group = RadioGroup(this)
        group.orientation = RadioGroup.VERTICAL

        options.forEach { option ->
            val radio = RadioButton(this)
            radio.text = option
            radio.textSize = 16f
            radio.setTextColor(white)
            group.addView(radio)
        }

        root.addView(group)

        addButton(root, "تأكيد الإجابة") {
            val selected = group.checkedRadioButtonId
            if (selected == -1) {
                Toast.makeText(this, "اختر إجابة أولاً", Toast.LENGTH_SHORT).show()
            } else {
                val answer = findViewById<RadioButton>(selected)
                if (answer.text == options[0]) {
                    Toast.makeText(this, "إجابة صحيحة!", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "حاول مرة أخرى", Toast.LENGTH_LONG).show()
                }
            }
        }

        addButton(root, "الرئيسية") {
            showHome()
        }

        setContentView(root)
    }

    private fun showLab() {
        val root = createLayout()

        addText(root, "مختبر التدريب الأمني", 24f, cyan, true)

        addText(
            root,
            "بيئة تعليمية للتدريب على مفاهيم الأمن السيبراني " +
            "باستخدام أمثلة آمنة ومحاكاة محلية.\n\n" +
            "ستشمل التدريبات القادمة:\n" +
            "• أساسيات Linux\n" +
            "• تحليل الشبكات\n" +
            "• اكتشاف الثغرات في بيئات تجريبية\n" +
            "• تحليل سجلات الأنظمة\n" +
            "• حماية التطبيقات",
            17f,
            white
        )

        addButton(root, "الرئيسية") {
            showHome()
        }

        setContentView(root)
    }

    private fun showProgress() {
        val root = createLayout()

        addText(root, "تقدمك في الأكاديمية", 24f, cyan, true)

        addText(
            root,
            "مرحباً بك في رحلتك التعليمية.\n\n" +
            "المراحل التعليمية: 8\n" +
            "الهدف: إكمال جميع المراحل والوصول إلى الاحتراف.\n\n" +
            "سيتم تطوير نظام حفظ الدروس والاختبارات ونسبة الإنجاز.",
            17f,
            white
        )

        addButton(root, "الرئيسية") {
            showHome()
        }

        setContentView(root)
    }

    private fun showAbout() {
        val root = createLayout()

        addText(root, "عن الأكاديمية", 25f, cyan, true)

        addText(
            root,
            "أكاديمية الأمن السيبراني\n\n" +
            "مشروع تعليمي عربي يهدف إلى إعداد متعلم قادر على فهم " +
            "الأمن السيبراني وتطبيقاته من المستوى المبتدئ إلى المتقدم.\n\n" +
            "التعلم مسؤولية، والتدريب الأخلاقي أساس الاحتراف.",
            17f,
            white
        )

        addButton(root, "الرئيسية") {
            showHome()
        }

        setContentView(root)
    }
}
