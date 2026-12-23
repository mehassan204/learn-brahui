package com.example.data.repository

import com.example.data.model.LessonPhrase
import com.example.data.model.LessonUnit
import com.example.data.model.QuizOption
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType

val lessonsPart4: List<LessonUnit> = listOf(
    // Unit 40: Conditionals
    LessonUnit(
        id = "unit_40_conditionals",
        unitNumber = 40,
        title = "Conditional Sentences",
        titleArabic = "جملہ ہائے شرطیہ (اگر ای اودے)",
        subtitle = "Hypothetical clauses: 'Had I given him bread...'",
        iconName = "call_split",
        summary = "Section 5 demonstrates conditionals using 'Agar' with past subjunctive verb forms.",
        phrases = listOf(
            LessonPhrase("p40_1", "Agar", "اگر", "If / Provided that", "Conditional conjunction.", "Uh-guhr"),
            LessonPhrase("p40_2", "Iragh tisuta", "ارغ تسٹا", "Had I given bread", "Past conditional phrase.", "Ee-ruhgh tee-soo-tah"),
            LessonPhrase("p40_3", "Sér masaka", "سیر مسکہ", "He would have been satisfied", "'Sér' (satisfied/full) + 'masaka' (would have become).", "Sayr muh-suh-kuh"),
            LessonPhrase("p40_4", "Agar I odé iragh tisuta, or sér masaka", "اگر ای اودے ارغ تسٹا، او سیر مسکہ", "Had I given him bread, he would be satisfied", "Classic conditional sentence from Page 11.", "Uh-guhr ee oh-day ee-ruhgh tee-soo-tah, ohr sayr muh-suh-kuh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q40_1",
                question = "What does 'Sér' mean in 'Sér masaka'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Satisfied / Satiated with food", true),
                    QuizOption("o2", "Hungry", false),
                    QuizOption("o3", "Angry", false),
                    QuizOption("o4", "Tired", false)
                ),
                explanation = "'Sér' means full, sated, or satisfied with food."
            ),
            QuizQuestion(
                id = "q40_2",
                question = "Arrange the words to form: 'Agar I odé iragh tisuta':",
                type = QuizType.SENTENCE_SCRAMBLE,
                correctSentenceOrder = listOf("Agar", "I", "odé", "iragh", "tisuta"),
                scrambledWords = listOf("tisuta", "Agar", "iragh", "I", "odé"),
                options = emptyList(),
                explanation = "'Agar' + Subject ('I') + Object ('odé iragh') + Verb ('tisuta')."
            )
        )
    ),

    // Unit 41: Adverb Formation with -iat & -gha
    LessonUnit(
        id = "unit_41_adverbs_formation",
        unitNumber = 41,
        title = "Adverb Suffixes: -iat & -gha",
        titleArabic = "اسمائے ظرف نا لاحقہ آک (-ایت، -غہ)",
        subtitle = "Converting adjectives to adverbs: Sakhtiat, Jwáníat",
        iconName = "speed",
        summary = "Section 6 shows adverbs formed by adding '-iat' or '-gha' to adjectives.",
        phrases = listOf(
            LessonPhrase("p41_1", "Sakht -> Sakhtiat", "سخت -> سختیٹ", "Strong -> Strongly", "Adjective modified into an adverb.", "Suhkht-yuht"),
            LessonPhrase("p41_2", "Jwán -> Jwáníat", "جوان -> جوانیٹ", "Good -> Well", "Adverb of manner.", "Jwaan-yuht"),
            LessonPhrase("p41_3", "Jwáníat túlh", "جوانیٹ تولھ", "Sit well / Sit properly", "Command with adverb.", "Jwaan-yuht toolh"),
            LessonPhrase("p41_4", "Ganda -> Gandagha", "گندہ -> گندغہ", "Bad -> Badly", "Adverb formed with suffix '-gha'.", "Guhn-duh-ghuh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q41_1",
                question = "How is the adverb 'Well' formed from 'Jwán' (Good)?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Jwáníat", true),
                    QuizOption("o2", "Jwánko", false),
                    QuizOption("o3", "Jwánas", false),
                    QuizOption("o4", "Jwánán", false)
                ),
                explanation = "Adding '-iat' forms 'Jwáníat' (Well)."
            ),
            QuizQuestion(
                id = "q41_2",
                question = "What does the command 'Jwáníat túlh' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Sit well / Sit properly", true),
                    QuizOption("o2", "Eat well", false),
                    QuizOption("o3", "Go quickly", false),
                    QuizOption("o4", "Speak softly", false)
                ),
                explanation = "'Jwáníat' (well) + 'túlh' (sit!) = 'Sit well'."
            )
        )
    ),

    // Unit 42: Common Adverbs: Time, Manner & Doubt
    LessonUnit(
        id = "unit_42_common_adverbs",
        unitNumber = 42,
        title = "Time, Manner & Doubt Adverbs",
        titleArabic = "ظروف: زوت، نوا، انتئے و بیشک",
        subtitle = "Quickly, perhaps, why, certainly, and thus",
        iconName = "hourglass_empty",
        summary = "Everyday adverbs from Page 12: Zú, Nawá, Antaé, Béshak, Handún, Amar.",
        phrases = listOf(
            LessonPhrase("p42_1", "Zú / Zút", "زو / زوت", "Quickly / Soon", "Speed and haste.", "Zoo / Zoot"),
            LessonPhrase("p42_2", "Nawá", "نوا", "Perhaps / Maybe", "Uncertainty.", "Nuh-waa"),
            LessonPhrase("p42_3", "Antaé", "انتئے", "Why / For what reason", "Interrogative adverb.", "Uhn-tuh-ay"),
            LessonPhrase("p42_4", "Béshak", "بیشک", "Altogether / Certainly / Doubtless", "Affirmation.", "Bay-shuhk"),
            LessonPhrase("p42_5", "Handún", "ہندُن", "Thus / In this way", "Manner adverb.", "Huhn-doon"),
            LessonPhrase("p42_6", "Amar / Ama", "امر / اما", "How / In what manner", "Interrogative manner.", "Uh-muhr")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q42_1",
                question = "What is the Brahui adverb for 'Quickly'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Zút", true),
                    QuizOption("o2", "Nawá", false),
                    QuizOption("o3", "Handún", false),
                    QuizOption("o4", "Antaé", false)
                ),
                explanation = "'Zút' or 'Zú' means quickly."
            ),
            QuizQuestion(
                id = "q42_2",
                question = "How do you ask 'Why?' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Antaé", true),
                    QuizOption("o2", "Amar", false),
                    QuizOption("o3", "Béshak", false),
                    QuizOption("o4", "Nawá", false)
                ),
                explanation = "'Antaé' means 'Why?'."
            )
        )
    ),

    // Unit 43: Common Prepositions & Spatial Postpositions
    LessonUnit(
        id = "unit_43_prepositions",
        unitNumber = 43,
        title = "Prepositions & Spatial Markers",
        titleArabic = "حروفِ جار و نسبت (اوار، تو، اے، پیشن، کِہ)",
        subtitle = "With, to, on, out of, for, and near",
        iconName = "near_me",
        summary = "Section 7 details prepositions indicating location, proximity, and association.",
        phrases = listOf(
            LessonPhrase("p43_1", "Awár", "اوار", "With / Together with", "In company with.", "Uh-waar"),
            LessonPhrase("p43_2", "Tó", "تو", "With / In possession of", "Near or accompanying.", "Toh"),
            LessonPhrase("p43_3", "É", "ای", "To / Unto", "Directional marker.", "Ay"),
            LessonPhrase("p43_4", "Aé", "ائے", "On / Upon", "Surface marker.", "Ah-ay"),
            LessonPhrase("p43_5", "Péshan", "پیشن", "Out of / Outside", "Exterior position.", "Pay-shuhn"),
            LessonPhrase("p43_6", "Ki", "کِہ", "For", "Beneficiary marker.", "Kee"),
            LessonPhrase("p43_7", "Ti / Niam", "ٹی / نیام", "In / Inside / Among", "Interior position.", "Tee / Nee-yaam"),
            LessonPhrase("p43_8", "Khurk", "خُرک", "Near / Close by", "Proximity.", "Khoork")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q43_1",
                question = "What does 'Péshan' mean in Brahui prepositions?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Out of / Outside", true),
                    QuizOption("o2", "In / Inside", false),
                    QuizOption("o3", "Near", false),
                    QuizOption("o4", "With", false)
                ),
                explanation = "'Péshan' means out of or outside."
            ),
            QuizQuestion(
                id = "q43_2",
                question = "Which Brahui preposition signifies 'Near'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Khurk", true),
                    QuizOption("o2", "Péshan", false),
                    QuizOption("o3", "Ki", false),
                    QuizOption("o4", "É", false)
                ),
                explanation = "'Khurk' means near or close by."
            )
        )
    ),

    // Unit 44: Essential Foods & Feasts
    LessonUnit(
        id = "unit_44_essential_foods",
        unitNumber = 44,
        title = "Essential Foods & Delicacies",
        titleArabic = "ارغ، گوشت، پاڂ، پنیر و سجی",
        subtitle = "Bread, meat, Sajji, milk, cheese, butter, and honey",
        iconName = "fastfood",
        summary = "Part III essential vocabulary: staple foods, dairy, sweets, and traditional roasts.",
        phrases = listOf(
            LessonPhrase("p44_1", "Irágh", "ارغ", "Food / Bread", "Staple food.", "Ee-ruhgh"),
            LessonPhrase("p44_2", "Gosht", "گوشت", "Meat", "Meat.", "Gohsht"),
            LessonPhrase("p44_3", "Kabáb / Sajji Puláo", "کباب / سجی پلاؤ", "Roasted meat", "Balochistan's famous roasted meat delicacy.", "Suhj-jee poo-lao"),
            LessonPhrase("p44_4", "Pálh", "پاڂ", "Milk", "Fresh milk (Proto-Dravidian *pāl).", "Paalh"),
            LessonPhrase("p44_5", "Panér", "پنیر", "Cheese", "Cheese.", "Puh-nayr"),
            LessonPhrase("p44_6", "Khhassi", "کھسی", "Butter", "Cultured butter.", "Khuhs-see"),
            LessonPhrase("p44_7", "Hanén", "ہنین", "Sweet", "Sweet taste.", "Huh-nayn"),
            LessonPhrase("p44_8", "Nut", "نُٹ", "Flour (Atta)", "Wheat flour.", "Noot")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q44_1",
                question = "What is the Brahui word for 'Milk'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Pálh", true),
                    QuizOption("o2", "Irágh", false),
                    QuizOption("o3", "Panér", false),
                    QuizOption("o4", "Dir", false)
                ),
                explanation = "'Pálh' (پاڂ) means milk, carrying the unique Brahui ł sound."
            ),
            QuizQuestion(
                id = "q44_2",
                question = "What does 'Hanén' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Sweet", true),
                    QuizOption("o2", "Sour", false),
                    QuizOption("o3", "Salty", false),
                    QuizOption("o4", "Bitter", false)
                ),
                explanation = "'Hanén' means sweet."
            )
        )
    ),

    // Unit 45: Household Items & Dwelling
    LessonUnit(
        id = "unit_45_household_items",
        unitNumber = 45,
        title = "Household Items & Dwellings",
        titleArabic = "اُرا، دروازہ، قلف، کلید و کٹ",
        subtitle = "House, door, lock, key, bedstead, table, and lamp",
        iconName = "chair",
        summary = "Learn words for domestic furniture, doors, lamps, and locks from Page 14.",
        phrases = listOf(
            LessonPhrase("p45_1", "Uragh", "اُرا", "House / Home", "As in 'Urághán pésh tamm' (Come out of the house).", "Oo-ruhgh"),
            LessonPhrase("p45_2", "Darwáza", "دروازہ", "Door", "As in 'Darwázé mala' (Open the door).", "Duhr-waah-zuh"),
            LessonPhrase("p45_3", "Kulf", "قلف", "Lock", "As in 'Ní sandúkhé kulf karénus?' (Have you locked the box?).", "Koolf"),
            LessonPhrase("p45_4", "Kilít", "کلید", "Key", "Key.", "Kee-leet"),
            LessonPhrase("p45_5", "Kat", "کٹ", "Bedstead / Cot", "Traditional charpai.", "Kuht"),
            LessonPhrase("p45_6", "Mēj", "میز", "Table", "Table.", "Mayj"),
            LessonPhrase("p45_7", "Sandúkh", "صندوق", "Box / Chest", "Storage trunk.", "Suhn-dookh"),
            LessonPhrase("p45_8", "Chirágh", "چراغ", "Lamp", "As in 'Chirághé laggif' (Light the lamp).", "Chee-raagh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q45_1",
                question = "Translate: 'Open the door' in Brahui:",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Darwázé mala", true),
                    QuizOption("o2", "Darwázé taf", false),
                    QuizOption("o3", "Chirághé laggif", false),
                    QuizOption("o4", "Urághán pésh tamm", false)
                ),
                explanation = "'Darwázé mala' means 'Open the door'."
            ),
            QuizQuestion(
                id = "q45_2",
                question = "What does 'Kilít' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Key", true),
                    QuizOption("o2", "Lock", false),
                    QuizOption("o3", "Door", false),
                    QuizOption("o4", "Box", false)
                ),
                explanation = "'Kilít' means key."
            )
        )
    ),

    // Unit 46: Traditional Clothing & Attire
    LessonUnit(
        id = "unit_46_clothing_attire",
        unitNumber = 46,
        title = "Traditional Clothing & Attire",
        titleArabic = "پوشاک، کوس، شلوار و چوت",
        subtitle = "Poshák, shirt, trousers, sandals, shoes, and coats",
        iconName = "checkroom",
        summary = "Explore terms for Brahui garments, embroidery, and footwear.",
        phrases = listOf(
            LessonPhrase("p46_1", "Poshák", "پوشاک", "Clothes / Raiment", "As in 'Bukhcha' (bag for clothes).", "Poh-shaak"),
            LessonPhrase("p46_2", "Kús", "کوس", "Shirt / Tunic", "Traditional shirt.", "Koos"),
            LessonPhrase("p46_3", "Shalwár", "شلوار", "Trousers", "Traditional loose trousers.", "Shuhl-waar"),
            LessonPhrase("p46_4", "Chawat", "چوت", "Sandals", "As in 'Brahuik har wakht chawat...' (Brahuis always wear sandals).", "Chuh-wuht"),
            LessonPhrase("p46_5", "Kaosh", "کوش", "Shoes", "Leather shoes.", "Kah-ohsh"),
            LessonPhrase("p46_6", "Kót", "کوٹ", "Coat", "Outer coat.", "Koht"),
            LessonPhrase("p46_7", "Wáskat / Giddi", "واسکت", "Waistcoat", "Vest or waistcoat.", "Waas-kuht")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q46_1",
                question = "What footwear do Brahuis traditionally wear as noted in the text?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Chawat (Sandals)", true),
                    QuizOption("o2", "Kót", false),
                    QuizOption("o3", "Kús", false),
                    QuizOption("o4", "Bukhcha", false)
                ),
                explanation = "'Chawat' denotes traditional Brahui sandals."
            ),
            QuizQuestion(
                id = "q46_2",
                question = "What is 'Kús' in Brahui attire?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Shirt / Tunic", true),
                    QuizOption("o2", "Trousers", false),
                    QuizOption("o3", "Shoes", false),
                    QuizOption("o4", "Coat", false)
                ),
                explanation = "'Kús' means shirt."
            )
        )
    ),

    // Unit 47: Tools, Weapons & Elements
    LessonUnit(
        id = "unit_47_tools_weapons_elements",
        unitNumber = 47,
        title = "Tools, Weapons & Elements",
        titleArabic = "توفک، زہم، اِسپر، دیر و تہو",
        subtitle = "Gun, sword, bow, water, wind, fire, and earth",
        iconName = "shield",
        summary = "Weapons of defense and the four natural elements from Page 15.",
        phrases = listOf(
            LessonPhrase("p47_1", "Túfak", "توفک", "Gun / Matchlock", "Gun.", "Too-fuhk"),
            LessonPhrase("p47_2", "Zaghm", "زہم", "Sword", "As in 'Ná zaghm báz ushkun é' (Your sword is very short).", "Zuhghm"),
            LessonPhrase("p47_3", "Bil-o-sum", "بِل و سُم", "Bow and arrow", "Traditional archery set.", "Beel oh soom"),
            LessonPhrase("p47_4", "Ispar", "اِسپر", "Shield", "Shield for battle.", "Ees-puhr"),
            LessonPhrase("p47_5", "Dir", "دیر", "Water", "Water.", "Deer"),
            LessonPhrase("p47_6", "Taho", "تہو", "Wind", "Wind / breeze.", "Tuh-hoh"),
            LessonPhrase("p47_7", "Khakhar", "خاخر", "Fire", "Fire.", "Khah-khuhr"),
            LessonPhrase("p47_8", "Daghar", "دغار", "Earth / Soil", "Earth.", "Duh-ghuhr")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q47_1",
                question = "What does 'Zaghm' mean in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Sword", true),
                    QuizOption("o2", "Gun", false),
                    QuizOption("o3", "Shield", false),
                    QuizOption("o4", "Bow", false)
                ),
                explanation = "'Zaghm' means sword."
            ),
            QuizQuestion(
                id = "q47_2",
                question = "What are the Brahui words for 'Water' and 'Fire'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Dir and Khakhar", true),
                    QuizOption("o2", "Taho and Daghar", false),
                    QuizOption("o3", "Zaghm and Túfak", false),
                    QuizOption("o4", "Bil and Sum", false)
                ),
                explanation = "'Dir' = water; 'Khakhar' = fire."
            )
        )
    ),

    // Unit 48: Weather, Cosmos & Mountains
    LessonUnit(
        id = "unit_48_weather_cosmos",
        unitNumber = 48,
        title = "Weather, Sky & Mountains",
        titleArabic = "آسمان، توبے، دے، استار و پیر",
        subtitle = "Heaven, moon, sun, star, cloud, and rain",
        iconName = "wb_sunny",
        summary = "Atmospheric and celestial vocabulary from Page 16.",
        phrases = listOf(
            LessonPhrase("p48_1", "Asmán", "آسمان", "Heaven / Sky", "Sky.", "Aas-maan"),
            LessonPhrase("p48_2", "Toobey", "توبے", "Moon", "Moon.", "Too-bay"),
            LessonPhrase("p48_3", "Deh", "دے", "Sun / Day", "Sun or daylight.", "Day"),
            LessonPhrase("p48_4", "Istár", "استار", "Star", "Star.", "Ees-taar"),
            LessonPhrase("p48_5", "Jhammar", "جھمّر", "Cloud", "Heavy clouds.", "Jhuhm-muhr"),
            LessonPhrase("p48_6", "Pir", "پیر", "Rain", "As in 'Pir barék' (It will rain).", "Peer"),
            LessonPhrase("p48_7", "Yakh", "یخ", "Cold / Frost / Ice", "Freezing chill.", "Yuhkh"),
            LessonPhrase("p48_8", "Darakht", "درخت", "Tree", "As in 'Dá jwáno darakht asé' (This is a fine tree).", "Duh-ruhxkht")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q48_1",
                question = "What is 'Toobey' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Moon", true),
                    QuizOption("o2", "Sun", false),
                    QuizOption("o3", "Star", false),
                    QuizOption("o4", "Rain", false)
                ),
                explanation = "'Toobey' means moon."
            ),
            QuizQuestion(
                id = "q48_2",
                question = "Translate: 'Pir barék':",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "It will rain", true),
                    QuizOption("o2", "The sun is shining", false),
                    QuizOption("o3", "It is cold", false),
                    QuizOption("o4", "The tree is falling", false)
                ),
                explanation = "'Pir' (rain) + 'barék' (comes/will come) = 'It will rain'."
            )
        )
    ),

    // Unit 49: Colloquial Questions & Identity
    LessonUnit(
        id = "unit_49_colloquial_questions",
        unitNumber = 49,
        title = "Colloquial Identity & Inquiries",
        titleArabic = "ای براہوئیسے اُٹ، نی دیر اُس؟",
        subtitle = "Who are you? What are you doing? I am a Brahui",
        iconName = "question_answer",
        summary = "Part IV practical conversational sentences from Pages 16-17.",
        phrases = listOf(
            LessonPhrase("p49_1", "Idér ut?", "ای دیر اُٹ؟", "Who are we?", "Colloquial query.", "Ee dayr oot?"),
            LessonPhrase("p49_2", "Ni dēr us?", "نی دیر اُس؟", "Who are you?", "Personal inquiry.", "Nee dayr oos?"),
            LessonPhrase("p49_3", "E dér é?", "ای دیر ہے؟", "Who is he?", "Inquiry.", "Ay dayr ay?"),
            LessonPhrase("p49_4", "Efk dér o?", "ایفک دیر او؟", "Who are they?", "Plural inquiry.", "Ayfk dayr oh?"),
            LessonPhrase("p49_5", "Ni ant kanning us?", "نی انت کننگ اُس؟", "What are you doing?", "Current action inquiry.", "Nee uhnt kahn-neeng oos?"),
            LessonPhrase("p49_6", "I Bráhuiasé ut", "ای براہوئیسے اُٹ", "I am a Brahui", "Statement of ethnic identity.", "Ee Brah-hoo-ee-uh-say oot")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q49_1",
                question = "How do you ask 'Who are you?' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Ni dēr us?", true),
                    QuizOption("o2", "Idér ut?", false),
                    QuizOption("o3", "E dér é?", false),
                    QuizOption("o4", "Ni ant kanning us?", false)
                ),
                explanation = "'Ni dēr us?' translates to 'Who are you?'."
            ),
            QuizQuestion(
                id = "q49_2",
                question = "Translate 'I Bráhuiasé ut':",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "I am a Brahui", true),
                    QuizOption("o2", "You are a Brahui", false),
                    QuizOption("o3", "Who is a Brahui?", false),
                    QuizOption("o4", "He is a Brahui", false)
                ),
                explanation = "'I Bráhuiasé ut' means 'I am a Brahui'."
            )
        )
    ),

    // Unit 50: Pastoral Dialogues & The Mare
    LessonUnit(
        id = "unit_50_pastoral_dialogues",
        unitNumber = 50,
        title = "Pastoral Dialogues: Herds & Horses",
        titleArabic = "دا کُر دِنا ہے؟، داسا مادیانے سودا کیسہ؟",
        subtitle = "Negotiating herds, borrowing mares, and grazing goats",
        iconName = "storefront",
        summary = "Pastoral trading sentences and veterinary dialogues from Page 17.",
        phrases = listOf(
            LessonPhrase("p50_1", "Kané mádián-as halkonut?", "کنے مادیانس ہلکُنُٹ؟", "Have I got a mare?", "Past perfect inquiry.", "Kuh-nay mah-dee-aan-uhs uhl-koh-noot?"),
            LessonPhrase("p50_2", "Madián pír é yá warná é?", "مادیان پیر ہے یا ورنا ہے؟", "Is the mare old or young?", "'Pír' = old, 'warná' = young.", "Mah-dee-aan peer ay yah wuhr-nah ay?"),
            LessonPhrase("p50_3", "Rupai aráka hésus?", "روپئی اراکا ہیسس؟", "Where did you get the money from?", "Financial inquiry.", "Roo-puh-ee uh-rah-kah hay-soos?"),
            LessonPhrase("p50_4", "Dásá mádiáné saudá késa?", "داسا مادیانے سودا کیسہ؟", "Will you sell the mare now?", "Bargaining dialogue.", "Dah-sah mah-dee-aa-nay sah-oo-dah kay-sah?"),
            LessonPhrase("p50_5", "Nah, I saudá kapparah ta", "نہ، ای سودا کپّرہ تا", "No, I won't sell it", "Firm refusal.", "Nuh, ee sah-oo-dah kuhp-puh-ruh tuh"),
            LessonPhrase("p50_6", "I téna buzgalé chárét ut", "ای تینا بزگلے چاریٹ اُٹ", "I am grazing my herd of goats", "Pastoral daily duty.", "Ee tay-nah booz-guh-lay chaa-rayt oot")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q50_1",
                question = "What does 'Madián pír é yá warná é?' ask?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Is the mare old or young?", true),
                    QuizOption("o2", "Will you sell the mare?", false),
                    QuizOption("o3", "Where is the mare?", false),
                    QuizOption("o4", "Is the mare lame?", false)
                ),
                explanation = "'Pír' means old, 'warná' means young."
            ),
            QuizQuestion(
                id = "q50_2",
                question = "Translate 'I téna buzgalé chárét ut':",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "I am grazing my herd of goats", true),
                    QuizOption("o2", "I sold my goats", false),
                    QuizOption("o3", "Where is my flock?", false),
                    QuizOption("o4", "I have no goats", false)
                ),
                explanation = "'Buzgalé' is herd of goats; 'chárét ut' = I am grazing."
            )
        )
    ),

    // Unit 51: Commands & Requests
    LessonUnit(
        id = "unit_51_commands_requests",
        unitNumber = 51,
        title = "Commands & Requests",
        titleArabic = "زوت ہتا! ہولے ہولے ہِن! پیرا تولھ!",
        subtitle = "Bring quickly, go slowly, crouch, and rest",
        iconName = "record_voice_over",
        summary = "Authentic imperative commands from Page 18.",
        phrases = listOf(
            LessonPhrase("p51_1", "Zút hata", "زوت ہتا", "Bring it quickly", "Command: bring quickly.", "Zoot huh-tah"),
            LessonPhrase("p51_2", "Hole hole hin", "ہولے ہولے ہِن", "Go slowly", "Command: walk gently/slowly.", "Hoh-lay hoh-lay heen"),
            LessonPhrase("p51_3", "Péra túlh", "پیرا تولھ", "Crouch down", "Command: squat or crouch.", "Pay-rah toolh"),
            LessonPhrase("p51_4", "Monáé barak", "مونائے برک", "Come forward", "Directional command.", "Moh-naah-ay buh-ruhk"),
            LessonPhrase("p51_5", "Zami aě túlh", "زمین ائے تولھ", "Sit on the ground", "Command to sit on earth.", "Zuh-mee ah-ay toolh"),
            LessonPhrase("p51_6", "Yát tifah", "یات تفہ", "Don't forget", "Reminder.", "Yaat tee-fuh"),
            LessonPhrase("p51_7", "Maché dír hata", "مچے دیر ہتا", "Bring a little water", "Hospitality request.", "Muh-chay deer huh-tah"),
            LessonPhrase("p51_8", "Arám kah", "آرام کہ", "Rest", "Command to take rest.", "Aa-raam kuh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q51_1",
                question = "How do you command someone to 'Bring it quickly' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Zút hata", true),
                    QuizOption("o2", "Hole hole hin", false),
                    QuizOption("o3", "Péra túlh", false),
                    QuizOption("o4", "Arám kah", false)
                ),
                explanation = "'Zút hata' means 'Bring it quickly'."
            ),
            QuizQuestion(
                id = "q51_2",
                question = "What does 'Maché dír hata' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Bring a little water", true),
                    QuizOption("o2", "Drink the milk", false),
                    QuizOption("o3", "Go to the house", false),
                    QuizOption("o4", "Close the door", false)
                ),
                explanation = "'Maché' (a little) + 'dír' (water) + 'hata' (bring) = 'Bring a little water'."
            )
        )
    ),

    // Unit 52: Everyday Remarks & Expressions
    LessonUnit(
        id = "unit_52_everyday_remarks",
        unitNumber = 52,
        title = "Everyday Remarks & Idioms",
        titleArabic = "داسا کنے فرصت ہے، کنا کاتم خلھ کننگاٹی ہے",
        subtitle = "Leisure, departures, drinking water, and common ailments",
        iconName = "chat_bubble",
        summary = "Final set of colloquial everyday idioms and remarks from Page 19.",
        phrases = listOf(
            LessonPhrase("p52_1", "Dásá kané fursat é", "داسا کنے فرصت ہے", "I am now at leisure", "Having free time.", "Dah-sah kuh-nay foor-suht ay"),
            LessonPhrase("p52_2", "I dásá péshan hiningați ut", "ای داسا پیشن ہننگاٹی اُٹ", "I am now going out", "Going outside.", "Ee dah-sah pay-shuhn hee-neen-guh-tee oot"),
            LessonPhrase("p52_3", "I dír tivá", "ای دیر تِوا", "I shall drink water", "Quenching thirst.", "Ee deer tee-waa"),
            LessonPhrase("p52_4", "Efk hartomák ílumo", "ایفک ہرتوماک ایلم او", "These two are brothers", "Pointing to two brothers.", "Ayfk huhr-toh-maak ay-loom oh"),
            LessonPhrase("p52_5", "Kané huré marék", "کنے ہورے ماریک", "I will be delayed", "Being late.", "Kuh-nay hoo-ray muh-rayk"),
            LessonPhrase("p52_6", "Kaná kātum khalh kanningați ē", "کنا کاتم خلھ کننگاٹی ہے", "I have a headache", "Literally 'My head is striking/hurting'.", "Kuh-nah kaa-toom khuhl kahn-neen-guh-tee ay"),
            LessonPhrase("p52_7", "Kaná kattár téz afak", "کنا کتار تیز افک", "My knife is not sharp", "Blunt blade.", "Kuh-nah kuht-taar tayz uh-fuhk")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q52_1",
                question = "How do you express 'I have a headache' in colloquial Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Kaná kātum khalh kanningați ē", true),
                    QuizOption("o2", "I dásá péshan hiningați ut", false),
                    QuizOption("o3", "Dásá kané fursat é", false),
                    QuizOption("o4", "Kaná kattár téz afak", false)
                ),
                explanation = "'Kaná kātum khalh kanningați ē' literally means 'My head is striking/aching'."
            ),
            QuizQuestion(
                id = "q52_2",
                question = "What does 'Efk hartomák ílumo' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "These two are brothers", true),
                    QuizOption("o2", "They are friends", false),
                    QuizOption("o3", "We are going together", false),
                    QuizOption("o4", "Who are those men?", false)
                ),
                explanation = "'Efk hartomák ílumo' means 'These two are brothers'."
            )
        )
    )
)
