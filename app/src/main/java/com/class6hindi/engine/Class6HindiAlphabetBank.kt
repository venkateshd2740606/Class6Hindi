package com.class6hindi.engine

import com.class6hindi.domain.model.HindiAlphabetEntry

object Class6HindiAlphabetBank {

    val all: List<HindiAlphabetEntry> = listOf(
        entry("विशेषण: अच्छा लड़का", "visheshan", "विशेषण: अच्छा लड़का", "Adjective qualifies noun", "✨", listOf("क्रिया", "संज्ञा", "सर्वनाम"), quizPrompt = "What is अच्छा?"),
        entry("क्रिया विशेषण: धीरे चलो", "kriya visheshan", "क्रिया विशेषण: धीरे चलो", "Adverb modifies verb", "🐢", listOf("संज्ञा", "सर्वनाम", "विशेषण"), quizPrompt = "What is धीरे?"),
        entry("समास: राजपुत्र", "samas raj", "समास: राजपुत्र", "Compound: king's son", "👑", listOf("राज+पुत्र", "राज-पुत्र", "राज पुत्र"), quizPrompt = "Which is compound word?"),
        entry("समास: गुरुकुल", "samas guru", "समास: गुरुकुल", "Compound: guru's school", "🎓", listOf("गुरु+कुल", "गुरु कुल", "गुरु-कुल"), quizPrompt = "Which is compound?"),
        entry("लिंग परिवर्तन: नायक-नायिका", "ling nayak", "लिंग परिवर्तन: नायक-नायिका", "Gender change pair", "🎭", listOf("नायक-नायक", "नायिका-नायिका", "नायक-राजा"), quizPrompt = "Correct pair?"),
        entry("वचन: पुस्तक-पुस्तकें", "vachan kitab", "वचन: पुस्तक-पुस्तकें", "Number change pair", "📚", listOf("पुस्तक-पुस्तक", "पुस्तकें-पुस्तक", "पुस्तक-किताब"), quizPrompt = "Correct plural?"),
        entry("कारक: राम ने खाना खाया", "karak ne", "कारक: राम ने खाना खाया", "Ne - agent case", "🍽️", listOf("को", "से", "का"), quizPrompt = "Which कारक in ने?"),
        entry("कारक: माँ को फल दो", "karak ko", "कारक: माँ को फल दो", "Ko - object case", "🍎", listOf("ने", "से", "का"), quizPrompt = "Which कारक in को?"),
        entry("वाक्य शुद्धि: वह स्कूल जाता है", "vakya", "वाक्य शुद्धि: वह स्कूल जाता है", "Correct sentence", "✅", listOf("वह स्कूल जाती है", "वह स्कूल जा रहा", "वह स्कूल गया"), quizPrompt = "Correct for boy?"),
        entry("अलंकार: मुख चंद्रमा सा", "alankar", "अलंकार: मुख चंद्रमा सा", "Simile - Upma", "🌙", listOf("रूपक", "अतिशयोक्ति", "मानवीकरण"), quizPrompt = "Which अलंकार?"),
        entry("रूपक: पवन पुत्र हनुमान", "rupak", "रूपक: पवन पुत्र हनुमान", "Metaphor", "🐒", listOf("उपमा", "अतिशयोक्ति", "यमक"), quizPrompt = "Which अलंकार?"),
        entry("संधि: विद्या+आलय=विद्यालय", "sandhi", "संधि: विद्या+आलय=विद्यालय", "Vowel sandhi", "🏫", listOf("विद्यालय", "विद्यालय्य", "विद्यालया"), quizPrompt = "Correct संधि?"),
        entry("साहित्य: तुलसीदास", "tulsi", "साहित्य: तुलसीदास", "Tulsidas - Ramcharitmanas", "📜", listOf("कबीर", "रहीम", "सूरदास"), quizPrompt = "Who wrote Ramcharitmanas?"),
        entry("साहित्य: कबीर के दोहे", "kabir", "साहित्य: कबीर के दोहे", "Kabir's couplets", "🪔", listOf("तुलसी", "मीरा", "रहीम"), quizPrompt = "Famous for dohe?"),
        entry("साहित्य: मीराबाई", "meera", "साहित्य: मीराबाई", "Meera - Krishna devotee", "🎵", listOf("तुलसी", "सूर", "रहीम"), quizPrompt = "Krishna devotee poet?"),
        entry("साहित्य: प्रेमचंद", "premchand", "साहित्य: प्रेमचंद", "Premchand - Godan author", "📖", listOf("हरिवंशराय", "महादेवी", "जयशंकर"), quizPrompt = "Godan author?"),
        entry("साहित्य: निराला", "nirala", "साहित्य: निराला", "Nirala - Chhayavaadi poet", "🌹", listOf("प्रसाद", "पंत", "महादेवी"), quizPrompt = "Chhayavaadi poet?"),
        entry("साहित्य: सुभाष चंद्र", "subhash", "साहित्य: सुभाष चंद्र", "Subhash - patriotic poems", "🇮🇳", listOf("तुलसी", "कबीर", "सूर"), quizPrompt = "Patriotic poet?"),
        entry("साहित्य: रहीम दास", "rahim", "साहित्य: रहीम दास", "Rahim - dohe writer", "📜", listOf("कबीर", "तुलसी", "सूर"), quizPrompt = "Dohe writer?"),
        entry("साहित्य: सूरदास", "sur", "साहित्य: सूरदास", "Surdas - Krishna poet", "🪈", listOf("कबीर", "मीरा", "रहीम"), quizPrompt = "Krishna leela poet?"),
        entry("साहित्य: हरिवंशराय बच्चन", "bachchan", "साहित्य: हरिवंशराय बच्चन", "Bachchan - Madhushala", "🍷", listOf("प्रेमचंद", "निराला", "पंत"), quizPrompt = "Madhushala author?"),
        entry("साहित्य: महादेवी वर्मा", "mahadevi", "साहित्य: महादेवी वर्मा", "Mahadevi - feminist poet", "✍️", listOf("सुभद्रा", "मीरा", "अमृता"), quizPrompt = "Famous women poet?"),
        entry("निबंध: डिजिटल भारत", "essay digital", "निबंध: डिजिटल भारत", "Essay on Digital India", "💻", listOf("खेल भारत", "कृषि भारत", "स्वच्छ भारत"), quizPrompt = "Essay topic?"),
        entry("निबंध: महिला सशक्तिकरण", "essay women", "निबंध: महिला सशक्तिकरण", "Women empowerment essay", "👩", listOf("पुरुष", "बच्चे", "वृद्ध"), quizPrompt = "Essay topic?"),
        entry("निबंध: जलवायु परिवर्तन", "essay climate", "निबंध: जलवायु परिवर्तन", "Climate change essay", "🌡️", listOf("मौसम", "खेल", "त्योहार"), quizPrompt = "Essay topic?"),
        entry("निबंध: विज्ञान के लाभ", "essay science", "निबंध: विज्ञान के लाभ", "Benefits of science", "🔬", listOf("कला", "खेल", "संगीत"), quizPrompt = "Essay topic?"),
        entry("निबंध: राष्ट्र निर्माण", "essay nation", "निबंध: राष्ट्र निर्माण", "Nation building essay", "🏗️", listOf("घर निर्माण", "पुल", "सड़क"), quizPrompt = "Essay topic?"),
        entry("निबंध: मेरा भारत महान", "essay bharat", "निबंध: मेरा भारत महान", "My India is great", "🇮🇳", listOf("मेरा शहर", "मेरा गाँव", "मेरा घर"), quizPrompt = "Essay topic?"),
        entry("निबंध: शिक्षा का महत्व", "essay shiksha", "निबंध: शिक्षा का महत्व", "Importance of education", "🎓", listOf("खेल", "भोजन", "नींद"), quizPrompt = "Essay topic?"),
        entry("निबंध: युवा शक्ति", "essay yuva", "निबंध: युवा शक्ति", "Youth power essay", "💪", listOf("बुजुर्ग", "बच्चे", "शिशु"), quizPrompt = "Essay topic?"),
        entry("निबंध: अंतरिक्ष अनुसंधान", "essay antariksh", "निबंध: अंतरिक्ष अनुसंधान", "Space research essay", "🛸", listOf("समुद्र", "जंगल", "पहाड़"), quizPrompt = "Essay topic?"),
        entry("निबंध: सामाजिक सद्भाव", "essay sadbhav", "निबंध: सामाजिक सद्भाव", "Social harmony essay", "🤝", listOf("विवाद", "युद्ध", "झगड़ा"), quizPrompt = "Essay topic?"),
        entry("अनुच्छेद: वन संरक्षण", "para van", "अनुच्छेद: वन संरक्षण", "Forest conservation", "🌲", listOf("वन काटना", "आग", "शिकार"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: स्वास्थ्य", "para health", "अनुच्छेद: स्वास्थ्य", "Health and hygiene", "🏥", listOf("बीमारी", "कचरा", "धूम्रपान"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: यातायात", "para traffic", "अनुच्छेद: यातायात", "Traffic rules", "🚦", listOf("खेल", "भोजन", "कपड़े"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: ई-शिक्षा", "para e-edu", "अनुच्छेद: ई-शिक्षा", "E-learning", "📱", listOf("खेल", "यात्रा", "भोजन"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: कृषि", "para krishi", "अनुच्छेद: कृषि", "Agriculture in India", "🌾", listOf("उद्योग", "व्यापार", "खेल"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: पर्यटन", "para tourism", "अनुच्छेद: पर्यटन", "Tourism in India", "🗺️", listOf("खेल", "कृषि", "उद्योग"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: मीडिया", "para media", "अनुच्छेद: मीडिया", "Role of media", "📺", listOf("खेल", "भोजन", "कपड़े"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: खेल", "para khel", "अनुच्छेद: खेल", "Sports importance", "🏅", listOf("पढ़ाई", "नींद", "भोजन"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: विज्ञान", "para vigyan", "अनुच्छेद: विज्ञान", "Science in daily life", "⚗️", listOf("कला", "संगीत", "नृत्य"), quizPrompt = "Paragraph topic?"),
        entry("अनुच्छेद: त्योहार", "para tyohar", "अनुच्छेद: त्योहार", "Festivals of India", "🪔", listOf("खेल", "कपड़े", "भोजन"), quizPrompt = "Paragraph topic?"),
        entry("कविता: कर चले हम फ़िदा", "kavita fidaa", "कविता: कर चले हम फ़िदा", "Patriotic line by Kaifi Azmi", "🇮🇳", listOf("जागो मेरे लाल", "वो दिन याद", "सारे जहाँ"), quizPrompt = "Patriotic poem line?"),
        entry("कविता: मैं कविता हूँ", "kavita main", "कविता: मैं कविता हूँ", "Mahadevi Verma line", "✍️", listOf("कर चले", "वो दिन", "जागो"), quizPrompt = "Whose poem style?"),
        entry("कविता: जागो मेरे लाल", "kavita jago", "कविता: जागो मेरे लाल", "Subhash Chandra Bose", "📢", listOf("कर चले", "सारे जहाँ", "वंदे मातरम्"), quizPrompt = "Famous line?"),
        entry("कविता: वो दिन याद है", "kavita yaad", "कविता: वो दिन याद है", "Patriotic memory", "🎖️", listOf("कर चले", "जागो", "सारे जहाँ"), quizPrompt = "Patriotic theme?"),
        entry("कविता: सारे जहाँ से अच्छा", "kavita sara", "कविता: सारे जहाँ से अच्छा", "Iqbal's famous line", "🇮🇳", listOf("कर चले", "जागो", "वंदे"), quizPrompt = "Famous patriotic song?"),
        entry("कविता: वंदे मातरम्", "kavita vande", "कविता: वंदे मातरम्", "Bankim Chandra", "🙏", listOf("जन गण मन", "सारे जहाँ", "कर चले"), quizPrompt = "National song line?"),
        entry("कविता: जन गण मन", "kavita jana", "कविता: जन गण मन", "Tagore - national anthem", "🎵", listOf("वंदे मातरम्", "सारे जहाँ", "कर चले"), quizPrompt = "National anthem?"),
        entry("कविता: अग्निपथ", "kavita agnipath", "कविता: अग्निपथ", "Harivansh Rai Bachchan", "🔥", listOf("मधुशाला", "नीलांजन", "मिलन"), quizPrompt = "Famous poem title?"),
    )

    fun byIndex(index: Int): HindiAlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: String): HindiAlphabetEntry? =
        all.firstOrNull { it.letter == letter }

    private fun entry(
        letter: String,
        romanization: String,
        exampleWord: String,
        meaning: String,
        emoji: String,
        distractors: List<String>,
        quizPrompt: String? = null
    ): HindiAlphabetEntry = HindiAlphabetEntry(
        letter = letter,
        romanization = romanization,
        exampleWord = exampleWord,
        meaning = meaning,
        emoji = emoji,
        quizDistractors = distractors,
        quizPrompt = quizPrompt
    )
}
