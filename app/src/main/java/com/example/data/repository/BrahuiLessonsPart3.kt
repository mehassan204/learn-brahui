package com.example.data.repository

import com.example.data.model.LessonPhrase
import com.example.data.model.LessonUnit
import com.example.data.model.QuizOption
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType

val lessonsPart3: List<LessonUnit> = listOf(
    // Unit 27: Demonstrative Pronouns & Belonging
    LessonUnit(
        id = "unit_27_demonstratives",
        unitNumber = 27,
        title = "Demonstratives & Belonging",
        titleArabic = "اسمائے اشارہ و ملکیت",
        subtitle = "Asking 'whose is this?' and asserting ownership",
        iconName = "travel_explore",
        summary = "Use demonstrative pronouns like 'Dá' (this) and possessive questions like 'Dinna é?' (Whose is it?).",
        phrases = listOf(
            LessonPhrase("p27_1", "Dá", "دا", "This", "Demonstrative pronoun near.", "Dah"),
            LessonPhrase("p27_2", "Dá kur dinna é?", "دا کُر دِنا ہے؟", "Whose is this flock?", "'Kur' = flock of sheep, 'dinna' = whose, 'é' = is.", "Dah koor deen-nah ay?"),
            LessonPhrase("p27_3", "Kana é", "کنا ہے", "It is mine", "First-person possessive assertion.", "Kuh-nah ay"),
            LessonPhrase("p27_4", "Ná é", "نا ہے", "It is thine / yours", "Second-person possessive assertion.", "Nah ay")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q27_1",
                question = "How do you ask 'Whose is this flock?' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Dá kur dinna é?", true),
                    QuizOption("o2", "Kana kur é", false),
                    QuizOption("o3", "Dá huch dinna é?", false),
                    QuizOption("o4", "Ni dēr us?", false)
                ),
                explanation = "'Dá kur dinna é?' means 'Whose is this flock?'."
            ),
            QuizQuestion(
                id = "q27_2",
                question = "Translate 'Kana é' into English:",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "It is mine", true),
                    QuizOption("o2", "It is yours", false),
                    QuizOption("o3", "Who is it?", false),
                    QuizOption("o4", "This is a sheep", false)
                ),
                explanation = "'Kana é' means 'It is mine'."
            )
        )
    ),

    // Unit 28: Indefinite Pronouns: Quantity
    LessonUnit(
        id = "unit_28_indefinite_quantity",
        unitNumber = 28,
        title = "Indefinite Pronouns: Quantity",
        titleArabic = "ضمیرِ مبہم: کثرت و قلّت",
        subtitle = "Many, few, a little, more, and some",
        iconName = "pie_chart",
        summary = "Indefinite pronouns from Section 4 specifying indefinite amounts.",
        phrases = listOf(
            LessonPhrase("p28_1", "Báz", "باز", "Many / Much", "Large amount.", "Baaz"),
            LessonPhrase("p28_2", "Maché / Machit", "مچے / مچٹ", "A little / Everyone", "Small quantity or individuals.", "Muh-chay / Muh-cheet"),
            LessonPhrase("p28_3", "Machit kasas", "مچٹ کسس", "Few", "A small number of persons.", "Muh-cheet kuh-suhs"),
            LessonPhrase("p28_4", "Géshtar", "گیشتر", "More", "Greater quantity.", "Gaysh-tuhr"),
            LessonPhrase("p28_5", "Asit", "اسِٹ", "Some / One", "Indefinite singular.", "Ah-seet")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q28_1",
                question = "What does 'Báz' mean in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Many / Much", true),
                    QuizOption("o2", "Few", false),
                    QuizOption("o3", "Nothing", false),
                    QuizOption("o4", "All", false)
                ),
                explanation = "'Báz' means many or much."
            ),
            QuizQuestion(
                id = "q28_2",
                question = "How do you say 'More' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Géshtar", true),
                    QuizOption("o2", "Maché", false),
                    QuizOption("o3", "Hich", false),
                    QuizOption("o4", "Asit", false)
                ),
                explanation = "'Géshtar' means more."
            )
        )
    ),

    // Unit 29: Indefinite Pronouns: People & Things
    LessonUnit(
        id = "unit_29_indefinite_people_things",
        unitNumber = 29,
        title = "Indefinites: People & Things",
        titleArabic = "ضمیرِ مبہم: ہچ، کُل و پین",
        subtitle = "Nobody, everything, nothing, and other",
        iconName = "all_inclusive",
        summary = "Negatives and universals: nobody, everything, nothing, and other.",
        phrases = listOf(
            LessonPhrase("p29_1", "Pén hich kas", "پین ہچ کس", "Nobody / No other person", "No one at all.", "Payn heech kuhs"),
            LessonPhrase("p29_2", "Kull girás", "کُل گِراس", "Everything", "All things.", "Kool gee-raas"),
            LessonPhrase("p29_3", "Hich", "ہچ", "Nothing", "Nothing.", "Heech"),
            LessonPhrase("p29_4", "Pén", "پین", "Other / Any / Else", "Another or other.", "Payn")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q29_1",
                question = "What does 'Pén hich kas' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Nobody", true),
                    QuizOption("o2", "Everybody", false),
                    QuizOption("o3", "Everything", false),
                    QuizOption("o4", "Someone", false)
                ),
                explanation = "'Pén hich kas' means nobody."
            ),
            QuizQuestion(
                id = "q29_2",
                question = "How do you say 'Everything' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Kull girás", true),
                    QuizOption("o2", "Hich", false),
                    QuizOption("o3", "Maché", false),
                    QuizOption("o4", "Báz", false)
                ),
                explanation = "'Kull girás' means everything."
            )
        )
    ),

    // Unit 30: Reciprocal & Collective Pronouns
    LessonUnit(
        id = "unit_30_reciprocal_pronouns",
        unitNumber = 30,
        title = "Reciprocal & Collective Pronouns",
        titleArabic = "تین پہ تین، ایلو و کُل اسیکہ",
        subtitle = "To one another, another, all, and altogether",
        iconName = "hub",
        summary = "Express mutual interaction ('to one another') and togetherness.",
        phrases = listOf(
            LessonPhrase("p30_1", "Tén patén", "تین پہ تین", "To one another / Mutually", "Reciprocal pronoun.", "Tayn puh-tayn"),
            LessonPhrase("p30_2", "Élo", "ایلو", "Other / The other", "The other one.", "Ay-loh"),
            LessonPhrase("p30_3", "Pén kasas", "پین کسس", "Someone else", "Another person.", "Payn kuh-suhs"),
            LessonPhrase("p30_4", "Pén girás", "پین گِراس", "Something else", "Another thing.", "Payn gee-raas"),
            LessonPhrase("p30_5", "Kull / Durust", "کُل / دُرست", "All / Whole", "The totality.", "Kool / Doo-roost"),
            LessonPhrase("p30_6", "Kull asé handa", "کُل اسِے ہندا", "Altogether / In one place", "Combined together.", "Kool uh-say huhn-dah")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q30_1",
                question = "What does 'Tén patén' mean in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "To one another / Mutually", true),
                    QuizOption("o2", "Nobody", false),
                    QuizOption("o3", "Everything", false),
                    QuizOption("o4", "Alone", false)
                ),
                explanation = "'Tén patén' means mutually or to one another."
            ),
            QuizQuestion(
                id = "q30_2",
                question = "Translate 'Élo':",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Other / Another", true),
                    QuizOption("o2", "This", false),
                    QuizOption("o3", "We", false),
                    QuizOption("o4", "Nobody", false)
                ),
                explanation = "'Élo' means other or another."
            )
        )
    ),

    // Unit 31: Verbs in -ing: Movement & Arrival
    LessonUnit(
        id = "unit_31_verbs_movement",
        unitNumber = 31,
        title = "Verbs in -ing: Movement",
        titleArabic = "افعال نا مصادر (-اِنگ): بننگ، خلنگ و رسینگنگ",
        subtitle = "All infinitives in Brahui end in -ing",
        iconName = "transfer_within_a_station",
        summary = "Section 5 notes that all infinitives in Brahui terminate in '-ing'.",
        phrases = listOf(
            LessonPhrase("p31_1", "Banning", "بننگ", "To come", "Infinitive: to come.", "Buhn-neeng"),
            LessonPhrase("p31_2", "Khalling", "خلنگ", "To strike / hit", "Infinitive: to strike.", "Khuhl-leeng"),
            LessonPhrase("p31_3", "Lagging", "لگنگ", "To ascend / strike / touch", "Infinitive: to climb or touch.", "Luhg-geeng"),
            LessonPhrase("p31_4", "Raseinging", "رسینگنگ", "To arrive / reach", "Infinitive: to arrive.", "Ruh-sayn-geeng"),
            LessonPhrase("p31_5", "Bash manning", "بش مننگ", "To awake / arise", "Infinitive: to wake up.", "Buhsh muhn-neeng")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q31_1",
                question = "What suffix do all Brahui infinitives end in?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "-ing", true),
                    QuizOption("o2", "-ko", false),
                    QuizOption("o3", "-as", false),
                    QuizOption("o4", "-iat", false)
                ),
                explanation = "All Brahui infinitives end in '-ing' (e.g. Banning, Khalling)."
            ),
            QuizQuestion(
                id = "q31_2",
                question = "What does 'Raseinging' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "To arrive", true),
                    QuizOption("o2", "To strike", false),
                    QuizOption("o3", "To sleep", false),
                    QuizOption("o4", "To fall", false)
                ),
                explanation = "'Raseinging' means to arrive or reach."
            )
        )
    ),

    // Unit 32: Verbs in -ing: Essential Actions
    LessonUnit(
        id = "unit_32_verbs_essential",
        unitNumber = 32,
        title = "Verbs: Asking, Seizing & Letting",
        titleArabic = "ہریفنگ، ہلنگ، اِلّنگ و نرفنگ",
        subtitle = "To ask, to apprehend, to allow, and to absorb",
        iconName = "touch_app",
        summary = "Core infinitives: asking questions, seizing/taking, leaving, and absorbing.",
        phrases = listOf(
            LessonPhrase("p32_1", "Harréfing", "ہریفنگ", "To ask or enquire", "To ask a question.", "Huh-ray-feeng"),
            LessonPhrase("p32_2", "Halling", "ہلنگ", "To apprehend / take / hold", "To grab, take, or buy.", "Huhl-leeng"),
            LessonPhrase("p32_3", "Illing", "اِلّنگ", "To allow / let / abandon", "To leave or let be.", "Eel-leeng"),
            LessonPhrase("p32_4", "Narréfing", "نرفنگ", "To abduct / cause to run", "To cause to flee.", "Nuh-ray-feeng"),
            LessonPhrase("p32_5", "Poshing", "پوشنگ", "To absorb / soak", "To absorb.", "Poh-sheeng")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q32_1",
                question = "What is the Brahui verb 'To ask or enquire'?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Harréfing", true),
                    QuizOption("o2", "Halling", false),
                    QuizOption("o3", "Banning", false),
                    QuizOption("o4", "Illing", false)
                ),
                explanation = "'Harréfing' means to ask or inquire."
            ),
            QuizQuestion(
                id = "q32_2",
                question = "What does 'Halling' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "To take / apprehend", true),
                    QuizOption("o2", "To strike", false),
                    QuizOption("o3", "To sleep", false),
                    QuizOption("o4", "To cook", false)
                ),
                explanation = "'Halling' means to take, catch, hold, or apprehend."
            )
        )
    ),

    // Unit 33: Household & Personal Verbs
    LessonUnit(
        id = "unit_33_verbs_household",
        unitNumber = 33,
        title = "Household & Daily Verbs",
        titleArabic = "ترنگ، دننگ، بسنگ، صاف کننگ",
        subtitle = "To cut, to carry, to cook, to chew, and to clean",
        iconName = "cleaning_services",
        summary = "Action verbs from Page 7 of the grammar guide used around the homestead.",
        phrases = listOf(
            LessonPhrase("p33_1", "Taring", "ترنگ", "To cut or kill", "To cut with a blade.", "Tuh-reeng"),
            LessonPhrase("p33_2", "Danning", "دننگ", "To carry away", "To take away.", "Duhn-neeng"),
            LessonPhrase("p33_3", "Bising", "بسنگ", "To cook / bake", "To bake bread or cook meat.", "Bee-seeng"),
            LessonPhrase("p33_4", "Chúshing", "چوشنگ", "To chew / suck", "To chew.", "Choo-sheeng"),
            LessonPhrase("p33_5", "Jakking", "جکنگ", "To cough", "To cough.", "Juhk-keeng"),
            LessonPhrase("p33_6", "Sáf kanning", "صاف کننگ", "To clean", "To clean up.", "Saaf kahn-neeng"),
            LessonPhrase("p33_7", "Yát illing", "یات اِلّنگ", "To forget", "Literally 'to leave memory'.", "Yaat eel-leeng")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q33_1",
                question = "What does 'Bising' mean in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "To cook / bake", true),
                    QuizOption("o2", "To cut", false),
                    QuizOption("o3", "To cough", false),
                    QuizOption("o4", "To clean", false)
                ),
                explanation = "'Bising' is to cook or bake."
            ),
            QuizQuestion(
                id = "q33_2",
                question = "How do you express 'To forget' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Yát illing", true),
                    QuizOption("o2", "Danning", false),
                    QuizOption("o3", "Taring", false),
                    QuizOption("o4", "Jakking", false)
                ),
                explanation = "'Yát illing' means to forget."
            )
        )
    ),

    // Unit 34: Social & Community Verbs
    LessonUnit(
        id = "unit_34_verbs_social",
        unitNumber = 34,
        title = "Social & Community Verbs",
        titleArabic = "توار کننگ، ڈکنگ، حساب کننگ",
        subtitle = "To call, to conceal, to complain, and to cross",
        iconName = "forum",
        summary = "Verbs for interpersonal interactions, counting, and crossing rivers.",
        phrases = listOf(
            LessonPhrase("p34_1", "Tawár kanning", "توار کننگ", "To call / shout out", "To shout or hail someone.", "Tuh-waar kahn-neeng"),
            LessonPhrase("p34_2", "Dakking", "ڈکنگ", "To conceal / hide", "To hide something.", "Duhk-keeng"),
            LessonPhrase("p34_3", "Hisáb kanning", "حساب کننگ", "To count / calculate", "To tally or count.", "Hee-saab kahn-neeng"),
            LessonPhrase("p34_4", "Faryad kanning", "فریاد کننگ", "To complain", "To voice a grievance.", "Fuhr-yaad kahn-neeng"),
            LessonPhrase("p34_5", "Gidrénging", "گدرینگنگ", "To cross (a river) / pass by", "To ford a river or pass.", "Geed-rayn-geeng")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q34_1",
                question = "What does 'Tawár kanning' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "To call / shout", true),
                    QuizOption("o2", "To hide", false),
                    QuizOption("o3", "To count", false),
                    QuizOption("o4", "To cross", false)
                ),
                explanation = "'Tawár' = voice/sound; 'Tawár kanning' = to call out."
            ),
            QuizQuestion(
                id = "q34_2",
                question = "How do you say 'To conceal' or 'hide' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Dakking", true),
                    QuizOption("o2", "Gidrénging", false),
                    QuizOption("o3", "Taring", false),
                    QuizOption("o4", "Bising", false)
                ),
                explanation = "'Dakking' means to conceal or hide."
            )
        )
    ),

    // Unit 35: Physical States & Animal Sounds Verbs
    LessonUnit(
        id = "unit_35_verbs_states_animals",
        unitNumber = 35,
        title = "Movement & Animal Sounds",
        titleArabic = "تمنگ، ہننگ، دوڈفنگ و ہنرکنگ",
        subtitle = "To fall, to gallop, to neigh, and to howl",
        iconName = "volume_up",
        summary = "Action verbs for falling, freezing, galloping, and traditional animal onomatopoeia.",
        phrases = listOf(
            LessonPhrase("p35_1", "Tamming", "تمنگ", "To fall", "To tumble or fall down.", "Tuhm-meeng"),
            LessonPhrase("p35_2", "Tafing", "تفنگ", "To freeze", "To freeze solid.", "Tuh-feeng"),
            LessonPhrase("p35_3", "Hining", "ہننگ", "To go / depart", "To go off.", "Hee-neeng"),
            LessonPhrase("p35_4", "Dódefing", "دوڈفنگ", "To gallop (a horse)", "To make a horse gallop.", "Doh-duh-feeng"),
            LessonPhrase("p35_5", "Hinrking / Shinrshiring", "ہنرکنگ", "To neigh (horse)", "Sound of a horse.", "Heenr-keeng"),
            LessonPhrase("p35_6", "Gúring", "گورنگ", "To grunt (camel)", "Sound of a camel.", "Goo-reeng")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q35_1",
                question = "What does 'Tamming' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "To fall", true),
                    QuizOption("o2", "To run", false),
                    QuizOption("o3", "To sleep", false),
                    QuizOption("o4", "To hear", false)
                ),
                explanation = "'Tamming' means to fall."
            ),
            QuizQuestion(
                id = "q35_2",
                question = "What is the Brahui verb for horse galloping?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Dódefing", true),
                    QuizOption("o2", "Tafing", false),
                    QuizOption("o3", "Hining", false),
                    QuizOption("o4", "Banning", false)
                ),
                explanation = "'Dódefing' means to gallop."
            )
        )
    ),

    // Unit 36: Verb Conjugation: Present Indefinite of "Tining" (To Give)
    LessonUnit(
        id = "unit_36_conjugation_present",
        unitNumber = 36,
        title = "Present Tense: 'Tining' (To Give)",
        titleArabic = "گردان: فعلِ حال 'تننگ' (ای تسٹ، نی تسس)",
        subtitle = "Affirmative present indefinite endings",
        iconName = "volunteer_activism",
        summary = "Section 5 provides the classic paradigm of 'Tining' (To Give) across all persons.",
        phrases = listOf(
            LessonPhrase("p36_1", "I tisut", "ای تسٹ", "I am giving / I give", "1st person singular.", "Ee tee-soot"),
            LessonPhrase("p36_2", "Ni tisus", "نی تسس", "Thou art giving / You give", "2nd person singular.", "Nee tee-soos"),
            LessonPhrase("p36_3", "E tis", "ای تِس", "He is giving / He gives", "3rd person singular.", "Ay tees"),
            LessonPhrase("p36_4", "Nan tisun", "نن تسُن", "We are giving / We give", "1st person plural.", "Nuhn tee-soon"),
            LessonPhrase("p36_5", "Num tisuré", "نم تسورے", "You are giving (plural)", "2nd person plural.", "Noom tee-soo-ray"),
            LessonPhrase("p36_6", "Efk tisur / tiso", "ایفک تسُر", "They are giving / They give", "3rd person plural.", "Ayfk tee-soor")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q36_1",
                question = "How do you conjugate 'I am giving' (from Tining)?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "I tisut", true),
                    QuizOption("o2", "Ni tisus", false),
                    QuizOption("o3", "E tis", false),
                    QuizOption("o4", "Nan tisun", false)
                ),
                explanation = "'I tisut' is 1st person singular: 'I am giving'."
            ),
            QuizQuestion(
                id = "q36_2",
                question = "What does 'Nan tisun' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "We are giving", true),
                    QuizOption("o2", "They are giving", false),
                    QuizOption("o3", "You are giving", false),
                    QuizOption("o4", "He is giving", false)
                ),
                explanation = "'Nan tisun' is 1st person plural: 'We are giving'."
            )
        )
    ),

    // Unit 37: Negative Present Indefinite of "Tining"
    LessonUnit(
        id = "unit_37_conjugation_negative",
        unitNumber = 37,
        title = "Negative Present: 'I am not giving'",
        titleArabic = "فعلِ حال منفی (ای تتاوٹ، نی تتاویس)",
        subtitle = "Brahui negative verb endings with infixed -ta-",
        iconName = "block",
        summary = "Brahui forms negatives directly inside the verb inflection with distinct negative suffixes.",
        phrases = listOf(
            LessonPhrase("p37_1", "I titawat", "ای تتاوٹ", "I am not giving", "1st singular negative.", "Ee tee-tuh-wuht"),
            LessonPhrase("p37_2", "Ni titawés", "نی تتاویس", "Thou art not giving", "2nd singular negative.", "Nee tee-tuh-ways"),
            LessonPhrase("p37_3", "E tita", "ای تتا", "He is not giving", "3rd singular negative.", "Ay tee-tah"),
            LessonPhrase("p37_4", "Nan titawan", "نن تتاون", "We are not giving", "1st plural negative.", "Nuhn tee-tuh-wuhn"),
            LessonPhrase("p37_5", "Num titawéré", "نم تتاویرے", "You are not giving", "2nd plural negative.", "Noom tee-tuh-way-ray"),
            LessonPhrase("p37_6", "Efk titawas", "ایفک تتاوس", "They are not giving", "3rd plural negative.", "Ayfk tee-tuh-wuhs")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q37_1",
                question = "How do you say 'I am not giving' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "I titawat", true),
                    QuizOption("o2", "I tisut", false),
                    QuizOption("o3", "E tita", false),
                    QuizOption("o4", "Ni titawés", false)
                ),
                explanation = "'I titawat' is 'I am not giving'."
            ),
            QuizQuestion(
                id = "q37_2",
                question = "Translate 'Nan titawan':",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "We are not giving", true),
                    QuizOption("o2", "They are not giving", false),
                    QuizOption("o3", "You do not give", false),
                    QuizOption("o4", "He does not give", false)
                ),
                explanation = "'Nan titawan' is 1st person plural negative: 'We are not giving'."
            )
        )
    ),

    // Unit 38: Perfect & Pluperfect Tenses
    LessonUnit(
        id = "unit_38_perfect_pluperfect",
        unitNumber = 38,
        title = "Perfect & Pluperfect: 'I have given'",
        titleArabic = "ماضی قریب و ماضی بعید (ای تسنٹ، ای تسسٹ)",
        subtitle = "Completed actions: 'I have given' and 'I had given'",
        iconName = "history_edu",
        summary = "Conjugating perfect ('tisunut') and pluperfect ('tisasut') from Page 10.",
        phrases = listOf(
            LessonPhrase("p38_1", "I tisunut", "ای تسنٹ", "I have given", "Perfect tense, 1st person singular.", "Ee tee-soo-noot"),
            LessonPhrase("p38_2", "Ni tisunus", "نی تسنس", "Thou hast given", "Perfect tense, 2nd person singular.", "Nee tee-soo-noos"),
            LessonPhrase("p38_3", "E tisuné", "ای تسنے", "He has given", "Perfect tense, 3rd person singular.", "Ay tee-soo-nay"),
            LessonPhrase("p38_4", "I tisasut", "ای تسسٹ", "I had given", "Pluperfect tense, 1st person singular.", "Ee tee-sah-soot"),
            LessonPhrase("p38_5", "E sas", "ای سس", "He had given", "Pluperfect tense, 3rd person singular.", "Ay suhs")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q38_1",
                question = "What does 'I tisunut' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "I have given", true),
                    QuizOption("o2", "I am giving", false),
                    QuizOption("o3", "I had given", false),
                    QuizOption("o4", "I will give", false)
                ),
                explanation = "'I tisunut' is the perfect tense: 'I have given'."
            ),
            QuizQuestion(
                id = "q38_2",
                question = "How do you say 'I had given' (Pluperfect) in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "I tisasut", true),
                    QuizOption("o2", "I tisut", false),
                    QuizOption("o3", "I tisunut", false),
                    QuizOption("o4", "I titawat", false)
                ),
                explanation = "'I tisasut' represents the pluperfect: 'I had given'."
            )
        )
    ),

    // Unit 39: Aorist, Future & Imperative Forms
    LessonUnit(
        id = "unit_39_aorist_imperative",
        unitNumber = 39,
        title = "Future & Imperative: 'Give!'",
        titleArabic = "فعلِ مستقبل و امر (ایتے! متف!)",
        subtitle = "I shall give, Give!, and Do not give!",
        iconName = "send",
        summary = "Aorist/Future endings ('etéwa') and Imperative commands ('eté', 'tifa') from Page 11.",
        phrases = listOf(
            LessonPhrase("p39_1", "I etéwa / etot", "ای ایتیوا", "I may / shall / will give", "Aorist/Future, 1st singular.", "Ee ay-tay-wah"),
            LessonPhrase("p39_2", "Ni etésa", "نی ایتیسا", "Thou wilt give", "Future, 2nd singular.", "Nee ay-tay-sah"),
            LessonPhrase("p39_3", "Ni eté", "نی ایت", "Give! (Singular command)", "Imperative singular command.", "Nee ay-tay"),
            LessonPhrase("p39_4", "Num etébo", "نم ایتیبو", "Give! (Plural command)", "Imperative plural command.", "Noom ay-tay-boh"),
            LessonPhrase("p39_5", "Ni tifa", "نی تِفہ", "Do not give! (Singular)", "Negative imperative.", "Nee tee-fah"),
            LessonPhrase("p39_6", "Num tifabo", "نم تِفبو", "Do not give! (Plural)", "Negative imperative plural.", "Noom tee-fah-boh")
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "q39_1",
                question = "How do you give a command to one person: 'Give!' in Brahui?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Ni eté", true),
                    QuizOption("o2", "Num etébo", false),
                    QuizOption("o3", "Ni tifa", false),
                    QuizOption("o4", "I tisut", false)
                ),
                explanation = "'Ni eté' is the singular imperative command 'Give!'."
            ),
            QuizQuestion(
                id = "q39_2",
                question = "What does 'Ni tifa' mean?",
                type = QuizType.MULTIPLE_CHOICE_TRANSLATION,
                options = listOf(
                    QuizOption("o1", "Do not give!", true),
                    QuizOption("o2", "Give quickly!", false),
                    QuizOption("o3", "I will give", false),
                    QuizOption("o4", "Take it", false)
                ),
                explanation = "'Ni tifa' is the negative command: 'Do not give!'."
            )
        )
    )
)
