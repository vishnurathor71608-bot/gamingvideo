package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class Repository(
    private val contactDao: ContactDao,
    private val settingsDao: SettingsDao
) {
    val allContacts: Flow<List<ContactEntity>> = contactDao.getAllContacts()
    val settings: Flow<SettingsEntity> = settingsDao.getSettings().map {
        it ?: SettingsEntity()
    }

    suspend fun saveContact(contact: ContactEntity) = contactDao.insertContact(contact)
    suspend fun deleteContact(contact: ContactEntity) = contactDao.deleteContact(contact)
    suspend fun getPrimaryContact(): ContactEntity? = contactDao.getPrimaryContact()

    suspend fun updateSettings(settingsEntity: SettingsEntity) = settingsDao.saveSettings(settingsEntity)

    fun PreloadedGuides(): List<GuideItem> {
        return listOf(
            GuideItem(
                id = "guide_call",
                titleHindi = "फोन कॉल कैसे करें?",
                titleEnglish = "How to Make a Phone Call?",
                category = "Calls",
                iconName = "call",
                overviewHindi = "किसी को भी आसानी से फोन मिलाने का तरीका सीखें। हरे बटन को दबाएं और नाम चुनकर कॉल करें।",
                overviewEnglish = "Learn how to call family or friends easily with big buttons.",
                audioScriptHindi = "नमस्ते! फोन करने के लिए मुख्य स्क्रीन पर हरे रंग का फोन डायल बटन दबाएं। इसके बाद अपने किसी भी रिश्तेदार का नाम चुनें और कॉल बटन दबाएं।",
                steps = listOf(
                    GuideStep(
                        stepNumber = 1,
                        titleHindi = "डायल या कांटेक्ट बटन दबाएं",
                        titleEnglish = "Tap Call Button",
                        descriptionHindi = "होम स्क्रीन पर हरे 'Phone Calls' बटन पर टैप करें।",
                        descriptionEnglish = "Tap the green Phone Calls icon on the main screen.",
                        targetAction = "open_dialer"
                    ),
                    GuideStep(
                        stepNumber = 2,
                        titleHindi = "नंबर डायल करें या नाम चुनें",
                        titleEnglish = "Select Contact",
                        descriptionHindi = "बड़े नंबर पैड से नंबर डायल करें या इमरजेंसी लिस्ट से चुनें।",
                        descriptionEnglish = "Tap on contact photo or type number using large keypad.",
                        targetAction = "enter_number"
                    ),
                    GuideStep(
                        stepNumber = 3,
                        titleHindi = "हरा कॉल बटन दबाएं",
                        titleEnglish = "Press Green Call Button",
                        descriptionHindi = "हरे रंग के कॉल आइकन को दबाकर बात करना शुरू करें।",
                        descriptionEnglish = "Press green phone icon to begin speaking.",
                        targetAction = "start_call"
                    )
                )
            ),
            GuideItem(
                id = "guide_whatsapp",
                titleHindi = "व्हाट्सएप पर फोटो और मैसेज कैसे भेजें?",
                titleEnglish = "How to use WhatsApp Messages & Calls?",
                category = "WhatsApp",
                iconName = "chat",
                overviewHindi = "व्हाट्सएप पर बोलकर मैसेज भेजने और वीडियो कॉल स्वीकार करने की आसान गाइड।",
                overviewEnglish = "Learn how to record voice notes and accept video calls on WhatsApp.",
                audioScriptHindi = "व्हाट्सएप खोलने के लिए व्हाट्सएप बटन दबाएं। यदि कोई वीडियो कॉल आए, तो हरे बटन को ऊपर की तरफ खिसकाएं। बोलकर मैसेज भेजने के लिए माईक का चिन्ह दबाकर रखें।",
                steps = listOf(
                    GuideStep(
                        stepNumber = 1,
                        titleHindi = "व्हाट्सएप आइकन खोलें",
                        titleEnglish = "Open WhatsApp",
                        descriptionHindi = "मुख्य स्क्रीन से WhatsApp बटन पर टैप करें।",
                        descriptionEnglish = "Tap the green WhatsApp icon.",
                        targetAction = "open_whatsapp"
                    ),
                    GuideStep(
                        stepNumber = 2,
                        titleHindi = "वॉयस मैसेज रिकॉर्ड करें",
                        titleEnglish = "Record Voice Note",
                        descriptionHindi = "माइक (Mic) आइकन को दबाकर रखें, अपनी बात बोलें और छोड़ दें।",
                        descriptionEnglish = "Hold the green microphone icon while speaking your message.",
                        targetAction = "voice_note"
                    ),
                    GuideStep(
                        stepNumber = 3,
                        titleHindi = "वीडियो कॉल उठाएं",
                        titleEnglish = "Accept Video Call",
                        descriptionHindi = "स्क्रीन पर हरा बटन दिखे तो उसे ऊपर की तरफ स्वाइप करें।",
                        descriptionEnglish = "Swipe up on the green camera icon when your phone rings.",
                        targetAction = "video_call"
                    )
                )
            ),
            GuideItem(
                id = "guide_youtube",
                titleHindi = "यूट्यूब पर भजन और समाचार कैसे देखें?",
                titleEnglish = "How to Search & Watch YouTube Videos?",
                category = "YouTube",
                iconName = "play",
                overviewHindi = "बिना टाइप किए बोलकर मनपसंद गाने, भजन या खबरें ढूंढें।",
                overviewEnglish = "Use voice search to quickly find music, news, and bhajans on YouTube.",
                audioScriptHindi = "यूट्यूब पर भजन देखने के लिए यूट्यूब बटन दबाएं। ऊपर दिए गए माईक आइकन पर दबाएं और जो भी देखना चाहते हैं उसका नाम जोर से बोलें।",
                steps = listOf(
                    GuideStep(
                        stepNumber = 1,
                        titleHindi = "यूट्यूब खोलें",
                        titleEnglish = "Open YouTube",
                        descriptionHindi = "लाल 'YouTube' बटन पर टैप करें।",
                        descriptionEnglish = "Tap the red YouTube tile.",
                        targetAction = "open_youtube"
                    ),
                    GuideStep(
                        stepNumber = 2,
                        titleHindi = "माइक दबाकर बोलें",
                        titleEnglish = "Tap Mic to Speak",
                        descriptionHindi = "ऊपर दिए गए माईक (Mic) पर टैप करें और बोलें 'भजन' या 'समाचार'।",
                        descriptionEnglish = "Tap mic icon on top right and speak your query.",
                        targetAction = "voice_search"
                    )
                )
            ),
            GuideItem(
                id = "guide_sos",
                titleHindi = "इमरजेंसी में SOS सहायता कैसे भेजें?",
                titleEnglish = "How to trigger Emergency SOS Alert?",
                category = "Emergency",
                iconName = "warning",
                overviewHindi = "खतरे या किसी भी परेशानी के समय एक क्लिक में अपने परिवार को लोकेशन भेजें।",
                overviewEnglish = "Instantly share your real-time location and alert contacts with 1-tap.",
                audioScriptHindi = "किसी भी परेशानी में होम स्क्रीन के सबसे ऊपर दिए लाल SOS आपातकालीन बटन को तीन सेकंड दबाकर रखें। आपके परिजनों को तुरंत आपकी लोकेशन के साथ मैसेज चला जाएगा।",
                steps = listOf(
                    GuideStep(
                        stepNumber = 1,
                        titleHindi = "SOS बटन दबाएं",
                        titleEnglish = "Press SOS Button",
                        descriptionHindi = "लाल SOS बटन को दबाएं, 3 सेकंड का काउंटडाउन शुरू होगा।",
                        descriptionEnglish = "Hold red SOS button for 3 seconds.",
                        targetAction = "trigger_sos"
                    ),
                    GuideStep(
                        stepNumber = 2,
                        titleHindi = "लोकेशन और SMS स्पंदित होगा",
                        titleEnglish = "Auto SMS & GPS Sent",
                        descriptionHindi = "आपकी लाइव Google Maps लोकेशन परिजनों के फोन पर SMS और व्हाट्सएप द्वारा पहुंच जाएगी।",
                        descriptionEnglish = "SMS with Google Maps location sent automatically.",
                        targetAction = "send_location"
                    )
                )
            )
        )
    }
}
