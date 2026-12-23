package com.example.data.repository

import com.example.data.model.LessonPhrase
import com.example.data.model.LessonUnit
import com.example.data.model.QuizOption
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType

val lessonsPart2: List<LessonUnit> = listOf(
    // Unit 14: The Face & Eyes
    LessonUnit(
        id = "unit_14_face_eyes",
        unitNumber = 14,
        title = "The Face & Eyes",
        titleArabic = "مون، بروَنک و دیدہ",
        subtitle = "Face, eyebrows, eyelids, pupil, and eyelashes",
        iconName = "visibility",
        summary = "Learn precise Brahui terms for the face and visual organs.",
        phrases = listOf(
            LessonPhrase("p14_1", "Mon", "مون", "Face", "Face / countenance.", "Mohn"),
            LessonPhrase("p14_2", "Burvánk", "بورونک", "Eyebrows", "Eyebrows.", "Boor-vaank"),
            LessonPhrase("p14_3", "Dída", "دیدہ", "Eye", "Eye.", "Dee-dah"),
            LessonPhrase("p14_4", "Khanta", "خنتا", "Eyelid", "Eyelid.", "Khahn-tah"),
            LessonPhrase("p14_5", "Téla na khan", "تیلہ نا خن", "Pupil of the eye", "Literally 'oil/seed of the eye'.", "Tay-lah nah khahn"),
            LessonPhrase("p14_6", "Micháchk", "مچچک", "Eyelashes", "Eyelash hairs.", "Mee-chaachk")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q14_1",
                question = "What is 'Dída' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Eye", true),
                    QuizOption("o2", "Face", false),
                    QuizOption("o3", "Nose", false),
                    QuizOption("o4", "Ear", false)
                ),
                explanation = "'Dída' means eye."
            ),
            QuizQuestion(
                id = "q14_2",
                question = "What does 'Burvánk' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Eyebrows", true),
                    QuizOption("o2", "Eyelashes", false),
                    QuizOption("o3", "Lip", false),
                    QuizOption("o4", "Tongue", false)
                ),
                explanation = "'Burvánk' means eyebrows."
            )
        )
    ),

    // Unit 15: Nose, Mouth & Speech
    LessonUnit(
        id = "unit_15_nose_mouth",
        unitNumber = 15,
        title = "Nose, Mouth & Speech",
        titleArabic = "بامس، گرانز، با و دوئی",
        subtitle = "Nose, nostrils, mouth, lips, tongue, and teeth",
        iconName = "record_voice_over",
        summary = "Anatomy of the speech organs: nose, nostrils, mouth, lips, tongue, and teeth.",
        phrases = listOf(
            LessonPhrase("p15_1", "Bámus", "بامس", "Nose", "Human nose.", "Bah-moos"),
            LessonPhrase("p15_2", "Giránz", "گرانز", "Nostril", "Nostril.", "Gee-raanz"),
            LessonPhrase("p15_3", "Bá", "با", "Mouth", "Mouth.", "Bah"),
            LessonPhrase("p15_4", "Jór", "جوڑ", "Lip", "Lip.", "Johr"),
            LessonPhrase("p15_5", "Dū-í", "دوئی", "Tongue", "Tongue.", "Doo-ee"),
            LessonPhrase("p15_6", "Dandán", "دندان", "Tooth", "Tooth.", "Duhn-daan")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q15_1",
                question = "What does 'Dū-í' mean in Brahui anatomy?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Tongue", true),
                    QuizOption("o2", "Tooth", false),
                    QuizOption("o3", "Nose", false),
                    QuizOption("o4", "Ear", false)
                ),
                explanation = "'Dū-í' is the tongue."
            ),
            QuizQuestion(
                id = "q15_2",
                question = "What is the Brahui word for 'Nose'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Bámus", true),
                    QuizOption("o2", "Bá", false),
                    QuizOption("o3", "Jór", false),
                    QuizOption("o4", "Dandán", false)
                ),
                explanation = "'Bámus' (بامس) is the nose."
            )
        )
    ),

    // Unit 16: Throat, Beard & Facial Hair
    LessonUnit(
        id = "unit_16_throat_hair",
        unitNumber = 16,
        title = "Throat, Beard & Hair",
        titleArabic = "گٹ، گٹلو، رِش و بروت",
        subtitle = "Throat, windpipe, hair, locks, beard, and moustache",
        iconName = "sentiment_satisfied",
        summary = "Learn terms for the neck, throat, and hair styles.",
        phrases = listOf(
            LessonPhrase("p16_1", "Gut", "گٹ", "Gullet / Throat", "Gullet.", "Goot"),
            LessonPhrase("p16_2", "Guţlú", "گٹلو", "Windpipe", "Trachea / windpipe.", "Goot-loo"),
            LessonPhrase("p16_3", "Phut / Puzha", "پھٹ / پوزہ", "Hair", "Body or head hair.", "Phoot / Poo-zhah"),
            LessonPhrase("p16_4", "Píshkao", "پیشکاو", "Hanging locks of hair", "Traditional long locks.", "Peesh-kah-oh"),
            LessonPhrase("p16_5", "Rish", "رِش", "Beard", "Beard.", "Reesh"),
            LessonPhrase("p16_6", "Barot", "بروت", "Moustache", "Moustache.", "Buh-roht")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q16_1",
                question = "What is 'Rish' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Beard", true),
                    QuizOption("o2", "Moustache", false),
                    QuizOption("o3", "Hair", false),
                    QuizOption("o4", "Throat", false)
                ),
                explanation = "'Rish' is beard."
            ),
            QuizQuestion(
                id = "q16_2",
                question = "What does 'Barot' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Moustache", true),
                    QuizOption("o2", "Beard", false),
                    QuizOption("o3", "Nose", false),
                    QuizOption("o4", "Neck", false)
                ),
                explanation = "'Barot' means moustache."
            )
        )
    ),

    // Unit 17: Shoulders, Chest & Back
    LessonUnit(
        id = "unit_17_shoulders_back",
        unitNumber = 17,
        title = "Shoulders, Chest & Back",
        titleArabic = "کوپہ، سینہ، بج و مکھ",
        subtitle = "Upper torso: shoulders, chest, back, and waist",
        iconName = "accessibility_new",
        summary = "Anatomy of the upper body and torso.",
        phrases = listOf(
            LessonPhrase("p17_1", "Kōpa", "کوپہ", "Shoulder", "Shoulder.", "Koh-pah"),
            LessonPhrase("p17_2", "Pitágh / Shána", "پتاغ / شانہ", "Shoulder blade", "Scapula.", "Pee-taagh / Shaah-nah"),
            LessonPhrase("p17_3", "Dobar / Sína", "دوبار / سینہ", "Chest", "Chest.", "Doh-baar / See-nah"),
            LessonPhrase("p17_4", "Pahlu", "پہلو", "Side", "Side of the body.", "Puh-loo"),
            LessonPhrase("p17_5", "Bik", "بِک", "Kidney", "Kidney.", "Beek"),
            LessonPhrase("p17_6", "Baj", "بج", "Back", "Back.", "Buhj"),
            LessonPhrase("p17_7", "Mukh", "مُکھ", "Back part of waist / loins", "Waist.", "Mookh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q17_1",
                question = "What is the Brahui word for 'Back'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Baj", true),
                    QuizOption("o2", "Kōpa", false),
                    QuizOption("o3", "Sína", false),
                    QuizOption("o4", "Mukh", false)
                ),
                explanation = "'Baj' (بج) means back."
            ),
            QuizQuestion(
                id = "q17_2",
                question = "What does 'Kōpa' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Shoulder", true),
                    QuizOption("o2", "Knee", false),
                    QuizOption("o3", "Elbow", false),
                    QuizOption("o4", "Hand", false)
                ),
                explanation = "'Kōpa' is shoulder."
            )
        )
    ),

    // Unit 18: Arms, Hands & Fingers
    LessonUnit(
        id = "unit_18_arms_hands_fingers",
        unitNumber = 18,
        title = "Arms, Hands & Fingers",
        titleArabic = "دو، پنجہ، گڈی ہور و چچ ہور",
        subtitle = "Hand, palm, middle finger, little finger, elbow, and forearm",
        iconName = "pan_tool",
        summary = "Anatomy of the upper limbs: hand, palm, fingers, and joints.",
        phrases = listOf(
            LessonPhrase("p18_1", "Dú", "دو", "Hand", "Hand (ancient Dravidian root).", "Doo"),
            LessonPhrase("p18_2", "Panja / Dú talaf", "پنجہ / دو تلف", "Palm of hand", "Palm.", "Puhn-jah / Doo tuh-luhf"),
            LessonPhrase("p18_3", "Gaddi hor", "گڈی ہور", "Middle finger", "Middle digit.", "Guhd-dee hohr"),
            LessonPhrase("p18_4", "Chích-hor", "چیچ ہور", "Little finger", "Pinky finger.", "Cheech hohr"),
            LessonPhrase("p18_5", "Sarosh / Changuli", "سروش / چنگلی", "Elbow", "Elbow joint.", "Suh-rohsh"),
            LessonPhrase("p18_6", "Kunj", "کنج", "Lower arm (below elbow)", "Forearm.", "Koonj")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q18_1",
                question = "What is 'Dú' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Hand", true),
                    QuizOption("o2", "Foot", false),
                    QuizOption("o3", "Head", false),
                    QuizOption("o4", "Finger", false)
                ),
                explanation = "'Dú' means hand."
            ),
            QuizQuestion(
                id = "q18_2",
                question = "What is the 'Little finger' called in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Chích-hor", true),
                    QuizOption("o2", "Gaddi hor", false),
                    QuizOption("o3", "Dú talaf", false),
                    QuizOption("o4", "Kunj", false)
                ),
                explanation = "'Chích-hor' is the little finger."
            )
        )
    ),

    // Unit 19: Torso & Internal Organs
    LessonUnit(
        id = "unit_19_torso_organs",
        unitNumber = 19,
        title = "Belly & Internal Organs",
        titleArabic = "پِڈ، خد، روتنگ و تلّی",
        subtitle = "Belly, breast, intestines, and spleen",
        iconName = "healing",
        summary = "Brahui anatomical nouns for the abdominal cavity and organs.",
        phrases = listOf(
            LessonPhrase("p19_1", "Pid", "پِڈ", "Belly / Stomach", "Stomach or belly.", "Peed"),
            LessonPhrase("p19_2", "Khad", "خد", "Breast / Chest", "Chest/breast.", "Khuhd"),
            LessonPhrase("p19_3", "Rōtiņk", "روتنگ", "Intestine / Bowels", "Intestines.", "Roh-teengk"),
            LessonPhrase("p19_4", "Tilli", "تلّی", "Spleen", "Spleen organ.", "Teel-lee")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q19_1",
                question = "What is 'Pid' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Belly / Stomach", true),
                    QuizOption("o2", "Heart", false),
                    QuizOption("o3", "Head", false),
                    QuizOption("o4", "Hand", false)
                ),
                explanation = "'Pid' means belly or stomach."
            ),
            QuizQuestion(
                id = "q19_2",
                question = "What does 'Rōtiņk' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Intestines", true),
                    QuizOption("o2", "Spleen", false),
                    QuizOption("o3", "Kidney", false),
                    QuizOption("o4", "Bone", false)
                ),
                explanation = "'Rōtiņk' denotes intestines."
            )
        )
    ),

    // Unit 20: Legs, Knees & Feet
    LessonUnit(
        id = "unit_20_legs_feet",
        unitNumber = 20,
        title = "Legs, Knees & Feet",
        titleArabic = "خرما، زانگ، نٹ و ہڈ",
        subtitle = "Leg, knee, foot, sole, and bone",
        iconName = "directions_walk",
        summary = "Anatomy of the lower limbs: legs, knees, feet, soles, and bones.",
        phrases = listOf(
            LessonPhrase("p20_1", "Kharmá", "خرما", "Leg", "Leg.", "Khuhr-mah"),
            LessonPhrase("p20_2", "Záng", "زانگ", "Knee", "Knee joint.", "Zaang"),
            LessonPhrase("p20_3", "Nat", "نٹ", "Foot", "Foot (Dravidian root).", "Nuht"),
            LessonPhrase("p20_4", "Nata-na-talaf", "نٹ نا تلف", "Sole of foot", "Bottom sole.", "Nuh-tah nah tuh-luhf"),
            LessonPhrase("p20_5", "Had", "ہڈ", "Bone", "Bone / skeleton.", "Huhd")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q20_1",
                question = "What is the Brahui word for 'Foot'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Nat", true),
                    QuizOption("o2", "Dú", false),
                    QuizOption("o3", "Záng", false),
                    QuizOption("o4", "Kharmá", false)
                ),
                explanation = "'Nat' (نٹ) means foot."
            ),
            QuizQuestion(
                id = "q20_2",
                question = "What is 'Záng' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Knee", true),
                    QuizOption("o2", "Ankle", false),
                    QuizOption("o3", "Elbow", false),
                    QuizOption("o4", "Shoulder", false)
                ),
                explanation = "'Záng' is knee."
            )
        )
    ),

    // Unit 21: Adjectival Suffixes (-ko, -ná, -o)
    LessonUnit(
        id = "unit_21_adjective_suffixes",
        unitNumber = 21,
        title = "Adjectives Formed by Suffixes",
        titleArabic = "صفت نا لاحقہ آک (-کو، -نا، -و)",
        subtitle = "Deriving adjectives with -ko, -ná, and -o",
        iconName = "tune",
        summary = "Adjectives in Brahui are often formed by the terminations '-ko', '-ná', and '-o'.",
        phrases = listOf(
            LessonPhrase("p21_1", "Moníko", "مونیکو", "Former / Front one", "Formed from 'moni' (front) + '-ko'.", "Moh-nee-koh"),
            LessonPhrase("p21_2", "Padiko", "پدیکو", "Hinder / Back one", "Formed from 'padi' (hind/back) + '-ko'.", "Puh-dee-koh"),
            LessonPhrase("p21_3", "Piún zara na", "پیون زر نا", "Of silver / Silvery", "Formed with genitive '-na'.", "Pee-oon zuh-ruh nah"),
            LessonPhrase("p21_4", "Pátana", "پاتنا", "Wooden", "Formed from 'pát' (wood) + '-ana'.", "Paa-tuh-nah"),
            LessonPhrase("p21_5", "Zar palawi", "زر پلاوی", "Having gold border", "Golden bordered cloth.", "Zuhr puh-luh-vee")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q21_1",
                question = "How is 'Former' formed from 'moni' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Moníko", true),
                    QuizOption("o2", "Padiko", false),
                    QuizOption("o3", "Pátana", false),
                    QuizOption("o4", "Moníat", false)
                ),
                explanation = "Adding '-ko' to 'moni' yields 'Moníko' (Former)."
            ),
            QuizQuestion(
                id = "q21_2",
                question = "What does 'Pátana' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Wooden", true),
                    QuizOption("o2", "Golden", false),
                    QuizOption("o3", "Silvery", false),
                    QuizOption("o4", "Iron", false)
                ),
                explanation = "'Pátana' comes from 'pát' (wood) and means wooden."
            )
        )
    ),

    // Unit 22: Comparison with "-án" (Than)
    LessonUnit(
        id = "unit_22_comparison",
        unitNumber = 22,
        title = "Comparison with '-án' (Than)",
        titleArabic = "موازنہ نا لاحقہ '-آن'",
        subtitle = "Expressing comparative degree: 'better than'",
        iconName = "compare_arrows",
        summary = "Comparison is expressed using the ablative suffix '-án' (meaning 'than').",
        phrases = listOf(
            LessonPhrase("p22_1", "Jwán", "جوان", "Good / Fine", "Positive degree adjective.", "Jwaan"),
            LessonPhrase("p22_2", "Né án", "نے آن", "Than thee / Than you", "'Né' (you) + '-án' (than).", "Nay aan"),
            LessonPhrase("p22_3", "E né án jwán é", "ای نے آن جوان ہے", "He is better than thou", "Full comparative sentence from the grammar book.", "Ay nay aan jwaan ay")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q22_1",
                question = "What suffix is used in Brahui to express 'than' in comparisons?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "-án", true),
                    QuizOption("o2", "-ko", false),
                    QuizOption("o3", "-na", false),
                    QuizOption("o4", "-as", false)
                ),
                explanation = "The suffix '-án' indicates comparison (than)."
            ),
            QuizQuestion(
                id = "q22_2",
                question = "Translate: 'E né án jwán é':",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "He is better than you", true),
                    QuizOption("o2", "He is as good as you", false),
                    QuizOption("o3", "You are good", false),
                    QuizOption("o4", "He is bad", false)
                ),
                explanation = "'E' (he) + 'né án' (than you) + 'jwán' (good) + 'é' (is)."
            )
        )
    ),

    // Unit 23: Textures & Physical Properties
    LessonUnit(
        id = "unit_23_textures_properties",
        unitNumber = 23,
        title = "Textures & Physical Qualities",
        titleArabic = "ہولن، تنک، ڈڈ، ابدار و بارن",
        subtitle = "Thick, thin, hard, wet, and dry",
        iconName = "texture",
        summary = "Descriptive adjectives for physical textures and states of matter.",
        phrases = listOf(
            LessonPhrase("p23_1", "Húlun", "ہولن", "Thick", "Dense or thick object.", "Hoo-loon"),
            LessonPhrase("p23_2", "Thanak / Ushkun", "تنک / اشکُن", "Thin / Short", "Thin or slender.", "Thuh-nuhk / Oosh-koon"),
            LessonPhrase("p23_3", "Dad", "ڈڈ", "Hard / Tough", "Solid or hard.", "Duhd"),
            LessonPhrase("p23_4", "Abdár", "ابدار", "Wet / Moist", "Moistened or wet.", "Aab-daar"),
            LessonPhrase("p23_5", "Bárun", "بارن", "Dry / Parched", "Dry.", "Bah-roon")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q23_1",
                question = "What is the Brahui adjective for 'Thick'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Húlun", true),
                    QuizOption("o2", "Thanak", false),
                    QuizOption("o3", "Dad", false),
                    QuizOption("o4", "Bárun", false)
                ),
                explanation = "'Húlun' means thick."
            ),
            QuizQuestion(
                id = "q23_2",
                question = "What does 'Abdár' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Wet", true),
                    QuizOption("o2", "Dry", false),
                    QuizOption("o3", "Hard", false),
                    QuizOption("o4", "Thin", false)
                ),
                explanation = "'Abdár' means wet."
            )
        )
    ),

    // Unit 24: Appearances & Personal Character
    LessonUnit(
        id = "unit_24_appearances_character",
        unitNumber = 24,
        title = "Appearances & Personal Character",
        titleArabic = "زیبا، بدرنگ، مغرور و لغر",
        subtitle = "Beautiful, ugly, proud, and respectful",
        iconName = "auto_awesome",
        summary = "Adjectives evaluating beauty, demeanor, pride, and respect.",
        phrases = listOf(
            LessonPhrase("p24_1", "Zébá", "زیبا", "Beautiful", "Pleasing to the eye.", "Zay-bah"),
            LessonPhrase("p24_2", "Badrang", "بدرنگ", "Ugly", "Unattractive.", "Buhd-ruhng"),
            LessonPhrase("p24_3", "Maghrúr", "مغرور", "Proud / Arrogant", "Arrogant or proud.", "Muhgh-roor"),
            LessonPhrase("p24_4", "Lighir", "لِغِر", "Respectful / Polite", "Courteous person.", "Lee-gheer")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q24_1",
                question = "What is 'Zébá' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Beautiful", true),
                    QuizOption("o2", "Ugly", false),
                    QuizOption("o3", "Proud", false),
                    QuizOption("o4", "Respectful", false)
                ),
                explanation = "'Zébá' means beautiful."
            ),
            QuizQuestion(
                id = "q24_2",
                question = "Which Brahui adjective denotes 'Respectful' or polite?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Lighir", true),
                    QuizOption("o2", "Maghrúr", false),
                    QuizOption("o3", "Badrang", false),
                    QuizOption("o4", "Húlun", false)
                ),
                explanation = "'Lighir' means respectful."
            )
        )
    ),

    // Unit 25: Physical Sensations: Hunger & Thirst
    LessonUnit(
        id = "unit_25_sensations",
        unitNumber = 25,
        title = "Hunger, Thirst & Fatigue",
        titleArabic = "بنگنی، ملاسی و دم دننگ",
        subtitle = "Hungry, thirsty, and getting tired",
        iconName = "restaurant",
        summary = "Express fundamental bodily needs in Brahui.",
        phrases = listOf(
            LessonPhrase("p25_1", "Bínguni / Bin", "بنگنی / بِن", "Hungry", "Experiencing hunger.", "Been-goo-nee"),
            LessonPhrase("p25_2", "Malási", "ملاسی", "Thirsty", "Experiencing thirst.", "Muh-lah-see"),
            LessonPhrase("p25_3", "Dam danning", "دم دننگ", "To get tired", "To tire out or exhaust.", "Duhm duhn-neeng"),
            LessonPhrase("p25_4", "Jwán ba", "جوان بہ", "Be well", "Common blessing or farewell.", "Jwaan buh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q25_1",
                question = "What does 'Malási' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Thirsty", true),
                    QuizOption("o2", "Hungry", false),
                    QuizOption("o3", "Tired", false),
                    QuizOption("o4", "Angry", false)
                ),
                explanation = "'Malási' means thirsty."
            ),
            QuizQuestion(
                id = "q25_2",
                question = "How do you say 'Hungry' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Bínguni", true),
                    QuizOption("o2", "Malási", false),
                    QuizOption("o3", "Dam", false),
                    QuizOption("o4", "Zébá", false)
                ),
                explanation = "'Bínguni' means hungry."
            )
        )
    ),

    // Unit 26: Personal Pronouns
    LessonUnit(
        id = "unit_26_personal_pronouns",
        unitNumber = 26,
        title = "Personal Pronouns Paradigm",
        titleArabic = "ضمیرِ شخصی (ای، نن، نی، نم، ای، ایفک)",
        subtitle = "Singular and plural: 1st, 2nd, and 3rd person",
        iconName = "badge",
        summary = "The complete personal pronoun table from Section 4 of the grammar book.",
        phrases = listOf(
            LessonPhrase("p26_1", "I", "ای", "I (1st person singular)", "The speaker.", "Ee"),
            LessonPhrase("p26_2", "Nan", "نن", "We (1st person plural)", "We.", "Nuhn"),
            LessonPhrase("p26_3", "Ni", "نی", "Thou / You (2nd person singular)", "You (singular).", "Nee"),
            LessonPhrase("p26_4", "Num", "نم", "You (2nd person plural)", "You (plural).", "Noom"),
            LessonPhrase("p26_5", "E", "ای", "He / She / It (3rd person singular)", "He/she/it.", "Ay"),
            LessonPhrase("p26_6", "Efk", "ایفک", "They (3rd person plural)", "They.", "Ayfk")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q26_1",
                question = "What is the 1st person plural pronoun ('We') in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Nan", true),
                    QuizOption("o2", "I", false),
                    QuizOption("o3", "Num", false),
                    QuizOption("o4", "Efk", false)
                ),
                explanation = "'Nan' means 'We'."
            ),
            QuizQuestion(
                id = "q26_2",
                question = "What does 'Efk' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "They", true),
                    QuizOption("o2", "We", false),
                    QuizOption("o3", "You (plural)", false),
                    QuizOption("o4", "He", false)
                ),
                explanation = "'Efk' is the 3rd person plural pronoun 'They'."
            )
        )
    )
)
