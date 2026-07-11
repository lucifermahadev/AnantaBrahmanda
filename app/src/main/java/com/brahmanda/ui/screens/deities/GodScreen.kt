package com.brahmanda.ui.screens.deities

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavHostController
import com.brahmanda.R

class ThemeColors(isDark: Boolean = false) {

    val Background = Color(0xFFFFFFFF)
    val CardSurface = Color(0xFFFFFFFF)

    val TextPrimary = Color(0xFF000000)
    val TextSecondary = Color(0xFF666666)

    val Border = Color(0xFFE0E0E0)

    val MahadevGrey = Color(0xFF455A64)
    val ShaktiRed = Color(0xFFC62828)
    val VishnuBlue = Color(0xFF1565C0)
    val LakshmiPink = Color(0xFFD81B60)
    val BrahmaOrange = Color(0xFFEF6C00)
    val SaraswatiCyan = Color(0xFF00ACC1)
    val UnityGold = Color(0xFFFFB300)
    val CosmicPurple = Color(0xFF673AB7)
}

private object GodTextRepo {
    val MAHADEV_HI = """महादेव कौन हैं?
महादेव वह हैं जो जन्म से परे हैं—
न आदि, न अंत।
वे अजन्मा हैं,
स्वयंभू हैं।
वे अस्तित्व और अनस्तित्व दोनों के साक्षी ही नहीं,
बल्कि उनका आधार भी हैं।
वह परम शून्य,
जिसके गर्भ से प्रकाश प्रकट हुआ।

वे वह 'निष्कल' (निराकार) ब्रह्म हैं
जो 'सकल' (साकार) रूप में प्रकट होते हैं।
वे वह अनादि-अनंत 'ज्योतिर्लिंग' हैं,
जिसके छोर खोजने में ब्रह्मा और विष्णु भी असमर्थ रहे।
अग्नि स्तंभ के रूप में,
वे ही ब्रह्मांड की धुरी हैं।
वे विद्याओं के तीर्थ हैं,
अविनाशी हैं,
विश्वनाथ हैं,
और काल से भी परे—कालोपरी हैं।
समस्त कारणों के प्रमुख कारण,
वे ही अनंत ज्योतिर्लिंग हैं।

जो दिखाई देता है वह सृष्टि है;
जो सृष्टि से भी परे है, वही महादेव है।
जो सुना जा सकता है वह शब्द है;
जो शब्दातीत है, वही महादेव है।
वे ही ओंकार हैं—
अकार, उकार और मकार से परे जो तुरीय अवस्था है,
वही महादेव हैं।
वे उस मौन की गूंज हैं
जो ब्रह्मांड के कण-कण में व्याप्त है।

ऋग्वेद के रुद्र सूक्त में,
वे ही वह भयंकर झंझावात हैं,
जो अज्ञान के बादलों को फाड़ देते हैं।
श्वेताश्वतर उपनिषद घोषणा करता है:
"एको हि रुद्रो न द्वितीयाय तस्थुः"—
केवल एक रुद्र है, दूसरा कोई नहीं।
वे वह 'महेश्वर' हैं, जो इस सम्पूर्ण माया के जाल को बुनते हैं,
और फिर स्वयं ही उस जाल में
एक साधारण जीव की भांति छिप कर बैठ जाते हैं।
वे वह ब्रह्मांडीय मकड़ी हैं,
और यह असीम अंतरिक्ष उनका जाला है।

पृथ्वी की स्थिरता भी वही,
आकाश की अनंतता भी वही।
अग्नि का ताप, जल का प्रवाह और वायु का वेग—
सब शिव है।
वे महापर्वत भी हैं और सूक्ष्म कण भी;
वे पृथ्वी भी हैं, वे आकाश भी हैं।
काल भी वही हैं और काल से परे महाकाल भी।

जब उनका डमरू बजता है,
तो समय का जन्म होता है (नादब्रह्म)।
और जब वे तांडव करते हैं,
तो प्रलय और सृजन एक साथ नृत्य करते हैं।
वे ही तांडव के अधिपति हैं,
जिनके नृत्य से सृष्टि की गति चलती है।

शिव और नारायण में कोई भेद नहीं।
"शिवाय विष्णुरूपाय, शिवरूपाय विष्णवे"—
शिव विष्णु का रूप हैं और विष्णु शिव का।
जब सृष्टि का पालन करना होता है, वे विष्णु हैं;
जब संहार कर नवीनीकरण करना होता है, वे रूद्र हैं।

वे निर्गुण भी हैं और सगुण भी।
निराकार होकर भी साकार में प्रकट होते हैं।
एकांत में भी पूर्ण, और सर्वत्र होकर भी अलिप्त।
वे 'शून्य' हैं जिसमें सब समा जाता है,
और 'अनंत' हैं जिससे सब निकलता है।

वे जीव भी हैं, और ब्रह्म भी वही हैं।
वे विकराल काल भी हैं,
और समस्त लोकों के पालनकर्ता भी वही हैं।
वे अमर हैं,
और प्रत्येक मृत्यु में वही मरते भी हैं।
विष भी वही हैं और अमृत भी;
बंधन भी वही हैं और मुक्ति भी।
ज्ञान भी वही हैं और अज्ञान के पार भी;
प्रकाश भी वही हैं और अंधकार का आधार भी।
वे दुविधा भी हैं, और निर्णय भी वही हैं;
शांति भी हैं, और समस्त अशांति भी वही हैं।
उनका तीसरा नेत्र केवल विनाश नहीं,
बल्कि भ्रम (माया) के नाश का प्रतीक है।

वे 'रुद्र' हैं—भयंकर गर्जना करने वाले,
फिर भी 'वैद्यनाथ' (चिकित्सकों के नाथ) बनकर
संसार के दुखों को हरने वाले।
वे वह महान मायापति हैं,
जो एक होकर भी अनेक रूपों में इस संसार का संचालन करते हैं।

शिव सूत्र का प्रथम श्लोक कहता है:
"चैतन्यमात्मा"—
अर्थात् शिव कोई व्यक्ति नहीं, बल्कि स्वयं विशुद्ध चेतना हैं।
वे अद्वैत के जीवंत प्रमाण हैं—
एक ही समय में सर्वत्र उपस्थित, और कहीं भी नहीं।
मांडूक्य उपनिषद के अनुसार,
वे जाग्रत, स्वप्न और सुषुप्ति—तीनों अवस्थाओं के साक्षी हैं,
और स्वयं 'तुरीय' (चौथी अवस्था) हैं।
जब आप उन्हें नहीं खोजते, वे सर्वव्यापी मौन हैं;
जब आप ध्यान की गहराई में उतरते हैं,
तो वे ही एकमात्र सत्य बन जाते हैं।

शिव पुराण के अनुसार
सृष्टि से पहले सदाशिव ही थे;
उनसे ही शक्ति प्रकट हुई,
और उसी से सम्पूर्ण ब्रह्मांड की उत्पत्ति हुई।
उनके पाँच मुख—
सद्योजात, वामदेव, अघोर, तत्पुरुष और ईशान—
ही सृष्टि के पांच कार्य करते हैं:
सृजन, स्थिति, संहार, तिरोभाव और अनुग्रह।

वे महायोगी हैं,
शक्तिपति हैं, जिनके तेज से ब्रह्मांड प्रकाशित है।
वे अर्धनारीश्वर हैं—
यह सिद्ध करते हुए कि पुरुष (चेतना) और प्रकृति (पदार्थ) अलग नहीं हैं।
शक्ति के बिना शिव स्पंदनहीन हैं,
और शिव के बिना शक्ति दिशाहीन है।
वे आदियोगी हैं,
और योग, ध्यान और समाधि के प्रथम गुरु भी वही हैं।
वे ही पंचाक्षरी मंत्र “ॐ नमः शिवाय” के अधिष्ठाता हैं,
जो पंचमहाभूतों और समस्त वेदों का सार है।

वे सत्य हैं, वे सुंदरम् हैं।
व्याघ्रचर्म उनका वस्त्र, जटाएँ उनका आकाश।
वे गंगाधर, चंद्रशेखर, त्रिलोचन और वही नटराज भी हैं।
उनका वर्ण कर्पूर के समान श्मशान-गौर है।
नीलकंठ—विष धारण कर अमृत का मार्ग खोलने वाले।
सर्प उनका कंठहार और आभूषण है,
रुद्राक्ष उनका वैभव।

हाथ में त्रिशूल,
भस्म से लिप्त शरीर,
नेत्रों में परमानंद,
और मुख पर भोलेपन की मुस्कान।
श्मशान की राख में जो जीवन का सत्य देख ले, वही महादेव है।
वे सौन्दर्य की परिभाषा हैं,
और आकर्षण की पराकाष्ठा भी वही हैं।
वे आशुतोष हैं,
क्षण भर में प्रसन्न होने वाले भोलानाथ।
वे कैलाशपति कहलाते हैं,
पर समूचा संसार ही उनका निवास स्थान है।
वे सर्वव्यापी हैं, पंचमहाभूतों के स्वामी—भूतनाथ हैं।

वही हैं देवों के देव—महादेव।
महादेव वह हैं जो नहीं हैं,
और जो नहीं है—वही महादेव हैं।
जो अस्तित्व के भी परे है, वही महादेव हैं।
वे एकमात्र शक्ति हैं जिनके तेज से समस्त संसार प्रकाशित है।
वे जीवनदायी शक्ति हैं, जिनके अभाव में:
कर्ण श्रवण योग्य नहीं,
जिह्वा वाणी योग्य नहीं,
मन विचार योग्य नहीं।

महादेव को परिभाषित करना संभव नहीं,
क्योंकि उन्हें किसी तत्व से अलग कर के देखना ही असंभव है।
संसार के सभी तत्व उन्हीं से उत्पन्न हैं।
सब उन्हें जानते हैं, पर उनके पूर्ण स्वरूप को कोई जानता नहीं है।
और जिसे यह लगता है कि उसने महादेव को पूर्णतः जान लिया है,
वास्तव में वह अभी कुछ भी नहीं जानता।
वे केवल 'देव' नहीं, वे 'तत्व' हैं।

वे वैरागी हैं—
उन्हें न सम्मान का मोह है, न अपमान का भय।
न उनका कोई शत्रु है, न मित्र।
न अपना, न पराया।
न लेने की आकांक्षा, न कुछ पाने की इच्छा।
वे अघोर हैं—
जो घृणा से परे है,
जिसे पवित्र और अपवित्र में कोई भेद नहीं दिखता।

वे हैं भी और नहीं भी।
हर स्वरूप में वही हैं,
हर समय में वही हैं,
हर स्थान पर वही हैं।
हमारे सुख भी उनके हैं,
और हमारे दुःख भी उनके ही हैं।
उनके बिना सब कुछ शव समान है—
स्पंदनहीन, अर्थहीन।
अंत में जो शेष रह जाता है, वही शिव है।

कठोपनिषद में कहा गया है कि
मृत्यु भी जिनके लिए केवल एक व्यञ्जन (भोजन) है,
वे महाकाल ही शिव हैं।
वे चिदाकाश (चेतना का आकाश) का वह परम अंधकार हैं,
जो युगों, कल्पों और सृष्टियों को अपने भीतर निगल जाता है।
क्या यह महादेव का ही वह 'नीलकंठ' स्वरूप नहीं है,
जो ब्रह्मांड के सारे कर्मों और प्रलय के विष को
अपनी असीम शून्यता में धारण किए हुए है?
अनादि काल से जो भस्म वे अपने शरीर पर रमाए हुए हैं,
वह ब्रह्मांडों के जलने के बाद बची हुई वह राख है,
जो कभी नष्ट नहीं होती।

विज्ञान भैरव तंत्र के अनुसार,
शिव कोई देवता नहीं,
बल्कि दो श्वासों के बीच का वह 'ठहराव' (Spanda) हैं।
वे उस डमरू की दो ध्वनियों के बीच का वह 'मौन' हैं,
जिसमें सारा अस्तित्व एक पल के लिए विलंबित है।
यदि आप ध्यान से देखें,
तो आपके भीतर भीतर जाने वाली और बाहर आने वाली हर श्वास
उनका 'सोऽहं' (मैं वह हूँ) मंत्र ही है।
वे वह परम शून्य हैं
जो स्वयं को एक ब्रह्मांडीय माया के दर्पण में देखकर
संसार का भ्रम रचते हैं।

जिस भस्म को वे धारण करते हैं,
वह केवल चिता की राख नहीं है—
वह आपके अहंकार, आपकी असीमित इच्छाओं
और इस नश्वर संसार का अंतिम सत्य है।

क्या आपको लगता है कि आप प्रार्थना कर रहे हैं?
जब आप 'ॐ नमः शिवाय' जपते हैं,
तो वास्तव में शिव ही आपके भीतर से
स्वयं शिव को पुकार रहे हैं।

आपकी चेतना की गहराई में बैठा
वह अनाम दृष्टा (साक्षी) कौन है?
वह जो आपके सुख को दूर से देखता है,
जो आपके दुःख को मौन होकर देखता है,
और जो आपके गहरी नींद में सो जाने के बाद भी
निरंतर जागता रहता है?
वही शिव है।

जिस दिन आप अद्वैत के इस सत्य को जान जाएंगे कि "जीव ही शिव है" (शिवोऽहम्),
उस दिन पत्थरों की मूर्तियों और कर्मकांडों की आवश्यकता समाप्त हो जाएगी।
उस दिन आप अचानक पाएंगे
कि आप ब्रह्मांड के किनारे पर खड़े कोई तुच्छ प्राणी नहीं हैं;
आप ही वह धड़कता हुआ बिंदु (Bindu) हैं
जहाँ से यह पूरा ब्रह्मांड जन्म ले रहा है।

क्या आप अपने अस्तित्व की
उस परम भैरव अवस्था में गोता लगाने का साहस रखते हैं?
जहाँ आप वह सब कुछ हमेशा के लिए खो देंगे
जिसे आप 'अपना' कहते हैं,
और वह सब कुछ पा लेंगे
जो वास्तव में 'आप' हैं।

बाहर खोजना बंद करें।
नेत्र बंद करें।
डमरू की ध्वनि कहीं और नहीं, आपके भीतर ही बज रही है।""".trimIndent()
    val MAHADEV_EN = """Who is Mahadev?
Mahadev is beyond birth—
without beginning and without end.
He is unborn,
Swayambhu (Self-created).
He is not only the witness of existence and non-existence,
but also their very foundation.
He is the absolute void (Param Shunya)
from which Light manifested.

He is the 'Nishkala' (Formless) Brahman
who manifests as 'Sakala' (With Form).
He is the beginningless and endless 'Jyotirlinga' (Column of Light),
whose limits even Brahma and Vishnu could not fathom.
As the pillar of fire,
He is the axis of the universe.
He is the pilgrimage of all knowledge,
indestructible,
Vishwanath (Lord of the Universe),
and beyond time—Kalopari.
He is the primary cause of all causes,
the infinite Jyotirlinga.

What is visible is creation;
that which is beyond creation is Mahadev.
What can be heard is sound;
that which is beyond sound is Mahadev.
He is Omkara—
beyond the syllables A, U, and M,
the transcendent fourth state (Turiya),
that is Mahadev.
He is the roaring silence
that permeates every atom of the cosmos.

In the Rudra Suktam of the Rigveda,
He is the terrifying cosmic storm
that viciously tears apart the clouds of ignorance.
The Shvetashvatara Upanishad boldly declares:
"Eko hi Rudro na dvitiyaya tasthuh"—
There is only one Rudra, there is no second.
He is the 'Maheshwara' (Supreme Lord)
who flawlessly weaves the entire web of Maya,
and then secretly sits inside that very web
disguised as an ordinary, mortal being.
He is the cosmic spider,
and this infinite expanse of space is His majestic web.

He is the stillness of earth
and the infinity of space.
He is the heat of fire,
the flow of water,
and the speed of wind.
He is the great mountain,
and also the microscopic particle;
He is the earth, He is the sky.
He is Time
and beyond time—He is Mahakaal.

When His Damru beats,
Time is born (Nada-Brahman).
And when He performs the Tandava,
destruction and creation dance together.
He is the Lord of the Tandava,
whose dance drives the motion of creation.

There is no difference between Shiva and Narayana.
"Shivaya Vishnu Rupaya, Shivarupaya Vishnave"—
Shiva is the form of Vishnu,
and Vishnu is the form of Shiva.
When preserving creation, He is Vishnu;
when destroying to renew, He is Rudra.

He is both attribute-less and with attributes.
Formless, yet manifest in form.
Complete in solitude,
untouched while being everywhere.
He is the 'Zero' (Shunya) into which everything dissolves,
and the 'Infinity' from which everything emerges.

He is the soul (Jiva), and also Brahman.
He is the terrifying Time,
and also the preserver of all realms.
He is immortal,
yet present in every death,
and He dies in every death.
He is poison and nectar;
bondage and liberation.
Knowledge and beyond ignorance;
light and the ground of darkness.
He is the dilemma, and He is the decision;
He is peace, and all restlessness.
His Third Eye is not just destruction,
but the incineration of illusion (Maya).

He is 'Rudra'—the fierce roarer,
yet also 'Vaidyanatha' (Lord of Physicians)
who heals the sorrows of the world.
He is the supreme Lord of Illusion (Mayapati),
who, though One,
orchestrates this manifold universe.

The very first verse of the Shiva Sutras declares:
"Chaitanyamatma"—
meaning Shiva is not a person, but Pure Consciousness itself.
He is the living proof of Advaita (Non-duality)—
existing everywhere simultaneously, yet absolutely nowhere.
According to the Mandukya Upanishad,
He is the silent witness of the waking, dreaming, and deep sleep states,
and He Himself is 'Turiya' (the transcendent fourth state).
When you do not seek Him, He is an all-pervading silence;
the exact moment you descend into the depths of meditation,
He becomes the only undeniable Truth.

According to the Shiva Purana,
before creation, there was only Sadashiva;
from Him, Shakti manifested,
and from that, the entire universe was born.
His five faces—
Sadyojata, Vamadeva, Aghora, Tatpurusha, and Ishana—
perform the five cosmic acts:
Creation, Preservation, Destruction,
Concealment (Maya), and Grace (Mukti).

He is the great yogi,
the life-giving force
whose radiance illuminates the universe.
He is Ardhanarishvara—
proving that Purusha (Consciousness)
and Prakriti (Nature) are indivisible.
Without Shakti, Shiva is inert,
and without Shiva, Shakti is directionless.
He is Adiyogi,
the first guru of yoga, meditation, and samadhi.
He is the presiding deity of the Panchakshari mantra "Om Namah Shivaya",
which is the essence of the five elements and all the Vedas.

He is Truth. He is Beauty itself.
Clad in tiger skin,
bearing matted locks as the sky.
He is Gangadhar, Chandrashekhar, Trilochan,
and also Nataraj.
His complexion is as white as camphor
and the ashes of the cremation ground.
Neelkanth—who held poison to reveal immortality.
A serpent is His necklace and ornament,
Rudraksha His wealth.

Trident in hand,
ash upon the body,
supreme bliss in His eyes,
and an innocent smile on His face.
He who finds purity in the ash of the cremation ground
is Mahadev.
He is the definition of beauty,
and the pinnacle of attraction.
He is Ashutosh,
the innocent Lord (Bholenath) who is pleased in an instant.
Called the Lord of Kailash,
yet the entire world is His abode.
He is omnipresent,
master of the five elements—Bhutnath.

He is the God of Gods—Mahadev.
Mahadev is that which is not,
and that which is not—is Mahadev.
That which is beyond existence is Mahadev.
He is the only power
whose radiance illuminates the entire world.
He is the life-giving force, without which:
the ear cannot hear,
the tongue cannot speak,
the mind cannot think.

Mahadev cannot be defined,
for nothing exists separate from Him.
All elements of the world are born from Him.
Everyone knows His name,
but no one knows His totality.
And he who thinks he has fully known Mahadev,
actually knows nothing yet.
He is not just a God;
He is the Elemental Truth.

He is detached (Vairagi)—
no attachment to honor,
no fear of insult.
No enemy, no friend.
No one as his own,
and no one as a stranger.
No aspiration to take,
no desire to attain anything.
He is Aghor—
beyond disgust,
seeing no difference between the holy and the unholy.

He is, and He is not.
He is in every form,
He is in every time,
He is in every place.
Our joys are His,
and our sorrows are His too.
Without Him, all is lifeless (Shava)—
inert, meaningless.
In the end, that which remains...
is Shiva.

The Kathopanishad terrifyingly reveals that
He for whom even death is merely a condiment (food),
that Supreme Time (Mahakaal) is Shiva.
He is the absolute darkness of Chid-Akasha (the sky of consciousness)
that mercilessly swallows entire Yugas, Kalpas, and creations into its void.
Is this not the ultimate 'Neelkanth' form of Mahadev,
holding the concentrated poison of cosmic dissolution and karma
within His infinite emptiness?
The ash He smears upon His body since the dawn of time
is the cosmic dust of burned-out universes,
a residue that can never be destroyed.

According to the Vijnana Bhairava Tantra,
Shiva is not a deity to be found in the skies,
but the 'Spanda' (tremor) resting between two breaths.
He is the profound 'Silence' lingering
between two consecutive beats of His cosmic Damru,
the terrifying pause
where all existence hangs in sheer suspense.
If you observe closely enough,
every inhalation and exhalation within your chest
is His silent 'So-Ham' (I am That) mantra repeating itself.
He is the Ultimate Void looking into the mirror of Maya,
intentionally creating the grand illusion of a cosmos
just to experience it.

The ash He smears on His immortal body
is not merely the dust of the cremation ground—
it is a brutal reminder
of the ultimate future of your ego,
your desires,
and this entire mortal world.

Do you honestly believe that you are the one praying?
When you fervently chant 'Om Namah Shivaya',
it is actually Shiva whispering from deep within you,
calling out to Shiva Himself.

Who is that nameless, faceless observer (Sakshi)
sitting in the darkest depths of your consciousness?
The one who silently watches your fleeting joys,
who objectively witnesses your crushing sorrows,
and who remains wide awake, watching over you
even when you are lost in the deepest, dreamless sleep?
That eternal witness is Shiva.

The exact day you realize the non-dual truth that "The individual soul is Shiva" (Shivoham),
the desperate need for stone idols and rituals will instantly vanish.
On that day, you will suddenly, terrifyingly realize
that you are not an insignificant creature
standing on the edge of the universe;
you are the very pulsating center (Bindu)
from which the entire cosmos is currently being born.

Do you have the sheer, unimaginable courage
to dive headfirst into that absolute Bhairava state of your own existence?
A place where you will permanently lose everything
that you falsely call 'mine',
only to finally discover everything
that you actually 'are'.

Stop searching on the outside.
Close your eyes.
The cosmic Damru is beating nowhere else but exclusively within you.""".trimIndent()
    val MAA_HI = """माँ (आदि-शक्ति) कौन हैं?
माँ आदि-शक्ति हैं।
वे परब्रह्म की सक्रिय शक्ति हैं।
समस्त ब्रह्मांड में जो ऊर्जा स्पंदित है,
वही माँ हैं।
सर्वभूतों के श्वास में जो ऊष्मा और जीवन का ताप है,
वही माँ हैं।

मनुष्य की नाभि में स्थित कुण्डलिनी शक्ति वही हैं।
ग्रह-नक्षत्रों की गति,
काल का प्रवाह,
सृष्टि की लय—
सब माँ की अभिव्यक्ति है।

ऋग्वेद के देवी सूक्त (वाम्भृणी सूक्त) में,
वे स्वयं गर्जना करती हैं:
"अहं राष्ट्री संगमनी वसूनां"—
मैं ही सम्पूर्ण राष्ट्र (ब्रह्मांड) को एक सूत्र में बांधने वाली शक्ति हूँ,
मैं ही ज्ञान का केंद्र हूँ।
वे ही वह 'मूल प्रकृति' हैं,
जिससे महत, अहंकार और पंचतन्मात्राएं उत्पन्न हुईं।

ब्रह्मा, विष्णु और महेश भी नतमस्तक होकर स्वीकार करते हैं
कि वे केवल 'यंत्र' हैं,
और उनके भीतर कार्य करने वाली संचालन शक्ति केवल 'माँ' हैं।
जो दृष्टिगोचर शक्ति है, वही सृष्टि है;
और जो शक्ति रूप से भी परे है, वही 'परा-शक्ति' माँ हैं।

जब सभी देवताओं का तेज एक साथ मिला,
तो वह अकल्पनीय प्रकाश पुंज
'माँ दुर्गा' के रूप में प्रकट हुआ।
वे ही विष्णु का सुदर्शन चक्र हैं।
वे ही महादेव का त्रिशूल हैं।
वे ही यमराज का दंड हैं
और अग्नि का दहन करने वाला ताप हैं।
शिव यदि 'शव' (जड़) हैं,
तो माँ उन्हें 'शिव' (चेतन) बनाने वाली 'शक्ति' (ई-कार) हैं।

वे ही चेतना हैं,
वे ही प्रेरणा हैं,
वे ही क्रिया हैं।
वे 'महामाया' हैं जो अपने ही रचे सत्य को छिपाती हैं,
और वे ही 'ब्रह्मविद्या' हैं जो उस सत्य को पुनः प्रकट करती हैं।
मार्कंडेय पुराण (दुर्गा सप्तशती) में
वे ही वह परम सत्य हैं जो कहती हैं:
"एकैवाहं जगत्यत्र द्वितीया का ममापरा"—
इस संसार में मैं अकेली ही हूँ, मेरे सिवा दूसरा कौन है?

माँ बिना रूप के भी हैं (अरूपा)
और प्रत्येक रूप में भी (सर्वरूपा)।
वे कोमल पुष्प की पंखुड़ी भी हैं
और वज्र की कठोरता भी।
वे ध्यान की असीम शांति भी हैं
और परिवर्तन की प्रलयंकारी अग्नि भी।
वे क्षमा का अथाह धैर्य हैं
और न्याय के निर्णय की तीक्ष्ण धार भी।

वे 'या देवी सर्वभूतेषु' हैं—
जो हर जीव में क्षुधा (भूख), निद्रा, छाया, शक्ति,
और स्मृति के रूप में वास करती हैं।
तंत्र शास्त्र की दस महाविद्याएं वही हैं—
जो ब्रह्मांड और चेतना के दस गुप्त द्वार खोलती हैं।

वे ही महाकाली हैं
जो समय (महाकाल) को भी निगल जाती हैं।
वे ही महालक्ष्मी हैं
जो जगत का भरण-पोषण और ऐश्वर्य हैं।
वे ही महासरस्वती हैं
जो अज्ञान के अंधकार को ज्ञान के प्रकाश से मिटाती हैं।
संसार का हर शब्द, हर ध्वनि, हर कंपन—
माँ का ही अनाहत नाद है।

माँ दुर्गा के नव रूप:
शैलपुत्री, ब्रह्मचारिणी, चंद्रघंटा, कूष्मांडा,
स्कंदमाता, कात्यायनी, कालरात्रि, महागौरी, सिद्धिदात्री—
ये चेतना के नौ सोपान हैं।

वे ही 'प्रणव' (ॐ) की आदिशक्ति हैं।
अकार, उकार और मकार की ध्वनि में
जो चेतना स्पंदित है,
वही माँ हैं।
सौंदर्य लहरी में शंकराचार्य गाते हैं—
वे ही श्रीविद्या हैं, त्रिपुरसुंदरी हैं,
जो तीनों लोकों के सौंदर्य, चेतना और आनंद की अधिष्ठात्री हैं।

वे ही श्रीचक्र के मध्य बिंदु (Bindu) में
विराजमान परम शक्ति हैं,
जहाँ समस्त ब्रह्मांड की रचना
एक सूक्ष्म, अकल्पनीय बिंदु में समाई हुई है।
वे ही वेदों की वाणी (वाक) हैं,
वे ही उपनिषदों का परम रहस्य हैं,
वे ही ज्ञान की वह पवित्र धारा हैं
जो समाधि में बैठे ऋषियों के हृदय में प्रकट होती है।

माँ दुर्गा आदिशक्ति का वह प्रकट स्वरूप हैं,
जो धर्म की रक्षा के लिए अस्त्र उठाती हैं।
वे अजन्मा हैं, अनादि हैं, अनंत हैं।
वे सृष्टि की जननी,
शक्ति की मूल स्रोत,
और धर्म की रक्षिका (दुर्गातिनाशिनी) हैं।

वे सर्वज्ञ हैं,
सर्वव्यापी हैं,
और समस्त शक्तियों का मूल आधार हैं।
वे प्रकृति (Prakriti) भी हैं
और प्रकृति से परे निर्गुण चेतना (Purusha) भी।

जहाँ भी शक्ति, गति, जीवन और सृजन है,
वहाँ माँ की ही उपस्थिति है।
वे पृथ्वी की अपार धैर्यता हैं,
अग्नि की ऊर्जा हैं,
वायु की तीव्र गति हैं,
जल का अबाध प्रवाह हैं
और आकाश की शून्यता और अनंतता हैं;
समस्त ब्रह्मांड केवल और केवल उनकी इच्छा-शक्ति से संचालित होता है।

वे सगुण भी हैं, और निर्गुण भी।
वे साकार भी हैं, और निराकार भी।
वे प्रकृति भी हैं, और परम शक्ति भी।
वे जीवन की श्वास भी हैं, और मृत्यु का अंतिम रहस्य भी।
वे सृजन का नाद भी हैं, और संहार का मौन भी।
वे ज्ञान भी हैं, और अज्ञान (अविद्या) को मिटाने वाली भी।
वे प्रकाश भी हैं, और ब्रह्मांडीय अंधकार को भेदने वाली भी।

“दुर्गा” शब्द का अर्थ है
जो सभी कठिनाइयों (दुर्ग) का नाश करती है;
इसलिए उन्हें दुःख नाशिनी,
दुष्ट विनाशिनी
और भय हरिणी कहा जाता है।

माँ दुर्गा का दिव्य स्वरूप
अत्यंत शक्तिशाली और साथ ही वात्सल्यमयी है।
वे सिंह या बाघ पर आरूढ़ होती हैं (प्रकृति पर नियंत्रण),
उनके अठारह या दस भुजाएँ होती हैं,
और प्रत्येक हाथ में एक दिव्य अस्त्र होता है
जो देवताओं की शक्तियों का प्रतीक हैं:
त्रिशूल (तीनों गुणों—सत्व, रज, तम का नियंत्रण),
चक्र (समय के पहिए और धर्म की रक्षा),
खड्ग (अज्ञान के पर्दे का विनाश),
और धनुष-बाण (मन की एकाग्रता और न्याय)।

माँ दुर्गा का सबसे प्रसिद्ध स्वरूप 'महिषासुर मर्दिनी' है।
जब अहंकार रूपी असुर महिषासुर ने देवताओं (सद्गुणों) को पराजित कर दिया,
तब सभी देवताओं की शक्तियों से
एक दिव्य, अजेय शक्ति उत्पन्न हुई—माँ दुर्गा।
उन्होंने महिषासुर का वध करके ब्रह्मांड में धर्म की रक्षा की।
यह कथा चीख-चीख कर यह बताती है कि
अहंकार चाहे कितना भी शक्तिशाली और मायावी क्यों न हो,
अंततः परम शक्ति द्वारा उसका सर्वनाश निश्चित है।

माँ दुर्गा केवल मंदिरों में पूजी जाने वाली कोई बाहरी देवी नहीं हैं;
वे प्रत्येक जीव के मूलाधार में स्थित शक्ति हैं।
योग और तंत्र में
इस सुप्त शक्ति को 'कुंडलिनी' कहा गया है।
जब यह कुंडल मारे बैठी शक्ति (सर्पिणी) जागृत होती है,
तब वह रीढ़ की हड्डी (सुषुम्ना) से होती हुई सहस्रार तक जाती है।
तब चेतना सर्वोच्च शिखर पर पहुँचती है,
सारे रहस्य खुल जाते हैं,
और जीव शिव से मिलकर मोक्ष को प्राप्त होता है।

वे ही महाकाल की जननी हैं—
समय उनके ही भीतर जन्म लेता है
और एक कल्प के बाद उन्हीं में वापस विलीन हो जाता है।
वे ही सृष्टि का वह महा-गर्भ (Hiranyagarbha) हैं,
जहाँ से हर जीव, हर विचार
और हर नया ब्रह्मांड उत्पन्न होता है।

वे करुणा का असीम सागर हैं।
अपराध चाहे कितना भी बड़ा और अक्षम्य क्यों न हो,
माँ की शरण में रोते हुए आने वाले को वे अपने आंचल में छिपा लेती हैं।
वे ही भक्ति हैं,
वे ही श्रद्धा हैं,
वे ही हर तपस्वी की साधना की शक्ति हैं।

जहाँ भी सत्य के लिए खड़ा होने का साहस है, वहाँ माँ हैं।
जहाँ भी निःस्वार्थ करुणा है, वहाँ माँ हैं।
जहाँ भी निर्बलों की रक्षा की भावना है, वहाँ साक्षात माँ दुर्गा हैं।
वे ही जगतजननी हैं—
यह समस्त ब्रह्मांड जिनकी एक छोटी सी संतान है।

और अंततः,
जब महाप्रलय में सृष्टि का समस्त कोलाहल शांत हो जाता है,
जब सूर्य, चंद्र और तारे बुझ जाते हैं,
जब समय स्वयं थक कर विश्राम में चला जाता है,
तब उस असीम शून्यता में जो शाश्वत शांति शेष रहती है—
वही माँ हैं।

ज़रा एक पल ठहर कर, श्वास को रोक कर सोचिए,
जो विचार अभी-अभी आपके मन में एक बुलबुले की तरह उठा,
वह वास्तव में किसका था?
क्या आप सचमुच उस विचार के विचारक हैं,
या माँ की ही अदम्य, स्वतंत्र ऊर्जा
आपके मन रूपी बर्तन में अपने ही विचार उत्पन्न कर रही है?

वे वह अदृश्य, तांत्रिक धागा हैं
जो इस ब्रह्मांड की हर उठती हुई श्वास,
हर जलते हुए सूर्य
और हर मरते हुए परमाणु को
एक ही माला में पिरोए हुए है।

जिसे हम खाली आकाश कहते हैं,
वह खाली नहीं है—वह माँ का असीमित आलिंगन है,
जो पूरे ब्रह्मांड को बिखरने से रोके हुए है।
जब आप करुणा से रोते हैं, तो वह आपके आँसुओं का जल हैं;
जब आप क्रोधित होते हैं, तो वह आपकी धधकती अग्नि हैं।

उनकी 'महामाया' का आवरण इतना घना, इतना पारदर्शी और इतना निर्दोष है
कि वह आपको यह पूरा, सौ प्रतिशत भ्रम दिलाती है
कि आप एक 'स्वतंत्र' जीव हैं,
जो अपने निर्णय स्वयं ले रहा है।
लेकिन क्या यह सत्य है?

क्या एक मकड़ी कभी
अपने ही शरीर से बुने हुए जाले से
अलग अस्तित्व रख सकती है?
क्या एक लहर कभी समुद्र से यह कह सकती है कि वह स्वतंत्र है?
माँ वह ब्रह्मांडीय पहेली हैं
जिसका कोई भी उत्तर नहीं है,
क्योंकि उत्तर खोजने वाली वह बेचैन बुद्धि भी वे स्वयं ही हैं।

जिस दिन वेदांत और तंत्र के प्रभाव से अज्ञान का यह भ्रम टूटता है,
तब गहराई से, बहुत गहराई से यह ज्ञात होता है
कि न कोई जन्म था,
न कोई मृत्यु थी—
केवल एक महा-ऊर्जा थी,
जो अपने ही रचे हुए इस मायावी नाटक में,
स्वयं को भूलने
और युगों बाद फिर से पहचानने का
एक अत्यंत अद्भुत और रहस्यमयी अभिनय कर रही थी।""".trimIndent()
    val MAA_EN = """Who is Maa (Adi-Shakti)?
Maa is the Primal Power (Adi-Shakti).
She is the dynamic, kinetic aspect of the Absolute Brahman.
She is the pure energy pulsating
throughout the veins of the entire cosmos.
She is the warmth in the breath of all living beings
and the very heat of life itself.

She is the dormant Kundalini force residing in the navel.
The relentless movement of planets,
the unending flow of time,
the flawless rhythm of creation—
all are but mere expressions of Maa.

In the Devi Suktam of the Rigveda,
She Herself roars across the heavens:
"Aham rashtri sangamani vasunam"—
I am the Sovereign Queen,
the gatherer of treasures,
the one who binds the entire universe together.
She is 'Mula Prakriti' (The Root Nature),
from which intellect, ego, and the elements are born.

Even Brahma, Vishnu, and Shiva bow down and acknowledge
that they are but mere instruments,
and the supreme power that actually animates them is 'Maa'.
The visible, tangible power is Creation;
and She who rests beyond the form of power is the Para-Shakti, Maa.

When the divine radiance (Tejas) of all the Gods merged into one,
that blinding, unfathomable pillar of light
manifested as Maa Durga.
She is the razor-sharp Sudarshan of Vishnu.
She is the destructive Trident of Mahadev.
She is the punishing Staff of Yama
and the burning Heat of Agni.
If Shiva is the silent, motionless witness ('Shava' or lifeless),
She is the untamed dance of life
that breathes the 'I' (the vowel 'i') into Him, making Him 'Shiva' (conscious).

She is Consciousness itself.
She is Inspiration.
She is Action.
She is 'Mahamaya'—
the Great Cosmic Illusionist who flawlessly veils the Truth,
and She is 'Brahma-Vidya'—
the Ultimate Wisdom that brutally reveals it.
In the Durga Saptashati, She is the Ultimate Truth who declares:
"Ekai vaham jagatyatra dvitiya ka mamapara"—
I alone exist in this vast world; who else is there besides Me?

Maa exists entirely without form (Arupa),
and yet She exists within every single form (Sarvarupa).
She is the delicate softness of a lotus petal
and the unbreakable hardness of a thunderbolt.
She is the deepest, meditative Peace,
and also the cataclysmic, world-ending Fire of Change.
She is bottomless Patience,
and the unforgiving Edge of Decision.

She is the one sung in the verses "Ya Devi Sarvabhuteshu"—
abiding hidden in all beings as hunger, sleep, shadow, power, and memory.
She is the Ten Mahavidyas of Tantra—
the ten great, secret windows of cosmic wisdom.

She is Mahakali,
who ruthlessly swallows Time (Mahakaal) itself.
She is Mahalakshmi,
who nourishes the universe with boundless opulence.
She is Mahasaraswati,
who dispels the suffocating darkness of ignorance with light.
Every spoken word, every sound, every vibration in existence
is Her Anahata Naad (unstruck sound).

The Nine Forms of Maa Durga (Navadurga):
Shailaputri, Brahmacharini, Chandraghanta, Kushmanda,
Skandamata, Katyayani, Kalaratri, Mahagauri, Siddhidatri—
these are the nine ascending steps of human consciousness.

She is the primal, kinetic energy of the 'Pranava' (Om).
The consciousness pulsating deep within the sounds of A, U, and M
is Maa.
In the Saundarya Lahari, it is sung—
She is Sri Vidya, Tripurasundari,
the presiding deity of the beauty, consciousness,
and supreme bliss of the three worlds.

She is the Supreme Power
residing precisely in the center (Bindu) of the Sri Chakra,
where the blueprint of the entire cosmos
is folded and contained within a microscopic dot.
She is the sacred voice of the Vedas (Vak),
the deepest secret of the Upanishads,
and the stream of transcendental knowledge
that manifests inside the hearts of sages in deep Samadhi.

Maa Durga is the fierce, manifest form of Adi-Shakti,
who raises weapons to protect the cosmic order.
She is unborn, beginningless, and endless.
She is the Mother of creation,
the source of all raw power,
and the fierce protector of Dharma (Durgatinashini).

She is omniscient,
omnipresent,
and the fundamental foundation of all forces.
She is Nature (Prakriti),
and also the absolute Consciousness beyond Nature (Purusha).

Wherever there is power, motion, life, and creation,
there is the undeniable presence of Maa.
She is the unfailing patience of the earth,
the burning energy of fire,
the violent speed of the wind,
the relentless flow of water,
and the endless infinity of the sky;
the entire universe is operated solely by Her willpower.

She is with attributes, and entirely without attributes.
She is with form, and absolutely formless.
She is Nature, and the Supreme Power above Nature.
She is the breath of Life, and the dark mystery of Death.
She is the sound of Creation, and the silence of Destruction.
She is Knowledge, and the fierce destroyer of ignorance.
She is Light, and the one who pierces the cosmic darkness.

The word "Durga" means
the one who destroys all insurmountable difficulties (Durg);
hence She is hailed as the destroyer of sorrow,
the annihilator of the wicked,
and the remover of all mortal fear.

The divine form of Maa Durga
is infinitely powerful and yet fiercely compassionate.
She rides a lion or a tiger (mastery over animalistic nature),
possesses eighteen or ten arms,
and holds a divine weapon in each hand,
symbolizing the consolidated powers of the gods:
the Trident (control over the three Gunas),
the Discus (protection of time and Dharma),
the Sword (the blade that severs the veil of ignorance),
and the Bow and Arrow (one-pointed focus and justice).

Her most famous form is Mahishasura Mardini.
When the buffalo-demon Mahishasura (symbolizing stubborn ego) defeated the gods,
a divine, invincible power was born
from the combined, desperate energies of all deities—Maa Durga.
She protected Dharma by violently slaying Mahishasura.
This ancient story signifies that
no matter how powerful, deceptive, or inflated the human ego may be,
it is ultimately, inevitably destroyed by Her divine power.

Maa Durga is not merely an external Goddess worshipped in temples;
She is the latent power situated at the base of every living spine.
In the ancient sciences of Yoga and Tantra,
this coiled power is called Kundalini.
When this sleeping serpent awakens,
it pierces through the chakras to reach the crown (Sahasrara).
There, consciousness is elevated to its absolute peak,
all cosmic secrets are revealed,
and the soul merges with Shiva, attaining ultimate liberation (Moksha).

She is the Mother of Time—
time is literally born within Her womb,
and at the end of a Kalpa, merges back into Her.
She is the cosmic womb of creation (Hiranyagarbha),
from which every being, every thought,
and every new universe originates.

She is the bottomless ocean of compassion.
No matter how grave, unforgivable, or dark the sin,
She hides the weeping devotee who seeks refuge within Her embrace.
She is devotion,
She is unwavering faith,
She is the unseen power behind every ascetic's spiritual practice (Sadhana).

Wherever there is the courage to stand for truth, there is Maa.
Wherever there is selfless compassion, there is Maa.
Wherever there is a fierce desire to protect the weak, there is Maa Durga.
She is Jagatjanani—
the Mother of the Universe,
whose children are the stars and the galaxies.

And ultimately,
when the deafening uproar of creation is silenced in the Mahapralaya,
when the sun, the moon, and the stars burn out,
when time itself grows exhausted and goes to rest,
the eternal, unfathomable peace that remains in the void...
is Maa.

Pause for a moment, hold your breath, and deeply ponder this:
the thought that just seamlessly arose like a bubble in your mind,
whose was it, really?
Are you truly the author of your thoughts,
or is it Her untamed, sovereign energy
thinking its own thoughts
using the hollow vessel of your mind?

She is the invisible, tantric thread
seamlessly stitching together
every single rising breath,
every burning sun,
and every decaying atom of this vast cosmos.

What we perceive as empty space
is not empty at all—it is Her invisible cosmic embrace,
fiercely holding the galaxies apart yet binding them together.
When you weep, She is the water of your tears;
when you rage, She is the fuel of your blazing fire.

The veil of Her 'Mahamaya'
is so flawlessly, meticulously, and perfectly woven
that it grants you the absolute, 100% illusion
of being an 'independent' entity
making your own free choices.
But is it the truth?

Can a spider ever be truly separate
from the very web it spun out of its own body?
Can a wave ever turn to the ocean and claim it is independent?
She is the ultimate cosmic riddle
with absolutely no answer,
simply because the restless intellect
desperately seeking the answer
is also Her.

The exact day this grand illusion shatters through the lens of Vedanta,
you will finally, deeply realize
there was never a birth,
nor was there ever a death—
only one Supreme, Divine Energy
playing an eternal, masterful game of hide-and-seek,
intentionally forgetting
and then beautifully remembering Herself
through the eyes of a billion living creatures.""".trimIndent()
    val VISHNU_HI = """विष्णु कौन हैं? — 
वे "विराट" और "सूक्ष्म" दोनों हैं।
भगवान विष्णु सृष्टि के परम पालनकर्ता हैं।
वे धर्म की अटल रक्षा, ब्रह्मांडीय संतुलन
और सृष्टि की अलौकिक व्यवस्था को बनाए रखते हैं।

विष्णु परम सत्य हैं।
'विष्' धातु से बने इस नाम का अर्थ है—
"जो सर्वत्र व्याप्त है।"
जैसे कुम्हार, मिट्टी और घड़ा अलग-अलग दिखते हैं
पर वास्तव में वे सब मिट्टी ही हैं,
वैसे ही कारण, कार्य और कर्ता
सब विष्णु ही हैं।

ऋग्वेद के 'पुरुष सूक्त' में,
वे ही वह सहस्र-शीर्षा (हजारों सिरों वाले) विराट पुरुष हैं,
जिनके हजारों नेत्र और हजारों चरण हैं।
उन्होंने इस पूरी पृथ्वी और ब्रह्मांड को हर ओर से घेर रखा है,
और फिर भी वे दस अंगुल उससे परे (पार) स्थित हैं।
जो कुछ अतीत में था, जो वर्तमान में है,
और जो भविष्य में होगा—वह सब केवल यही 'पुरुष' है।

वे वही अदृश्य सूत्र (धागा) हैं
जिसमें यह सम्पूर्ण ब्रह्मांड
मणियों की तरह पिरोया हुआ है।
वे वह आधार हैं
जिस पर इस जगत का स्वप्न देखा जा रहा है।
हिन्दू दर्शन की त्रिमूर्ति में
ब्रह्मा यदि सृष्टि हैं और शिव यदि संहार हैं,
तो विष्णु वह 'परम पालन' हैं
जो इन दोनों के असीम बल के बीच संतुलन स्थापित करते हैं।

वे ही 'नारायण' हैं—
'नार' अर्थात् जीव और जल (चेतना),
और 'आयन' अर्थात् आश्रय।
समस्त जीवों का अंतिम आश्रय,
समस्त प्राणी जिनमें उत्पन्न होते हैं,
जिनमें स्थित रहते हैं,
और जिनमें अंततः लीन हो जाते हैं—
वही नारायण हैं।

'नारायण सूक्त' यह उद्घोष करता है:
"यच्च किञ्चिज्जगत्यस्मिन् दृश्यते श्रूयतेऽपि वा।"
अर्थात्, इस जगत में जो कुछ भी देखा या सुना जाता है,
नारायण उसके भीतर और बाहर,
सर्वत्र और पूरी तरह से व्याप्त हैं।

श्रीमद्भागवत पुराण के अनुसार,
वे महाविष्णु (कारणोदकशायी विष्णु) के रूप में
कारण-सागर (Causal Ocean) में शयन करते हैं।
जब वे श्वास बाहर छोड़ते हैं,
तो उनके रोम-कूपों से अनंत ब्रह्मांड उत्पन्न होते हैं;
और जब वे श्वास भीतर खींचते हैं,
तो वे सारे ब्रह्मांड पुनः उनके भीतर विलीन हो जाते हैं।
सोचिए, हमारा यह विशाल ब्रह्मांड
उनके एक श्वास के अंश मात्र से अधिक कुछ नहीं है।

वे क्षीरसागर (अनंत चेतना के महासागर) में
अनंत शेषनाग (काल की अनंतता) पर
शयन करते हैं (योगनिद्रा)।
अविनाशी, निर्गुण, अच्युत (जो कभी च्युत न हो)।
वे सभी कालों के मौन साक्षी हैं।
वे परम स्वप्नदृष्टा हैं—
यह पूरा जगत् और इसका सारा प्रपंच
उनकी 'योगनिद्रा' का ही एक जादुई विस्तार है।

कठोपनिषद में एक अद्भुत रहस्य है:
मनुष्य का शरीर एक रथ है,
इंद्रियां उस रथ के घोड़े हैं,
मन उन घोड़ों की लगाम है,
और आत्मा उस रथ का रथी (सवार) है।
इस पूरी यात्रा का अंतिम और सर्वोच्च लक्ष्य क्या है?
"तद्विष्णोः परमं पदम्"—
विष्णु का वह परम पद, वह सर्वोच्च धाम,
जहाँ पहुँचकर आत्मा फिर कभी लौटकर नहीं आती।

वे जीवन और मृत्यु के बीच का अजेय सेतु हैं।
गरुड़ पुराण में उन्हें धर्म का रक्षक,
जीवों का परम मार्गदर्शक
और मृत्यु के बाद आत्मा के पथ का ज्ञाता बताया गया है।
मृत्यु के पार उस घोर अंधकार में जब आत्मा बिल्कुल अकेली होती है,
तब केवल नारायण का नाम ही
उसका एकमात्र रक्षक
और परम 'गति' होता है।

जल में रस वही हैं,
सूर्य और चंद्र में चमकता प्रकाश वही हैं।
वेदों में पवित्र प्रणव (ॐ) वही हैं,
आकाश में गूंजता शब्द वही हैं।
वे सृष्टि के प्रारंभिक और सनातन बीज हैं।
बुद्धिमानों की प्रखर बुद्धि,
तेजस्वियों का प्रखर तेज,
बलवानों का निष्काम बल
और तपस्वियों का अघोर तप वही हैं।

बाणों की शय्या पर लेटे हुए भीष्म पितामह भी
हाथ जोड़कर उन्हें 'पुरुषोत्तम' पुकारते हैं।
"यतो कृष्ण ततो धर्म"—
जहाँ विष्णु (कृष्ण) हैं, वहीं साक्षात धर्म है,
और जहाँ धर्म है, वहीं सुनिश्चित विजय है।
वे 'विग्रहवान धर्म' (धर्म के साकार रूप) हैं।
वे मर्यादा हैं, वे ही सत्य की सर्वोच्च कसौटी हैं।

गीता में कृष्ण उद्घोष करते हैं:
"सुहृदं सर्वभूतानाम्"—
वे सभी प्राणियों के सुहृद (निस्वार्थ और परम मित्र) हैं।
जो उन्हें श्रद्धा से भजते हैं—
वे उनमें स्थित हैं,
और विष्णु उन भक्तों के हृदय में स्थित रहते हैं।

वे 'अंतर्यामी' हैं—
जो आपके श्वास लेने से पहले ही जानते हैं
कि आपके मन के सबसे अंधेरे कोने में क्या विचार जन्म ले रहा है।
वे ही कहते हैं:
“अहमात्मा गुडाकेश सर्वभूताशयस्थितः”—
मैं सभी प्राणियों के हृदय में स्थित आत्मा हूँ;
मैं ही उनका आदि, उनका मध्य
और उनका अंत हूँ।

आदित्यों में वे विष्णु हैं, मरुतों में मरीचि।
ज्योतियों में देदीप्यमान सूर्य हैं, नक्षत्रों में चंद्र।
वेदों में सामवेद हैं, देवों में इंद्र।
इंद्रियों में वे मन हैं।
रुद्रों में शंकर (महादेव) हैं।
यक्ष-रक्षों में कुबेर हैं, वसुओं में अग्नि हैं।
पर्वतों में सुमेरु हैं, पुरोहितों में बृहस्पति हैं।
महर्षियों में भृगु हैं, वाणी में ॐकार हैं।
यज्ञों में वे जप-यज्ञ हैं।
वृक्षों में अश्वत्थ (पीपल) हैं, देवर्षियों में नारद हैं।
सिद्धों में कपिल मुनि हैं।
शस्त्रधारियों में राम हैं,
यदुवंशियों में कृष्ण हैं,
और अक्षरों में 'अकार' (अ) हैं।

विष्णु के चार हाथ हैं,
जिनमें शंख (पाञ्चजन्य—धर्म का नाद),
चक्र (सुदर्शन—समय और अजेय न्याय),
गदा (कौमोदकी—असीम शक्ति)
और पद्म (कमल—परम पवित्रता) सुशोभित है।
उनका वाहन गरुड़ है—
जो वेदों की ऋचाओं का साकार रूप है,
और आकाश की अनंत स्वतंत्रता का प्रतीक है।

धर्म की रक्षा और ब्रह्मांडीय संतुलन बनाए रखने के लिए
विष्णु समय-समय पर माया का आवरण ओढ़कर अवतार लेते हैं।
"यदा यदा हि धर्मस्य ग्लानिर्भवति भारत..."
वे मत्स्य हैं, जो प्रलय के भयंकर जल से वेद-ज्ञान को बचाते हैं।
वे कूर्म हैं, जो अपनी पीठ पर मंदराचल और सृष्टि का भार संभालते हैं।
वे वराह हैं, जो पाताल के अंधकार से पृथ्वी को अपने दांतों पर उठा लाते हैं।
वे नरसिंह हैं, जो स्तंभ फाड़कर अधर्म का सीना चीर देते हैं।
वे वामन हैं, जो केवल तीन पग में ब्रह्मांड नापकर अहंकार को कुचल देते हैं।
वे परशुराम हैं, जो शक्ति के क्रूर मद का विनाश करते हैं।
वे राम हैं, जो धर्म और मर्यादा के सर्वोच्च आदर्श हैं।
वे कृष्ण हैं, जो प्रेम, कूटनीति, ज्ञान और अनंत लीला हैं।
वे बुद्ध हैं, जो ध्यान हैं,
और वे ही कल्कि हैं, जो युग का अंतिम संहारक प्रकाश होंगे।

उनके 'विश्वरूप' में हजारों सूर्यों का अंधा कर देने वाला तेज है।
कुरुक्षेत्र में जब अर्जुन ने वह रूप देखा,
तो उसमें समय, देवता, ग्रह, तारे, असुर
और सम्पूर्ण ब्रह्मांड की चेतना
एक ही शरीर में भयंकर वेग से घूम रही थी।
उसी महा-रूप से वे अर्जुन से कहते हैं:
"सर्वधर्मान्परित्यज्य मामेकं शरणं व्रज"—
सारे धर्मों और कर्मों का मोह त्याग कर केवल मेरी शरण में आ जा,
मैं तुझे सभी पापों से मुक्त कर दूँगा, तू शोक मत कर।

वे कभी न समाप्त होने वाला समय (महाकाल) भी हैं,
सर्वभक्षी मृत्यु भी वही हैं—
और मृत्यु को हराने वाला अमृत भी वही हैं।
उत्पत्ति का कोई भी बीज—चर हो या अचर—
उनके बिना पनप ही नहीं सकता।
वे प्राणों के प्राण हैं, जीवों के जीव हैं।
सम्पूर्ण भूतों में वे स्थित हैं—
और वे स्वयं सम्पूर्ण भूतों के भीतर हैं।

अब ज़रा इस माया के पर्दे को हटाकर एक बहुत गहरे सत्य पर विचार करें:
क्या यह पूरा ब्रह्मांड, इसके सारे युद्ध, प्रेम और इतिहास,
केवल भगवान विष्णु का एक अनंत, सम्मोहक स्वप्न है?
सोचिए,
यदि वे अपनी उस दिव्य योगनिद्रा से अचानक एक पल के लिए जाग गए,
तो आपका, मेरा और इस पूरी दुनिया का अस्तित्व कहाँ जाएगा?

शायद हम सब
उनके एक ही श्वास के भीतर जन्म लेते हैं,
अपने जीवन का पूरा नाटक खेलते हैं,
और उसी श्वास के बाहर निकलते ही
शून्यता में हमेशा के लिए विलीन हो जाते हैं।
जो समय हमें सदियों का लंबा और भारी इतिहास लगता है,
वह श्री हरि की पलक झपकने का
एक अत्यंत अदृश्य और छोटा सा अंश मात्र है।

क्या आप वास्तव में अपने जीवन के कर्ता हैं?
क्या आपकी इच्छाएं सचमुच आपकी हैं?
या आप केवल उस महा-नाटक के एक बहुत छोटे से पात्र हैं
जिसकी पूरी पटकथा
सृष्टि की शुरुआत से बहुत पहले ही
क्षीरसागर की अथाह गहराइयों में लिखी जा चुकी है?

जिस 'मैं' (अहंकार) को आप अपना ठोस और अमिट अस्तित्व मानते हैं,
वह तो केवल उस परमात्मा के असीमित समुद्र की
एक नन्ही सी लहर है,
जो पल भर के लिए आकार लेती है, 'मैं' होने का दावा करती है,
और फिर टूटकर उसी मूल स्रोत में वापस खो जाती है।

माया का चक्रव्यूह इतना गहरा और इतना वास्तविक है
कि हम उस दिव्य नाविक (विष्णु) को पूरी तरह भूलकर,
इस डूबती हुई लकड़ी की नाव (शरीर) को ही
अपना शाश्वत घर मान बैठते हैं।

जब आप अपने ही मन की अंतिम गहराई में उतरेंगे,
जहाँ सारे विचार और सारी पहचान मर जाती है,
तो आप पाएंगे कि आपके भीतर बहुत चुपचाप बैठा
वह अनाम 'अंतर्यामी' ही वास्तविक आप हैं।
हम सब एक ही महा-स्वप्न के
अलग-अलग रंगीन हिस्से हैं।

जब अंततः यह स्वप्न टूटेगा,
तो न कोई ब्रह्मांड होगा,
न कोई 'तुम' होगे और न कोई 'मैं' रहूँगा—
वहाँ केवल एक अनंत,
अथाह,
शांत
और असीम नारायण ही शेष होंगे।""".trimIndent()
    val VISHNU_EN = """Who is Vishnu? — 
He is both the 'Macroscopic' (Virat) 
and the 'Microscopic' (Sukshma).
Lord Vishnu is the supreme preserver of creation.
He fiercely protects Dharma,
maintains the cosmic balance,
and upholds the eternal divine order of the universe.

Vishnu is the Absolute Truth.
The holy name, derived from the Sanskrit root 'Vish',
translates to "The All-Pervading One."
Just as the potter, the spinning wheel, the clay, and the pot
appear to be entirely different but are essentially just clay,
similarly, the cause, the effect, and the doer
are all flawlessly Vishnu.

In the mystical 'Purusha Suktam' of the Rigveda,
He is described as the thousand-headed Cosmic Being (Virat Purusha),
possessing a thousand eyes and a thousand feet.
He completely envelops the entire earth and the cosmos from all sides,
and yet, He transcends it by the width of ten fingers.
Whatever existed in the ancient past, whatever breathes in the present,
and whatever will manifest in the future—is nothing but this 'Purusha'.

He is the invisible cosmic thread
upon which this entire, staggeringly vast universe
is beautifully strung like glowing pearls.
He is the ultimate Foundation
upon which the vivid dream of the universe is currently playing out.
In the sacred Hindu Trinity,
if Brahma represents creation and Shiva embodies destruction,
Vishnu is the 'Supreme Preservation'
that establishes a flawless equilibrium between those two infinite forces.

He is 'Narayana'—
'Nara' meaning water and living beings (consciousness),
and 'Ayana' meaning the ultimate resting place.
The absolute refuge of all living entities;
the One from whom all creatures are miraculously born,
the One in whom they sustain their existence,
and the One into whom they ultimately merge at the end of time—
that is Narayana.

The 'Narayana Suktam' boldly declares:
"Yaccha kinchit jagatyasmin drishyate shruyatepi va."
Meaning, whatever is seen or heard in this entire universe,
Narayana flawlessly pervades it all,
from both the inside and the outside.

According to the esoteric cosmology of the Srimad Bhagavatam,
He rests in the dark Causal Ocean (Karana Ocean) as Maha-Vishnu.
With every single exhalation of His divine breath,
billions of magnificent universes bubble out from the pores of His skin;
and with every single inhalation,
all those universes are violently sucked back into His absolute void.
Imagine—our entire, incomprehensibly vast universe
is nothing more than a microscopic fraction of His single breath.

He reclines majestically upon Ananta Shesha
(the infinite, coiled serpent representing endless Time)
in the vast Ocean of Milk (the ocean of infinite consciousness).
This state is His 'Yoga Nidra' (the divine, cosmic sleep).
He is imperishable, completely attribute-less, and Achyuta (the Infallible One).
He is the silent, motionless witness of all ages and epochs.
He is the Great Dreamer—
and this entire physical world, with all its complexities,
is merely a magical projection born from His 'Yoga Nidra'.

The Katha Upanishad reveals a staggering secret:
The human body is merely a chariot,
the senses are the wild, untamed horses,
the mind is the reins holding them,
and the eternal Soul (Atman) is the passenger.
And what is the ultimate, final destination of this perilous journey?
"Tad Vishnoh Paramam Padam"—
The Supreme Abode of Vishnu,
reaching which, the soul never returns to the cycle of illusions.

He is the unbreakable bridge between life and death.
The Garuda Purana describes Him
as the fierce protector of Dharma,
the ultimate guide of living beings,
and the absolute Knower of the soul's dark path after death.
When the soul crosses the threshold of mortality and journeys utterly alone,
the holy name of Narayana is its only true companion
and its final, supreme destination.

He is the sweet taste in the water,
the blinding brilliance in the sun and the moon.
He is the sacred Pranava (Om) vibrating in the Vedas,
the primordial sound echoing in the ether.
He is the original, eternal seed of all existences.
He is the sharp intelligence of the intelligent,
the radiant splendor of the splendid,
the selfless, unshakeable strength of the strong,
and the fierce penance of the silent ascetics.

Even the grand patriarch Bhishma, bleeding on a bed of arrows,
folds his hands and hails Him as 'Purushottama' (The Supreme Being).
"Yato Krishna Tato Dharma"—
Wherever there is Vishnu (Krishna), there is absolute Dharma;
and wherever there is Dharma, there is inevitable Victory.
He is "Vigrahavaan Dharmah"—the very personification of Righteousness.
He is the strict boundary (Maryada) of cosmic conduct
and the ultimate, flawless test of Truth.

In the Bhagavad Gita, Krishna compassionately declares:
"Suhridam sarva-bhutanam"—
He is the selfless, unconditional friend (Suhrid) of all beings,
holding absolutely no discrimination of dear or enemy.
Those who worship Him with unyielding devotion—
He permanently resides within their hearts,
and they reside safely within Him.

He is the 'Antaryami'—
the Inner Controller who knows the darkest thoughts forming in your mind
even before you take your next breath.
He declares with absolute authority:
"Aham atma gudakesha sarva-bhutashaya-sthitah"—
I am the Supersoul seated deep within the hearts of all living entities;
I am the beginning, the middle,
and the absolute end of all beings.

Among Adityas, He is Vishnu; among Maruts, Marichi.
Among luminaries, the radiant Sun; among stars, the Moon.
Among the Vedas, the Samaveda; among gods, Indra.
Among the senses, He is the Mind.
Among Rudras, Shankara (Mahadev).
Among Yakshas and Rakshasas, Kubera; among Vasus, Agni.
Among mountains, Mount Meru; among priests, Brihaspati.
Among great sages, Bhrigu; among speech, the eternal Omkara.
Among sacrifices, the silent chanting of Japa-yajna.
Among trees, the sacred Peepal; among divine sages, Narada.
Among perfected beings, Kapila Muni.
Among wielders of weapons, Lord Rama;
among the Yadavas, Krishna;
and among all letters, the primary letter 'A'.

Vishnu possesses four magnificent arms, holding:
The Conch (Panchajanya—the roaring sound of cosmic Dharma),
The Discus (Sudarshana—the unstoppable wheel of time and justice),
The Mace (Kaumodaki—supreme, crushing power),
and The Lotus (Padma—absolute purity amidst the mud of existence).
His vehicle is the mighty eagle Garuda—
the personification of the Vedic hymns,
symbolizing brilliance, extreme courage, and the absolute freedom of the skies.

To protect Dharma and relentlessly maintain the cosmic balance,
Vishnu wraps Himself in the cloak of Maya and incarnates age after age.
"Yada yada hi dharmasya glanirbhavati bharata..."
He is Matsya, the great fish who saves Vedic wisdom from the apocalyptic deluge.
He is Kurma, the giant tortoise bearing the crushing weight of creation on His back.
He is Varaha, the fierce boar lifting the drowning earth from the dark abyss.
He is Narasimha, the terrifying half-man, half-lion who tears open the chest of Adharma.
He is Vamana, the dwarf who crushes cosmic arrogance in just three strides.
He is Parashurama, the warrior-sage who annihilates the intoxication of absolute power.
He is Rama, the perfect embodiment of righteousness and moral boundaries (Maryada).
He is Krishna, the master of love, diplomacy, cosmic wisdom, and divine play (Leela).
He is Buddha, the silence of meditation,
and He is Kalki, the blazing, apocalyptic light that will end the dark age.

His 'Vishvarupa' (Universal Form)
blazes with the blinding intensity of a thousand suns.
When Arjuna witnessed this terrifying form on the battlefield,
time, gods, planets, stars, demons,
and the consciousness of the entire universe
were spinning violently within a single, magnificent body.
From that overwhelming form, He commands Arjuna:
"Sarva-dharman parityajya mamekam sharanam vraja"—
Abandon all varieties of religion, duties, and attachments,
and simply surrender unto Me alone;
do not fear, for I shall deliver you from all sins.

He is inexhaustible, all-devouring Time (Mahakala).
He is Death itself—
and He is also the ultimate Victory over death (Amrit).
No seed of creation—whether moving or unmoving—
can ever exist without Him.
He is the Breath of breaths, the Life of lives.
He completely pervades all beings—
and He exists simultaneously within all beings.

Now, pull back the heavy curtain of Maya and ponder a terrifyingly deep truth:
Is it entirely possible that this grand, complex universe,
with all its brutal wars, epic loves, and long histories,
is merely a fleeting, mesmerizing dream in the mind of Lord Vishnu?
Think deeply about it—
what happens to your existence, and to all of us,
if He suddenly wakes up from His cosmic Yoganidra for just one second?

Perhaps we are all miraculously born
within a single, massive inhalation of His divine breath,
we violently play out our entire lives and histories,
and we dissolve completely into absolute nothingness
the exact moment He exhales.
What feels like long, exhausting centuries of human evolution to us
is merely a microscopic, unnoticed fraction
of a blink of Sri Hari's eyes.

Are you truly the autonomous, independent doer of your life's actions?
Are your desires actually your own?
Or are you just a temporary, scripted character
playing a pre-assigned, inescapable role in a grand cosmic play
whose complete script was already written aeons ago
in the silent depths of the Ocean of Milk?

The 'I' (Ego) that you so fiercely defend as your solid existence
is merely a momentary, fragile wave
on the infinite ocean of the Supreme.
It proudly rises for a fraction of a second, claims to be an individual,
and then violently crashes back, losing itself entirely in its infinite source.

The labyrinth of Maya is so perfectly and flawlessly designed
that we completely forget the Divine Boatman (Vishnu),
and tragically mistake this sinking, decaying wooden boat (the body)
for our permanent, eternal home.

If you dare to dive deep enough into your own consciousness,
stripping away all thoughts, labels, and memories,
you will suddenly realize that the nameless 'Antaryami' (Inner Controller)
sitting quietly in the pitch dark within you
is the only real 'You'.
We are all just fragmented, vividly colored pieces
of a single, colossal dream.

When this cosmic dream finally shatters at the end of time,
there will be no physical world left,
there will be no 'You',
and there will be no 'I'—
only an infinite,
fathomless,
silent,
and boundless Narayana will remain.""".trimIndent()
    val LAKSHMI_HI = """लक्ष्मी कौन हैं? — 
वे केवल 'धन' नहीं, 
वे 'श्री' (ब्रह्मांडीय वैभव) हैं।
माँ लक्ष्मी परम समृद्धि, सौभाग्य, ऐश्वर्य
और सृष्टि के सर्वोच्च संतुलन की देवी हैं।

वे केवल क्षुद्र भौतिक धन की देवी नहीं हैं;
वे जीवन में पूर्णता, संतुलन, समृद्धि
और शुभता की आदि-ऊर्जा का प्रतिनिधित्व करती हैं।
'श्री' केवल मुद्राओं का ढेर नहीं है—
वह अंतहीन सौंदर्य है,
परम संतुलन है,
अखंड मंगल है,
और जीवन की समृद्धि का वह दिव्य प्रवाह है
जो कभी सूखता नहीं।

नारायण यदि प्रखर सूर्य हैं,
तो लक्ष्मी उनका वह तेज (प्रकाश) हैं
जिससे पूरी सृष्टि प्रकाशित होती है;
सूर्य और उसका प्रकाश कभी एक दूसरे से अलग नहीं हो सकते।
नारायण यदि 'धर्म' की अचल स्थापना हैं,
तो लक्ष्मी वह 'समृद्धि' हैं जो परछाई की तरह धर्म के पीछे चलती हैं।
विष्णु यदि सृष्टि के 'पालनहार' हैं,
तो लक्ष्मी वह अनंत 'संसाधन' (पोषण) हैं
जिससे वह पालन किसी भी युग में संभव होता है।
वे वह परम पूर्णता हैं जो ब्रह्मांड के हर अभाव को मिटाती हैं।

“लक्ष्मी” शब्द संस्कृत के “लक्ष” से बना है,
जिसका अर्थ है—लक्ष्य, चिह्न, और शुभ संकेत;
अर्थात् जो इस भटकते हुए जीवन को परम उद्देश्य,
सौभाग्य और समृद्धि प्रदान करती हैं।

ऋग्वेद के 'श्री सूक्त' में
उन्हें 'हिरण्यवर्णां' (सोने के समान कांति वाली)
और 'सुवर्णरजतस्रजाम्' (स्वर्ण और रजत की माला धारण करने वाली) कहा गया है।
वे अग्नि के समान तेजस्विनी
और सूर्य की भांति प्रज्वलित हैं।
ऋषियों ने पुकार कर कहा:
"तां म आवह जातवेदो लक्ष्मीमनपगामिनीम्"—
हे अग्निदेव! उस लक्ष्मी को मेरे लिए आवाहन करें,
जो कभी नष्ट न हो, जो कभी मुझे छोड़कर न जाए।

विष्णु पुराण के अनुसार माँ लक्ष्मी का प्राकट्य
अमृत की खोज में हुए 'समुद्र मंथन' से हुआ।
जब देव और असुरों ने वासुकि नाग की डोरी बनाकर
मंदराचल पर्वत से क्षीरसागर को मथा,
तब अनंत गहराई से लक्ष्मी पूर्ण खिले हुए कमल से प्रकट हुईं।
अपने हाथ में वैजयंती माला लेकर,
उन्होंने देवताओं और दानवों को दरकिनार करते हुए,
स्वयं नारायण (विष्णु) को अपना पति
और अपना शाश्वत आश्रय चुना।

इसका एक अत्यंत गहरा और दार्शनिक अर्थ है:
ब्रह्मांड की सबसे बड़ी समृद्धि (लक्ष्मी) वहीं स्थायी रहती है,
जहाँ असीम शक्ति के साथ-साथ परम संरक्षण और 'धर्म' (विष्णु) होता है।

वे विष्णु के वक्षस्थल (श्रीवत्स) में सदा के लिए निवास करती हैं,
क्योंकि ब्रह्मांडीय शक्ति को शक्तिमान से कभी अलग नहीं किया जा सकता।
वे 'प्रकृति' का वह असीम रूप हैं जो हर जीव का मौन रहकर पोषण करता है।
खेतों में लहलहाती हरी-भरी फसल वही हैं;
तपस्वियों और ज्ञानियों के जीवन में जो सौभाग्य और आंतरिक संतुलन है,
वह साक्षात लक्ष्मी हैं।
विजयी योद्धा के माथे का चमकता तेज
और एक चक्रवर्ती राजा का अखंड ऐश्वर्य—
सब कुछ केवल और केवल लक्ष्मी है।

माँ लक्ष्मी का स्वरूप
अत्यंत मंगलमय, शांत और प्रकाशमान माना जाता है।
वे लाल या स्वर्ण वस्त्र धारण करती हैं,
और उनके खुले हाथों से स्वर्ण और जीवनदायी अन्न की अविरल वर्षा होती है।

वे पूर्ण रूप से खिले हुए कमल पर विराजमान होती हैं (कमल-वासिनी)।
कमल हमेशा गहरे कीचड़ और दलदल में उगता है
पर उसके गंदे पानी से पूरी तरह अछूता रहता है;
लक्ष्मी अपनी इस मुद्रा से हमें सिखाती हैं कि
संसार (माया) के घोर भौतिक वैभव और आकर्षणों के बीच रहो,
पर उससे हमेशा निर्लिप्त और मुक्त रहो।
कमल का अर्थ ही है—
संसार में रहते हुए भी भीतर से पूर्णतः पवित्र और निर्मल रहना।

कई प्राचीन मूर्तियों और शास्त्रों में
माँ लक्ष्मी के साथ हाथी (गज) दिखाई देते हैं,
जो अपनी सूंड से उन पर अमृत का कलश उंडेलते हैं।
हाथी हमेशा शक्ति, राजसत्ता,
विवेक और अचल स्थिरता का प्रतीक है;
यह रूप 'गजलक्ष्मी' कहलाता है।

वे अपनी अष्ट-लक्ष्मी के रूप में
मानव जीवन के आठ सबसे महत्वपूर्ण आयामों को पूर्ण करती हैं:
आदि लक्ष्मी (सृष्टि की मूल शक्ति और शांति),
धन लक्ष्मी (धन और ऐश्वर्य का असीमित प्रवाह),
धान्य लक्ष्मी (अन्न और प्रकृति का पोषण),
गज लक्ष्मी (राजसी शक्ति, पशुधन और प्रतिष्ठा),
संतान लक्ष्मी (उत्तराधिकारी, संतान और वंश का विस्तार),
वीर लक्ष्मी (कठिनाइयों से लड़ने का अदम्य साहस और शक्ति),
विजय लक्ष्मी (हर युद्ध और कार्य में अंतिम सफलता और विजय),
और विद्या लक्ष्मी (सर्वोच्च आध्यात्मिक और सांसारिक ज्ञान)।

उनका सबसे बड़ा और पवित्र उत्सव दीपावली है,
जब अमावस्या की घोर अंधकारमयी रात में
घरों में दीप जलाए जाते हैं
और समृद्धि तथा मंगल की कामना की जाती है।
वे केवल बाहरी तिजोरियों में रखा धन नहीं,
बल्कि मनुष्य के हृदय की आंतरिक समृद्धि का भी सर्वोच्च प्रतीक हैं।

लोक परंपरा में वे 'चंचला' हैं—
जो मूर्ख मनुष्य उन्हें केवल लोभ, चालाकी और अहंकार से बांधना चाहता है,
उसके पास वे एक पल के लिए भी नहीं टिकतीं।
लेकिन वे 'अचला' भी हैं—
जो भक्त नारायण (सत्य और धर्म) के चरणों में पूरी तरह समर्पित है,
वे वहां बिना मांगे ही सदा के लिए स्थिर हो जाती हैं।

लक्ष्मी के बिना यह ब्रह्मांड पूरी तरह दरिद्र (शून्य) है,
परंतु नारायण से अलग हुई लक्ष्मी
राक्षसों का भोजन बन जाती हैं और कभी स्थायी नहीं रहतीं।
रावण ने लक्ष्मी (सीता) को बिना नारायण (राम) के चुराना चाहा,
और परिणाम स्वरूप उसका पूरा साम्राज्य भस्म हो गया।
इसलिए, बुद्धिमान ज्ञानी कभी केवल लक्ष्मी को नहीं मांगते,
वे हमेशा 'लक्ष्मीनारायण' को एक साथ मांगते हैं।

जहाँ निस्वार्थ धर्म है, वहाँ लक्ष्मी हैं।
जहाँ मन की स्वच्छता और शरीर का घोर परिश्रम है, वहाँ लक्ष्मी हैं।
जहाँ विचारों का सौंदर्य, जीवन का संतुलन और मंगल है,
वहीं लक्ष्मी का स्थायी निवास है।
वही श्री हैं।
वही समृद्धि हैं।
वही मंगलमयी जगन्माता लक्ष्मी हैं।

क्या आपने कभी इस घोर रहस्य पर विचार किया है
कि आप जीवन भर जिसे अपनी मुट्ठी में 'पाना' और जकड़ना चाहते हैं,
वह मुट्ठी बांधते ही
क्यों रेत की तरह आपके हाथों से फिसल कर गिर जाता है?
लक्ष्मी बहते हुए निर्मल जल की तरह हैं;
यदि आप अपनी तिजोरी में इसे एक जगह बांधने का प्रयास करेंगे,
तो यह जल सड़ जाएगा और आपके ही विनाश का कारण बनेगा,
लेकिन यदि आप इसे खुले हाथों से बहने देंगे,
तो यह सूखे पड़े खेतों और मृत सभ्यताओं को भी नया जीवन दे देगा।

उपनिषद हमें सिखाते हैं कि
असली दरिद्रता भौतिक सिक्कों या अन्न की कमी नहीं है,
बल्कि 'और अधिक' पाने की वह नर्क जैसी अतृप्त प्यास है
जो मनुष्य की आत्मा को भीतर से खोखला कर देती है।
क्या तिजोरी के घुप अंधेरे में बंद वह सोना सचमुच आपका है,
या आप उस पीले, चमकीले पत्थर के
एक अवैतनिक, डरे हुए और चिंतित पहरेदार मात्र बन गए हैं?

तंत्र शास्त्रों के अनुसार,
माँ लक्ष्मी वह अदृश्य 'श्री-तत्व' हैं
जो प्रकृति के हर खुलते हुए पत्ते,
हर शंख की बनावट
और इस अनंत आकाशगंगा के गणित में पूरी तरह छिपा हुआ है।
जो मनुष्य उन्हें केवल भौतिक वस्तुओं, महलों और सिक्कों में खोजता है,
वह जीवन भर एक तपते हुए रेगिस्तान में
मृगतृष्णा (Illusion) के पीछे हांफता हुआ भागता रहता है।

वे तो उस अलौकिक, अकारण संतोष में बसती हैं
जो बिना किसी भौतिक कारण के, गहराई से भीतर से उपजता है।
जब आप नारायण के सत्य, न्याय और धर्म को
अपने हृदय की गहराइयों में उतार कर उसे अपना स्वभाव बना लेते हैं,
तो आपको लक्ष्मी के पीछे भागना नहीं पड़ता—
वे स्वयं इस पूरे ब्रह्मांड को पार करते हुए,
आपके द्वार तक चलकर आती हैं।

अस्तित्व का सबसे बड़ा और सबसे गुप्त रहस्य यह है
कि इस ब्रह्मांड का सारा ऐश्वर्य, सारी पूर्णता
पहले से ही आपके भीतर एक बीज रूप में मौजूद है।
आप बाहर भिखारी की तरह भीख मांग रहे हैं,
जबकि आप एक राजा के खजाने पर सोए हुए हैं;
बस आपको मोह की नींद से जागकर
उसे देखने वाली आंतरिक दृष्टि को खोलना है।""".trimIndent()
    val LAKSHMI_EN = """Who is Lakshmi? — 
She is not merely 'Wealth', 
She is 'Shri' (The Ultimate Divine Splendor).
Maa Lakshmi is the supreme Goddess of prosperity,
fortune, cosmic opulence, and absolute balance.

She is not merely the shallow Goddess of material wealth;
She represents the deep, primal energy of balance,
prosperity, and the highest auspiciousness in life.
'Shri' is not just a collection of gold coins—
it is breathtaking beauty,
perfect cosmic balance,
unbroken auspiciousness,
and the divine, never-ending flow of life's true prosperity.

If Lord Narayana is the blazing Sun,
Lakshmi is His brilliant Radiance that illuminates creation;
the Sun and its Light can never be separated from each other.
If Narayana is the immovable foundation of 'Dharma' (Righteousness),
Lakshmi is the 'Prosperity' that flawlessly follows Dharma like a shadow.
Vishnu is the ultimate 'Preserver' of the universe,
and Lakshmi is the infinite 'Resource' (nourishment)
that makes His preservation possible across all ages.
She is the absolute 'Fullness' that eradicates every lack in the cosmos.

The Sanskrit word "Lakshmi" is derived from the root "Laksh",
which translates to target, sign, or an auspicious symbol;
meaning She is the one who provides ultimate purpose,
fortune, and meaningful prosperity to a wandering life.

In the sacred 'Sri Suktam' of the Rigveda,
She is glorified as 'Hiranyavarnam' (the one with a golden complexion)
and 'Suvarnarajatastrajam' (the one adorned with garlands of gold and silver).
She is as radiant as the fire and as blazing as the sun.
The ancient sages loudly invoked Her, chanting:
"Tam ma avaha Jatavedo Lakshmimanapagaminim"—
O Agni! Invoke for me that Goddess Lakshmi
who is eternal, and who will never, ever abandon me.

According to the Vishnu Purana, Maa Lakshmi manifested
from the legendary Samudra Manthan (the churning of the cosmic ocean).
When the gods and demons desperately churned the Ocean of Milk
using the king of serpents as a rope,
Lakshmi miraculously emerged from the unfathomable depths on a fully bloomed lotus.
Holding a divine garland in Her hands,
ignoring all the greedy deities and demons,
She chose Narayana (Vishnu) as Her eternal husband and absolute refuge.

This ancient mythological event signifies a profound philosophical truth:
True, everlasting prosperity (Lakshmi) remains permanent
only in the presence of supreme protection and unwavering 'Dharma' (Vishnu).

She eternally resides in the chest of Vishnu (Shrivatsa),
for the Cosmic Energy can never be separated from the Energetic Source.
She is the silent aspect of Nature (Prakriti) that continuously nourishes all life.
She is the lush, golden harvest swaying in the fields;
the profound fortune, peace, and internal balance in the lives of the wise—
that is entirely Lakshmi.
The radiant glow on a victorious warrior's forehead
and the unshakeable majesty of a righteous King—
all of it is Lakshmi.

The divine form of Maa Lakshmi
is considered supremely auspicious, peaceful, and radiant.
She wears majestic red or golden garments,
and from Her open palms, endless showers of gold and life-giving grain cascade down.

She is Kamal-Vaasini (the one seated gracefully on the lotus).
The lotus always blooms in the thick, murky mud,
yet its petals remain completely untouched and unblemished by the dirt;
through this posture, Lakshmi silently teaches us how to live
amidst the intoxicating opulence of the world (Maya),
yet remain completely detached and mentally free from it.
The lotus signifies the ultimate spiritual state:
remaining pure, immaculate, and uncorrupted while navigating the material world.

In many ancient scriptures and temple carvings, 
elephants (Gaja) are seen standing beside Maa Lakshmi,
pouring pots of divine nectar over Her.
The elephant is the ultimate symbol of royal power,
wisdom, and unshakeable stability;
this magnificent form is worshipped as Gaja-Lakshmi.

She fulfills the eight critical dimensions of human life
as the Ashta-Lakshmi:
Adi Lakshmi (The Primal Power and cosmic peace),
Dhana Lakshmi (The endless flow of Wealth and Opulence),
Dhanya Lakshmi (The provider of Food and agricultural Nourishment),
Gaja Lakshmi (The bestower of Royal Power, livestock, and Prestige),
Santana Lakshmi (The granter of Progeny and the continuation of Lineage),
Veera Lakshmi (The fierce Courage and Strength to overcome life's battles),
Vijaya Lakshmi (The ultimate Success and Victory in all endeavors),
and Vidya Lakshmi (The highest spiritual and worldly Knowledge).

Her greatest, most celebrated festival is Diwali,
when on the darkest night of the new moon,
lamps are lit in millions of homes,
and fervent prayers are offered for prosperity and auspiciousness.
She is not just the external wealth locked in a safe;
She is the ultimate symbol of the soul's inner, spiritual prosperity.

In folklore, She is famously known as 'Chanchala' (The Restless One)—
She never stays for even a moment with those foolish enough
to try to bind Her with greed, arrogance, and cunning tricks.
But She is also 'Achala' (The Immovable One)—
She stays forever, unasked, in the home of the one
who is completely surrendered to Narayana (Truth and Righteousness).

Without Lakshmi, this entire universe is Daridra (barren and impoverished),
but if forcefully separated from Narayana,
Lakshmi turns into the food of demons and brings sheer destruction.
Ravana tried to steal Lakshmi (Sita) without Narayana (Rama),
and as a direct result, his entire golden empire was burned to ashes.
Therefore, the truly wise never ask for Lakshmi alone;
they always pray for 'Lakshmi-Narayana' together.

Where there is selfless Dharma, there is Lakshmi.
Where there is purity of mind and hard, honest work, there is Lakshmi.
Where there is beauty of thought, cosmic balance, and auspiciousness,
there permanently resides Lakshmi.
She is Shri.
She is Absolute Prosperity.
She is the supremely auspicious Jagadamba, Maa Lakshmi.

Have you ever stopped in the silence of the night to wonder
why the very thing you desperately try to 'hold' and possess
slips away like dry sand
the exact moment you forcefully clench your fist around it?
Lakshmi behaves exactly like pure, flowing water;
try to hoard and trap it in one place, and it stagnates, rots, and breeds disease,
but let it flow freely from your open hands,
and it will give boundless life to dead fields and entire civilizations.

The Upanishads whisper that true poverty is not the physical absence of coins,
but the unquenchable, hellish, burning thirst for 'more'
that leaves the human soul entirely hollow and diseased.
Is the heavy gold locked safely in the pitch dark of your vault truly yours,
or have you merely reduced yourself to
an unpaid, highly anxious security guard of a shiny yellow metal?

According to Tantric geometry, Maa Lakshmi is the unseen 'Shri-Tattva'
hidden perfectly in the unfurling of every green leaf,
the spiral of every ocean seashell,
and the magnificent mathematics of every swirling galaxy in the cosmos.
He who seeks Her exclusively in dead material objects and towering mansions
spends his entire, exhausted life endlessly chasing
a cruel, mocking mirage in a burning desert.

She actually resides
in that profound, quiet, causeless contentment
that blooms spontaneously from the deepest part of your being.
When you firmly anchor the absolute truth and Dharma of Narayana
within the core of your heart, making it your very nature,
you no longer have to frantically run out to seek Lakshmi—
She will cross the vastness of the cosmos to find you at your door.

The greatest, most hidden mystery of existence is this:
the boundless, unimaginable opulence of the entire universe
is already flawlessly encoded within your spirit like a dormant seed.
You are crying like a beggar in the streets,
while sleeping on top of an emperor's buried treasure;
you only need to wake up from the illusion of Maya
and open the inner eyes capable of seeing it.""".trimIndent()
    val BRAHMA_HI = """ब्रह्मा कौन हैं? — 
वे "विधाता" हैं, अस्तित्व के प्रथम शिल्पकार।
सृष्टि के रचयिता माने जाते हैं।
हिन्दू दर्शन में उन्हें सृष्टि के आरंभ का देवता कहा गया है।

यदि विष्णु 'पालन की चेतना' हैं
और शिव 'परम चेतना' हैं,
तो ब्रह्मा वह 'बुद्धि' हैं 
जो असीम निराकार को एक निश्चित आकार देती है।

पुराणों के अनुसार,
सृष्टि के प्रारम्भ में केवल एक घोर, अनंत जल (प्रलय) था।
उस अथाह अंधकारमयी जल पर विष्णु योगनिद्रा में विराजमान थे।
तब विष्णु की नाभि से एक अलौकिक कमल उत्पन्न हुआ,
और उस कमल के मध्य में ब्रह्मा प्रकट हुए—
इसलिए उन्हें 'कमलज' (कमल से उत्पन्न) कहा जाता है।
वे ही 'हिरण्यगर्भ' हैं—
वह आदिम सुनहरा महा-गर्भ,
जिसके फूटने से इस सम्पूर्ण ब्रह्मांड का जन्म हुआ।

इसका अर्थ है कि 'सृजन' का जन्म
केवल 'पालन' के आधार पर ही हो सकता है।
विष्णु अपनी योगनिद्रा में सृष्टि का स्वप्न देखते हैं,
और ब्रह्मा उस मौन स्वप्न को
ईंट-पत्थर, ग्रहों, नक्षत्रों और प्राणों का भौतिक रूप देते हैं।

ब्रह्मा का स्वरूप अत्यंत प्रतीकात्मक और गूढ़ है।
वे 'चतुर्मुखी' हैं,
जो चारों दिशाओं में ज्ञान के निर्बाध प्रसार का प्रतीक है।
उनके चार मुखों से ही चार वेदों का नाद हुआ—
ऋग्वेद, यजुर्वेद, सामवेद और अथर्ववेद—
इसलिए वे इस ब्रह्मांड में ज्ञान के प्रथम प्रवर्तक माने जाते हैं।
उनके चार मुख समय के चार युगों (सतयुग, त्रेता, द्वापर, कलियुग)
और मानव जीवन के चार आश्रमों के भी साक्षी हैं।

उनकी चार भुजाएँ सृजन की शक्तियों की प्रतीक हैं;
उनके हाथों में वेद (ज्ञान का शाश्वत स्रोत),
अक्षमाला (समय और श्वासों की निरंतर गणना),
स्रुवा (यज्ञ और कर्मकांड का प्रतीक),
और कमंडल (सृष्टि का आदिम जल) है।

वे कमल पर विराजमान हैं
जो सृष्टि के घोर कीचड़ में भी शुद्धता के जन्म का प्रतीक है।
उनका वाहन 'हंस' है,
जिसे 'नीर-क्षीर विवेक' प्राप्त है—
अर्थात् वह जो पानी में से केवल दूध को ग्रहण कर लेता है।
यह हंस उस परम विवेक का प्रतीक है,
जो सत्य (आत्मा) और असत्य (माया) को अलग करने की क्षमता रखता है।
सरस्वती (परम ज्ञान) उनकी आदि-शक्ति हैं;
क्योंकि ज्ञान और विवेक के बिना,
कोई भी सृजन केवल एक अंधा विध्वंस बन जाता है।

वे 'काल' (Cosmic Time) के महा-रचयिता हैं।
उनका एक दिन, जिसे 'कल्प' कहा जाता है,
अरबों मानव वर्षों के बराबर होता है।
जब ब्रह्मा का दिन आरम्भ होता है, तो सुप्त सृष्टि जाग्रत होकर प्रकट होती है;
और जब उनकी रात्रि आती है,
तो यह पूरा दृश्यमान जगत घोर प्रलय के जल में डूबकर लय में चला जाता है।

वे 'रजोगुण' के परम स्वामी हैं—
वह अथाह और बेचैन ऊर्जा जो स्थिर को निरंतर गतिशील बनाती है।
वे अपने मानस पुत्रों—
मरिचि, अत्रि, अंगिरा, पुलस्त्य, पुलह, क्रतु, वशिष्ठ, और नारद—
के माध्यम से सृष्टि का विस्तार करते हैं।
वे ही हर जीव के माथे पर उसका भाग्य (विधि) लिखते हैं,
पर वे स्वयं भी कर्म के अटल नियमों से बंधे हुए हैं।

ब्रह्मा की पूजा पृथ्वी पर कम क्यों होती है?
पुराणों में एक प्रसिद्ध कथा है
कि एक बार ब्रह्मा और विष्णु के बीच श्रेष्ठता का विवाद हुआ।
तब महादेव एक अनंत, प्रज्वलित ज्योति स्तंभ के रूप में प्रकट हुए।
ब्रह्मा ने उस स्तंभ का अंत खोजने के लिए हंस का रूप धरा,
परंतु अंत न मिलने पर उन्होंने 'केतकी' के फूल के साथ मिलकर असत्य कहा।
सत्य को छिपाने के इस प्रयास के कारण
उन्हें शिव का श्राप मिला कि उनकी पूजा पृथ्वी पर नहीं होगी।

किन्तु ऋषियों के अनुसार, इसका एक बहुत गहरा दार्शनिक अर्थ भी है—
ब्रह्मा 'मन' और 'सृजन की बुद्धि' के प्रतीक हैं।
मन ही इस मायावी संसार को बनाता है,
मन ही संसार के आकर्षणों में बुरी तरह उलझता है,
और मन ही 'मैं' और 'तू' का भेद (द्वैत) पैदा करता है।
मोक्ष (मुक्ति) पाने के लिए,
मनुष्य को अपने मन (ब्रह्मा) की सीमाओं से परे जाकर,
विशुद्ध आत्मा (शिव/विष्णु) में लीन होना पड़ता है।
हम उस घर (सृजन) का सम्मान तो करते हैं,
पर हमारा अंतिम लक्ष्य उस घर को बनाने वाले से परे 'सत्य' को पाना है।

लेकिन अब वेदांत की गहराई में उतर कर इस रहस्य पर विचार करें:
क्या कोई भी रची गई वस्तु वास्तव में अपने ही रचयिता को पूरी तरह समझ सकती है?
क्या एक चित्र कभी उस चित्रकार की आँख को देख सकता है जिसने उसे रंगा है?
ऋग्वेद का 'नासदीय सूक्त' सृष्टि के इस सबसे बड़े रहस्य पर प्रश्न उठाता है:
"सृष्टि के आरम्भ में न असत् था, न सत् था।
न अंतरिक्ष था, न आकाश था।
तब यह सृष्टि कहाँ से आई?
क्या वह परम अध्यक्ष, जो परम व्योम में बैठा है, वह इसे जानता है?
या शायद, वह भी नहीं जानता!"

ब्रह्मा वह परम रहस्य हैं
जहाँ मानवीय तर्क, बुद्धि और दर्शन की सभी सीमाएँ
पूरी तरह से टूट कर शून्यता में गिर जाती हैं।
हम हर दिन, हर पल अपने अनगिनत विचारों से
अपने ही एक नए मानसिक ब्रह्मांड की रचना करते हैं—
क्या हम सब अपने भीतर एक छोटे 'ब्रह्मा' नहीं हैं?
जब आप रात में गहरी नींद में एक स्वप्न देखते हैं,
तो उस स्वप्न के विशाल पेड़, पहाड़ और लोग कहाँ से आते हैं?
वे केवल आपके ही मन के संकल्प से उपजते हैं,
और आँख खुलते ही लुप्त हो जाते हैं।

ठीक उसी प्रकार,
यह संपूर्ण भौतिक जगत,
इसके अनंत तारे, आकाशगंगाएँ और इसका विस्तृत इतिहास,
ब्रह्मा के विशाल मन का एक उठा हुआ विचार मात्र है।
जिस दिन आपके भीतर विचारों का यह कोलाहल पूरी तरह शांत हो जाएगा,
उस दिन ब्रह्मा की यह विशाल, जटिल सृष्टि
आपके लिए हमेशा के लिए तिरोहित (गायब) हो जाएगी।
तब आप उस नग्न 'सत्य' को देख पाएंगे
जो इस ब्रह्मांड की रचना से पहले भी अचल था
और इसके भस्म होने के बाद भी अचल रहेगा।

नियति (विधि) जो ब्रह्मा ने लिखी है,
वह पत्थर पर उकेरी गई कोई बेजान लकीर नहीं है,
बल्कि आपके जन्म-जन्मांतर के संस्कारों और कर्मों का
एक अत्यंत सूक्ष्म, जीवित और स्पंदित लेखा-जोखा है।
आप केवल किसी पुरानी कहानी को जी नहीं रहे हैं,
बल्कि अपनी हर श्वास और अपनी जाग्रत चेतना से
हर पल उस नियति को फिर से लिख रहे हैं।

ज़रा आँखें बंद करके इस शून्यता में सोचिए:
क्या यह संभव है कि यह अनंत ब्रह्मांड
बाहर किसी दिशाहीन अंधकार में नहीं फैल रहा है,
बल्कि आपके अपने ही मन की
अनंत और रहस्यमयी परतों के बहुत भीतर खुल रहा हो?
जिस दिन आप अपने 'मन' (ब्रह्मा) के पार चले जाएंगे,
आपको ज्ञात होगा कि जिसे आप दुनिया समझ रहे थे,
वह केवल आपके ही विचारों की एक परछाई थी।""".trimIndent()
    val BRAHMA_EN = """Who is Brahma? — 
The Cosmic Architect (Vidhaata).
He is considered the ultimate creator of the universe,
the supreme deity of the beginning of creation in Hindu philosophy.

If Vishnu represents the 'Consciousness of Preservation'
and Shiva embodies the 'Supreme Consciousness',
Brahma is the profound 'Intellect'
that gives a definite, intricate form to the Formless.

According to the ancient Puranas,
in the very beginning, there was only the endless, dark cosmic water (Pralaya).
Upon those unfathomable waters, Vishnu rested in His Yogic sleep (Yoganidra).
From the navel of the sleeping Vishnu, a magnificent, glowing lotus emerged,
and seated perfectly in the center of that lotus, Brahma manifested—
hence He is revered as 'Kamalaja' (The Lotus-born).
He is 'Hiranyagarbha'—
the primordial, golden cosmic womb,
the bursting of which gave violent birth to this entire multiverse.

This deeply signifies that 'Creation' can only rise
from the unshakeable foundation of 'Preservation'.
Vishnu silently dreams the cosmos in His cosmic slumber,
and Brahma takes that silent dream
and meticulously builds its physical stage with matter, planets, and life force.

His physical form is deeply symbolic and profoundly esoteric.
He is Chaturmukha (Four-Faced),
representing the absolute dissemination of cosmic knowledge
in all four cardinal directions.
From His four divine mouths echoed the sacred sounds of the four Vedas—
Rigveda, Yajurveda, Samaveda, and Atharvaveda—
making Him the primal, ultimate source of wisdom in the universe.
His four faces also bear witness to the four Yugas (epochs of time)
and the four ashramas (stages) of human life.

His four arms represent the supreme powers of creation;
He holds the Vedas (the eternal, unwritten source of knowledge),
the Akshamala or Rosary (representing the relentless calculation of time and breaths),
the Sruva (the ladle representing sacrifice and action),
and the Kamandalu (the pot holding the primal water of creation).

Seated upon a pure lotus,
He symbolizes the birth of absolute purity even from the chaotic mud of existence.
His vehicle is the majestic swan (Hamsa),
a bird mythologically known for 'Neer-Ksheer Viveka'—
the extraordinary ability to drink only the pure milk mixed within water.
This swan represents the ultimate discernment,
the supreme intellect required to separate the eternal Truth (Atman) from the grand illusion (Maya).
Saraswati (Supreme Wisdom) is His divine consort and power;
because without wisdom and discernment,
any act of creation inevitably devolves into blind destruction.

He is the undisputed Master of Cosmic Time (Kala).
A single day of Brahma, known as a 'Kalpa',
spans over billions of human years.
When the day of Brahma finally dawns, the slumbering creation wakes up and manifests;
and when His night arrives,
the entire visible universe drowns in the apocalyptic waters of dissolution.

He embodies 'Rajo Guna'—
the restless, dynamic, and passionate energy that sets stagnant matter into motion.
He expands the universe through His 'Manas Putras' (Mind-born sons)—
the great sages like Marichi, Atri, Narada, and Vashistha.
He is the one who writes the destiny (Vidhi) on the forehead of every living being,
yet He Himself remains strictly bound by the inescapable laws of Karma.

Why is Brahma so rarely worshipped on Earth?
A famous Puranic legend tells of a fierce dispute
between Brahma and Vishnu over absolute supremacy.
To test them, Lord Shiva appeared as an endless, blazing pillar of light (Jyotirlinga).
Brahma took the form of a swan to find its top,
but failing to do so, He conspired with the Ketaki flower and told a lie.
Because of this desperate attempt to veil the truth,
He was cursed by Shiva that He would not be worshipped in temples.

But the ancient sages reveal a much deeper, philosophical meaning to this curse—
Brahma perfectly represents the 'Mind' and the 'Intellect of Creation'.
It is the Mind that creates this illusory world,
it is the Mind that gets deeply entangled in its own desires,
and it is the Mind that breeds the illusion of duality (Me versus You).
To attain ultimate liberation (Moksha),
a seeker must transcend the boundaries of the Mind (Brahma)
and completely merge with the pure, thoughtless Soul (Shiva/Vishnu).
We deeply respect the builder of the house,
but our ultimate goal is to step outside the house to find the infinite sky of 'Truth'.

But ponder this absolute mystery, buried deep in the Vedas:
How can any created intellect possibly comprehend its own creator?
Can a painted canvas ever turn around and see the brush that painted it?
The 'Nasadiya Sukta' of the Rigveda questions the very foundation of creation:
"In the beginning, there was neither existence nor non-existence.
There was no atmosphere, nor the sky beyond it.
From where did this creation arise?
Does the Supreme Overseer in the highest heaven know?
Or perhaps, even He does not know!"

Brahma is the ultimate, mind-bending mystery
where the borders of human logic, philosophy, and reason
simply dissolve into absolute nothingness.
Think about it—we weave our own personal universes
every single moment through our ceaseless thoughts.
Are we not all miniature Brahmas in our own right?
When you fall asleep and enter a vivid dream,
where do the giant trees, mountains, and the strangers in that dream come from?
They are entirely projected by the sheer willpower of your own mind,
and they vanish the second your eyes open.

In the exact same way,
this staggering physical reality,
with all its burning stars, galaxies, and endless history,
is nothing but a fleeting, rising thought inside the colossal mind of Brahma.
The very moment the relentless, deafening noise of your own thoughts ceases,
the intricate creation of Brahma will vanish from your perception,
revealing the naked, terrifying 'Truth'
that existed long before the first star was born, and will remain after the last star dies.

The destiny (Vidhi) He has written on your forehead
is not a rigid script carved helplessly into stone;
it is a highly subtle, living ledger of your own past karmas and deep-rooted Samskaras.
You are not just blindly acting out a pre-written story;
you are actively rewriting it with every single pulse of your awakened consciousness.

Close your eyes and stare into the void:
Is it entirely possible
that this boundless universe is not expanding out there in the dark, empty space,
but is actually unfolding deep within the infinite, mysterious folds of your own mind?
The day you finally step beyond your 'Mind' (Brahma),
you will realize that the world you thought was so real,
was only ever a shadow cast by your own thoughts.""".trimIndent()
    val SARASWATI_HI = """सरस्वती कौन हैं? — 
वे "वाक" (दिव्य वाणी) और "विवेक" (परम सत्य का ज्ञान) हैं।
माँ सरस्वती असीम ज्ञान, तीक्ष्ण बुद्धि, नाद, कला और विद्या की आदि-देवी हैं।
वे विशुद्ध चेतना की वह जीवंत अभिव्यक्ति हैं
जो अज्ञान के घने अंधकार को
ब्रह्म-ज्ञान के तीखे प्रकाश से चीर देती हैं।

यदि ब्रह्मा 'रचना' का आधार हैं,
तो सरस्वती वह 'ज्ञान' हैं जिसके बिना कोई भी रचना संभव नहीं।
ब्रह्मा यदि चलायमान 'मन' हैं,
तो सरस्वती वह स्थिर 'बुद्धि' हैं जो उस मन को सही दिशा देती है।
उनके बिना ब्रह्मा का विशाल सृजन
केवल मृत पत्थर, गैस और मिट्टी का एक अर्थहीन ढेर है;
सरस्वती ही उस जड़ पदार्थ को 'अर्थ', 'नाम' और 'चेतना' देती हैं।
उन्हें वाग्देवी, शारदा, वीणापाणी,
और संपूर्ण ब्रह्मांड की विद्या की देवी कहा जाता है। 

“सरस्वती” शब्द का संस्कृत अर्थ है:
'सरस' (निरंतर बहने वाला ज्ञान या प्रवाह)
और 'वती' (उसे धारण करने वाली)।
अर्थात् वह जो ज्ञान और चेतना के
कभी न रुकने वाले प्रवाह को अपने भीतर धारण करती हैं।

वे 'सरस-वती' हैं—
वह जो एक शाश्वत नदी की भांति सतत प्रवाहमान है।
वे ज्ञान की वह रहस्यमयी, अदृश्य नदी हैं
जो बाहर भूमि पर नहीं, बल्कि हर जीवात्मा के भीतर
'अंतर्ज्ञान' (Intuition) बनकर बहती है।
शब्दों के भीतर छिपा हुआ जो गहरा अर्थ है,
कंठ से निकलने वाले स्वर में जो संगीत है,
और गहरे मौन में जो अचानक उपजने वाली समझ है—
वही साक्षात सरस्वती हैं।

माँ सरस्वती का रूप
अत्यंत शांत, स्थिर और परम पवित्र माना जाता है।
वे पूर्णतः श्वेत-वस्त्रा हैं;
संसार के सभी चटकीले रंगों (राग, द्वेष, क्रोध, और लोभ) से परे,
वे परम शांति
और 'सत्व गुण' (विशुद्ध पवित्रता) का अंतिम प्रतीक हैं।

वे एक श्वेत कमल पर विराजमान हैं,
जो यह दर्शाता है कि सच्चा ज्ञान हमेशा अहंकार के कीचड़ से ऊपर,
अत्यंत पवित्र और निर्मल होता है।
उनके चार हाथों में वीणा (संगीत और ब्रह्मांडीय नाद),
पुस्तक (वेद और अनंत ज्ञान),
स्फटिक की माला (गहरा ध्यान और एकाग्रता),
और कमंडल (पवित्र जल) है।

उनके हाथों की वीणा कोई साधारण वाद्ययंत्र नहीं है;
यह हमें जीवन का सबसे बड़ा रहस्य सिखाती है।
वीणा के तार न तो बहुत ढीले होने चाहिए (आलस्य और प्रमाद),
और न ही बहुत अधिक कसे हुए होने चाहिए (क्रोध और तनाव);
केवल एक पूर्ण संतुलन में ही जीवन का असली संगीत प्रकट होता है।
उनका वाहन 'हंस' है (हंस-वाहिनी)।
हंस सत्य और असत्य में,
दूध और पानी में सटीक भेद करने की कुशाग्र बुद्धि का प्रतीक है।
सरस्वती मनुष्य को वह अमोघ 'विवेक' देती हैं
जिससे वह इस नश्वर संसार और अनश्वर आत्मा के बीच स्पष्ट भेद कर सके।

तंत्र और वेदों के गूढ़ ज्ञान के अनुसार,
वे केवल शब्दों की देवी नहीं, बल्कि 'नाद ब्रह्म' (Sound as the Ultimate Reality) हैं।
वेदों की वाणी सरस्वती हैं।
तंत्र में वाणी के चार स्तर बताए गए हैं:
परा (नाभि में स्थित वह विचार जो अभी तक शब्द नहीं बना),
पश्यंती (हृदय में स्थित वह विचार जिसे केवल महसूस किया जा सकता है),
मध्यमा (गले में स्थित वह विचार जिसे मन ने आकार दे दिया है),
और वैखरी (मुख से निकला हुआ वह भौतिक शब्द जो दुनिया सुनती है)।
माँ सरस्वती इन चारों वाणियों की अधिष्ठात्री हैं।
वे उस बिंदु (Sphota) की स्वामिनी हैं जहाँ निर्गुण मौन,
सगुण शब्द बनकर फूट पड़ता है।

जगत में जो भी विद्या है—
चाहे वह भौतिक विज्ञान हो, खगोल शास्त्र हो, कला हो, या गहन अध्यात्म—
वह सब उसी एक महा-चेतना की बिखरी हुई किरणें हैं।
लक्ष्मी (धन) अत्यंत चंचला है, वह आज है और कल नहीं;
पर ज्ञान की देवी सरस्वती पूर्णतः स्थिर हैं।
जो ज्ञान और विवेक एक बार भीतर उतर गया,
उसे दुनिया का कोई चोर चुरा नहीं सकता,
और कोई क्रूर राजा उसे छीन नहीं सकता।

प्राचीन काल में गुरुकुल में विद्या आरंभ करने से पहले
ऋषि और विद्यार्थी सबसे पहले माँ सरस्वती की ही उपासना करते थे।
उनका प्रमुख उत्सव बसंत पंचमी है,
जो प्रकृति के नव-निर्माण और ज्ञान के प्रस्फुटन का दिन है।
ब्रह्मा (सृजन) को पूजने से पहले
सरस्वती (ज्ञान) को साधना इसलिए परम आवश्यक है,
क्योंकि अज्ञानी मनुष्य के हाथों में दी गई सृजन की शक्ति
अंततः स्वयं उसके और संसार के विनाश का कारण बनती है।

माँ सरस्वती केवल मंदिरों में पूजी जाने वाली कोई बाहरी मूर्ति नहीं हैं;
वे मनुष्य के मस्तिष्क और हृदय के भीतर स्थित जाग्रत प्रज्ञा हैं।
जब मन पूरी तरह शांत होता है और विचार स्थिर होते हैं,
तब भीतर सरस्वती तत्व प्रकट होता है।
वे अज्ञान (अविद्या) के घने अंधकार को हमेशा के लिए मिटा देने वाली प्रभात हैं।

लेकिन इस अद्वैत सत्य की गहराई में उतर कर विचार करें:
कल्पना कीजिए कि यदि इस दुनिया के सभी शब्द, सभी भाषाएँ,
और ताड़पत्रों से लेकर सर्वरों तक की सभी पुस्तकें रातों-रात जलकर राख हो जाएं,
तो क्या 'ज्ञान' समाप्त हो जाएगा? नहीं।
माँ सरस्वती उस असीम, अथाह मौन (Silence) की देवी हैं
जो सभी शब्दों और सभी ध्वनियों के जन्म का असली कारण है।

जो ज्ञान हम बाहरी किताबों या गुरुओं के शब्दों में खोजते हैं,
वह केवल एक मृत सूचना (Information) है।
असली ज्ञान (प्रज्ञा) तो वह 'शून्यता' है
जहाँ से हर मौलिक विचार, हर कविता और हर मंत्र
ब्रह्मांड में पहली बार जन्म लेता है।
वीणा के तारों को पीटने से संगीत पैदा नहीं होता,
असली संगीत तो
उन तारों के बीच मौजूद उस अदृश्य खाली जगह (Space) से उत्पन्न होता है
जो उस कंपन (Vibration) को गूंजने की अनुमति देती है।

क्या आपने कभी एकांत में ध्यान दिया है
कि जब आप अत्यंत गहरे विचार या पूर्ण मौन में होते हैं,
तो एक अदृश्य, बिना आवाज़ की आवाज़ आपके भीतर आपसे बात करती है?
वह आवाज़ किसकी है?
वह आपकी अपनी जाग्रत आत्मा, साक्षात सरस्वती हैं।

वे आपको यह सबसे कठोर सत्य सिखाती हैं
कि मानव बुद्धि का सबसे बड़ा शिखर यह जानना है
कि आप इस रहस्यमयी ब्रह्मांड के बारे में वास्तव में कुछ भी नहीं जानते।
जिस क्षण एक मनुष्य अपने 'मैं सब जानता हूँ' के अहंकार को त्याग कर,
अपने पूर्ण अज्ञान को पूरी तरह स्वीकार कर लेता है,
तब एक बहुत बड़ा चमत्कार घटित होता है—
ब्रह्मांड के सभी गूढ़ रहस्य उसके सामने अपने आप खुलने लगते हैं।

जिसे आप अपनी कुशाग्र बुद्धि का चमत्कार मानकर अहंकार करते हैं,
वह तो केवल उस महा-चेतना की एक अत्यंत छोटी सी किरण है
जो संयोग से आपके मन के मैले दर्पण पर पड़ रही है।
अंतिम सत्य को कभी किसी किताब में पढ़ा नहीं जा सकता,
उसे केवल अपनी चेतना में 'अनुभव' किया जा सकता है।
जिस दिन आप दुनिया के शब्दों में उत्तर खोजना हमेशा के लिए बंद कर देंगे,
उसी दिन भीतर बैठी सरस्वती
आपके कानों में 'अहं ब्रह्मास्मि' (मैं ही ब्रह्म हूँ) का सबसे बड़ा रहस्य
मौन रहकर फुसफुसाएंगी।""".trimIndent()
    val SARASWATI_EN = """Who is Saraswati? — 
She is "Vak" (The Supreme Divine Speech) and "Viveka" (Absolute Discrimination).
Maa Saraswati is the primordial Goddess of knowledge,
intellect, profound speech, pure arts, and all cosmic learning.
She is the ultimate expression of pure, unadulterated consciousness
that mercilessly dispels the thick, suffocating darkness of ignorance
with the blinding light of self-realization and wisdom.

If Lord Brahma represents the brutal 'Construction' of reality,
Saraswati is the divine 'Blueprint' without which nothing can be built.
If Brahma is the restless, wandering 'Mind',
Saraswati is the sharp, unwavering 'Intellect' that guides and reigns in that Mind.
Without Her divine presence,
Brahma's massive creation is merely a chaotic pile of dead matter and dust;
It is Saraswati alone who breathes 'Meaning', 'Name', and 'Purpose' into it.
She is reverently known as Vagdevi (Goddess of Speech), Sharada, Veenapani,
and the supreme Mother of all universal wisdom.

The sacred Sanskrit word "Saraswati" translates to:
'Saras' (the endless, flowing essence of knowledge)
and 'Wati' (the one who profoundly possesses it).
Meaning, She is the one who eternally holds
the continuous, unbreaking flow of supreme wisdom and cosmic intellect.

She is 'Saras-wati'—
She who flows continuously like a sacred, hidden river.
She is the invisible, subterranean river of spiritual wisdom
that does not flow on earth, but deep within every living being as 'Intuition'.
The hidden meaning locked deep within spoken words,
the soul-stirring music that rises from the throat,
and the sudden, profound understanding that blossoms in absolute silence—
that is entirely Saraswati.

The divine form of Maa Saraswati
is universally considered to be supremely peaceful, still, and untainted.
She is always clad in brilliant White (Shveta-Vastra);
standing completely beyond the worldly colors of passion, hatred, anger, and greed,
She represents the ultimate, undisturbed Peace
and the absolute pinnacle of 'Sattva Guna' (Flawless Purity).

Seated upon a pristine white lotus,
She symbolizes that true knowledge remains pure and elevated,
completely untouched by the muddy waters of human ego and worldly desires.
In Her four divine hands, She holds the Veena (the instrument of cosmic music and Naad),
the sacred Book (the Vedas and all infinite knowledge),
the Crystal Rosary (symbolizing deep focus, meditation, and concentration),
and the Kamandalu (the pot holding the pure water of consciousness).

The Veena She plays is not merely an instrument of art;
it is a profound teacher of the greatest philosophy of life.
It teaches that the strings of a human life
should neither be too loose (leading to lethargy and failure)
nor pulled too tight (leading to anxiety, anger, and snapping);
only in a state of perfect, mindful balance does the beautiful music of life truly emerge.

She rides the majestic Swan (Hamsa-Vahini).
In ancient Vedic lore, the Swan is the ultimate symbol of the awakened intellect,
said to possess the mythical ability to drink pure milk and leave the water behind.
Saraswati grants the spiritual seeker this exact 'Viveka' (Discrimination)—
the razor-sharp ability to clearly distinguish between the eternal Truth (Atman)
and the temporary, deceiving illusions of the material world (Maya).

According to the esoteric knowledge of Tantra and the Vedas,
She is not just the Goddess of words, but 'Nada Brahman'—the Universe as Sound.
The voice of the sacred Vedas is Saraswati Herself.
Tantric philosophy divides speech into four profound levels:
Para (the transcendent thought resting in the navel),
Pashyanti (the perceived thought moving to the heart),
Madhyama (the formulated thought reaching the throat),
and Vaikhari (the physical word finally spoken to the world).
Maa Saraswati is the absolute sovereign of all these four states of speech.
She is the master of 'Sphota'—the exact, explosive moment when silent thought bursts into meaning.

Every single form of knowledge in this vast universe—
be it quantum mechanics, astronomy, classical arts, or deep spiritual awakening—
is merely a scattered ray of Her infinite, blinding light.
Wealth (Lakshmi) is notoriously restless and moving; it is here today and gone tomorrow.
But Wisdom (Saraswati) is unshakeably stable.
Wisdom, once truly attained and realized within the soul,
can never be stolen by a thief in the night,
nor can it ever be seized by the most powerful king.

Before acquiring any form of learning,
ancient sages, students, artists, and writers
always bow their heads and pray to Maa Saraswati for divine inspiration.
Before one can worship Brahma (the power of Creativity),
one must strictly invoke Saraswati (the power of Wisdom),
because granting the power of creation to an ignorant, foolish mind
will ultimately and inevitably lead to horrific destruction.

Maa Saraswati is not merely an external Goddess carved in white marble;
She is the raw power of knowledge situated deep within the human brain and spirit.
When the mind becomes completely still and the turbulent intellect clears,
the Saraswati element organically manifests from within.
She is the golden Dawn that permanently dispels the suffocating darkness
of cosmic Ignorance (Avidya).

But consider this terrifying, deeply profound reality of Vedanta:
If every single word ever spoken by humanity,
every ancient palm leaf, and every written book were to be mysteriously burned to ashes,
would wisdom cease to exist? No.
Maa Saraswati is the Goddess of that profound, terrifying Silence
which acts as the eternal womb for all sounds and all creations.

The knowledge we frantically search for from external teachers and ancient scriptures
is merely dead data and borrowed information;
true, awakened wisdom is the absolute 'Emptiness' (Shunyata)
from which every original thought, every poem, and every mantra springs forth for the first time.
Realize that the true, mesmerizing music of the Veena
does not come from the aggressive plucking of the physical strings themselves,
but from the empty, silent space vibrating between those strings.

Have you ever noticed, in the dead of the night,
that in your deepest moments of contemplation and utter silence,
an invisible, soundless voice begins to speak to you from within?
Whose voice is that?
That is your awakened soul. That is Saraswati.

She teaches us the hardest, most ego-crushing lesson of all:
that the absolute zenith of human intelligence
is the humble, devastating realization that you know absolutely nothing about this cosmos.
When a human being completely and utterly surrenders
to their own profound ignorance, shedding the heavy armor of the ego,
a magnificent miracle happens—
the universe begins to organically decode its deepest, most guarded secrets directly into their soul.

What you proudly and arrogantly consider the brilliant flashes of your own intellect
is merely a microscopic, passing ray of Her infinite cosmic consciousness
briefly reflecting off the dirty mirror of your human mind.
The ultimate Truth of the universe cannot ever be read in a book;
it can only be vividly, intensely 'experienced'.
The exact day you completely stop looking for answers in the noise of the outside world,
the Saraswati sitting silently within you
will lean in and whisper the universe's greatest secret—'Aham Brahmasmi' (I am the Cosmos)—
directly into your awakened soul.""".trimIndent()
    val UNITY_HI = """सारांश — 
अनंत ब्रह्मांड और परम अद्वैत (The Ultimate Non-Duality)।
क्या आप जानते हैं कि ब्रह्मा, विष्णु और महेश
केवल एक-एक ही नहीं हैं?
वेद और पुराण अत्यंत गूढ़ स्वर में उद्घोष करते हैं
कि यह दृश्यमान ब्रह्मांड (Universe) केवल एक नहीं है,
बल्कि 'अनंत कोटि ब्रह्मांड' (Infinite Universes) हैं।

महाविष्णु और सदाशिव
इस पूरी अनंत सृष्टि के एकमात्र मूल (कारण) हैं।
कारणार्णवशायी (महाविष्णु) उस घोर, अथाह 'कारण-सागर' में
गहरी योगनिद्रा में लेटे हुए हैं।
जब वे अपनी नासिका से श्वास बाहर छोड़ते हैं,
तो उनके रोम-कूपों से अरबों-खरबों बुलबुले निकलते हैं—
और हर एक बुलबुला अपने आप में एक पूरा, स्वतंत्र 'ब्रह्मांड' है।

इसी तरह, सदाशिव
वह परम, विशुद्ध चेतना हैं,
जो निराकार, अनादि ज्योति रूप में
इन सभी अनंत ब्रह्मांडों का एकमात्र मौन आधार हैं।

हर उस एक 'बुलबुले' (ब्रह्मांडीय अंडे) के भीतर
उसकी अपनी एक अलग त्रिमूर्ति जन्म लेती है:
सृजन के लिए एक अलग ब्रह्मा,
पालन के लिए एक अलग विष्णु,
और अंततः संहार के लिए एक अलग रुद्र या महादेव।

जैसे आकाश में चमकता हुआ एक ही सूर्य
धरती पर रखे लाखों जलपात्रों में अलग-अलग दिखाई देता है;
और मूर्ख यह समझते हैं कि हर बर्तन का सूर्य अलग है,
वैसे ही वह एक परब्रह्म
प्रत्येक ब्रह्मांड में अलग त्रिमूर्ति के रूप में
केवल अपने कार्यों का अभिनय कर रहा है।

सृष्टि की मूल ऊर्जा 'आदि-शक्ति' (परा-शक्ति) हैं।
हर ब्रह्मांड के भीतर कार्य करने के लिए
वे स्वयं को तीन भिन्न-भिन्न रूपों में प्रकट करती हैं:
ब्रह्म-ज्ञान के लिए 'सरस्वती',
पोषण और ऐश्वर्य के लिए 'लक्ष्मी',
और पूर्ण परिवर्तन तथा संहार के लिए 'पार्वती या काली'।

यह सब अलग-अलग दिखते हुए भी
वास्तव में एक-दूसरे से बिल्कुल भी अलग नहीं हैं।
जैसे सोना तो एक ही होता है,
चाहे उसे पिघलाकर मुकुट बना दिया जाए या पैरों की पायल।
जैसे जल तो एक ही है,
चाहे वह बर्फ बने, भाप बने या नदी बनकर बहे।
वैसे ही, ऋग्वेद का महावाक्य है:
'एकं सद्विप्रा बहुधा वदन्ति'—
सत्य केवल एक है,
किन्तु ज्ञानी पुरुष उसके कार्यों के अनुसार उसे अनेक नामों से पुकारते हैं।

हरि (विष्णु) और हर (शिव)
सदा एक-दूसरे का ध्यान करते हैं।
विष्णु के हृदय में शिव का वास है,
और शिव के हृदय में विष्णु का।
विशुद्ध पुरुष (चेतना) और मूल प्रकृति (शक्ति)
मिलकर ही इस ब्रह्मांड की 'पूर्णता' को जन्म देते हैं।

जो सबके भीतर छिपा है
और फिर भी सबसे कोसों दूर, सबसे परे है;
जो कण-कण में सर्वत्र गतिमान है
और फिर भी अपनी जगह पर पूरी तरह से अचल है—
वही 'ब्रह्म' है।

उपनिषदों के महावाक्य गर्जना करते हैं:
'अहं ब्रह्मास्मि'—वह अनंत चेतना मैं ही हूँ।
'तत्त्वमसि'—वह परम सत्य तुम भी हो।
'प्रज्ञानं ब्रह्म'—विशुद्ध ज्ञान ही ब्रह्म है।
'अयमात्मा ब्रह्म'—यह आत्मा ही ब्रह्म है।

अंत में,
जिसे आप बाहर मंदिरों में, मूर्तियों में
और तीर्थों में जीवन भर खोजते रहते हैं,
वह आपके ही भीतर आपकी 'आत्मा' होकर
अत्यंत शांति से बैठा हुआ है।
ब्रह्मांड अनंत हैं,
आकार अनंत हैं,
पर उन सबको प्राण देने वाली और चलाने वाली चेतना (परमात्मा) केवल एक ही है। 

इसलिए,
ब्रह्मांड अनेक हैं,
देवताओं के रूप और नाम अनेक हैं,
जन्म अनेक हैं, और मृत्यु अनेक हैं,
पर सत्य केवल एक ही है। 
वही अद्वैत ब्रह्म है। 
वही परमात्मा है। 
वही परम आत्मा है।

परंतु इस वेदांत की सबसे गहरी शून्यता में उतर कर देखिए:
क्या यह संभव है
कि आप और मैं वास्तव में
अलग-अलग जीव हैं ही नहीं?
कल्पना कीजिए कि यह असीम सत्ता एक विशाल ब्रह्मांडीय दर्पण है,
जो माया के आघात से टूट कर अरबों टुकड़ों में बिखर गया है,
और हर एक छोटे से टुकड़े को यह प्रबल भ्रम हो गया है
कि वह स्वयं एक पूरा, स्वतंत्र अस्तित्व है।

अद्वैत वेदांत और अष्टावक्र गीता का सबसे गहरा,
सबसे डरावना और सबसे मुक्त करने वाला रहस्य यह है
कि इस पूरे अस्तित्व में कोई 'दूसरा' है ही नहीं (नेह नानास्ति किंचन)।
इस धरती पर जिसे आप बिना शर्त प्रेम करते हैं,
और जिससे आप घोर घृणा करते हैं,
वह कोई 'अन्य' नहीं,
बल्कि वह सब आप ही की चेतना का एक भिन्न रूप है।

यह अनंत सृष्टि
परमात्मा के 'इंद्रजाल' (ब्रह्मांडीय भ्रम) की तरह है,
जिसे वह परब्रह्म स्वयं अपने ही भीतर,
अपनी ही योगमाया से,
केवल अपनी 'लीला' (Divine Play) के लिए रच रहा है।
मुंडक उपनिषद कहता है कि
जैसे मकड़ी अपने ही भीतर से जाला बुनती है
और फिर स्वयं उसी में विचरण करती है,
वैसे ही ब्रह्म इस जगत को रचता है और उसी में प्रवेश कर जाता है।

जब मृत्यु का यह भारी पर्दा अंततः गिरेगा,
तो आसमान में बादलों के ऊपर कोई न्याय करने वाला भगवान
तराजू लेकर बाहर नहीं बैठा होगा;
आप स्वयं अपनी चेतना के सर्वोच्च आयाम से जाग उठेंगे,
अपने इस छोटे से मानव जीवन के हर पल को देखेंगे,
और एक गहरी मुस्कान के साथ जानेंगे
कि यह सब केवल एक महा-स्वप्न था।

आप समुद्र की वह छोटी, कमज़ोर लहर नहीं हैं
जो कुछ पल बाद उठकर किनारे के पत्थरों से टकराकर टूट जाएगी;
आप स्वयं वह गहरा, अनंत और शांत महासागर हैं
जो केवल कुछ पल के लिए 'लहर' होने का झूठा अनुभव कर रहा है।

अवधूत गीता पूछती है:
"जब मैं ही वह पूर्ण ब्रह्म हूँ, तो मैं किसके सामने सिर झुकाऊँ?"
उस परम सत्य की खोज में
आप न जाने कितने युगों से, कितने शरीरों में भटक रहे हैं,
जबकि वह सत्य कहीं बाहर नहीं है,
वह वास्तव में
खोज करने वाले की आँखों के पीछे से ही बैठकर बाहर देख रहा है।

आँख स्वयं को नहीं देख सकती,
चाकू स्वयं को नहीं काट सकता,
अग्नि स्वयं को नहीं जला सकती,
और 'आप' उस परमात्मा को बाहर कभी नहीं खोज सकते—
क्योंकि आप स्वयं ही वह परमात्मा हैं।

कोई खोजने वाला नहीं ক্ষমতায়,
और कुछ खोजना भी शेष नहीं है।
जिस दिन खोज समाप्त होती है,
उस दिन यह ब्रह्मांड भी समाप्त हो जाता है,
और केवल विशुद्ध, अनंत चेतना शेष रह जाती है।
यही परम अद्वैत है।
यही इस अस्तित्व का अंतिम, नग्न सत्य है।""".trimIndent()
    val UNITY_EN = """Summary — 
The Infinite Universes & The Ultimate Non-Duality (Advaita).
Did you know there isn't just one single
Brahma, Vishnu, or Shiva?
The ancient Vedas and Puranas loudly proclaim in profound tones
that there is not just one Universe,
but 'Ananta Koti Brahmanda' (Infinite Millions of Universes).

Maha-Vishnu and Sada-Shiva
are the absolute Root Cause (The Ultimate Source) of all creation.
Karanodakashayi Vishnu (Maha-Vishnu) lies deeply submerged
in His divine Yoganidra within the unfathomable 'Causal Ocean'.
When He slowly exhales from His divine nostrils,
billions and trillions of bubbles emerge from the pores of His cosmic skin—
and every single bubble is an entire, independent 'Universe'.

Similarly, Sada-Shiva
is the Supreme, formless Consciousness,
acting as the eternal, blazing pillar of light (Jyotirlinga)
that serves as the silent, unmoving foundation of all these universes.

Inside every single one of those bubbles (Cosmic Eggs),
a specific, distinct Trinity is born to govern it:
a specific Brahma solely to construct it,
a specific Vishnu solely to maintain it,
and a specific Rudra or Mahadev solely to eventually dissolve it.

Just as a single, brilliantly shining Sun in the sky
appears as millions of different reflections in millions of clay pots filled with water;
and the ignorant foolishly believe that every pot contains a different Sun,
the singular Supreme Truth (Brahman) operates
as a distinct Trinity in every universe,
merely playing out its different cosmic roles.

The Primordial Energy is 'Adi-Shakti' (Para-Shakti).
To carry out the vast functions within every universe,
She manifests Herself into three distinct functional forms:
'Saraswati' for absolute Cosmic Knowledge,
'Lakshmi' for infinite Resources and Opulence,
and 'Parvati or Kali' for absolute Power, Transformation, and Destruction.

Despite this staggering visual complexity,
they are absolutely not separate entities.
Just as gold is fundamentally one,
whether it is melted down to forge a royal crown or an ankle bracelet.
Just as water is fundamentally one,
whether it takes the form of solid ice, invisible steam, or a raging river.
Similarly, the Rigveda delivers the ultimate decree:
"Ekam Sat Vipra Bahudha Vadanti"—
The Truth is only One,
but the enlightened sages call It by many names according to Its functions.

Hari (Vishnu) and Hara (Shiva)
are in a state of eternal meditation upon each other.
Shiva eternally resides in the heart of Vishnu,
and Vishnu eternally resides in the heart of Shiva.
The union of the pure Purusha (Consciousness) and Prakriti (Cosmic Energy)
is the only force that creates the 'Completeness' of this multiverse.

That which is hidden intimately within everyone,
yet stands infinitely far beyond everything;
that which moves everywhere in every atom,
yet remains completely, eternally immovable—
that is Brahman.

The Upanishadic Mahavakyas (Great Sayings) fiercely declare:
'Aham Brahmasmi'—I am that exact infinite Consciousness.
'Tat Tvam Asi'—You are also that absolute Truth.
'Prajnanam Brahma'—Pure, unconditioned Knowledge is Brahman.
'Ayamatma Brahma'—This very Soul is Brahman.

Ultimately,
the Divinity you spend your entire life desperately searching for
in stone idols, distant temples, and holy pilgrimages,
is sitting utterly silent, breathing right within you
as your own 'Soul' (Atman).
The Universes are unquestionably infinite,
the shapes and forms are infinite,
but the Consciousness (Paramatma) that breathes life into them is strictly One. 

Therefore,
the universes are many,
the forms and names of the deities are many,
the births are many, and the deaths are many,
but the Truth is only One. 
That is the Non-Dual Brahman. 
That is Paramatma. 
That is the Supreme Soul.

But dare to descend into the absolute void of Vedanta:
Is it entirely, terrifyingly possible
that you and I
are not actually separate living beings at all?
Imagine if this absolute reality is just one colossal, cosmic mirror
that was struck by the force of Maya and shattered into billions of fragments,
and every single tiny shard falsely and stubbornly believes
it is an independent, whole universe.

The deepest, most terrifying,
and most liberating secret of Advaita Vedanta and the Ashtavakra Gita
is that there is absolutely no 'Other' (Neha Nanasti Kinchana).
The person on this earth whom you love unconditionally,
and the person whom you passionately and violently despise,
are simply different, masked iterations of your own consciousness.

This infinite Multiverse operates
like an unfathomably complex 'Indrajala' (Cosmic Magic/Illusion),
a grand cosmic play
that the Supreme Brahman is projecting entirely within Himself,
solely for the joy of the experience (Divine Leela).
The Mundaka Upanishad beautifully explains that
just as a spider weaves a massive web completely out of its body
and then freely walks upon it,
Brahman creates this entire universe from Himself and then enters into it.

When the final, heavy curtain of death falls,
you will not find a judgmental deity sitting on a throne above the clouds
waiting to weigh your sins and virtues;
you will simply awaken into the highest dimension of your own consciousness,
review every fleeting second of your brief human life,
and smile deeply, realizing it was all just a magnificent Great Dream.

You are not a tiny, fragile wave on the surface of the ocean,
destined to rise, crash against the rocks, and disappear forever;
you are the deep, infinite, and eternal ocean itself,
temporarily choosing to experience
the false limitation of what it feels like to be a wave.

The Avadhuta Gita boldly asks:
"When I am the Supreme Brahman, to whom shall I bow down?"
You have been frantically searching for the Supreme Truth
wandering through countless epochs and countless bodies,
entirely unaware that the Truth is not waiting "out there."
The Truth is actually the one sitting right behind your eyes,
silently looking out into the world.

An eye can never turn around to see itself,
a sharp knife can never cut itself,
fire can never burn itself,
and 'You' can never go out and find God—
because you *are* God.

There is no one left to search,
and there is absolutely nothing left to be found.
The exact day the search completely ends,
this illusory universe also ends,
and only Pure, Infinite Consciousness remains.
This is the ultimate Advaita (Non-Duality).
This is the final, naked truth of all existence.""".trimIndent()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GodScreen(navController: NavHostController) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val theme = ThemeColors(isSystemInDarkTheme())
    val tabs = listOf("Mahadev", "Adi-Shakti", "Vishnu", "Maa Lakshmi", "Brahma Dev", "Maa Saraswati", "The One", "Cosmic Forms")

    val activeColor = when (selectedTab) {
        0 -> theme.MahadevGrey
        1 -> theme.ShaktiRed
        2 -> theme.VishnuBlue
        3 -> theme.LakshmiPink
        4 -> theme.BrahmaOrange
        5 -> theme.SaraswatiCyan
        6 -> theme.UnityGold
        7 -> theme.CosmicPurple
        else -> theme.UnityGold
    }

    Scaffold(
        topBar = {
            Column(Modifier.background(theme.Background)) {
                TopAppBar(
                    title = { Column { Text("Divine Reality", fontWeight = FontWeight.Bold, color = theme.TextPrimary)
                        Text(if (selectedTab == 7) "ब्रह्मांडीय स्वरूप" else "परम सत्य", style = MaterialTheme.typography.labelSmall, color = activeColor) } },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = theme.Background),
                    navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = activeColor) } },
                    actions = { IconButton(onClick = {}) { Icon(Icons.Default.SelfImprovement, null, tint = activeColor) } }
                )
                ScrollableTabRow(
                    selectedTabIndex = selectedTab, containerColor = theme.Background, contentColor = theme.TextPrimary, edgePadding = 16.dp,
                    indicator = { TabRowDefaults.SecondaryIndicator(Modifier.tabIndicatorOffset(it[selectedTab]), height = 3.dp, color = activeColor) },
                    divider = { HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f)) }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(selected = selectedTab == index, onClick = { selectedTab = index },
                            text = { Text(title, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium, color = if (selectedTab == index) activeColor else theme.TextSecondary) }
                        )
                    }
                }
            }
        }, containerColor = theme.Background
    ) { paddingValues ->
        Crossfade(targetState = selectedTab, animationSpec = tween(500), modifier = Modifier.padding(paddingValues), label = "DivineTabs") { index ->
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
                when (index) {
                    0 -> mahadevContent(theme)
                    1 -> shaktiContent(theme)
                    2 -> vishnuContent(theme)
                    3 -> lakshmiContent(theme)
                    4 -> brahmaContent(theme)
                    5 -> saraswatiContent(theme)
                    6 -> unityContent(theme)
                    7 -> cosmicContent(theme)
                }
                item { Spacer(Modifier.height(48.dp)) }
            }
        }
    }
}

fun LazyListScope.DeityImages(images: List<Int>) {
    item {
        LazyRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
            items(images) { imgRes ->
                Card(shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(4.dp), modifier = Modifier.height(240.dp).width(360.dp)) {
                    Image(painter = painterResource(id = imgRes), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

// 1. ADD THIS HELPER COMPOSABLE ANYWHERE IN YOUR FILE
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ExpandableDeityImage(resId: Int) {
    val ex = remember { mutableStateOf(false) }

    if (ex.value) {
        Dialog(
            onDismissRequest = { ex.value = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false, // Ensures edge-to-edge fullscreen
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.95f))
                    .clickable { ex.value = false }, // Close on background tap
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(resId),
                    contentDescription = "Expanded Deity Image",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp)
                        .pointerInput(Unit) {
                            // Consumes the tap to prevent closing when tapping the image directly, without a ripple
                            detectTapGestures(onTap = { /* Do nothing */ })
                        },
                    contentScale = ContentScale.Fit
                )

                // Close button at top right
                IconButton(
                    onClick = { ex.value = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 48.dp, end = 16.dp)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close full screen image",
                        tint = Color.White
                    )
                }
            }
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
            .padding(bottom = 12.dp)
            .clickable { ex.value = true },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Image(
            painter = painterResource(resId),
            contentDescription = "Deity Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}


// 2. YOUR UPDATED LAZYLISTSCOPE FUNCTIONS
private fun LazyListScope.mahadevContent(t: ThemeColors) {
    item { ExpandableDeityImage(R.drawable.r01pbhr84hrmt0cw1v1tw5123m) }
    item { HeaderCard("Shiva: The Basis", "शिव: शाश्वत आधार", t.MahadevGrey, Icons.Default.AllInclusive, t) }
    item { TextSection(GodTextRepo.MAHADEV_HI, t.MahadevGrey, t) }
    item { TextSection(GodTextRepo.MAHADEV_EN, t.TextPrimary, t) }
}

private fun LazyListScope.shaktiContent(t: ThemeColors) {
    item { ExpandableDeityImage(R.drawable.ctmvtgdk4hrmt0cw536tjrvd7w) }
    item { HeaderCard("Maa: The Energy", "माँ: आदि-शक्ति", t.ShaktiRed, Icons.Default.LocalFireDepartment, t) }
    item { TextSection(GodTextRepo.MAA_HI, t.ShaktiRed, t) }
    item { TextSection(GodTextRepo.MAA_EN, t.TextPrimary, t) }
}

private fun LazyListScope.vishnuContent(t: ThemeColors) {
    item { ExpandableDeityImage(R.drawable.kmt30bjtpdrmy0cw1v4b18k8am) }
    item { HeaderCard("Vishnu: The Truth", "विष्णु: परम सत्य", t.VishnuBlue, Icons.Default.Stars, t) }
    item { TextSection(GodTextRepo.VISHNU_HI, t.VishnuBlue, t) }
    item { TextSection(GodTextRepo.VISHNU_EN, t.TextPrimary, t) }
}

private fun LazyListScope.lakshmiContent(t: ThemeColors) {
    item { ExpandableDeityImage(R.drawable.ysd9hrgerhrmt0cw1v6843r5vg) }
    item { HeaderCard("Lakshmi: Divine Splendor", "लक्ष्मी: श्री और वैभव", t.LakshmiPink, Icons.Default.Spa, t) }
    item { TextSection(GodTextRepo.LAKSHMI_HI, t.LakshmiPink, t) }
    item { TextSection(GodTextRepo.LAKSHMI_EN, t.TextPrimary, t) }
}

private fun LazyListScope.brahmaContent(t: ThemeColors) {
    item { ExpandableDeityImage(R.drawable._fa74d23_6011_487c_a5b1_4f3788547e39) }
    item { HeaderCard("Brahma: The Architect", "ब्रह्मा: सृजन के विधाता", t.BrahmaOrange, Icons.Default.Architecture, t) }
    item { TextSection(GodTextRepo.BRAHMA_HI, t.BrahmaOrange, t) }
    item { TextSection(GodTextRepo.BRAHMA_EN, t.TextPrimary, t) }
}

private fun LazyListScope.saraswatiContent(t: ThemeColors) {
    item { ExpandableDeityImage(R.drawable._21bef67_6cfc_4e75_857e_f7df6d2b278e) }
    item { HeaderCard("Saraswati: The Wisdom", "सरस्वती: ज्ञान और वाणी", t.SaraswatiCyan, Icons.Default.MenuBook, t) }
    item { TextSection(GodTextRepo.SARASWATI_HI, t.SaraswatiCyan, t) }
    item { TextSection(GodTextRepo.SARASWATI_EN, t.TextPrimary, t) }
}

private fun LazyListScope.unityContent(t: ThemeColors) {
    item { ExpandableDeityImage(R.drawable.v24ac1vs0xrmr0cw28aadqb12w) }
    item { HeaderCard("Ekam Sat (All is One)", "एकम सत (सब एक है)", t.UnityGold, Icons.Default.AutoAwesome, t) }
    item { SummaryCard(GodTextRepo.UNITY_HI, t.UnityGold, t) }
    item { SummaryCard(GodTextRepo.UNITY_EN, t.TextPrimary, t) }
    item { FinalQuote(t) }
}
private fun LazyListScope.cosmicContent(t: ThemeColors) {
    item { HeaderCard("Cosmic Forms (Scientific Parallels)", "ब्रह्मांडीय स्वरूप और विज्ञान", t.CosmicPurple, Icons.Default.Visibility, t) }
    item { SombreroSudarshanaImage() }
    item { SudarshanaChakraImage() }
    item { DivineEarImage() }
    item { GaneshImage() }
    item { MysticMountainImage() }
    item { DamruImage() }
    item { GodEyeImage() }
    item { GodHandImage() }
    item { GodSleepingImage() }
    item { StambhaImage() }
    item { ShivShaktiImage() }
    item { GarbhaShaktiImage() }
    item { DivineLotusImage() }
    item { HanumanImage() }
    item { KrishnaImage() }
    item { ShivaLingaImage() }
    item { CosmicFireImage() }
    item { HiranyagarbhaImage() }
    item { CosmicSerpentImage() }
}

@Composable
fun HeaderCard(titleEn: String, titleHi: String, color: Color, icon: ImageVector, t: ThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = t.CardSurface), elevation = CardDefaults.cardElevation(2.dp), border = BorderStroke(1.dp, color.copy(alpha = 0.3f))) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = color, modifier = Modifier.size(32.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(titleHi, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = color)
                Text(titleEn, style = MaterialTheme.typography.titleMedium, color = t.TextSecondary)
            }
        }
    }
}

@Composable
fun TextSection(text: String, titleColor: Color, t: ThemeColors) {
    val isPrimary = titleColor == t.TextPrimary
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = t.Background), elevation = CardDefaults.cardElevation(1.dp), border = BorderStroke(1.dp, if (isPrimary) Color.LightGray.copy(alpha = 0.5f) else titleColor.copy(alpha = 0.3f))) {
        Column(Modifier.padding(16.dp)) { Text(text = text, style = MaterialTheme.typography.bodyLarge, color = if (isPrimary) t.TextPrimary else titleColor.copy(alpha = 0.9f), lineHeight = 26.sp, fontWeight = FontWeight.Medium) }
    }
}

@Composable
fun SummaryCard(text: String, accentColor: Color, t: ThemeColors) {
    val isPrimary = accentColor == t.TextPrimary
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isPrimary)
                Color(0xFFF5F5F5)
            else
                accentColor.copy(alpha = 0.05f)
        ),
        border = BorderStroke(
            1.dp,
            if (isPrimary)
                Color(0xFFE0E0E0)
            else
                accentColor.copy(alpha = 0.5f)
        )
    ){
        Column(Modifier.padding(24.dp)) {
            Icon(Icons.Default.FormatQuote, null, tint = if (isPrimary) Color.Gray else accentColor)
            Spacer(Modifier.height(8.dp))
            Text(text = text, style = MaterialTheme.typography.bodyLarge, color = t.TextPrimary, fontStyle = FontStyle.Italic, lineHeight = 28.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun FinalQuote(t: ThemeColors) {
    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Ekam Sat Vipra Bahudha Vadanti", style = MaterialTheme.typography.headlineSmall, color = t.UnityGold, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Text(text = "Truth is One, Sages call it by many names.", style = MaterialTheme.typography.bodyMedium, color = t.TextSecondary, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun CosmicCard(imageRes: Int, title: String, credit: String, description: String, url: String) {
    val uriHandler = LocalUriHandler.current
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable { uriHandler.openUri(url) }, shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(4.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(260.dp)) {
                Image(painter = painterResource(id = imageRes), contentDescription = title, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(colors = listOf(Color.Transparent, Color.Transparent, Color.Black.copy(alpha = 0.9f)))))
                Row(modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Credit: $credit", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelSmall)
                    Spacer(modifier = Modifier.width(4.dp))
                }
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = MaterialTheme.colorScheme.outlineVariant)
                Text(text = description, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Start, lineHeight = 22.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun DamruImage() = CosmicCard(R.drawable.stsci_01evswmsyp0t7v7zbpzyh17vda, "The Cosmic Damru\n(Southern Crab Nebula)", "NASA, ESA, and STScI", "https://science.nasa.gov/missions/hubble/hubble-celebrates-29th-anniversary-with-a-colorful-look-at-the-southern-crab-nebula/", """[NASA OVERVIEW]
The Southern Crab Nebula (Hen 2-104) is a stunning, colossal hourglass-shaped structure located thousands of light-years away in the constellation Centaurus. Captured by the Hubble Space Telescope, this mesmerizing nebula is the violent, beautiful result of a binary star system: a dying red giant star and a burned-out white dwarf locked in a fatal gravitational waltz. As they furiously circle one another, the dying red giant bleeds its outer layers into space. This stellar material is violently pulled in by the dense white dwarf, creating expanding, supersonic disks of gas that shoot out in opposite directions, forming this perfectly symmetrical, glowing hourglass shape across the cosmos.

[THE COSMIC DAMRU - ENGLISH]
Visually and philosophically, this celestial hourglass is the ultimate manifestation of the **Damru**—the divine, rhythmic drum of Lord Shiva (Mahakaal). In ancient Hindu cosmology, the Damru is not merely an instrument; it is the physical representation of the universe's heartbeat. The two massive, expanding triangular halves represent 'Purusha' (Pure Absolute Consciousness) and 'Prakriti' (Cosmic Matter and Energy). Notice how both halves meet exactly at a microscopic, infinitely dense center—this is the 'Bindu', the terrifying singularity from which the Big Bang occurred and all creation continuously expands.

The sound of the Damru is the primal 'Naad' or 'Om,' the foundational acoustic geometry of reality itself. Just as the dying and reborn stars within this nebula are locked in a relentless cycle of stellar ejection and creation, the rhythmic beat of Shiva’s Damru dictates the brutal flow of Time (Kala) and the relentless Cosmic Dance (Tandava). When the drum beats, universes expand like this nebula; when the drum stops, they collapse back into the Bindu. Looking at this image, you are not just looking at dying stars—you are looking directly at the drum of Mahadev, echoing through the absolute silence of deep space.

[ब्रह्मांडीय डमरू - हिंदी]
हबल टेलीस्कोप द्वारा अनंत अंतरिक्ष की गहराइयों में कैद की गई यह 'सदन क्रैब नेबुला' (Hen 2-104) साक्षात **महाकाल के डमरू** का एक ज्वलंत, खगोलीय प्रतिरूप है। विज्ञान कहता है कि यह दो तारों (एक मरता हुआ लाल दानव तारा और एक श्वेत वामन तारा) के भयंकर गुरुत्वाकर्षण नृत्य से बनी है, जहाँ एक तारा अपने प्राण (गैस) छोड़ रहा है और दूसरा उसे खींचकर इस डमरू के आकार में अंतरिक्ष में फेंक रहा है। 

किंतु आध्यात्मिक और तांत्रिक दृष्टि से, यह दृश्य सृष्टि के आदि-स्पंदन (Primal Vibration) का साक्षात प्रमाण है। डमरू के दो विशाल त्रिभुज 'पुरुष' (चेतना) और 'प्रकृति' (पदार्थ) के महा-मिलन को दर्शाते हैं, जो मध्य के उस अत्यंत सूक्ष्म 'बिंदु' (Singularity) पर एकाकार होते हैं। शास्त्रों के अनुसार, शिव के डमरू का नाद ही वह 'नादब्रह्म' (ॐ) है, जिससे इस अनंत ब्रह्मांड की रचना हुई है। 

जैसे यह निहारिका अरबों किलोमीटर के अंतरिक्ष में अपने प्रकाश और गैस का विस्तार कर रही है, ठीक वैसे ही महादेव के डमरू की हर ध्वनि से समय (काल) का जन्म होता है और उनका महा-तांडव लयबद्ध होता है। डमरू का बजना सृष्टि का विस्तार है, और उसका रुकना महाप्रलय। यह खगोलीय दृश्य चीख-चीख कर यह उद्घोष कर रहा है कि ब्रह्मांड की उत्पत्ति कोई अंधी वैज्ञानिक दुर्घटना नहीं है; यह उस महा-नटराज का आदि-संगीत है जो आज भी अंतरिक्ष के सन्नाटे में गूंज रहा है।""")

@Composable
fun GodEyeImage() = CosmicCard(R.drawable.eso1205a, "The Eye of God\n(Helix Nebula)", "ESO/VISTA/J. Emerson", "https://www.eso.org/public/images/eso1205a/", """[ESO OVERVIEW]
The Helix Nebula (NGC 7293), famously and appropriately dubbed the "Eye of God," is one of the closest planetary nebulae to Earth, located about 700 light-years away in the constellation Aquarius. This breathtaking infrared image from the VISTA telescope peers through cosmic dust to reveal intricate strands of cold nebular gas. The glowing "pupil" at the absolute center of this massive eye is actually a dying white dwarf star. As it exhausts its nuclear fuel, it violently sheds its outer atmospheric layers into the void, emitting intense, scorching ultraviolet radiation that illuminates the expelled gas, creating the terrifying and beautiful illusion of a giant eye staring back at us.

[DIVINE SIGHT - ENGLISH]
To look into the Helix Nebula is to gaze directly into the 'Divya Drishti' (Divine Cosmic Sight). It profoundly resonates with the terrifying and illuminating concept of the Third Eye (Trinetra) of Lord Shiva. The Third Eye is not a physical organ; it is the ultimate eye of wisdom that remains permanently closed, opening only to instantly burn away the veil of cosmic illusion (Maya) and the demon of desire (Kamadeva) to ashes. 

This unblinking cosmic structure also perfectly reflects the 'Sakshi Bhaav' (The Ultimate Witness Consciousness) described in the ancient Upanishads. The Upanishads speak of two birds on a tree: one bird frantically eats the sweet and bitter fruits of life (the human ego), while the other bird simply watches in absolute, majestic silence (the Supreme Soul). The Helix Nebula is that silent bird. It is the unblinking eye of the Paramatma, watching over the grand, chaotic play (Leela) of the universe with absolute detachment. Just as this giant eye silently watches the Milky Way across millions of years, the Divine Witness is quietly observing every single karma, every secret thought, and every heartbeat occurring within you right now. 

[ईश्वर की आँख (दिव्य दृष्टि) - हिंदी]
कुम्भ राशि में 700 प्रकाश वर्ष दूर स्थित यह 'हेलिक्स नेबुला' अंतरिक्ष के घोर अंधकार में खुली हुई साक्षात **'ईश्वर की आँख'** प्रतीत होती है। विज्ञान की भाषा में, इस आँख की चमकती हुई "पुतली" वास्तव में एक मरता हुआ श्वेत वामन (White Dwarf) तारा है, जो अपनी अंतिम श्वासों में भयंकर पराबैंगनी (UV) विकिरण छोड़ रहा है, जिससे चारों ओर की गैस एक विशाल आँख के रूप में प्रकाशित हो उठी है।

आध्यात्मिक और वैदिक दृष्टि से, यह भगवान शिव के **'त्रिनेत्र'** (तीसरी आँख) का एक रोंगटे खड़े कर देने वाला ब्रह्मांडीय प्रतीक है। शिव का तीसरा नेत्र ज्ञान और वैराग्य की वह भयंकर अग्नि है, जो खुलते ही अज्ञान, अहंकार और कामदेव (वासना) को क्षण भर में भस्म कर देती है। 

मुंडक उपनिषद में 'साक्षी भाव' का वर्णन है—परमात्मा उस मौन पक्षी की तरह है जो वृक्ष पर बैठकर नीचे कर्मों का फल चख रहे जीव को केवल 'देखता' है, उसमें लिप्त नहीं होता। यह नेबुला उसी 'विराट पुरुष' की वह अचल, निर्निमेष (बिना पलक झपकाए) दृष्टि है। यह हमें एक बहुत गहरा और डरावना सत्य याद दिलाती है: आप ब्रह्मांड में कहीं भी छिप जाएं, आपके गहरे से गहरे विचार और आपके गुप्त से गुप्त कर्म उस परम-चेतना की दृष्टि से कभी ओझल नहीं हो सकते। यह महा-नेत्र युगों-युगों से इस ब्रह्मांड के बनने और मिटने का मौन तमाशा देख रहा है।""")

@Composable
fun GodHandImage() = CosmicCard(R.drawable.pia17566_2, "Hand of God\n(PSR B1509-58)", "NASA/CXC/SAO", "https://www.nasa.gov/image-article/high-energy-x-ray-view-of-hand-of-god/", """[NASA OVERVIEW]
This astonishing high-energy X-ray image, widely referred to as the "Hand of God," is actually a colossal pulsar wind nebula produced by the pulsar PSR B1509-58. Located roughly 17,000 light-years from Earth, the pulsar is a city-sized, incredibly dense neutron star—the crushed, spinning core left behind after a massive star exploded in a supernova. Spinning around seven times every single second, it spews out a furious blizzard of particles and highly energetic antimatter into the surrounding space. The resulting magnetic fields and high-energy X-rays (seen in piercing blue) weave together to create a shape that eerily, unmistakably resembles a giant human hand reaching through the dark cosmos, appearing to grasp a glowing red cloud of gas.

[THE ABHAYA MUDRA - ENGLISH]
When theology meets astrophysics, this 150-light-year-wide celestial formation becomes the ultimate, literal manifestation of the **Abhaya Mudra**—the ancient divine gesture of absolute fearlessness, cosmic reassurance, and supreme protection. In Hindu iconography, deities like Lord Vishnu, Lord Shiva, and Maa Durga are depicted holding their hands upright in this exact gesture, silently broadcasting a singular, powerful message across the universe: "Ma Bhairaha" (Fear not, for I am with you).

The Bhagavad Gita describes the 'Virat Swaroop' (The Universal Form) of God, stating that the cosmos itself is His body, and His hands and feet extend infinitely in all directions. Seeing this magnificent, glowing blue hand reaching out from the terrifying depths of a supernova's violent aftermath serves as a profound cosmic reminder. It symbolizes the sustaining, protective power of the Divine (Vishnu) that actively upholds the Dharma and shields the universe from completely collapsing into chaos. It tells the observer that even in the cold, dark, radiation-filled abyss of space, there is an omnipresent guidance offering ultimate shelter (Sharanagati) to the soul.

[अभय मुद्रा (दैवीय संरक्षण) - हिंदी]
नासा की चंद्रा एक्स-रे वेधशाला द्वारा खींची गई यह अद्भुत छवि, जिसे पूरी दुनिया **'ईश्वर का हाथ' (Hand of God)** कहती है, विज्ञान के लिए एक पल्सर (PSR B1509-58) द्वारा फेंकी गई भयंकर ऊर्जा और एंटीमैटर का विशाल तूफान है। 17,000 प्रकाश वर्ष दूर स्थित यह पल्सर एक सेकंड में सात बार घूमता है और अपनी अकल्पनीय ऊर्जा से अंतरिक्ष में 150 प्रकाश वर्ष चौड़ा एक ऐसा चुंबकीय क्षेत्र बनाता है, जो हुबहू एक विशालकाय हाथ जैसा दिखता है।

किंतु सनातन दर्शन की गहरी आँखों से देखने पर, यह एक्स-रे का तूफान साक्षात **'अभय मुद्रा'** का ब्रह्मांडीय चित्रण है। हमारी मूर्तिकला और शास्त्रों में, भगवान शिव, विष्णु और माँ भवानी जब अपना हाथ इस प्रकार ऊपर उठाते हैं, तो उसका केवल एक ही अर्थ होता है—"डरो मत, मैं तुम्हारी रक्षा के लिए यहाँ हूँ।" 

गीता के ग्यारहवें अध्याय में भगवान कृष्ण अर्जुन को अपना 'विराट स्वरूप' दिखाते हुए कहते हैं कि "मेरे हाथ, पैर और मुख इस पूरे ब्रह्मांड में हर दिशा में फैले हुए हैं।" महाप्रलय (Supernova) की भयंकर राख और विनाश के बीच से निकलता हुआ यह शांत, नीला हाथ हमें 'शरणागति' का परम रहस्य समझाता है। यह इस बात का अलौकिक प्रमाण है कि सृष्टि चाहे कितनी भी अंधकारमयी, हिंसक और डरावनी क्यों न लगे, उसे थामने और सँभालने के लिए परमात्मा का वह अदृश्य हाथ हर पल मौजूद है। जो उस हाथ की शरण में चला गया, उसके लिए मृत्यु और भय का कोई अस्तित्व नहीं रह जाता।""")

@Composable
fun GodSleepingImage() = CosmicCard(R.drawable.hubble_m8_acs_1_flat_final, "The Cosmic Ocean\n(Lagoon Nebula)", "NASA, ESA, STScI", "https://science.nasa.gov/mission/hubble/science/explore-the-night-sky/hubble-messier-catalog/messier-8/", """[NASA OVERVIEW]
The Lagoon Nebula (Messier 8), located approximately 4,000 light-years away in the constellation Sagittarius, is an incredibly violent and turbulent region of star formation. This giant, interstellar cloud of gas and dust appears like a violently churning, glowing sea. The intense, blistering ultraviolet radiation emitting from massive, newly born stars forcefully sculpts the surrounding cold gas into massive, swirling ridges and dark, twisting, tornado-like structures extending for light-years. It creates a mesmerizing landscape that looks exactly like a furious storm raging upon a vast, cosmic ocean.

[THE COSMIC OCEAN - ENGLISH]
To the spiritually awakened eye, this majestic Hubble image is a direct window into the **Kshirasagara** (The Primordial Ocean of Milk) described in ancient Hindu cosmology. The dark, swirling, twisting dust lanes and massive ridges of gas bear a striking, uncanny resemblance to the massive, coiled body of **Ananta Shesha**—the infinite, many-headed serpent of Time. 

According to the Puranas, it is upon these very coils, floating in the dark cosmic ocean, that Lord Vishnu reclines in his state of 'Yoganidra' (the divine, dreamless cosmic slumber). Just as the Lagoon Nebula is a violent 'stellar nursery' where brilliant new stars are continuously born from chaotic, swirling gas, the Karana Sagara (Causal Ocean) is the primordial, chaotic womb of existence. From the navel of the sleeping Vishnu grows the lotus of Brahma, turning the potential energy of this ocean into the kinetic reality of planets and life. This image beautifully captures that exact moment of tension: the majestic calmness of Preservation (Vishnu) resting entirely unbothered amidst the raw, explosive, untamed potential energy of the universe, waiting patiently to give birth to entirely new worlds.

[क्षीरसागर (शेषशायी विष्णु) - हिंदी]
धनु राशि में 4,000 प्रकाश वर्ष दूर स्थित यह 'लैगून नेबुला' (Messier 8) तारों की जन्मस्थली है। विज्ञान के अनुसार, नए जन्मे विशाल तारों से निकलने वाला भयंकर विकिरण (Radiation) आसपास की गैस को छीलकर भयानक तूफानों और बवंडरों का रूप दे रहा है। देखने में यह ऐसा लगता है जैसे अंतरिक्ष के अनंत अंधकार में एक उफनता हुआ, चमकता हुआ महासागर लहरें ले रहा हो।

किंतु वेद और पुराणों के चश्मे से देखने पर, यह उफनता हुआ अंतरिक्ष साक्षात **'क्षीरसागर' (कारण-सागर)** का अलौकिक दृश्य प्रस्तुत करता है। इस नेबुला में गहरे काले रंग की धूल और गैस की जो लंबी, घुमावदार लहरें दिख रही हैं, वे स्पष्ट रूप से **'अनंत शेषनाग'** की विशाल कुंडलियों (Coils) जैसी प्रतीत होती हैं। 

भागवत पुराण के अनुसार, महाप्रलय के पश्चात और नई सृष्टि के आरम्भ से पहले, भगवान विष्णु इसी घोर कारण-सागर में शेषनाग की शय्या पर 'योगनिद्रा' (ब्रह्मांडीय निद्रा) में लीन रहते हैं। जैसे इस नेबुला के भयंकर तूफानी बादलों के बीच से गुरुत्वाकर्षण के कारण नए-नए सूर्य जन्म ले रहे हैं, ठीक वैसे ही भगवान विष्णु की नाभि से उत्पन्न कमल पर ब्रह्मा जी बैठकर पूरी सृष्टि को आकार देते हैं। यह छवि विज्ञान की 'तारों की नर्सरी' (Stellar Nursery) और अध्यात्म के 'गर्भोदक सागर' का सबसे जीवंत मिलन है। यह दिखाती है कि सृष्टि के इस भयंकर कोलाहल और प्रलयंकारी ऊर्जा के ठीक बीचों-बीच, परमात्मा अत्यंत शांत और अचल होकर विश्राम कर रहा है।""")

@Composable
fun StambhaImage() = CosmicCard(R.drawable.webb_s_portrait_of_the_pillars_of_creation_nircam_pillars, "Stambha\n(Pillars of Creation)", "NASA, ESA, CSA, STScI", "https://www.esa.int/ESA_Multimedia/Images/2022/10/Webb_s_portrait_of_the_Pillars_of_Creation_NIRCam", """[WEBB OVERVIEW]
Captured in unprecedented, razor-sharp detail by the James Webb Space Telescope, these are the legendary "Pillars of Creation" located within the Eagle Nebula (M16), approximately 6,500 light-years away. These towering, three-dimensional columns are light-years long and are made entirely of cool interstellar hydrogen gas and cosmic dust, appearing semi-transparent and ghostly in Webb's near-infrared light. Within the dense, darkened tips of these monumental pillars, knots of gas are violently collapsing under their own gravity, heating up to a critical point to birth entirely new stars. It is a literal, active stellar nursery where the universe is tearing itself apart to create new light.

[THE COSMIC STAMBHA - ENGLISH]
This awe-inspiring imagery aligns flawlessly with the ancient Vedic and Tantric concept of the **Stambha** (The Cosmic Pillar). Specifically, it evokes the profound legend of the *Jyotirlinga*, the supreme manifestation of Lord Shiva. According to the Shiva Purana, when Brahma and Vishnu argued over who was the supreme creator, Shiva suddenly tore through the fabric of the universe, revealing Himself as an infinite, blazing column of fire. This pillar had no beginning (Adi) and no end (Ant), stretching infinitely into the dark void, completely baffling the minds of both gods.

Just as these astronomical pillars act as the brutal yet beautiful birthplace of new stars, the Cosmic Stambha represents the *Axis Mundi*—the absolute center and spine of the universe that connects the highest heavens to the lowest abysses. In the Atharva Veda, the Skambha is described as the foundational framework holding all of reality together. These cosmic pillars are slowly being eroded and destroyed by the intense radiation of nearby stars, even as they give birth to new ones within them. They are the ultimate visual representation of Shiva’s dual nature: simultaneous, inseparable Destruction and Creation.

[सृष्टि के स्तंभ (ज्योतिर्लिंग) - हिंदी]
जेम्स वेब स्पेस टेलीस्कोप द्वारा इन्फ्रारेड (Infrared) प्रकाश में खींची गई यह छवि ब्रह्मांड की सबसे प्रसिद्ध संरचनाओं में से एक है—'पिलर्स ऑफ क्रिएशन' (सृष्टि के स्तंभ)। पृथ्वी से 6,500 प्रकाश वर्ष दूर ईगल नेबुला में स्थित ये विशालकाय मीनारें कई प्रकाश वर्ष लंबी हैं और ठंडी गैस तथा धूल से बनी हैं। इनके घने, अंधेरे सिरों के भीतर गैस गुरुत्वाकर्षण के कारण सिकुड़ रही है और नए तारों (Suns) को जन्म दे रही है। यह ब्रह्मांड का वह कारखाना है जहाँ अंधकार से प्रकाश पैदा किया जा रहा है।

आध्यात्मिक और पौराणिक दृष्टि से, यह दृश्य भगवान शिव के **'ज्योतिर्लिंग'** या **'अग्नि स्तंभ' (Skambha)** का साक्षात और सबसे भव्य रूप प्रतीत होता है। शिवपुराण में एक अत्यंत प्रसिद्ध प्रसंग है कि जब ब्रह्मा और विष्णु के बीच श्रेष्ठता का विवाद हुआ, तब महादेव अचानक उनके बीच एक ऐसे विशाल, धधकते हुए अग्नि स्तंभ के रूप में प्रकट हुए जिसका न कोई आदि (शुरुआत) था और न कोई अंत। 

जैसे ये खगोलीय स्तंभ अपने ही विनाश की कीमत पर नए तारों को जन्म दे रहे हैं, वैसे ही वैदिक 'स्कम्भ' (Stambha) समस्त ब्रह्मांड का वह परम आधार (Axis Mundi) है जिस पर पूरा आकाश और पाताल टिका हुआ है। अथर्ववेद में कहा गया है कि यह स्तंभ ही वह परम ब्रह्म है जिसने इस पूरी सृष्टि को थाम रखा है। यह दृश्य हमें उस अनंत, अकल्पनीय शक्ति की याद दिलाता है जो समय और स्थान (Time and Space) से पूरी तरह परे है, और जो विनाश (प्रलय) के ठीक बीचों-बीच भी एक नई सृष्टि को जन्म देने का कार्य निरंतर कर रही है।""")

@Composable
fun ShivShaktiImage() = CosmicCard(R.drawable.gaia_unravels_two_ancient_streams_of_stars_in_the_milky_way_article, "Shiv & Shakti\n(Gaia Stellar Streams)", "ESA/Gaia/DPAC/K. Malhan", "https://www.esa.int/Science_Exploration/Space_Science/Gaia/Gaia_unravels_the_ancient_threads_of_the_Milky_Way", """[ESA OVERVIEW]
In a monumental astronomical discovery, data compiled from ESA's Gaia space telescope unraveled two incredibly ancient streams of stars that literally helped form the infant Milky Way galaxy over 12 billion years ago. The lead researchers officially named these foundational stellar streams 'Shiva' and 'Shakti'. These massive streams of stars are chemically distinct from the rest of the galaxy, yet they are deeply intertwined, acting as the ultimate building blocks of our galactic home. The 'Shakti' stream orbits slightly further out, while the 'Shiva' stream orbits closer to the intense galactic center, perfectly representing a cosmic merger that structured the Milky Way as we know it today.

[ARDHANARISHVARA - ENGLISH]
The decision by modern astrophysicists to name these 12-billion-year-old stellar streams 'Shiva' and 'Shakti' is a profound, breathtaking nod to the deepest roots of Hindu cosmology. It is the literal, physical manifestation of **Ardhanarishvara**—the composite, inseparable form of Lord Shiva and Goddess Shakti. 

In Tantric and Vedantic philosophy, absolute creation is mathematically and spiritually impossible without the intense union of Shiva (pure, unmoving consciousness/the observer) and Shakti (dynamic cosmic energy/the observed). As the ancient proverb states, "Without Shakti, Shiva is merely Shava (a corpse)." Shiva provides the anchor, the center, the stable foundation, while Shakti provides the motion, the expansion, and the dance. Just as these two massive, ancient rivers of stars mathematically merged 12 billion years ago to create the spiraling structure and fabric of our Milky Way galaxy, the continuous interplay of Purusha and Prakriti weaves the very fabric of reality itself. It signifies that the cosmos is not just cold, dead matter—it is an eternal, divine romance between absolute stillness and boundless energy.

[शिव और शक्ति (ब्रह्मांड का सृजन) - हिंदी]
यूरोपीय अंतरिक्ष एजेंसी (ESA) के 'गैया' (Gaia) टेलीस्कोप के डेटा का अध्ययन करते हुए वैज्ञानिकों ने एक ऐतिहासिक खोज की। उन्होंने हमारी आकाशगंगा (Milky Way) के निर्माण में मदद करने वाले 12 अरब साल पुराने दो सबसे विशाल और प्राचीन तारा-समूहों (Stellar Streams) की खोज की और उन्हें आधिकारिक रूप से **'शिव'** और **'शक्ति'** नाम दिया। विज्ञान के अनुसार, 'शिव' धारा आकाशगंगा के केंद्र के अधिक निकट परिक्रमा करती है, जबकि 'शक्ति' धारा थोड़ा बाहर की ओर नृत्य करती है, और इन दोनों के आपस में मिलने और गूंथने से ही हमारी आकाशगंगा का निर्माण हुआ था।

वैज्ञानिकों द्वारा किया गया यह नामकरण कोई साधारण संयोग नहीं है, बल्कि यह भारतीय दर्शन और तंत्र विद्या की পুরো गहराई का सम्मान है जो ब्रह्मांड के निर्माण का रहस्य सदियों पहले सुलझा चुकी है। आध्यात्मिक रूप से, यह आकाशगंगा में मौजूद **'अर्धनारीश्वर'** (आधा शिव, आधी शक्ति) के सिद्धांत का सबसे बड़ा और जीवित ब्रह्मांडीय प्रमाण है।

हमारे तंत्र शास्त्रों और पुराणों के अनुसार, 'शिव' (विशुद्ध, अचल चेतना) और 'शक्ति' (सक्रिय, असीम ऊर्जा) के पूर्ण मिलन के बिना सृष्टि के एक कण का निर्माण भी असंभव है। शक्ति के बिना शिव 'शव' (मृत) के समान हैं, और शिव के स्थिर आधार के बिना शक्ति दिशाहीन है। शिव केंद्र (Center) प्रदान करते हैं, और शक्ति गति (Motion)। जैसे इन दो विशाल तारा-धाराओं ने 12 अरब वर्ष पूर्व आपस में गूंथकर हमारी आकाशगंगा (Milky Way) की भव्य नींव रखी थी, ठीक वैसे ही शिव और शक्ति का यह नित्य, शाश्वत संयोग ही इस पूरे ब्रह्मांड को आज भी गतिमान और जीवित रखे हुए है। यह खोज चीख कर सिद्ध करती है कि आधुनिक विज्ञान भी अब सृष्टि के उस आदि-द्वैत (Duality) और परम-संतुलन को पहचानने लगा है जिसे हमारे ऋषियों ने हज़ारों साल पहले ध्यान में देखा था।""")

@Composable
fun GaneshImage() = CosmicCard(
    R.drawable.archives_ic1396a,
    title = "The Cosmic Elephant's Trunk\n(IC 1396A / Lord Ganesh)",
    credit = "NASA, ESA, and Spitzer Science Center",
    url = "https://www.nasa.gov/image-article/elephant-trunk-nebula/",
    description = """
        [NASA OVERVIEW]
        The Elephant's Trunk Nebula is an exceptionally dense, elongated globule of interstellar gas and dust located within the massive, ionizing star-forming cluster IC 1396 in the constellation Cepheus. Located roughly 2,400 light-years from Earth, this dark, winding cosmic column stretches across over 20 light-years. It is aggressively sculpted, eroded, and compressed by the intense, blistering ultraviolet radiation and ferocious stellar winds emitting from surrounding massive, hyper-luminous newborn stars. This compression forces localized pockets of dense gas to violently collapse under their own gravity, transforming the dark, trunk-like pillar into an active stellar nursery packed with infant proto-stars less than 100,000 years old.
        
        [LORD GANESH - ENGLISH]
        To the spiritually awakened mind, this awe-inspiring 20-light-year-long winding structure is the literal cosmic reflection of **Lord Ganesh**—the legendary elephant-headed deity of supreme wisdom, intellect, and the absolute remover of all obstacles (Vighnaharta). In Hindu cosmology, Ganesh’s massive elephant head represents unmatched, all-encompassing cosmic intelligence, deep observation, and absolute focus. 

        His long, winding trunk is a profound philosophical symbol representing supreme adaptability, infinite strength, and total discernment—capable of shattering massive trees yet gentle enough to pick up a microscopic needle from the ground. Seeing this majestic celestial trunk weaving elegantly through a chaotic furnace of infant suns perfectly visualizes the energy of Ganesh as 'Pratham Pujya' (the primary invoked force). He represents the foundational, protective cosmic intelligence that clears away raw, chaotic matter to establish order, allowing entirely new light, prosperity, and creation to beautifully bloom across the universe.
        
        [श्री गणेश (विघ्नहर्ता स्वरूप) - हिंदी]
        सेफियस तारामंडल में लगभग 2,400 प्रकाश वर्ष दूर स्थित 'एलीफेंट्स ट्रंक नेबुला' (IC 1396A) विज्ञान की दृष्टि से गैस और धूल की एक अत्यंत विशाल, सघन और घुमावदार मीनार है। आसपास के नए और भारी तारों से निकलने वाले भयंकर पराबैंगनी विकिरण और तारकीय हवाओं ने इसे तराशकर एक विशालकाय हाथी की सूंड का आकार दे दिया है, जिसके भीतर गुरुत्वाकर्षण के कारण नए-नए सूर्य आकार ले रहे हैं।
        
        परंतु सनातन दर्शन और आध्यात्मिक दृष्टि से, यह दृश्य साक्षात बुद्धि, विवेक और प्रथम पूज्य **भगवान श्री गणेश** के दिव्य स्वरूप का ब्रह्मांडीय प्रकटीकरण है। श्री गणेश का गज-मुख (हाथी का सिर) अनंत प्रज्ञा, कुशाग्र बुद्धि और ब्रह्मांडीय ज्ञान का प्रतीक है। 

        शास्त्रों के अनुसार, गणेश जी की यह घुमावदार सूंड उनकी असीमित क्षमता, लचीलेपन और विवेक (Discrimination) को दर्शाती है—जो एक ओर बड़े से बड़े पहाड़ों और बाधाओं को उखाड़ सकती है, तो दूसरी ओर सूक्ष्म से सूक्ष्म सत्य को भी ग्रहण कर सकती है। नए तारों के जन्म के इस विशाल कारखाने में इस खगोलीय गज-सूंड का उपस्थित होना यह सिद्ध करता है कि वे 'विघ्नहर्ता' हैं। वे वह आदि-चेतना और मौलिक बुद्धि हैं जो सृष्टि के प्रारंभिक कोलाहल और अंधकार को व्यवस्थित कर नए प्रकाश, शुभता और मंगल का मार्ग प्रशस्त करती हैं।
    """.trimIndent()
)
@Composable
fun MysticMountainImage() = CosmicCard(
    imageRes = R.drawable.stsci_01evvdgq79031rp1cg76wytx1a,
    title = "Mystic Mountain\n(Carina Nebula / Inner Light)",
    credit = "NASA, ESA, M. Livio, and STScI",
    url = "https://science.nasa.gov/missions/hubble/starry-eyed-hubble-celebrates-20-years-of-awe-and-discovery/",
    description = """
        [NASA OVERVIEW]
        Nicknamed "Mystic Mountain," this craggy, majestic landscape captured by the Hubble Space Telescope is a three-light-year-tall pillar of gas and dust nested inside a tempestuous stellar nursery called the Carina Nebula, located 7,500 light-years away. The pillar is being violently sculpted and eroded from the outside by a scorching torrent of ultraviolet light and powerful winds from nearby hyper-luminous newborn stars. At the same time, it is being blasted from within: infant stars buried inside the dense peaks fire off powerful, supersonic jets of gas (such as HH 901 at the very top and HH 902 at the center) that stream in opposite directions into deep space. The colors in this composite correspond to the glow of oxygen (blue), hydrogen/nitrogen (green), and sulfur (red).
        
        [THE RISING TOWER - ENGLISH]
        Philosophically and spiritually, this towering three-light-year-high cosmic pillar serves as an extraordinary visual metaphor for the internal spiritual journey and the awakening of pure consciousness amidst worldly chaos. The outer erosion represents the inevitable friction, decay, and trials of the physical realm (Samsara), which constantly chips away at our transient ego and outer identities. 
        
        Yet, look closer at the towering peaks: the blinding, high-energy jets blasting outward from the dark dust are the ultimate signposts of hidden creation and inner illumination. They prove that true potential, divine fire, and higher wisdom (Pragna) are incubated in the quietest, darkest, and most hidden spaces within us. Just as the crushing gravitational pressure inside this dark mountain forces material to ignite into brilliant new suns, the internal pressures of our own life experiences act as the divine alchemy needed to burn away illusion and unleash our inner spiritual light across the universe.
        
        [रहस्यमयी पर्वत (आंतरिक प्रज्ञा) - हिंदी]
        पृथ्वी से 7,500 प्रकाश वर्ष दूर 'कैरीना नेबुला' में स्थित यह अद्भुत दृश्य हबल टेलीस्कोप द्वारा लिया गया है, जिसे वैज्ञानिक **'मिस्टिक माउंटेन' (रहस्यमयी पर्वत)** कहते हैं। तीन प्रकाश वर्ष ऊँची गैस और धूल की यह विशाल मीनार बाहर से अत्यधिक गर्म तारों के पराबैंगनी विकिरण द्वारा लगातार काटी और तराशी जा रही है। वहीं इसके भीतर, धूल की घनी परतों में छिपे नए जन्में शिशु तारे अत्यंत तीव्र गति से गैस की प्रचंड धाराएं (Stellar Jets) बाहर की ओर फेंक रहे हैं, जो ऊपर शीर्ष पर (HH 901) और मध्य में (HH 902) स्पष्ट दिखाई दे रही हैं।
        
        आध्यात्मिक और दार्शनिक दृष्टि से, यह विशाल ब्रह्मांडीय मीनार सांसारिक संघर्षों के बीच आंतरिक चेतना के जाग्रत होने और एक दिव्य 'आध्यात्मिक स्तंभ' के निर्माण का प्रतीक है। बाहर से होने वाला विनाश इस नश्वर संसार (संसार) के थपेड़ों को दर्शाता है, जो मनुष्य के बाहरी अहंकार और नश्वर पहचान को तोड़ता रहता है। 
        
        किंतु इस घने अंधकारमयी पर्वत के सबसे गहरे शिखरों से जो प्रकाश की प्रचंड किरणें (Jets) फूट रही हैं, वे साक्षात आंतरिक प्रज्ञा और आत्म-ज्ञान के प्रस्फुटन का प्रमाण हैं। यह दृश्य हमें सिखाता है कि सर्वोच्च सत्य और नई ऊर्जा का जन्म हमेशा बाहरी कोलाहल में नहीं, बल्कि आंतरिक एकांत और ध्यान के गहरे गर्भ में होता है। जैसे यह पर्वत भयंकर दबाव को झेलकर अपने भीतर नए-नए सूर्यों को जन्म दे रहा है, वैसे ही मनुष्य अपनी साधना के आंतरिक घर्षण से अज्ञान के पर्दे को चीरकर अपने भीतर छिपे परब्रह्म के तेज को प्रकट कर सकता है।
    """.trimIndent()
)
@Composable
fun SudarshanaChakraImage() = CosmicCard(
    imageRes = R.drawable.stsci_01evvj7h58nejvpyr17x2gb9sp,
    title = "The Cosmic Wheel\n(Cartwheel Galaxy / Sudarshana Chakra)",
    credit = "NASA, ESA, and STScI",
    url = "https://science.nasa.gov/asset/hubble/cartwheel-galaxy-2/",
    description = """
        [NASA OVERVIEW]
        The Cartwheel Galaxy (ESO 350-40) is a spectacular and rare ring galaxy located approximately 500 million light-years away in the constellation Sculptor. Its unique, wheel-like structure is the magnificent result of an immense galactic collision: a smaller companion galaxy violently shot directly through the center of a large spiral galaxy. This high-speed cosmic impact triggered a massive, expanding shockwave of gravitational energy, plowing through the interstellar gas and dust like ripples in a pond. This shockwave forcefully compressed the gas, igniting a blinding outer ring illuminated by the intense blue light of billions of newly born, hyper-massive stars, while the original galactic nucleus remains at the center connected by faint, spoke-like spiral arms.
        
        [THE SUDARSHANA CHAKRA - ENGLISH]
        Philosophically and cosmologically, this breathtaking 150,000-light-year-wide spinning wheel is the ultimate physical manifestation of the **Sudarshana Chakra**—the legendary, invincible disc of light wielded by Lord Vishnu, the Supreme Preserver. In Vedic iconography, the Sudarshana Chakra is not merely a weapon of destruction; it is the ultimate symbol of the cosmic order, the immutable laws of nature (Rta), and the relentless wheel of Time (Kala Chakra) that governs the rotation of the universe. 
        
        The literal translation of Sudarshana means "Vision of Auspiciousness." Notice how the galaxy features an intensely bright, central nucleus of pure intellect connected by spoke-like arms to a massive, fiery outer ring of creation. This mirrors the design of the divine disc, which features a central hub representing absolute stationary truth and spinning outer edges broadcasting dynamic, infinite energy. Looking at this galaxy, you are witnessing the fierce, preserving power of the cosmos: a structure born out of a catastrophic, chaotic collision, transformed into a flawless, perfectly balanced wheel of brilliant new stars that restores order across the dark void of space.
        
        [सुदर्शन चक्र (ब्रह्मांडीय पहिया) - हिंदी]
        मूर्तिकार (Sculptor) तारामंडल में लगभग 50 करोड़ प्रकाश वर्ष दूर स्थित यह 'कार्टव्हील गैलेक्सी' अंतरिक्ष की गहराइयों में घूमता हुआ साक्षात **भगवान विष्णु का सुदर्शन चक्र** प्रतीत होता है। विज्ञान कहता है कि यह अद्भुत चक्राकार रूप एक महा-ब्रह्मांडीय टक्कर का परिणाम है, जब एक छोटी आकाशगंगा इस बड़ी आकाशगंगा के केंद्र को चीरती हुई बाहर निकल गई। इस टक्कर से उत्पन्न हुई गुरुत्वाकर्षण की तीव्र शॉकवेव (Shockwave) ने आसपास की गैस को इस कदर संकुचित कर दिया कि इसके बाहरी किनारे पर अरबों नए नीले तारों का जन्म हुआ, जो एक धधकते हुए चक्र की भांति चमक रहे हैं।
        
        आध्यात्मिक और पौराणिक दृष्टि से, यह 1,50,000 प्रकाश वर्ष चौड़ी घूमती हुई निहारिका साक्षात 'सुदर्शन चक्र' और 'कालचक्र' का खगोलीय रूप है। सनातन दर्शन में, सुदर्शन का अर्थ है—"परम शुभ दर्शन।" यह केवल संहार का अस्त्र नहीं है, बल्कि यह ब्रह्मांड के सर्वोच्च नियम (ऋत), व्यवस्था और धर्म की रक्षा का प्रतीक है। 
        
        जैसे सुदर्शन चक्र के केंद्र में एक स्थिर धुरी (Hub) होती है जो परम सत्य को दर्शाती है और उसकी बाहरी धार पर अनंत गतिशील ऊर्जा घूमती है, ठीक वैसे ही इस आकाशगंगा का केंद्र बिंदु इसके बाहरी तारों के महा-नृत्य को नियंत्रित कर रहा है। कैरीना और अन्य नेबुला की तरह यह दृश्य भी सिद्ध करता है कि परमात्मा की शक्ति प्रलय (टक्कर) के विनाशकारी क्षणों से भी एक अत्यंत सुंदर, संतुलित और नियमबद्ध नई सृष्टि को जन्म दे सकती है। यह शून्य अंतरिक्ष में घूमता हुआ श्री हरि का वह ज्योतिर्मय चक्र है, जो अधर्म और अराजकता को मिटाकर ब्रह्मांडीय संतुलन को बनाए रखता है।
    """.trimIndent()
)
@Composable
fun SombreroSudarshanaImage() = CosmicCard(
    imageRes = R.drawable.opo0328a,
    title = "The Radiant Disc of Order\n(Sombrero Galaxy / Sudarshana Chakra)",
    credit = "NASA/ESA and The Hubble Heritage Team (STScI/AURA)",
    url = "https://esahubble.org/images/opo0328a/",
    description = """
        [NASA/ESA OVERVIEW]
        The Sombrero Galaxy (Messier 104 / NGC 4594) is a brilliant, unbarred spiral galaxy located roughly 28 million light-years away in the southern constellation Virgo. Viewed nearly edge-on from Earth, its defining features are an incredibly massive, luminous central bulb of stars and a thick, dark, sharply defined ring of interstellar dust cutting symmetrically across the galactic plane. This stark ring houses the majority of the galaxy's cold molecular gas and serves as a major star-forming highway. The sheer concentration of older stars within its immense central bulge produces a piercing, uniform white radiance that brightly illuminates the entire system, creating the striking appearance of a sharp, razor-thin edge spinning elegantly across the cosmic void.
        
        [THE RADIANC DISC - ENGLISH]
        Philosophically and cosmologically, this razor-sharp, blindingly radiant edge-on disc is a spectacular manifestation of the **Sudarshana Chakra**—the invincible, glowing weapon of light wielded by Lord Vishnu to maintain universal cosmic order (Dharma). While the Cartwheel Galaxy captures the raw gravitational turbulence of a cosmic collision settling into a wheel, the Sombrero Galaxy visualizes the perfectly stabilized, razor-sharp edge of the divine disc in active motion. 
        
        The dense, blazing central core represents the ultimate seat of absolute truth and infinite consciousness (Purusha), while the perfectly symmetrical, dark outer dust track represents the boundary of cosmic energy and matter (Prakriti). This razor-sharp visual layout perfectly mirrors the description of the Sudarshana Chakra slicing cleanly through the darkness of chaos and ignorance. It stands as a magnificent celestial reminder that the preserving power of the universe is intensely focused, perfectly balanced, and cuts with a flawless, immutable edge to protect and sustain life across the vastness of space.
        
        [सुदर्शन चक्र (तेजस्वी धार स्वरूप) - हिंदी]
        कन्या (Virgo) तारामंडल में लगभग 2.8 करोड़ प्रकाश वर्ष दूर स्थित यह 'सोम्ब्रेरो गैलेक्सी' (Messier 104) अंतरिक्ष की गहराइयों में चमकती हुई साक्षात **भगवान विष्णु के सुदर्शन चक्र की तीक्ष्ण धार** जैसी दिखाई देती है। विज्ञान के अनुसार, जब हम इसे पृथ्वी से देखते हैं, तो इसका विशाल और अत्यधिक चमकदार केंद्रीय बल्ब (Core) और उसे बीच से काटती हुई गहरे रंग की धूल की घनी रिंग (Dust Ring) इसे एक अद्भुत चक्राकार रूप प्रदान करती है। इसके केंद्र में स्थित अरबों पुराने तारों का तीव्र प्रकाश पूरी निहारिका को एक अलौकिक श्वेत आभा से भर देता है।
        
        आध्यात्मिक और वैदिक दृष्टि से, जहाँ कार्टव्हील आकाशगंगा सुदर्शन चक्र के पहिये और आभ्यांतरिक आरे (Spokes) को दर्शाती है, वहीं सोम्ब्रेरो आकाशगंगा इस अमोघ अस्त्र की उस 'तेजस्वी धार' का खगोलीय चित्रण है जो ब्रह्मांडीय संतुलन को बनाए रखने के लिए निरंतर घूम रही है। 
        
        इसका प्रज्वलित और असीम रूप से दीप्तिमान केंद्र परब्रह्म की विशुद्ध चेतना (पुरुष) का प्रतीक है, और इसे चारों ओर से घेरने वाली यह नियमबद्ध काली रेखा सृष्टि की भौतिक ऊर्जा (प्रकृति) को दर्शाती है। शास्त्रों में सुदर्शन चक्र को एक ऐसी घूमती हुई ज्योतिर्मय डिस्क के रूप में वर्णित किया गया है जो अज्ञान, अंधकार और अराजकता को क्षण भर में काट देती है। अंतरिक्ष के सन्नाटे में तैरता हुआ यह तेजस्वी चक्र इस बात का अलौकिक प्रमाण है कि श्री हरि का संरक्षण बल अत्यंत सटीक, सुव्यवस्थित और तीक्ष्ण है, जो हर युग में सृष्टि के नियम (ऋत) की अडिग रक्षा करता है।
    """.trimIndent()
)
@Composable
fun DivineEarImage() = CosmicCard(
    imageRes = R.drawable.potw1345a,
    title = "The All-Hearing Cosmic Ear\n(Antennae Galaxies / Shravana)",
    credit = "ESA/Hubble & NASA",
    url = "https://esahubble.org/images/potw1345a/",
    description = """
        [NASA/ESA OVERVIEW]
        The Antennae Galaxies (NGC 4038 and NGC 4039) are a spectacular pair of distorting spiral galaxies trapped in a violent, multi-million-year gravitational embrace located roughly 65 million light-years away in the constellation Corvus. This breathtaking Hubble close-up captures the absolute peak of their cataclysmic collision. As the two massive galactic cores pull and tear at one another, titanic shockwaves rip through their interstellar gas beds, violently compressing the material. This colossal compression triggers a spectacular "starburst" phenomenon, igniting billions of hot newborn stars that glow in piercing blue, surrounded by massive, fiery pink clouds of ionized hydrogen gas, while thick lanes of dark cosmic dust wrap around the structures like complex anatomical pathways.
        
        [THE DIVINE EAR - ENGLISH]
        Philosophically and cosmologically, this interlocked, swirling pair of colliding galaxies bears a striking, deeply uncanny resemblance to the anatomy of a giant human ear—becoming the ultimate physical manifestation of the **Divine Ear** or **Anahata Shravana** (the supreme, all-hearing cosmic consciousness). In Vedic philosophy, space (Akasha) is the primary element, and its inherent characteristic is sound (Shabda). The Upanishads describe the Supreme Being (Paramatma) as possessor of absolute senses: "He hears without ears, sees without eyes, and knows without a mind." 

        This magnificent cosmic ear, spanning hundreds of thousands of light-years across the dark void, visualizes that exact transcendental reality. The chaotic collision of billions of stars and gas clouds is not producing a scream of destruction, but a harmonious cosmic symphony. The blinding blue starburst rings mirror the localized sensory pathways capturing the primal vibration (Om) of existence. It serves as a profound cosmic reminder to the observer: even in the absolute, cold silence of deep space, the universe is actively listening, keeping track of every secret thought, every spoken word, and every silent prayer vibrating from your spirit.
        
        [दैवीय कर्ण (ब्रह्मांडीय श्रवण) - हिंदी]
        कौआ (Corvus) तारामंडल में लगभग 6.5 करोड़ प्रकाश वर्ष दूर स्थित ये 'एन्टेना गैलेक्सीज़' (NGC 4038 और NGC 4039) आपस में टकराती हुई दो विशाल आकाशगंगाओं का अद्भुत प्रतिरूप हैं। हबल टेलीस्कोप द्वारा लिए गए इस चित्र में साफ देखा जा सकता है कि कैसे इनके केंद्र एक-दूसरे के गुरुत्वाकर्षण में फंसकर मुड़ चुके हैं। इस महा-टक्कर की शॉकवेव से यहाँ अरबों नए तारों का जन्म हो रहा है, जो चमकीले नीले और गुलाबी बादलों के रूप में सुशोभित हैं।
        
        आध्यात्मिक और दार्शनिक रूप से, इस खगोलीय संरचना की बनावट हुबहू एक विशाल मानव कान जैसी दिखाई देती है, जो साक्षात **'दैवीय कर्ण' (The Cosmic Ear)** या परब्रह्म के 'श्रवण तत्व' को दर्शाती है। हमारे उपनिषदों में आकाश (Space) का मुख्य गुण 'शब्द' (Sound) माना गया है। शास्त्रों में ईश्वर को 'सर्वव्यापी श्रोता' कहा गया है—वह परम चेतना जो बिना किसी भौतिक कान के भी इस ब्रह्मांड की हर उठती हुई ध्वनि को सुनती है।
        
        जैसे यह 65 मिलियन प्रकाश वर्ष दूर स्थित कान रूपी आकाशगंगा अरबों तारों के कोलाहल और टकराव से एक अत्यंत सुंदर खगोलीय संगीत रच रही है, वैसे ही यह हमें 'अनाहत नाद' (Unstruck Sound) की याद दिलाती है। यह दृश्य हमें एक बहुत गहरा और सांत्वना देने वाला सत्य समझाता है: जिसे हम अंतरिक्ष का घोर सन्नाटा समझते हैं, वह वास्तव में परमात्मा का वह मौन कान है जो आपके हृदय की सबसे धीमी धड़कन, आपके गुप्त से गुप्त विचारों और बिना आवाज के रोई गई हर प्रार्थना को भी पूरी गहराई से सुन रहा है। ब्रह्मांड में कुछ भी अनसुना नहीं रहता।
    """.trimIndent()
)
@Composable
fun GarbhaShaktiImage() = CosmicCard(
    imageRes = R.drawable.stsci_01evt7e4q5esthxdg0mc37rvzg,
    title = "The Embryonic Divine Energy\n(Antennae Galaxies / Garbha-Shakti)",
    credit = "NASA, ESA, and STScI",
    url = "https://science.nasa.gov/asset/hubble/the-antennae-galaxiesngc-4038-4039/",
    description = """
        [NASA OVERVIEW]
        This breathtaking, crystal-clear observation by the Hubble Space Telescope reveals the dramatic collision of the Antennae Galaxies (NGC 4038 and NGC 4039), located 65 million light-years away. When these two massive spiral galaxies collided, their stars passed right through each other safely, but their colossal clouds of interstellar gas and dust smashed together violently. This mega-collision sent crushing shockwaves rippling through the galactic structures, compressing gas to trigger a furious starburst explosion. The brilliant pink nodes are glowing nurseries of ionized hydrogen gas, fueling the rapid birth of clusters containing billions of hyper-massive, blazing blue newborn stars trapped within swirling, anatomical structures of dark interstellar dust.
        
        [THE EMBRYONIC ENERGY - ENGLISH]
        Philosophically and cosmologically, this specific close-up view of the interacting galactic cores reveals a profound, awe-inspiring shape: it perfectly mirrors the anatomy of a developing embryo or fetus curled in the cosmic womb. This structure becomes a stunning physical manifestation of **Garbha-Shakti**—the hidden, primal divine energy that drives the potential for all life and manifestation. 
        
        In Vedic cosmology, the universe itself is born from *Hiranyagarbha* (the golden cosmic womb). This image reveals that the exact same geometric layout governs both the microscopic birth of a human child and the macroscopic creation of a galaxy. The bright, interlocked galactic nuclei represent the intense, pulsating heart centers of life, while the fiery rings of starburst explosions look exactly like active embryonic energetic layers. It serves as a breathtaking reminder to the observer: creation is never a cold, accidental process. Every single being developing in a womb is powered by the exact same explosive, brilliant, and protective divine energy that reshapes whole galaxies across the deep void of space.
        
        [गर्भ-शक्ति (ब्रह्मांडीय भ्रूण) - हिंदी]
        हबल टेलीस्कोप द्वारा लिया गया यह स्पष्ट और विहंगम चित्र लगभग 6.5 करोड़ प्रकाश वर्ष दूर टकरा रही 'एन्टेना आकाशगंगाओं' का वह केंद्रीय दृश्य है, जहाँ सृजन की अग्नि अपने चरम पर है। विज्ञान के अनुसार, जब दो आकाशगंगाएँ आपस में टकराती हैं, तो उनके गैस के विशाल बादल अत्यधिक दबाव के कारण आपस में मिलते हैं। इस दबाव से एक प्रचंड 'स्टारबर्स्ट' (तारे बनने का विस्फोट) शुरू होता है, जिससे हाइड्रोजन गैस के चमकीले गुलाबी और नीले रंग के अरबों नए सूर्य एक साथ जन्म लेते हैं।
        
        किंतु आध्यात्मिक और दार्शनिक रूप से, इस खगोलीय महा-टक्कर की आकृति हुबहू माँ के गर्भ में पल रहे एक **'भ्रूण या शिशु' (Embryo/Fetus)** जैसी दिखाई देती है। यह अंतरिक्ष की असीम गहराइयों में साक्षात **'गर्भ-शक्ति'** और *हिरण्यगर्भ* (ब्रह्मांडीय स्वर्ण-गर्भ) के सिद्धांत का साक्षात प्रमाण है। सनातन दर्शन कहता है कि जिस दिव्य नियम से सूक्ष्म जीव का जन्म होता है, उसी नियम से स्थूल ब्रह्मांड का सृजन होता है।
        
        इस चित्र में आपस में गुंथे हुए दोनों आकाशगंगाओं के केंद्र शिशु के धड़कते हुए प्राण-बिंदु जैसे प्रतीत होते हैं, और नए तारों का यह चमकदार घेरा जीवन की उस अदम्य, सुप्त ऊर्जा को दर्शाता है जो प्रकट होने के लिए मचल रही है। कैरीना नेबुला और सुदर्शन चक्र की तरह यह खगोलीय दृश्य भी इस बात की गवाही देता है कि संसार में जीवन की उत्पत्ति कोई संयोग या रासायनिक दुर्घटना नहीं है; बल्कि माँ के गर्भ में पलने वाले हर एक नन्हे जीव के भीतर साक्षात परब्रह्म की वही महा-ऊर्जा धड़क रही है, जो करोड़ों प्रकाश वर्ष दूर अंतरिक्ष के सन्नाटे में नए-नए ब्रह्मांडों और सूर्यों को जन्म देती है।
    """.trimIndent()
)
@Composable
fun DivineLotusImage() = CosmicCard(
    imageRes = R.drawable.john_corban_12,
    title = "The All-Pure Cosmic Lotus\n(Rosette Nebula / Padma)",
    credit = "John Corban / ESA/Hubble (FITS Liberator)",
    url = "https://esahubble.org/projects/fits_liberator/fitsimages/john_corban_12/",
    description = """
        [NASA/ESA OVERVIEW]
        The Rosette Nebula (NGC 2237) is a colossal, circular emission nebula and active star-forming region located roughly 5,200 light-years away in the constellation Monoceros. Spanning approximately 130 light-years across, its breathtaking rosette layout is sculpted by an open cluster of hyper-luminous, super-hot newborn stars at its center. The ferocious stellar winds and intense ultraviolet radiation from these central stars blow a massive cavity into the surrounding molecular cloud. This energetic pressure continuously pushes the glowing red hydrogen gas outward, shaping the dense dust filaments into intricate, delicate ridges that look exactly like layered cosmic petals suspended across a field of billions of distant stars.
        
        [THE DIVINE LOTUS - ENGLISH]
        Philosophically and cosmologically, this breathtaking, symmetrical ring of glowing red gas and dust is the ultimate physical manifestation of the **Divine Lotus** (*Padma*)—the supreme symbol of purity, spiritual awakening, and detachment held in the hands of almost all Hindu gods and goddesses. Deities like Maa Lakshmi, Lord Vishnu, Lord Brahma, and Maa Saraswati are continuously depicted holding or resting upon a blooming lotus. 
        
        The lotus grows from thick, murky mud yet its petals remain completely immaculate, dry, and untouched by the dirt. The Rosette Nebula beautifully visualizes this spiritual reality on a galactic scale: it is a structures of absolute, brilliant beauty born entirely out of chaotic, dark, and cold interstellar dust. The hollow center containing the central star cluster mirrors the *Bindu*—the seat of pure, stationary consciousness—around which the dynamic layers of creation (*Prakriti*) unfold like expanding petals. Looking at this galaxy, you are witnessing the universe broadcasting its core message: no matter how dark or chaotic the material world may feel around you, your inner spirit has the potential to bloom into a flawless, radiant lotus of pure light.
        
        [दिव्य कमल (ब्रह्मांडीय पद्म) - हिंदी]
        एकशृंगी (Monoceros) तारामंडल में लगभग 5,200 प्रकाश वर्ष दूर स्थित 'रोजेट नेबुला' (NGC 2237) अंतरिक्ष में खिला हुआ साक्षात **'देवताओं का दिव्य कमल' (पद्म)** प्रतीत होता है। विज्ञान के अनुसार, यह 130 प्रकाश वर्ष चौड़ी गैस की संरचना है, जिसके केंद्र में स्थित अत्यंत गर्म और चमकीले नए तारों के समूह से निकलने वाली भीषण सौर हवाओं ने बीच की जगह को खाली कर दिया है। यह दबाव आसपास की लाल हाइड्रोजन गैस को बाहर की ओर धकेलता है, जिससे धूल और गैस की परतें हुबहू खिले हुए कमल की पंखुड़ियों जैसी दिखाई देती हैं।
        
        आध्यात्मिक और पौराणिक दृष्टि से, अंतरिक्ष में तैरता यह लाल गुलाबनुमा चक्र साक्षात 'ब्रह्मांडीय कमल' है, जो सनातन संस्कृति में माँ लक्ष्मी, भगवान विष्णु, ब्रह्मा देव और माँ सरस्वती के हाथों में सुशोभित रहता है। कमल का सबसे बड़ा दार्शनिक महत्व यह है कि वह गहरे कीचड़ और दलदल में जन्म लेता है, परंतु उसके पानी और गंदगी से पूरी तरह निर्लिप्त, पवित्र और सूखा रहता है। 
        
        यह नेबुला इस आध्यात्मिक नियम का खगोलीय प्रमाण है: यह गहरे, ठंडे और अंधेरे धूल के बादलों (कीचड़) के बीच से अत्यंत सुंदर और दैवीय रूप में प्रस्फुटित हुआ है। सुदर्शन चक्र या गर्भ-शक्ति की भांति इसका केंद्र बिंदु भी उस अचल परब्रह्म की चेतना को दर्शाता है, जिसके चारों ओर सृष्टि की ऊर्जा पंखुड़ियों की तरह नृत्य कर रही है। यह अलौकिक दृश्य हमें याद दिलाता है कि आत्मा का मूल स्वभाव परम पवित्रता है; संसार (माया) के आकर्षणों और दुखों के बीच रहते हुए भी मनुष्य अपने भीतर की चेतना को पूरी तरह निर्मल और जाग्रत रख सकता है।
    """.trimIndent()
)
@Composable
fun HanumanImage() = CosmicCard(
    imageRes = R.drawable.stsci_01evvky747a7ndxypb5be5z4kh,
    title = "The Face of Infinite Devotion\n(NGC 2174 / Lord Hanuman)",
    credit = "NASA, ESA, and the Hubble Heritage Team (STScI/AURA)",
    url = "https://science.nasa.gov/asset/hubble/ngc-2174/",
    description = """
        [NASA OVERVIEW]
        This vibrant infrared image captured by the Hubble Space Telescope reveals a portion of NGC 2174, popularly known as the Monkey Head Nebula. Located approximately 6,400 light-years away in the constellation Orion, this region is a violent stellar nursery. The rugged, cloud-like mountain pillars are composed of dense dark gas and cosmic dust. They are actively carved, eroded, and pushed back by blistering ultraviolet radiation and fierce stellar winds blasting away from nearby newborn stars hidden within the cosmic soup. This constant compression forces the edges of the dust columns to glow brightly while igniting the birth of fresh proto-stars inside.
        
        [LORD HANUMAN - ENGLISH]
        Philosophically and cosmologically, this dynamic close-up view of the sculpted gas pillar reveals a breathtaking profile: it perfectly outlines the distinct, majestic facial features of **Lord Hanuman**, the monkey-headed embodiment of supreme strength, immense intellect, and absolute surrender. In Hindu theology, Hanuman is *Prana-Deva*—the master of the vital life force or breath—and the ultimate symbol of the mind (*Manas*) completely mastered through love and devotion (*Bhakti*). 
        
        The chaotic, energetic landscape surrounding this cosmic profile reflects the turbulent nature of the material world. Yet, the face stands firm, defined by glowing, high-energy cosmic dust borders. This beautifully visualizes the state of a pure devotee whose entire being is anchored immovably in absolute truth. It serves as a majestic cosmic reminder: when the mind, which is naturally as restless and volatile as a monkey, is entirely surrendered to the divine order, it ceases to be a source of chaos and transforms into an indestructible, radiant mountain of spiritual power and light.
        
        [श्री हनुमान (भक्ति और प्राण स्वरूप) - हिंदी]
        मृगशिरा (Orion) तारामंडल में लगभग 6,400 प्रकाश वर्ष दूर स्थित 'NGC 2174' निहारिका का यह क्लोज-अप दृश्य हबल टेलीस्कोप द्वारा लिया गया है, जिसे खगोल विज्ञान में 'मंकी हेड नेबुला' (वानर मुख निहारिका) कहा जाता है। विज्ञान के अनुसार, यह गैस और धूल की एक विशाल, ऊबड़-खाबड़ मीनार है जो आसपास के नवजात तारों से निकलने वाले प्रचंड पराबैंगनी विकिरण (UV Radiation) और सौर हवाओं के कारण कट रही है। इस टकराव से स्तंभ के किनारे अत्यंत चमकीले दिखाई दे रहे हैं।
        
        आध्यात्मिक और पौराणिक दृष्टि से, अंतरिक्ष की गहराइयों में तराशी गई यह प्राकृतिक आकृति हुबहू परम प्रतापी, संकटमोचन **भगवान श्री हनुमान** के दिव्य मुखमंडल का आभास कराती है। सनातन दर्शन में हनुमान जी को 'प्राण-देव' (जीवन ऊर्जा के स्वामी) और मन की एकाग्रता का सर्वोच्च आदर्श माना गया है। वानर का स्वभाव चंचल होता है, जो हमारे भटकते हुए मन को दर्शाता है; लेकिन जब वही वानर रूपी मन प्रभु भक्ति में पूर्णतः लीन हो जाता है, तो वह अचल और महावीर बन जाता है।
        
        सृष्टि के इस उथल-पुथल भरे बादलों के बीच हनुमान जी का यह ब्रह्मांडीय स्वरूप हमें याद दिलाता है कि जब हमारा मन और प्राण तत्व पूरी तरह से परमात्मा के प्रति समर्पित हो जाते हैं, तब संसार की कोई भी विनाशकारी ऊर्जा या कठिन परिस्थिति (विकिरण) हमें डिगा नहीं सकती। धूल और गैस के बीच चमकता यह खगोलीय चेहरा साक्षात अडिग विश्वास, निस्वार्थ सेवा और असीम आत्मिक बल का प्रतीक है, जो आज भी संपूर्ण अंतरिक्ष में गूंज रहा है।
    """.trimIndent()
)
@Composable
fun KrishnaImage() = CosmicCard(
    imageRes = R.drawable.stsci_01gyag4srnnw4x8e8ttq0wk3q0,
    title = "The Radiant Divine Illusion\n(NGC 1333 / Lord Krishna)",
    credit = "NASA, ESA, and STScI",
    url = "https://science.nasa.gov/asset/hubble/ngc-1333/",
    description = """
        [NASA OVERVIEW]
        This stunning, highly detailed portrait by the Hubble Space Telescope reveals NGC 1333, an active reflection nebula located approximately 960 light-years away in the constellation Perseus. The image captures raw stellar dynamics, showcasing cold, dark lanes of cosmic dust acting as a dramatic backdrop. This dense dust is illuminated from above by the piercing, high-energy blue starlight of newly born, massive stars. Lower down in the system, a glowing, warm golden core burns through the dark filaments, marking a highly active star-forming nursery where infant stars are pulling in matter, while a fiery red filament of hot gas glows at the absolute bottom from supersonic stellar outflows.
        
        [LORD KRISHNA - ENGLISH]
        Philosophically and cosmologically, the unique color gradient and sweeping layout of this 960-light-year-distant nebula beautifully manifest the essence and form of **Lord Krishna**, the supreme embodiment of love, cosmic diplomacy, and divine play (*Leela*). In Vedic theology, Krishna is described as *Shyamasundara*—the one whose deep, enchanting dark complexion resembles a heavy, rain-bearing cloud. The massive, dark dust trails slicing across the center visually represent this captivating *Shyamal* form. 
        
        Look at the top of the cosmic mountain: the single, blindingly bright star radiating a brilliant, cool blue glow across the swirling dust lanes perfectly patterns the iconic peacock feather (*Mayur Pankh*) worn upon Krishna's crown. Simultaneously, the warm golden glow burning through the heart of the dark cloud visualizes his playful, illuminating energy piercing through the heavy veil of cosmic illusion (*Maya*). It serves as a breathtaking reminder to the seeker: even in the darkest, most hidden layers of material existence, the radiant, joyful light of the supreme conscious driver is constantly playing out its eternal dance, waiting to be discovered through pure devotion.
        
        [श्री कृष्ण (श्यामसुंदर और मयूरपंख स्वरूप) - हिंदी]
        ययाति (Perseus) तारामंडल में लगभग 960 प्रकाश वर्ष दूर स्थित 'NGC 1333' परावर्तन निहारिका (Reflection Nebula) का यह मनमोहक चित्र हबल टेलीस्कोप द्वारा लिया गया है। विज्ञान के अनुसार, यहाँ अंतरिक्ष की ठंडी और घनी धूल के पीछे छिपे नए सितारे भीषण ऊर्जा पैदा कर रहे हैं। ऊपर स्थित विशाल तारों का तीव्र नीला प्रकाश जब धूल के बादलों पर पड़ता है, तो पूरा आकाश नीली आभा से भर जाता है, जबकि मध्य में एक गर्म सुनहरा कोर (Core) चमक रहा है और सबसे नीचे सुदूर अंतरिक्ष में गैस की लाल धाराएं बह रही हैं।
        
        आध्यात्मिक और पौराणिक दृष्टि से, इस खगोलीय दृश्य का अद्भुत रंग-संयोजन साक्षात **पूर्ण पुरुषोत्तम भगवान श्री कृष्ण** के अलौकिक विग्रह और उनकी 'योगमाया' का स्मरण कराता है। शास्त्रों में श्री कृष्ण को 'श्यामसुंदर' कहा गया है—वह परम सुंदर तत्व जिनका रंग जल से भरे सघन सांवले बादल जैसा है। इस निहारिका के बीच में फैले हुए गहरे सांवले और काले बादल हुबहू प्रभु के उसी मनमोहक श्याम वर्ण (complexion) को दर्शाते हैं।
        
        इस ब्रह्मांडीय दृश्य के शीर्ष पर देखें: धूल के बादलों के ऊपर चमकता हुआ वह एकल, अत्यंत दीप्तिमान तारा जो चारों ओर नीली और मखमली किरणों का जाल फैला रहा है, वह साक्षात श्री कृष्ण के मुकुट पर सुशोभित **'मयूर पंख' (Peacock Feather)** जैसा प्रतीत होता है। वहीं इस सांवले बादल के ठीक बीच से फूट रहा वह कोमल सुनहरा प्रकाश उनके पीतांबर और उनकी लीलाओं के दिव्य प्रकाश को दर्शाता है जो अज्ञान के अंधकार को चीर देता है। सुदर्शन चक्र या गर्भ-शक्ति की तरह यह खगोलीय नृत्य भी सांत्वना देता है कि भौतिक संसार चाहे कितना भी अंधकारमयी क्यों न लगे, उसके पीछे छिपे राधा-कृष्ण के प्रेम का आदि-संगीत आज भी संपूर्ण अंतरिक्ष में गूंज रहा है।
    """.trimIndent()
)
@Composable
fun HiranyagarbhaImage() = CosmicCard(
    imageRes = R.drawable.orion_nebula_xlarge_web_jpg,
    title = "The Golden Cosmic Womb\n(Orion Nebula / Hiranyagarbha)",
    credit = "NASA, ESA, M. Robberto (STScI/ESA) and the Hubble Space Telescope Orion Treasury Project Team",
    url = "https://science.nasa.gov/mission/hubble/science/explore-the-night-sky/hubble-messier-catalog/messier-42/",
    description = """
        [NASA OVERVIEW]
        This dramatic, ultra-sharp mosaic by the Hubble Space Telescope reveals the Orion Nebula (Messier 42), a colossal interstellar star-forming nursery located 1,500 light-years away in the sword of the Orion constellation. Spanning over 24 light-years across, this chaotic cloud of gas and dust is a turbulent cauldron of star birth. The blazing, ultra-bright center is carved out by the Trapezium cluster—four hyper-massive, super-hot newborn stars. Their intense ultraviolet radiation and supersonic stellar winds blast open a massive cavern in the cold hydrogen and sulfur gases, igniting a majestic canvas of glowing pink, crimson, and gold fibers that ripple across the dark expanse of space.
        
        [HIRANYAGARBHA - ENGLISH]
        Philosophically and cosmologically, this breathtaking close-up view of the glowing, cavernous heart of Orion perfectly manifests the supreme concept of **Hiranyagarbha**—the ancient Vedic manifestation of the Primal Golden Embryo or the Cosmic Womb from which the entire physical multiverse expands. In the Rigveda, the universe is not born from cold, mechanical dead matter, but incubated within a golden egg of absolute energy and consciousness. 
        
        The intensely luminous, golden-white central cavern represents the primal heat (*Tapas*) and foundational light that splits open the cosmic darkness to birth structure. The layered, undulating waves of glowing pink and red gas perfectly mirror active embryological and gestational membranes on a gargantuan, light-year-wide scale. It serves as a profound cosmic reminder to the observer: the universe behaves like a singular, living, breathing womb. The same majestic, highly energetic, and protected laws of creation that govern the ignition of thousands of burning suns inside the Orion Nebula are identical to the micro-forces incubating life and awareness across all realms of reality.
        
        [हिरण्यगर्भ (ब्रह्मांडीय स्वर्ण-गर्भ) - हिंदी]
        मृगशिरा (Orion) तारामंडल में लगभग 1,500 प्रकाश वर्ष दूर स्थित 'ओरियन नेबुला' (Messier 42) का यह विहंगम चित्र हबल टेलीस्कोप की सबसे महानतम खोजों में से एक है। विज्ञान के अनुसार, यह 24 प्रकाश वर्ष चौड़ा तारों का एक विशालकाय और सक्रिय कारखाना (Stellar Nursery) है। इसके केंद्र में स्थित 'ट्रैपेज़ियम' समूह के चार महा-विशालकाय तारे अपने भीषण पराबैंगनी विकिरण से गैस की इस पूरी परत को चीरकर एक विशाल खोखली गुफा का निर्माण कर रहे हैं, जिससे यह पूरा बादल गुलाबी, गहरे लाल और सुनहरे रंगों में प्रज्वलित हो उठा है।
        
        आध्यात्मिक और वैदिक दृष्टि से, अंतरिक्ष की गहराइयों में धड़कती यह प्रज्वलित गुफा साक्षात **'हिरण्यगर्भ' (The Golden Cosmic Womb)** का खगोलीय स्वरूप है। ऋग्वेद के सूक्तों के अनुसार, सृष्टि की उत्पत्ति से पूर्व चारों ओर केवल अंधकारमयी जल था, जिसके बीच में चेतना और अनंत ऊर्जा का एक चमकता हुआ 'स्वर्ण-अंडा' या 'महा-गर्भ' प्रकट हुआ, जिसके फूटने से दिशाओं, समय और लोकों का विस्तार हुआ।
        
        इस निहारिका का वह अत्यधिक चमकीला श्वेत-सुनहरा केंद्र साक्षात उसी आदि-ऊष्मा (तपस) और प्रकाश को दर्शाता है जहाँ से सृष्टि आकार ले रही है, और चारों ओर फैली हुई घुमावदार गैस की लाल परतें साक्षात ब्रह्मांडीय गर्भ की जीवित झिल्लियों (gestational membranes) जैसी प्रतीत होती हैं। कृष्ण, हनुमान और सुदर्शन चक्र की तरह यह खगोलीय नृत्य भी सांत्वना देता है कि ब्रह्मांड कोई अंधी या बेजान वैज्ञानिक दुर्घटना नहीं है; बल्कि यह एक जीवंत महा-गर्भ है, जहाँ परमात्मा का आदि-संकल्प हर पल नए सूर्यों, नए ग्रहों और जीवन की अद्भुत संभावनाओं को जन्म दे रहा है।
    """.trimIndent()
)
@Composable
fun CosmicFireImage() = CosmicCard(
    imageRes = R.drawable.crab_nebula_mosaic_jpg,
    title = "The Fire of Shiva\n(Crab Nebula / Cosmic Agni)",
    credit = "NASA, ESA, J. Hester and A. Loll (Arizona State University)",
    url = "https://science.nasa.gov/wp-content/uploads/2023/04/crab-nebula-mosaic-jpg.webp",
    description = """
        [NASA OVERVIEW]
        This stunning, highly detailed mosaic by the Hubble Space Telescope reveals the Crab Nebula (Messier 1), a colossal six-light-year-wide supernova remnant located 6,500 light-years away in the constellation Taurus. The nebula is the expanding, shattered remains of a hyper-massive star that violently exploded in a catastrophic supernova explosion, recorded by ancient astronomers in 1054 AD. At its absolute core sits a rapidly spinning neutron star or pulsar, rotating 30 times per second. This pulsar drives a furious blizzard of high-energy particles, lighting up the interior in a ghostly blue syncrotron glow, while complex, fiery filaments of glowing hydrogen, sulfur, and oxygen gas violently expand outward at millions of miles per hour.
        
        [COSMIC AGNI - ENGLISH]
        Philosophically and cosmologically, this expanding, violent, yet beautifully organized furnace of multi-colored gas is the ultimate physical manifestation of **Tandava Agni**—the divine, cataclysmic fire of Lord Shiva. In Vedic philosophy, fire (*Agni*) is not merely a chemical phenomenon, but the primary element of transformation, purification, and renewal. When Shiva performs his cosmic dance (*Tandava*), he is surrounded by a ring of dancing flames (*Prabhamandala*), representing the energetic destruction needed to clear away obsolete forms. 
        
        The ghostly, intensely energetic blue core powered by the hidden, hyper-dense pulsar represents the localized seat of pure absolute consciousness (*Purusha*), while the jagged, expanding red, green, and orange filaments mirror the raw, wild, untamed physical forces of cosmic matter (*Prakriti*) tearing themselves apart to create fresh potential. It serves as a breathtaking reminder to the observer: destruction in the cosmos is never absolute or meaningless. The violent explosion of this star scattered the essential chemical blocks of life across space, proving that the fire of destruction (*Agni*) is simultaneously the sacred matrix from which entirely new stars, planets, and life-forms are born.
        
        [शिव-अग्नि (तांडव ज्वाला स्वरूप) - हिंदी]
        वृष (Taurus) तारामंडल में लगभग 6,500 प्रकाश वर्ष दूर स्थित 'क्रैब नेबुला' (Messier 1) का यह भव्य मोज़ेक चित्र हबल टेलीस्कोप द्वारा लिया गया है। विज्ञान के अनुसार, यह एक 'सुपरनोवा अवशेष' (Supernova Remnant) है—यानी एक महा-विशालकाय तारे के भयंकर विस्फोट से बची हुई राख और गैस का चक्र, जिसे इतिहास में सन 1054 ईस्वी में अंतरिक्ष में एक नए चमकीले तारे के रूप में देखा गया था। इसके केंद्र में एक अत्यंत सघन पल्सर (Pulsar) तारा प्रति सेकंड 30 बार घूम रहा है, जिसकी चुंबकीय ऊर्जा से अंदर का भाग नीली आभा में धड़क रहा है, और हाइड्रोजन तथा सल्फर गैस की लाल-नारंगी लपटें लाखों मील प्रति घंटे की गति से बाहर फैल रही हैं।
        
        आध्यात्मिक और तांत्रिक दृष्टि से, अंतरिक्ष की गहराइयों में फैलता यह प्रज्वलित कुंड साक्षात भगवान शिव की **'तांडव-अग्नि' (Cosmic Agni)** का प्रतिरूप है। सनातन दर्शन में अग्नि केवल एक भौतिक तत्व नहीं है, बल्कि यह रूपांतरण (Transformation), शुद्धि और नवीनीकरण की आदि-शक्ति है। जब महादेव सृष्टि के अंत और नए चक्र की शुरुआत के लिए महा-तांडव करते हैं, तो वे चारों ओर से धधकती हुई अग्नि की लपटों (प्रभामंडल) से घिरे होते हैं, जो यह दर्शाती हैं कि पुरानी जड़ताओं को मिटाना आवश्यक है।
        
        इस निहारिका का वह तीव्र, ऊर्जावान नीला केंद्र शिव की विशुद्ध अंतर्निहित चेतना (पुरुष) को दर्शाता है, और बाहर की ओर भागती ये लाल-हरी ज्वालाएं प्रकृति की उस उन्मुक्त, अदम्य ऊर्जा का प्रतीक हैं जो तत्वों को नया आकार दे रही है। हिरण्यगर्भ या सुदर्शन चक्र की तरह यह दृश्य भी सिद्ध करता है कि परब्रह्म का विनाशकारी रूप भी वास्तव में कल्याणकारी (शिव) ही है; क्योंकि इस तारे के फटने से जो अमूल्य तत्व अंतरिक्ष में बिखरे, उन्हीं से आगे चलकर नए सौरमंडलों और जीवन का निर्माण होता है। शिव की अग्नि अंत नहीं, बल्कि एक नए आदि का आमंत्रण है।
    """.trimIndent()
)
@Composable
fun ShivaLingaImage() = CosmicCard(
    imageRes = R.drawable.stsci_01evt9ft2pr352mdt1g352j9nw,
    title = "The Pillar of Unmanifest Truth\n(Cone Nebula / Shiva Linga)",
    credit = "NASA, Advanced Camera for Surveys Team (ACS) and STScI",
    url = "https://science.nasa.gov/asset/hubble/cone-nebula-ngc-2264-star-forming-pillar-of-gas-and-dust/",
    description = """
        [NASA OVERVIEW]
        This dramatic close-up by the Hubble Space Telescope's Advanced Camera for Surveys reveals the upper portion of the Cone Nebula (NGC 2264), a colossal seven-light-year-tall pillar of gas and dust located 2,500 light-years away in the Monoceros constellation. This monolithic column is an interstellar star-forming region under brutal bombardment. Intense ultraviolet radiation from nearby massive newborn stars sculpts and erodes the cold hydrogen molecular gas lanes, wrapping the entire dark pillar in a striking, brilliant red shroud of glowing hydrogen emissions. The dense, dark top resists this erosion, creating a towering, smooth, oval structure silhouetted against a chaotic canvas of background stars.
        
        [SHIVA LINGA - ENGLISH]
        Philosophically and cosmologically, this smooth, monolithic seven-light-year-high towering structure is a magnificent physical manifestation of the **Shiva Linga**—the ancient, foundational symbol representing the unmanifested, formless absolute Brahman (*Nishkala*). In Vedic theology, the Linga is not an idol, but the primary mathematical and energetic blueprint of the cosmos: an egg-like or pillar-shaped boundary containing all potential reality before it breaks open into creation. 
        
        The intensely dense, dark, and smooth oval column represents the absolute stillness, mystery, and unshakeable depth of Shiva, while the brilliant red shroud of energized, glowing hydrogen gas wrapping perfectly around its borders visualizes the dynamic, kinetic power of *Shakti* (Cosmic Energy) embracing the still center. This stunning layout mirrors the traditional arrangement of the Linga rising elegantly out of its base (*Yoni*). It serves as a profound cosmic reminder to the observer: behind the dazzling, chaotic, and ever-changing movements of a billion burning star systems, there sits an unmoving, silent, and indestructible pillar of absolute truth holding the fabric of reality together.
        
        [शिवलिंग (आदि स्तंभ स्वरूप) - हिंदी]
        एकशृंगी (Monoceros) तारामंडल में लगभग 2,500 प्रकाश वर्ष दूर स्थित 'कोन नेबुला' (NGC 2264) का यह दृश्य हबल टेलीस्कोप द्वारा लिया गया है। विज्ञान के अनुसार, यह गैस और धूल की एक विशालकाय सात प्रकाश वर्ष लंबी मीनार है, जो आसपास के नवजात सितारों से निकलने वाले भीषण पराबैंगनी विकिरण (UV Radiation) के कारण तराशी जा रही है। इस विकिरण के घर्षण से आसपास की हाइड्रोजन गैस उत्तेजित होकर लाल रंग के अलौकिक प्रभामंडल (Emissions) के रूप में सुशोभित हो उठी है, जिसने इस काले, सघन और अंडाकार स्तंभ को चारों ओर से घेर रखा है।
        
        आध्यात्मिक और तांत्रिक दृष्टि से, अंतरिक्ष की गहराइयों में दृढ़ता से खड़ा यह अंडाकार महा-स्तंभ साक्षात **'शिवलिंग' (The Cosmic Shiva Linga)** का ब्रह्मांडीय प्रकटीकरण है। सनातन दर्शन में 'लिंग' शब्द का अर्थ 'प्रतीक' या 'चिह्न' होता है—वह निराकार, अनादि स्तंभ (*निष्कल ब्रह्म*) जिसमें संपूर्ण ब्रह्मांड प्रलय के समय समा जाता है और सृष्टि के आरंभ में पुनः प्रकट होता है। यह संपूर्ण अस्तित्व के गणितीय और ऊर्जावान स्वरूप को दर्शाता है।
        
        इस खगोलीय मीनार का वह गहरा, शांत और सघन मध्य भाग शिव की अचल, विचारशून्य चेतना (पुरुष) का प्रतीक है, और इसे चारों ओर से आलिंगनबद्ध करती हुई यह प्रज्वलित लाल हाइड्रोजन गैस साक्षात आदि-शक्ति माँ भवानी की सक्रिय ऊर्जा को दर्शाती है। सुदर्शन चक्र, हिरण्यगर्भ या तांडव-अग्नि की तरह शिवलिंग का यह दृश्य भी हमें याद दिलाता है कि सृष्टि के इस बाहरी परिवर्तन, जन्म और मरण के कोलाहल के ठीक पीछे, परमात्मा का एक अत्यंत शांत, स्थिर और अविनाशी तत्व मौजूद है जो पूरे ब्रह्मांड का मूल आधार है।
    """.trimIndent()
)
@Composable
fun CosmicSerpentImage() = CosmicCard(
    imageRes = R.drawable.potw2129a,
    title = "The Coils of Endless Time\n(Abell 2813 / Ananta Shesha)",
    credit = "ESA/Hubble & NASA, T. Treu",
    url = "https://esahubble.org/images/potw2129a/",
    description = """
        [NASA/ESA OVERVIEW]
        This spectacular deep-field observation by the Hubble Space Telescope captures the massive galaxy cluster Abell 2813. The image is a premier demonstration of gravitational lensing, an Einsteinian phenomenon where the cluster's immense gravitational mass warps the very fabric of space-time around it. This warped space acts like a colossal cosmic magnifying glass, violently bending, stretching, and magnifying the light traveling from much more distant background galaxies behind it. The striking, curved orange and blue arcs cutting across the dark space are not native structures of the foreground cluster, but heavily distorted, magnified skeletal streaks of distant cosmic systems wrapping around the gravitational core.
        
        [THE COSMIC SERPENT - ENGLISH]
        Philosophically and cosmologically, these majestic, glowing arcs of warped light stretching across the pitch-black void beautifully manifest the concept of **Ananta Shesha**—the infinite, coiled cosmic serpent described in ancient Hindu cosmology. In Vedic theology, Shesha (literally meaning "that which remains") exists completely untouched by the cycles of universal creation and destruction. He floats majestically in the dark Causal Ocean, supporting all the planes of reality upon his multi-headed crown and infinite coils.
        
        The giant, glowing central galaxy cluster acts as the gravitational anchor, while the long, curved streaks of light wrap around it exactly like the protective, glowing coils of a grand serpent. This stunning visual layout demonstrates that space and time are not flat, rigid voids, but fluid, bending fabrics woven together across reality. Looking at this lensed image, you are witnessing the physical signature of preservation: the unseen, bending structure of space-time gracefully folding around massive systems, functioning exactly like the cosmic loops of Shesha keeping billions of stars and galaxies balanced and stable across the infinite void.
        
        [शेषनाग (अनंत कालचक्र स्वरूप) - हिंदी]
        अंतरिक्ष की अनंत गहराइयों में लिया गया यह हबल टेलीस्कोप का चित्र 'एबेल 2813' (Abell 2813) गैलेक्सी क्लस्टर का है, जो 'गुरुत्वाकर्षण लेंसिंग' (Gravitational Lensing) का एक विहंगम उदाहरण है। विज्ञान के अनुसार, इस विशाल गैलेक्सी समूह का गुरुत्वाकर्षण बल इतना प्रचंड है कि उसने अपने आसपास के स्पेस-टाइम (अंतरिक्ष-समय) के ताने-बाने को मोड़ दिया है। यह मुड़ा हुआ अंतरिक्ष एक विशाल लेंस की तरह काम करता है, जिसके कारण इसके पीछे स्थित सुदूर आकाशगंगाओं से आने वाला प्रकाश मुड़कर लंबी, चमकीली और नारंगी-नीली घुमावदार रेखाओं (Arcs) के रूप में दिखाई दे रहा है।
        
        आध्यात्मिक और पौराणिक दृष्टि से, अंतरिक्ष के घोर अंधकार के बीच मुड़ती और चक्कर काटती प्रकाश की ये दिव्य रेखाएं साक्षात **'अनंत शेषनाग'** की विशाल ब्रह्मांडीय कुंडलियों (Coils) का खगोलीय रूप प्रस्तुत करती हैं। सनातन दर्शन में शेषनाग (जिसका अर्थ है 'जो अंत में भी शेष रह जाए') काल की अनंतता और अंतरिक्ष की असीमित परतों के अधिष्ठाता हैं। वे कारण-सागर में तैरते हुए अपने हजार फणों और असीम शरीर पर पूरे ब्रह्मांड के भार को संभालते हैं।
        
        इस चित्र में केंद्र में स्थित महा-गैलेक्सी समूह उस धुरी को दर्शाता है जिसके चारों ओर स्पेस-टाइम मुड़ रहा है, और प्रकाश की ये घुमावदार धाराएं हुबहू शेषनाग के उन दीप्तिमान छल्लों जैसी प्रतीत होती हैं जो पूरी सृष्टि को थामे हुए हैं। शिवलिंग, सुदर्शन चक्र या गर्भ-शक्ति की तरह यह दृश्य भी हमें एक गहरा दार्शनिक रहस्य समझाता है: ब्रह्मांड का यह विशाल ढांचा बेजान नहीं है; बल्कि यहाँ का स्थान और समय (Space and Time) भी एक अदृश्य, जीवित ऊर्जा की तरह मुड़कर और कुंडली मारकर पूरी व्यवस्था को संतुलित रखता है। यह श्री हरि की शय्या रूपी वही अनंत कालचक्र है, जो अरबों गैलेक्सीज़ को बिखरने से रोककर ब्रह्मांडीय व्यवस्था को बनाए रखता है।
    """.trimIndent()
)